package com.pro.pap.services.covaf;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.util.ExcelUtilsNew;


@Service("portafolioMovimientosService")
@Transactional
public class PortafolioMovimientosServiceImpl implements PortafolioMovimientosService {

	private final static Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientosServiceImpl.class);

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	private PortafolioMovimientoDAO portafolioMovimientoDAO;
	
	@Autowired
	private LoadProperties loadProperties;

	public String createCovafFiles(String filename) throws Exception{

		List<PortafolioMovimiento> list = getMovimientosCovaf();
		LOGGER.info("lista" + list.size());
		if(list.size() > 0){

			File fos = new File(loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);
			PrintWriter writer = new PrintWriter(fos);

			for(PortafolioMovimiento line : list){
				writer.println(line.getRecord());
			}

			writer.flush();
			writer.close();
			LOGGER.info("Temina la construccion de registros " + loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);

			return filename;
		}

		else {
			File fos = new File(loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);
			LOGGER.info("Archivo vacio: " + loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);
			PrintWriter writer = new PrintWriter(fos);
			writer.flush();
			writer.close();
			return filename;
		}



	}

	public List<PortafolioMovimiento> getMovimientosCovaf() throws Exception{

		List<PortafolioMovimiento> list = portafolioMovimientoDAO.getAllPortafolioMovimientosMod1();

		list.addAll(portafolioMovimientoDAO.getAllPortafolioMovimientosMod3());
		list.addAll(portafolioMovimientoDAO.getAllPortafolioMovimientosDerivadosMod7());
		list.addAll(portafolioMovimientoDAO.getAllPortafolioMovimientosDerivadosAimMod8());
		list.addAll(portafolioMovimientoDAO.getAllPortafolioMovimientosDerivadosAimMod20());
		list.addAll(portafolioMovimientoDAO.getAllPortafolioMovimientosModEfect());
		list.addAll(portafolioMovimientoDAO.getAllPrestamoValores( papParametrosSistemaService.getFechaSistema())); //TODO:HIV
		list.addAll(portafolioMovimientoDAO.getAllGarantiaPrestamoValores( papParametrosSistemaService.getFechaSistema())); //TODO:HIV
		LOGGER.info("tamanio lista:" + list.size());
		return list;

	}

	public void uploadCovafFiles2Sftp(String filename) throws Exception {

		LOGGER.info("Abriendo canal SFTP...");

		Properties config = new Properties();
		config.put("StrictHostKeyChecking", "no");

		JSch ssh = new JSch();
		Session session = ssh.getSession( loadProperties.getProperty("ascii", "sftpCrdUser"), loadProperties.getProperty("ascii", "sftpCrdServer"), 
				Integer.parseInt(loadProperties.getProperty("ascii", "sftpCrdPort")) );
		session.setConfig(config);
		session.setPassword(loadProperties.getProperty("ascii", "sftpCrdPassword"));
		session.connect();
		Channel channel = session.openChannel("sftp");
		channel.connect();

		ChannelSftp sftp = (ChannelSftp) channel;

		String ruta =  FormatUtil.preProcessDateProperty(loadProperties.getProperty("ascii", "sftpCrdDir"), papParametrosSistemaService.getFechaSistema()); //TODO:HIV

		LOGGER.info("rutaCarga =" + ruta); 
		String [] directorios = ruta.split("/"); 
		String rutaActual = "";

		sftp.cd("/");
		//valida que la ruta de origen existe 
		for(String directorio : directorios) {
			if (directorio != null && !directorio.equals("") && !directorio.contains("//.")) { 
				rutaActual = File.separator + directorio; 
				LOGGER.info("ruta " + rutaActual); 
				try{
					sftp.cd(rutaActual); 
				}catch(SftpException ex){
					LOGGER.error("directorio no existe " + rutaActual + " de la ruta: " + ruta); 
					sftp.mkdir(directorio);
					sftp.cd(directorio);
				} 
			} 
		} 

		sftp.cd(ruta);

		LOGGER.info( "Subiendo archivo: " + loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename );

		//valida el directorio si no existe crealo

		File f1 = new File(loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);

		sftp.put(new FileInputStream(f1), f1.getName());

		sftp.exit();
		channel.disconnect();
		session.disconnect();

		LOGGER.info( "Se subio el archivo: " + filename + " exitosamente.");


		return ;

	}

	public void uploadAscii2Riesgos(String filename) {
		try {

			LOGGER.info("Abriendo canal SFTP de Riesgos...");

			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");

			JSch ssh = new JSch();
			Session session = ssh.getSession( loadProperties.getProperty("ascii", "sftpRiesgosUser"), loadProperties.getProperty("ascii", "sftpRiesgosServer"), 
					Integer.parseInt(loadProperties.getProperty("ascii", "sftpRiesgosPort")) );
			session.setConfig(config);
			session.setPassword(loadProperties.getProperty("ascii", "sftpRiesgosPassword"));
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();

			ChannelSftp sftp = (ChannelSftp) channel;
			String ruta =  FormatUtil.preProcessDateProperty(loadProperties.getProperty("ascii", "sftpRiesgosDir"), papParametrosSistemaService.getFechaSistema());//TODO:HIV

			LOGGER.info("rutaCarga =" + ruta); 
			String [] directorios = ruta.split("/"); 
			String rutaActual = "";

			sftp.cd("/");
			//valida que la ruta de origen existe 
			for(String directorio : directorios) {
				if (directorio != null && !directorio.equals("") && !directorio.contains("//.")) { 
					rutaActual = File.separator + directorio; 
					LOGGER.info("ruta " + rutaActual); 
					try{
						sftp.cd(rutaActual); 
					}catch(SftpException ex){
						LOGGER.error("directorio no existe " + rutaActual + " de la ruta: " + ruta); 
						sftp.mkdir(directorio);
						sftp.cd(directorio);
					} 
				} 
			} 




			sftp.cd(ruta);



			LOGGER.info( "Subiendo archivo: " + loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename );

			File f1 = new File(loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename);
			sftp.put(new FileInputStream(f1), FormatUtil.preProcessDateProperty(loadProperties.getProperty("ascii", "riesgosFilename"), papParametrosSistemaService.getFechaSistema())); //TODO:HIV

			sftp.exit();
			channel.disconnect();
			session.disconnect();

			LOGGER.info( "Se subio el archivo: " + FormatUtil.preProcessDateProperty(loadProperties.getProperty("ascii", "riesgosFilename"), papParametrosSistemaService.getFechaSistema()) + " exitosamente."); //TODO:HIV

		} catch (Exception e) {
			LOGGER.error("Error al subir ASCII a Riesgos", e);
		}

	}

	public void downloadPreConFile2Local(Date fecha) throws Exception{
		LOGGER.info("llego!");

		String server = loadProperties.getProperty("precon","sftp.precon.server.cif");
		String port = loadProperties.getProperty("precon","sftp.precon.port.cif");
		String user = loadProperties.getProperty("precon","sftp.precon.user.cif");
		String pass = loadProperties.getProperty("precon","sftp.precon.pass.cif");
		String sftpDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("precon","xls.precon.path.sftp"), fecha);
		String localDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("precon","xls.precon.path.local"), fecha);
		String fileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("precon","xls.precon.file.name"), fecha);

		LOGGER.info(" server: "+ server + " port: " + port + " user: " +  user + " pass:" + pass + " sftpDir:" + sftpDir + " localDir: "+ localDir + " fileName: " +  fileName);

		createLocalDirectories(sftpDir, localDir);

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

		BufferedInputStream bis = new BufferedInputStream(sftpChannel.get(sftpDir + fileName));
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

	public Map<String, Double> obtenerPrecioContable(Date fecha) throws Exception{
		Map<String, Double> preconports = new HashMap<String, Double>();

		String localDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("precon","xls.precon.path.local"), fecha);
		String fileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("precon","xls.precon.file.name"), fecha);

		LOGGER.info("lee precon en local: " + localDir + fileName);

		FileInputStream input = new FileInputStream(localDir + fileName);
		POIFSFileSystem fs = new POIFSFileSystem(input);
		HSSFWorkbook wb = new HSSFWorkbook(fs);
		HSSFSheet sheet = wb.getSheetAt(0);

		int lastRow = sheet.getLastRowNum();

		try{
			for(int row=4; row<=lastRow; row++){
				try{
					String portafolio = ExcelUtilsNew.getStringCellValue(sheet, "A", row+1);
					if(portafolio!=null){
						Double precon = ExcelUtilsNew.getDoubleCellValue(sheet, "C", row+1);
						LOGGER.info(" registro de mapa:" + portafolio +" ,precioPrecon: "+ precon);
						preconports.put(portafolio, precon);
					}else{
						break;
					}
				}catch(Exception ex){
					break;
				}
			}
		}catch(Exception e){
			throw e;
		}finally{
			wb.close();
		}

		return preconports;
	}

	public void createLocalDirectories(String... dirs) throws Exception{
		LOGGER.info(" llega: " + dirs.toString());
		for(int x=0; x<dirs.length; x++){
			File dir = new File(dirs[x]);
			if(!dir.exists()){
				dir.mkdirs();
				LOGGER.info(" se crea directorio: " + dirs[x]);
			}
		}
	}

	@Override
	public void actualizarTitulos(Map<String, Double> mapaPrecios) throws Exception{
		LOGGER.info("Entro actualizar los titulos");
		try{

			portafolioMovimientoDAO.actualizarTitulos(mapaPrecios);

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos efectivo.");
			throw e;
		}

		return ;
	}
	
	@Override
	public void actualizarTitulosCompletarEfectivo(Map<String, Double> mapaPrecios,PortafolioMovimiento portafolioMovimiento) throws Exception{
		LOGGER.info("Entro actualizar los titulos");
		try{

			portafolioMovimientoDAO.actualizarTitulosCompletarEfectivo(mapaPrecios,portafolioMovimiento );

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos efectivo.");
			throw e;
		}

		return ;
	}

}
