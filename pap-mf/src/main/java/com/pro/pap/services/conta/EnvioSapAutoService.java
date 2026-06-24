package com.pro.pap.services.conta;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpATTRS;
import com.pro.base.LoadProperties;
import com.pro.pap.beans.ClasificacionBean;
import com.pro.pap.beans.PolizaBean;
import com.pro.pap.beans.PolizaComparator;
import com.pro.pap.beans.conta.CifraControlDTO;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.beans.conta.SummaryDetail;
import com.pro.pap.beans.vo.ContaFileVO;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.ClasificacionCovafService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.util.ExcelUtilsNew;
import com.pro.pap.mercados.vo.ClasificacionCovafVO;

import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.Cabecera;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.Posicion;
import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.SimulacionPeticion;
import pro.sap.comparacion.archivo.CompararExcel;
import pro.sap.model.AsientosInstitutoRegla;

@Service
public class EnvioSapAutoService {

	private enum RULES {
		F1, F2, F3, F4, F5, F6, F7, F8, F9, G1
	}

	private final static Logger LOGGER = LoggerFactory.getLogger(EnvioSapAutoService.class);

	@Autowired
	private BitacoraPolizasService bitacoraPolizasService;

	@Autowired
	private CifraControlService cifraControlService;

	@Autowired
	private ClasificacionCovafService clasificacionCovafService;

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private LoadProperties loadProperties;


	@SuppressWarnings({ "unchecked" })
	public Map<String, Object> getPreviewEnvioSap(Date date, String username, String portafolio) {
		Map<String, Object> map = new HashMap<String, Object>();

		List<SummaryDetail> cargosAbonos = new ArrayList<SummaryDetail>();

		List<String> errores = new ArrayList<String>();
		List<String> erroresMapeo = new ArrayList<String>();

		List<CifraControlDTO> listCifrasControl = new ArrayList<CifraControlDTO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		ContaFile contaFile = new ContaFile(date);
		List<ContaFileVO> listContaFile = new ArrayList<>(); 
		
		List<PolizaBean> srcPolizas = new ArrayList<PolizaBean>();
		List<PolizaBean> exportPolizas = new ArrayList<PolizaBean>();


		String claveSap = null;

		try {
			contaFile = bitacoraPolizasService.getContaFile(contaFile.getDateFile(), portafolio);
			claveSap = portafolioService.findByCvePortafolio(portafolio).getClaveSap();
		} catch (Exception e) {
			errores.add("Error al obtener informacion para la fecha " + sdf.format(date) + ".");
			LOGGER.error("Error al obtener informacion para la fecha " + sdf.format(date) + ".", e);
		}

		if (errores.size() == 0) {
			try {
				contaFile = copyPolizaFileToLocal(contaFile, portafolio);
			} catch (Exception e) {
				errores.add("Error al copiar la poliza de COVAF desde sftp.");
				LOGGER.error("Error al copiar la poliza de COVAF desde sftp.", e);
			}
		}

		if (errores.size() == 0) {
			try {
				String localDirPoliza = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.local.poliza"), date);
				srcPolizas = loadExcelData(localDirPoliza, contaFile.getLastAvailable());
			} catch (Exception e) {
				errores.add("Error al procesar la informacion de la poliza.");
				LOGGER.error("Error al procesar la informacion de la poliza.", e);
			}
		}

		if (errores.size() == 0) {
			try {
				erroresMapeo = mapeaPolizas(srcPolizas, exportPolizas, username, portafolio);
				if (erroresMapeo.size() > 0) {
					errores.add("Advertencia, posiblemente faltan mapeos y/o clasificación de reglas.");
				}
			} catch (Exception e) {
				errores.add("Error al procesar la informacion de la poliza.");
				LOGGER.error("Error al procesar la informacion de la poliza.", e);
			}
		}

		if (errores.size() == 0) {
			try {
				Map<String, Object> mapSimula = getSimulaPolizas(exportPolizas, date, portafolio);
				listCifrasControl = (List<CifraControlDTO>) mapSimula.get("listCifrasControl");
				map.putAll(mapSimula);  //trae ambas cadenas--------------------
			  LOGGER.debug("Cadenas de simula --> " +mapSimula);
			} catch (Exception e) {
				errores.add("Error al generar la lista de simulacion.");
				LOGGER.error("Error al generar la lista de simulacion.", e);
			}
		}

		if (errores.size() == 0) {
			try {
				cifraControlService.saveCifrasControl(listCifrasControl, date, "PAP", claveSap);
			} catch (Exception e) {
				errores.add("Error al persistir la lista de cifras control.");
				LOGGER.error("Error al persistir la lista de cifras control.", e);
			}
		}

		if (errores.size() == 0) {
			try {
				cargosAbonos = getCargosAbonos(listCifrasControl);
			} catch (Exception e) {
				errores.add("Error al recuperar las cifras control.");
				LOGGER.error("Error al recuperar las cifras control.", e);
			}
		}
		
		ContaFileVO contaFileVO = new ContaFileVO();
		BeanUtils.copyProperties(contaFile, contaFileVO);
		listContaFile.add(contaFileVO);
		map.put("listaContaFile", listContaFile);
		map.put("cargosAbonos", cargosAbonos);
		map.put("listCifrasControl", listCifrasControl);
		map.put("erroresMapeo", erroresMapeo);
		map.put("errores", errores);

		return map;
	}

