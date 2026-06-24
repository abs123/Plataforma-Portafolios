package com.pro.pap.servlets.sap;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.pro.base.LoadProperties;
import com.pro.pap.beans.ClasificacionBean;
import com.pro.pap.beans.PolizaBean;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.util.ExcelUtils;

import pro.sap.comparacion.archivo.CompararExcel;
import pro.sap.model.AsientosInstitutoRegla;

@WebServlet("/nuevoenviosap")
public class NuevoEnvioSap extends HttpServlet{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(NuevoEnvioSap.class);

	private static final long serialVersionUID = -2957268079981519460L;
	
	private enum RULES { F1,F2,F3,F4,F5,F6,F7,F8,F9,G1 }
	
	private Date requestDate;
	
	private String server;
	private String port;
	private String user;
	private String pass;
	private String cifDir;
	private String localDir;
	private String fileName;

	@Autowired
	private LoadProperties loadProperties;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		doAny(request, response);
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		doAny(request, response);
	}

	public void doAny(HttpServletRequest request, HttpServletResponse response) throws  IOException {
		
		List<String> errors = new ArrayList<String>();
		List<PolizaBean> listaPolizas = new ArrayList<PolizaBean>();
		
		if(errors.size() == 0){
			try{
				loadSessionVars(request);
			}catch(Exception e){
				errors.add("Error al cargar variables de sesion.");
				LOGGER.info("Error al cargar variables de sesion.");
			}
		}
			
		if(errors.size() == 0){
			try{
				copyCifFileToLocal();
			}catch(Exception e){
				errors.add("Error al copiar el archivo de poliza de covaf.");
				LOGGER.error("", e);
				LOGGER.info("Error al copiar el archivo de poliza de covaf.");
			}
		}
			
		if(errors.size() == 0){
			try{
				listaPolizas = loadExcelData();
			}catch(Exception e){				
				errors.add("Error al procesar la informacion del archivo: " + fileName);
				LOGGER.error("", e);
				LOGGER.info("Error al procesar la informacion del archivo: " + fileName);
			}
		}
		
		if(errors.size() == 0){
			try{
				mapeaPolizas(listaPolizas);
				LOGGER.info("Se insertaron todas las polizas correctamente.");
			}catch(Exception e){
				errors.add("Error al insertar las polizas.");
				LOGGER.info("Error al insertar las polizas.");
			}
		}
		
	}
	
	private void loadSessionVars(HttpServletRequest request) throws Exception{
		requestDate = parseDate((String) request.getParameter("cboFecha"), "dd/MM/yyyy");
	}
	

	
	private void copyCifFileToLocal() throws Exception {
		
		server = loadProperties.getProperty("sap","sftp.server.cif.poliza");
		port = loadProperties.getProperty("sap","sftp.port.cif.poliza");
		user = loadProperties.getProperty("sap","sftp.user.cif.poliza");
		pass = loadProperties.getProperty("sap","sftp.pass.cif.poliza");
		cifDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.cif.poliza"), requestDate);
		localDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.local.poliza"), requestDate);
		fileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.file.name.poliza"), requestDate);
		
		Properties config = new Properties();
        config.put("StrictHostKeyChecking", "no");
        
		JSch ssh = new JSch();
        Session session = ssh.getSession( user, server, Integer.parseInt(port) );
        session.setConfig(config);
        session.setPassword(pass);
        session.connect();
        Channel channel = session.openChannel("sftp");
        channel.connect();
 
        ChannelSftp sftpChannel = (ChannelSftp) channel;
        sftpChannel.cd(cifDir);
        
        BufferedInputStream bis = new BufferedInputStream(sftpChannel.get(cifDir + fileName));
        File newFile = new File(localDir + fileName);
        newFile.getParentFile().mkdirs();
        OutputStream os = new FileOutputStream(newFile);
        BufferedOutputStream bos = new BufferedOutputStream(os);
        byte[] buffer = new byte[1024];
        int readCount;
        while( (readCount = bis.read(buffer)) > 0) {
        	bos.write(buffer, 0, readCount);
        }
        bis.close();
        bos.close();
        
        sftpChannel.exit();
        channel.disconnect();
        session.disconnect();
        
        LOGGER.info("Archivo " + localDir + fileName + " copiado con exito.");
        
	}
	
	private List<PolizaBean> loadExcelData() throws Exception{
		FileInputStream input = new FileInputStream(localDir + fileName);
		POIFSFileSystem fs = new POIFSFileSystem(input);
        HSSFWorkbook wb = new HSSFWorkbook(fs);
        HSSFSheet sheet = wb.getSheetAt(0);
        
        List<PolizaBean> listaPolizas = new ArrayList<PolizaBean>();
        
        int lastRow = sheet.getLastRowNum() + 1;
        //Not zero based
        for(int r=7; r<=lastRow; r++){
//        for(int r=7; r<=10; r++){
        		
        	PolizaBean poliza = new PolizaBean();
        	
        	//Columna D - Mayor
    		poliza.setMayor(ExcelUtils.getStringCellValue(sheet, "D", r));
    		if(poliza.getMayor() != null){
        	
	    		//Columna A - Fecha
	    		poliza.setFecha(ExcelUtils.getStringCellValue(sheet, "A", r));
	    		//Columna B - Num Poliza
	    		poliza.setNumPoliza(ExcelUtils.getStringCellValue(sheet, "B", r));
	    		//Columna C - Tipo Poliza
	    		poliza.setTipoPoliza(ExcelUtils.getStringCellValue(sheet, "C", r));
	    		//Columna E - N2
	    		poliza.setN2(ExcelUtils.getStringCellValue(sheet, "E", r));
	    		//Columna F - N3
	    		poliza.setN3(ExcelUtils.getStringCellValue(sheet, "F", r));
	    		//Columna G - N4
	    		poliza.setN4(ExcelUtils.getStringCellValue(sheet, "G", r));
	    		//Columna H - N5
	    		poliza.setN5(ExcelUtils.getStringCellValue(sheet, "H", r));
	    		//Columna I - N6
	    		poliza.setN6(ExcelUtils.getStringCellValue(sheet, "I", r));
	    		//Columna J - Desc Cuenta
	    		poliza.setDescCuenta(ExcelUtils.getStringCellValue(sheet, "J", r));
	    		//Columna K - Cargo
	    		poliza.setCargo(ExcelUtils.getDoubleCellValue(sheet, "K", r));
	    		//Columna L - Abono
	    		poliza.setAbono(ExcelUtils.getDoubleCellValue(sheet, "L", r));
	    		//Columna M - Dif
	    		poliza.setDif(ExcelUtils.getDoubleCellValue(sheet, "M", r));
	    		//Columna N - Desc Poliza
	    		poliza.setDescPoliza(ExcelUtils.getStringCellValue(sheet, "N", r));
	    		//Columna O - Tipo Valor
	    		poliza.setTipoValor(ExcelUtils.getStringCellValue(sheet, "O", r));
	    		//Columna P - Emisora
	    		poliza.setEmisora(ExcelUtils.getStringCellValue(sheet, "P", r));
	    		//Columna Q - Serie
	    		poliza.setSerie(ExcelUtils.getStringCellValue(sheet, "Q", r));
	    		//Columna S - Intermediario
	    		poliza.setIntermediario(ExcelUtils.getStringCellValue(sheet, "S", r));
	    		
	    		poliza.setConsecutivo(getConsecutivo(poliza.getDescPoliza()));
	    		poliza.setTipoCA(getTipoCA(poliza.getCargo()));
	    		
	    		listaPolizas.add(poliza);
	    		
    		}
    		
        }
        
        wb.close();
        
        return listaPolizas;
        
	}
	
	public void mapeaPolizas(List<PolizaBean> polizas) throws Exception{
		List<AsientosInstitutoRegla> mapaCuentas = new CompararExcel().getAllCuentasCovafVsSap();
		List<ClasificacionBean> clasificacionPolizas = new CompararExcel().getClasificacionPolizas();
		
		
		
		for(PolizaBean poliza: polizas){
			
			boolean found = false;
			
			for(AsientosInstitutoRegla mapa : mapaCuentas){
				if(poliza.getMayor().equals(mapa.getMayor()) && poliza.getN2().equals(mapa.getN2()) && poliza.getN3().equals(mapa.getN3()) && poliza.getN4().equals(mapa.getN4()) && poliza.getN5().equals(mapa.getN5()) && poliza.getN6().equals(mapa.getN6())){
					found = true;
					poliza.setMayorI(mapa.getMayorF());
					poliza.setS1(mapa.getS1());
					poliza.setS2(mapa.getS2());
					poliza.setS3(mapa.getS3());
					poliza.setS4(mapa.getS4());
					
				}
			}
			
			if( found ){
				found = false;
				for(ClasificacionBean clasificacion : clasificacionPolizas){
					if(poliza.getConsecutivo().equals(clasificacion.getConsecutivo()) ){
						found = true;
						poliza.setClasificacion(clasificacion.getClasificacion());
						poliza.setNombreClasificacion(clasificacion.getNombreClasificacion());
						poliza.setOrden(RULES.valueOf(poliza.getClasificacion()).ordinal());
//						LOGGER.info("Cuenta covaf: " + poliza.getCuentaCovaf() + " encontrada >> sap: " + poliza.getCuentaInstituto() + " >> clasificacion: " + poliza.getClasificacion() );
					}
				}
			}
			
			if(!found){
				LOGGER.info("Cuenta covaf: " + poliza.getCuentaCovaf() + " NO ENCONTRADA >> sap: " + poliza.getCuentaInstituto() + " >> clasificacion: " + poliza.getClasificacion() );
			}
			
		}
	}
	
	private Date parseDate(String data, String format) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat(format, new Locale("es","MX"));
		return sdf.parse(data);
	}
	
	private String getConsecutivo(String descPoliza){
		Pattern pattern = Pattern.compile("\\((\\d+?)\\)");
		Matcher matcher = pattern.matcher(descPoliza);
		if(matcher.find()){
			return matcher.group(1);
		}else{
			return null;
		}
	}
	
	private int getTipoCA(Double cargo){
		if(cargo.doubleValue() != 0){
			return 40;
		}else{
			return 50;
		}
	}
	
}