	private List<SummaryDetail> getCargosAbonos(List<CifraControlDTO> listCifrasControl) {
		List<SummaryDetail> cargosAbonos = new ArrayList<SummaryDetail>();
		SummaryDetail cargos = new SummaryDetail("Total Cargos");
		SummaryDetail abonos = new SummaryDetail("Total Abonos");
		SummaryDetail diferencia = new SummaryDetail("Diferencia", null, 0d);
		for (CifraControlDTO cifra : listCifrasControl) {
			cargos.addAmount(cifra.getCargo());
			cargos.addQty(cifra.getNumcargos());
			abonos.addAmount(cifra.getAbono());
			abonos.addQty(cifra.getNumabonos());
		}
		diferencia.setAmount(Math.abs(cargos.getAmount().doubleValue() - abonos.getAmount().doubleValue()));
		cargosAbonos.add(cargos);
		cargosAbonos.add(abonos);
		cargosAbonos.add(diferencia);
		return cargosAbonos;
	}

 

 


 


 
 


	private void saveFile(String path, String fileName, String content) throws Exception{
		PrintWriter out = null;
		try{
			path = FormatUtil.preProcessWellFormmedDir(path);
			createDirectories(path);
			File file = new File(path + fileName);
			out = new PrintWriter(file);
			out.print(content);
		}catch(Exception e){
			throw e;
		}finally {
			try{
				out.flush();
				out.close();
			}catch(Exception e){}
		}
	}

	private ContaFile copyPolizaFileToLocal(ContaFile contaFile, String portafolio) throws Exception {

		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;
		String fileName = null;

		Date date = contaFile.getDateFile();

		try {

			String server = loadProperties.getProperty("sap","sftp.server.cif.poliza");
			String port = loadProperties.getProperty("sap","sftp.port.cif.poliza");
			String user = loadProperties.getProperty("sap","sftp.user.cif.poliza");
			String pass = loadProperties.getProperty("sap","sftp.pass.cif.poliza");
			String sftpDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.cif.poliza"), date);
			String localDirPoliza = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.local.poliza"), date);
			fileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.file.name.poliza." + portafolio.toLowerCase()), date);

			createDirectories(localDirPoliza);

			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");

			JSch ssh = new JSch();
			session = ssh.getSession(user, server, Integer.parseInt(port));
			session.setConfig(config);
			session.setPassword(pass);
			session.connect();
			channel = session.openChannel("sftp");
			channel.connect();

			sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(sftpDir);
			
			
			

			contaFile = bitacoraPolizasService.scanLastModifiedSftpFile(contaFile, sftpDir, fileName, sftpChannel);
			
			if(contaFile == null ||
					   contaFile.getLastAvailable() == null ||
					   contaFile.getLastAvailable().trim().isEmpty()) {

					    throw new Exception(
					        "No se encontró el archivo de póliza en SFTP. Archivo buscado: "
					        + fileName
					    );
					}
			
			
			LOGGER.info("sftpDir: [{}]", sftpDir);
			LOGGER.info("Archivo encontrado: [{}]", contaFile.getLastAvailable());
			
			String remoteFile = sftpDir + contaFile.getLastAvailable();

			LOGGER.info("Validando archivo remoto: {}", remoteFile);

		//	String remoteFile = sftpDir + contaFile.getLastAvailable();

			LOGGER.info("Archivo remoto completo: [{}]", remoteFile);
			
			SftpATTRS attrs = sftpChannel.stat(remoteFile);

			LOGGER.info(
			    "Archivo encontrado. Tamaño={} permisos={}",
			    attrs.getSize(),
			    attrs.getPermissionsString()
			);
			
			
			

			BufferedInputStream bis = new BufferedInputStream(sftpChannel.get(sftpDir + contaFile.getLastAvailable()));
			File newFile = new File(localDirPoliza + contaFile.getLastAvailable());
			newFile.getParentFile().mkdirs();
			OutputStream os = new FileOutputStream(newFile);
			BufferedOutputStream bos = new BufferedOutputStream(os);
			byte[] buffer = new byte[1024];
			int readCount;
			while ((readCount = bis.read(buffer)) > 0) {
				bos.write(buffer, 0, readCount);
			}
			bis.close();
			bos.close();

			LOGGER.info("Archivo " + localDirPoliza + fileName + " copiado con exito.");

		} catch (Exception e) {
			throw e;
		} finally {
			try {
				sftpChannel.exit();
				channel.disconnect();
				session.disconnect();
			} catch (Exception e) {
				LOGGER.error("Error al cerrar la conexion del sftp.", e);
			}
		}

		return contaFile;

	}

	private void createDirectories(String... dirs) throws Exception {
		for (int x = 0; x < dirs.length; x++) {
			File dir = new File(dirs[x]);
			if (!dir.exists()) {
				dir.mkdirs();
			}
		}
	}

	private List<PolizaBean> loadExcelData(String dir, String fileName) throws Exception {
		FileInputStream input = new FileInputStream(dir + fileName);
		POIFSFileSystem fs = new POIFSFileSystem(input);
		HSSFWorkbook wb = new HSSFWorkbook(fs);
		HSSFSheet sheet = wb.getSheetAt(0);

		List<PolizaBean> listaPolizas = new ArrayList<PolizaBean>();

		double limit = Double.parseDouble(loadProperties.getProperty("sap","ws.split.monto.limit"));

		int lastRow = sheet.getLastRowNum() + 1;
		// Not zero based
		for (int r = 7; r <= lastRow; r++) {

			PolizaBean poliza = new PolizaBean();

			// Columna D - Mayor
			poliza.setMayor(ExcelUtilsNew.getStringCellValue(sheet, "D", r));
			if (poliza.getMayor() != null) {

				// Columna A - Fecha
				poliza.setFecha(ExcelUtilsNew.getStringCellValue(sheet, "A", r));
				// Columna B - Num Poliza
				poliza.setNumPoliza(ExcelUtilsNew.getStringCellValue(sheet, "B", r));
				// Columna C - Tipo Poliza
				poliza.setTipoPoliza(ExcelUtilsNew.getStringCellValue(sheet, "C", r));
				// Columna E - N2
				poliza.setN2(ExcelUtilsNew.getStringCellValue(sheet, "E", r));
				// Columna F - N3
				poliza.setN3(ExcelUtilsNew.getStringCellValue(sheet, "F", r));
				// Columna G - N4
				poliza.setN4(ExcelUtilsNew.getStringCellValue(sheet, "G", r));
				// Columna H - N5
				poliza.setN5(ExcelUtilsNew.getStringCellValue(sheet, "H", r));
				// Columna I - N6
				poliza.setN6(ExcelUtilsNew.getStringCellValue(sheet, "I", r));
				// Columna J - Desc Cuenta
				poliza.setDescCuenta(ExcelUtilsNew.getStringCellValue(sheet, "J", r));
				// Columna K - Cargo
				poliza.setCargo(ExcelUtilsNew.getDoubleCellValue(sheet, "K", r));
				// Columna L - Abono
				poliza.setAbono(ExcelUtilsNew.getDoubleCellValue(sheet, "L", r));
				// Columna M - Dif
				poliza.setDif(ExcelUtilsNew.getDoubleCellValue(sheet, "M", r));
				// Columna N - Desc Poliza
				poliza.setDescPoliza(ExcelUtilsNew.getStringCellValue(sheet, "N", r));
				// Columna O - Tipo Valor
				poliza.setTipoValor(ExcelUtilsNew.getStringCellValue(sheet, "O", r));
				// Columna P - Emisora
				poliza.setEmisora(ExcelUtilsNew.getStringCellValue(sheet, "P", r));
				// Columna Q - Serie
				poliza.setSerie(ExcelUtilsNew.getStringCellValue(sheet, "Q", r));
				// Columna S - Intermediario
				poliza.setIntermediario(ExcelUtilsNew.getStringCellValue(sheet, "S", r));
				// Columna X - Clasificacion
				poliza.setClasificacionCovaf(ExcelUtilsNew.getStringCellValue(sheet, "X", r));

				poliza.setConsecutivo(getConsecutivo(poliza.getDescPoliza()));
				poliza.setTipoCA(getTipoCA(poliza.getCargo()));

				if (poliza.getCargo().doubleValue() > limit || poliza.getAbono().doubleValue() > limit) {
					listaPolizas.addAll(separaPolizas(poliza, limit));
				} else {
					listaPolizas.add(poliza);
				}

			}

		}

		wb.close();

		return listaPolizas;

	}

	public List<String> mapeaPolizas(List<PolizaBean> srcPolizas, List<PolizaBean> exportPolizas, String username, String portafolio) throws Exception {

		CompararExcel service = new CompararExcel();
		service.fillCachedReglas();
		List<ClasificacionBean> clasificacionPolizas = service.getClasificacionPolizas();
		Map<String, String> errorsMap = new HashMap<String, String>();

		String currPoliza = "";

		AsientosInstitutoRegla regla = null;

		try {
			for (PolizaBean poliza : srcPolizas) {
				currPoliza = poliza.getCuentaCovaf();

				boolean found = false;

				regla = matchesCovafAccounts(poliza, service);

				if(regla != null){
					found = true;
					poliza.setMayorI(regla.getMayorF());
					poliza.setS1(regla.getS1());
					poliza.setS2(regla.getS2());
					poliza.setS3(regla.getS3());
					poliza.setS4(regla.getS4());
					LOGGER.debug("mayor: " +  poliza.getMayorI() + " ,s1;" +  poliza.getS1() + " ,s2:" + poliza.getS2() + " ,s3: " + poliza.getS3()+ " ,s4: " + poliza.getS4()); 
				}

				if (found) {
					LOGGER.debug("Encontrado mapeo para la poliza " + poliza.getNumPoliza() + " con cuenta " + poliza.getMayor() + "-" + poliza.getN2() + "-" + poliza.getN3() + "-" + poliza.getN4() + "-" + poliza.getN5() + "-" + poliza.getN6());
					found = false;
					for (ClasificacionBean clasificacion : clasificacionPolizas) {
						if (poliza.getConsecutivo().equals(clasificacion.getConsecutivo())) {
							found = true;
							poliza.setClasificacion(clasificacion.getClasificacion());
							poliza.setNombreClasificacion(clasificacion.getNombreClasificacion());
							poliza.setOrden(RULES.valueOf(poliza.getClasificacion()).ordinal());
						}
					}

					if (!found) {
						ClasificacionCovafVO clasificacionCovafVO = new ClasificacionCovafVO();
						clasificacionCovafVO.setConsecutivo(poliza.getConsecutivo());
						clasificacionCovafVO.setDescripcion(poliza.getDescPoliza());
						clasificacionCovafVO.setClasificacionCovaf(poliza.getClasificacionCovaf());
						clasificacionCovafVO.setClavePortafolio(portafolio);
						clasificacionCovafService.altaClasificacion(clasificacionCovafVO, null);
						String er = "No se encontro la clasificacion para la poliza: " + poliza.getDescPoliza();
						errorsMap.put(er, er);
						LOGGER.error(er);
					} else {
						exportPolizas.add(poliza);
					}

				} else {
					String er = "No se encontro mapeo para la cuenta COVAF: " + poliza.getCuentaCovafFormat();
					errorsMap.put(er, er);
					LOGGER.error("No se encontro mapeo para la cuenta COVAF: " + poliza.getCuentaCovafSeparated()
					+ " " + poliza.getDescPoliza());
				}

			}
		} catch (Exception e) {
			LOGGER.error("Error inesperado al mapear la cuenta " + currPoliza + ".", e);
			throw e;
		}

		return new ArrayList<String>(errorsMap.values());
	}

	public List<PolizaBean> aggregatePolizas(List<PolizaBean> polizas){

		PolizaComparator comparator = new PolizaComparator();
		Collections.sort(polizas, comparator);

		double sumcargos = 0.0;
		double sumabonos = 0.0;

		List<PolizaBean> aggPolizas = new ArrayList<PolizaBean>();

		int index = 0;

		if(polizas.size() > 0){

			PolizaBean lastPoliza = polizas.get(0);

			PolizaBean poliza = null;

			while(index <= polizas.size()){

				if(index == polizas.size()){
					poliza = new PolizaBean("9988","01","01","01","01");
					poliza.setCargo(0.0);
					poliza.setAbono(0.0);
				}else{
					poliza = polizas.get(index);
				}

				if(poliza.getCuentaInstituto().equals(lastPoliza.getCuentaInstituto())){
					sumcargos += poliza.getCargo().doubleValue();
					sumabonos += poliza.getAbono().doubleValue();
				}else{
					PolizaBean cargosPoliza = new PolizaBean();
					PolizaBean abonosPoliza = new PolizaBean();
					BeanUtils.copyProperties(lastPoliza, cargosPoliza);
					BeanUtils.copyProperties(lastPoliza, abonosPoliza);
					cargosPoliza.setAbono(0.0);
					cargosPoliza.setCargo(sumcargos);
					cargosPoliza.setTipoCA(40);
					abonosPoliza.setCargo(0.0);
					abonosPoliza.setAbono(sumabonos);
					abonosPoliza.setTipoCA(50);

					if(cargosPoliza.getCargo().doubleValue() != 0){
						aggPolizas.add(cargosPoliza);
					}

					if(abonosPoliza.getAbono().doubleValue() != 0){
						aggPolizas.add(abonosPoliza);
					}

					sumcargos = poliza.getCargo().doubleValue();
					sumabonos = poliza.getAbono().doubleValue();

				}

				index++;
				lastPoliza = poliza;
			}

		}



		return aggPolizas;

	}

	public Map<String, Object> getSimulaPolizas(List<PolizaBean> polizas, Date fechaContable, String clavePortafolio) throws Exception {

		Map<String, Object> map = new HashMap<String, Object>();

		List<SimulacionPeticion> listSimulacionPeticion = new ArrayList<SimulacionPeticion>();
		List<CifraControlDTO> listCifrasControl = new ArrayList<CifraControlDTO>();
		List<String> listaCadenas = new ArrayList<>();

		Collections.sort(polizas);

		int change = -1;
		int countPolizas = 0;

		int numCabecera = 1;

		Date fechaOperacion = new Date();
		SimulacionPeticion simulacionPeticion = null;
		CifraControlDTO cifrasControl = null;

		double compCargos = 0.0d;
		double compAbonos = 0.0d;
		String cadena = "";

		int limit = Integer.parseInt(loadProperties.getProperty("sap","ws.split.poliza.limit"));

		Portafolio portafolio = portafolioService.findByCvePortafolio(clavePortafolio);
		String cadenaIndividual = ""; 
		for (PolizaBean poliza : polizas) {

			if (change != poliza.getOrden().intValue()) {

				numCabecera = numCabecera > 999 ? 1 : numCabecera;
				simulacionPeticion = new SimulacionPeticion();
				Cabecera cabecera = createNewCabecera(poliza, numCabecera, fechaContable, fechaOperacion, portafolio.getClaveSap());
				simulacionPeticion.addCabeceras(cabecera);

				cadena += getCabeceraTextLine(cabecera);
				if (!cadenaIndividual.equals("")) {
					listaCadenas.add(cadenaIndividual);
					cadenaIndividual = ""; 
				}

				cadenaIndividual = getCabeceraTextLine(cabecera);

				listSimulacionPeticion.add(simulacionPeticion);

				cifrasControl = new CifraControlDTO(poliza.getClasificacion(), poliza.getNombreClasificacion(), fechaContable, fechaOperacion, cabecera.getXblnr(), "PAP", portafolio.getClaveSap());
				listCifrasControl.add(cifrasControl);

				change = poliza.getOrden().intValue();
				countPolizas = 0;
				numCabecera++;
			}

			if (countPolizas >= limit && truncate(compCargos) == truncate(compAbonos)) {

				numCabecera = numCabecera > 999 ? 1 : numCabecera;
				simulacionPeticion = new SimulacionPeticion();
				Cabecera cabecera = createNewCabecera(poliza, numCabecera, fechaContable, fechaOperacion, portafolio.getClaveSap());
				simulacionPeticion.addCabeceras(cabecera);

				cadena += getCabeceraTextLine(cabecera);
				if (!cadenaIndividual.equals("")) {
					listaCadenas.add(cadenaIndividual);
					cadenaIndividual = ""; 
				}
				cadenaIndividual = getCabeceraTextLine(cabecera);


				listSimulacionPeticion.add(simulacionPeticion);
				countPolizas = 0;
				numCabecera++;

				compCargos = 0.0d;
				compAbonos = 0.0d;
			}

			Posicion posicion = createNewPosicion(poliza);
			simulacionPeticion.addPosiciones(posicion);
			cadena += getPosicionTextLine(posicion);
			cadenaIndividual += getPosicionTextLine(posicion);


			// Calculo de totales
			if (poliza.getTipoCA() == 40) {
				cifrasControl.add2Cargos(poliza.getCargo().doubleValue());
				compCargos += poliza.getCargo().doubleValue();
			} else {
				cifrasControl.add2Abonos(poliza.getAbono().doubleValue());
				compAbonos += poliza.getAbono().doubleValue();
			}

			countPolizas++;
		}

		try{
			String pathProcess = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.local.proceso"), fechaContable);
			String localFile = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","process.file.name"), fechaContable);
			saveFile(pathProcess, localFile, cadena);
		}catch(Exception e){
			LOGGER.error("Error al escribir el archivo txt del proceso SAP.", e);
		}

		map.put("listSimulacionPeticion", listSimulacionPeticion);
		map.put("listCifrasControl", listCifrasControl);
		map.put("cadena", cadena);
		map.put("listaCadenas", listaCadenas);

		return map;

	}

	private String getConsecutivo(String descPoliza) {
		Pattern pattern = Pattern.compile("\\((\\d+?)\\)");
		Matcher matcher = pattern.matcher(descPoliza);
		if (matcher.find()) {
			return matcher.group(1);
		} else {
			return "99999";
		}
	}

	public Cabecera createNewCabecera(PolizaBean poliza, int numCabecera, Date fechaContable, Date fechaOperacion, String claveSap){
		SimpleDateFormat sdfddMMyyyy = new SimpleDateFormat("ddMMyyyy");
		SimpleDateFormat sdfddMMyy = new SimpleDateFormat("ddMMyy");
		SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
		DecimalFormat df = new DecimalFormat("000");
		Cabecera cabecera = new Cabecera();
		cabecera.setBldat(sdfddMMyyyy.format(fechaContable));
		cabecera.setBlart(poliza.getClasificacion());
		cabecera.setBudat(sdfddMMyyyy.format(fechaContable));
		cabecera.setBukrs(claveSap);
		if(!claveSap.equalsIgnoreCase("FVIT")) {
			LOGGER.info("---------10402------------>>>>>Sociedad distinta a FVIT:-" +claveSap+ "-"); 
		}
		cabecera.setMonat(sdfMM.format(fechaContable));
		cabecera.setWaers("MXN");
		cabecera.setXblnr(df.format(numCabecera) + sdfddMMyy.format(fechaContable) + generarRandom(7));
		cabecera.setBktxt(poliza.getNombreClasificacion());
		return cabecera;
	}

	public Posicion createNewPosicion(PolizaBean poliza){

		DecimalFormat df = new DecimalFormat("#0.00");
		String tv = poliza.getTipoValor() == null ? "" : poliza.getTipoValor();
		String emisora = poliza.getEmisora() == null ? "" : poliza.getEmisora();
		String serie = poliza.getSerie() == null ? "" : poliza.getSerie();
		String sufijoStr =  " " + tv + emisora + serie;

		String desc = (poliza.getDescPoliza()+sufijoStr ).length() > 50 ? poliza.getDescPoliza().substring(0, 50-sufijoStr.length())+ sufijoStr : poliza.getDescPoliza()+sufijoStr;

		Posicion posicion = new Posicion();
		posicion.setBschl(poliza.getTipoCA() + "");

		/*TODO MARB01: Se cambia metodo que retornaba cuenta de mayor mas 3 primeros niveles a metodo que rellena a dos decimales cada subnivel con el fin de tener una longitud de 10 caracteres probado en SAP */ 
		posicion.setHkont(poliza.getCuentaInstitutoUpToS3leng10());
		posicion.setWrbtr(df.format(poliza.getMonto()));
		posicion.setSgtxt(desc );

		return posicion;
	}

	private String getCabeceraTextLine(Cabecera cabecera) {
		String text = "X01\t" + 
				cabecera.getBldat() + "\t" +
				cabecera.getBlart() + "\t" +
				cabecera.getBukrs() + "\t" +
				cabecera.getBudat() + "\t" + 
				cabecera.getMonat() + "\t" + 
				cabecera.getWaers() + "\t" + 
				cabecera.getXblnr() + "\t" + 
				cabecera.getBktxt() + "\r\n";
		return text;

	}

	private String getPosicionTextLine(Posicion posicion) {
		String text = "X02\t" + 
				posicion.getBschl() + "\t" +
				posicion.getHkont() + "\t" +
				posicion.getWrbtr() + "\t" ;
		//importe

		if(posicion.getSgtxt().replace("X01", "X-01").replace("X02", "X-02").length()>=50) {
			text += posicion.getSgtxt().replace("X01", "X-01").replace("X02", "X-02").substring(0, 49).replace(" ", "") + "\t" ;
		}else {
			text += posicion.getSgtxt().replace("X01", "X-01").replace("X02", "X-02").replace(" ", "") + "\t" ;
		}

		return text;

	}

	public String generarRandom(int cont){
		String strRandom = "";
		for(int x=0; x<7; x++){
			strRandom += (int) Math.round(Math.random() * 9);
		}
		return strRandom;
	}

	private int getTipoCA(Double cargo) {
		if (cargo.doubleValue() != 0) {
			return 40;
		} else {
			return 50;
		}
	}

	private List<PolizaBean> separaPolizas(PolizaBean srcPoliza, double limit) {
		if (srcPoliza.getAbono().doubleValue() > 0) {
			return separaPolizasAbonos(srcPoliza, limit);
		} else {
			return separaPolizasCargos(srcPoliza, limit);
		}
	}

	private List<PolizaBean> separaPolizasAbonos(PolizaBean srcPoliza, double limit) {
		List<PolizaBean> polizas = new ArrayList<PolizaBean>();
		double dif = srcPoliza.getAbono();

		do {
			PolizaBean p = new PolizaBean();
			BeanUtils.copyProperties(srcPoliza, p);
			p.setAbono(limit);
			p.setComentarios("Monto dividido, monto original:");
			p.setMontoOriginal(srcPoliza.getAbono().doubleValue());
			polizas.add(p);
			dif = dif - limit;
		} while (dif > limit);

		if (dif > 0) {
			PolizaBean p = new PolizaBean();
			BeanUtils.copyProperties(srcPoliza, p);
			p.setAbono(dif);
			p.setComentarios("Monto dividido, monto original:");
			p.setMontoOriginal(srcPoliza.getAbono().doubleValue());
			polizas.add(p);
		}
		return polizas;
	}

	private List<PolizaBean> separaPolizasCargos(PolizaBean srcPoliza, double limit) {
		List<PolizaBean> polizas = new ArrayList<PolizaBean>();
		double dif = srcPoliza.getCargo();

		do {
			PolizaBean p = new PolizaBean();
			BeanUtils.copyProperties(srcPoliza, p);
			p.setCargo(limit);
			p.setComentarios("Monto dividido, monto original:");
			p.setMontoOriginal(srcPoliza.getCargo().doubleValue());
			polizas.add(p);
			dif = dif - limit;
		} while (dif > limit);

		if (dif > 0) {
			PolizaBean p = new PolizaBean();
			BeanUtils.copyProperties(srcPoliza, p);
			p.setCargo(dif);
			p.setComentarios("Monto dividido, monto original:");
			p.setMontoOriginal(srcPoliza.getCargo().doubleValue());
			polizas.add(p);
		}
		return polizas;
	}

 

	private double truncate(double num){
		return Math.floor(num * 1000) / 1000;
	}

	private AsientosInstitutoRegla matchesCovafAccounts(PolizaBean poliza, CompararExcel service){
		int level = determineLevel(poliza);
		List<AsientosInstitutoRegla> reglas;
		AsientosInstitutoRegla regla = null;

		//esto es para mapeos especificos
		reglas = service.obtenerCachedReglas(level);
		regla = matchesCovafAccounts(reglas, poliza, level);

		return regla;
	}

	private AsientosInstitutoRegla matchesCovafAccounts(List<AsientosInstitutoRegla> reglas, PolizaBean poliza, int level){
		for(AsientosInstitutoRegla regla : reglas){
			if(matchesCovafAccount(regla, poliza, level)){
				return regla;
			}
		}
		return null;
	}

	private boolean matchesCovafAccount(AsientosInstitutoRegla regla, PolizaBean poliza, int level){
		if( (level > 0 ? regla.getMayor().equals(poliza.getMayor()) : true)
				&& (level > 1 ? regla.getN2().equals(poliza.getN2()) : true) 
				&& (level > 2 ? regla.getN3().equals(poliza.getN3()) : true)
				&& (level > 3 ? regla.getN4().equals(poliza.getN4()) : true)
				&& (level > 4 ? regla.getN5().equals(poliza.getN5()) : true)
				&& (level > 5 ? regla.getN6().equals(poliza.getN6()) : true)){
			return true;
		}
		return false;
	}

	private int determineLevel(PolizaBean poliza){
		int[] acc = new int[6];
		acc[0] =Integer.parseInt(poliza.getMayor());
		acc[1] =Integer.parseInt(poliza.getN2());
		acc[2] =Integer.parseInt(poliza.getN3());
		acc[3] =Integer.parseInt(poliza.getN4());
		acc[4] =Integer.parseInt(poliza.getN5());
		acc[5] =Integer.parseInt(poliza.getN6());

		int level = 0;
		for(int x=0; x<acc.length; x++){
			if(acc[x]!=0){
				level = x+1;
			}
		}

		return level;

	}

 
}
