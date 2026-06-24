package com.pro.pap.services.conta;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Vector;

import javax.transaction.Transactional;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.beans.conta.CifraControlDTO;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.beans.conta.RespuestaSap;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.vo.Inhabil;
import com.pro.pap.repositories.conta.ContaFileRepository;



@Service
public class BitacoraPolizasService {

	private final static Logger LOGGER = LoggerFactory.getLogger(BitacoraPolizasService.class);
	
	@Autowired
	private ContaFileRepository contaFileRepository;
	
	@Autowired
	private RespuestaSapService respuestaSapService;
	
	@Autowired
	private CifraControlService cifraControlService;
	
	@Autowired
	private CalendarService calendarService;
	
	@Autowired
	private PortafolioService portafolioService;
	
	@Autowired
	private  BitacoraActividadService bitacoraActividadesService;
	
	@Autowired
	private LoadProperties loadProperties;
		
	public List<Date> getDatesBetween(Date date1, Date date2) throws Exception{
		List<Inhabil> inhabiles = calendarService.getAllDiasInhabilesEntreSemanaEntreFechas(date1, date2);
		List<Date> dates = new ArrayList<Date>();
		if(date2.getTime() >= date1.getTime()){
			Calendar cal = Calendar.getInstance();
			cal.setTime(date1);
			while(!(cal.getTime().getTime() > date2.getTime())){
				if(isEndOfMonth(cal) || ( !isWeekend(cal) && !isDiaIhnabil(cal.getTime(), inhabiles) )){
					dates.add(cal.getTime());
				}
				cal.add(Calendar.DAY_OF_MONTH, 1);
			}
		}
		return dates;
	}

	public List<Date> getDatesBetweenSinFinDeMes(Date date1, Date date2) throws Exception{

		SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat df3 = new SimpleDateFormat("yyyy-MM-dd");
		String f1  = null;
		
		f1 = df1.format(date1);
		date1 = df3.parse(f1);

		f1 = df1.format(date2);
		date2 = df3.parse(f1);
		
		List<Inhabil> inhabiles = calendarService.getAllDiasInhabilesEntreSemanaEntreFechas(date1, date2);
		List<Date> dates = new ArrayList<Date>();
		List<Date> dates2 = new ArrayList<Date>();
		if(date2.getTime() >= date1.getTime()){
			Calendar cal = Calendar.getInstance();
			cal.setTime(date1);
			while(!(cal.getTime().getTime() > date2.getTime())){
				if( !isWeekend(cal) && !isDiaIhnabil(cal.getTime(), inhabiles) ){
					f1 = df1.format(cal.getTime());
					dates2.add(df3.parse(f1));
					
					dates.add(cal.getTime());
				}
				cal.add(Calendar.DAY_OF_MONTH, 1);
			}
		}
		return dates;
	}
	
	@Transactional
	public ContaFile save(ContaFile contaFile){
		return contaFileRepository.save(contaFile);
	}
	
	public List<ContaFile> getListOfFiles(List<Date> dates, String user, String portafolio) throws Exception{
		List<ContaFile> contaFiles = new ArrayList<ContaFile>();
		for(Date date : dates){
			ContaFile contafile = contaFileRepository.findByDateFileAndClavePortafolio(date, portafolio);
			if(contafile == null){
				contafile = new ContaFile();
				contafile.setDateFile(date);
				contafile.setClavePortafolio(portafolio);
				contafile.setType(ContaFile.NOT_ASIGNED);
				contafile.getTypeStr();
			}
			contaFiles.add(contafile);
		}
		
		updateLastAvailableFiles(contaFiles);
		updateAllowedOptions(contaFiles, user);
		
		return contaFiles;
	}
	
	public ContaFile getContaFile(Date date, String portafolio) throws Exception{
		ContaFile contafile = contaFileRepository.findByDateFileAndClavePortafolio(date, portafolio);
		if(contafile == null){
			contafile = new ContaFile();
			contafile.setDateFile(date);
			contafile.setClavePortafolio(portafolio);
		}
		updateLastAvailableFile(contafile, portafolio);
		return contafile;
	}
	
	private boolean isEndOfMonth(Calendar cal){
		int currMonth = cal.get(Calendar.MONTH);
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(cal.getTime());
		cal2.add(Calendar.DAY_OF_MONTH, 1);
		int newMonth = cal2.get(Calendar.MONTH);
		if(currMonth != newMonth){
			return true;
		}
		return false;
	}
	
	private boolean isWeekend(Calendar cal){
		if( cal.get(Calendar.DAY_OF_WEEK)==Calendar.SATURDAY || cal.get(Calendar.DAY_OF_WEEK)==Calendar.SUNDAY ){
			return true;
		}
		return false;
	}
	
	private boolean isDiaIhnabil(Date date, List<Inhabil> inhabiles){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		String dateStr = sdf.format(date);
		
		for(Inhabil inhabil: inhabiles ){
			String inhabilStr = sdf.format(inhabil.getFecha());
			if(dateStr.equals(inhabilStr)){
				return true;
			}
		}
		
		return false;
	}
	
	public void updateAllowedOptions(List<ContaFile> contaFiles, String user) {
		for(ContaFile contaFile : contaFiles){
			updateAllowedOptions(contaFile, user);
		}
	}
	
	public void fillUpdatableContaFiles(ContaFile contaFile){
		if(contaFile.getLastProcessed()==null){
			contaFile.setLastProcessed("");
		}
		if(contaFile.getLastAvailableMtime() > contaFile.getFileMTime()){
			//TODO IEBISA BitacoraActividades
		//	bitacoraActividadesService.insertaBitacoraActividadDespues(11,null,null);
			contaFile.setUpdatable(true);
		}else{
			contaFile.setUpdatable(false);
		}
	}
	
	public void updateAllowedOptions(ContaFile contaFile, String user){
		
		contaFile = verifyRespuestaSap(contaFile);
		
		switch( contaFile.getType() ){
			case ContaFile.AUTOMATIC:
				if(contaFile.getLastAvailable()!=null && !contaFile.getLastAvailable().trim().isEmpty()){
					
					switch(contaFile.getStatus()){
						case ContaFile.NONE:
							contaFile.setManual(false);
							contaFile.setAllowLoad(true);
							contaFile.setAllowCifrasControl(false);
							contaFile.setAllowDocs(false);
							contaFile.setAllowCancel(false);
							break;
						case ContaFile.SENT:
							contaFile.setManual(false);
							if(contaFile.getLastAvailableMtime().intValue() > contaFile.getFileMTime().intValue()){
								contaFile.setAllowLoad(true);
							}else{
								contaFile.setAllowLoad(false);
							}
							contaFile.setAllowCifrasControl(true);
							contaFile.setAllowDocs(false);
							contaFile.setAllowCancel(false);
							break;
						case ContaFile.CONFIRMED:
							contaFile.setManual(false);
							if(contaFile.getLastAvailableMtime().intValue() > contaFile.getFileMTime().intValue()){
								contaFile.setAllowLoad(true);
							}else{
								contaFile.setAllowLoad(false);
							}
							contaFile.setAllowCifrasControl(true);
							contaFile.setAllowDocs(true);
							contaFile.setAllowCancel(false);
							break;
					}
					
					if(contaFile.getStatus()==ContaFile.CONFIRMED || contaFile.getUser().trim().equals(user.trim())){
						contaFile.setAllowManual(false);
					}else{
						contaFile.setAllowManual(true);
					}
					
				}else{
					contaFile.setManual(false);
					contaFile.setAllowLoad(false);
					contaFile.setAllowCifrasControl(false);
					contaFile.setAllowDocs(false);
					contaFile.setAllowCancel(false);
					contaFile.setAllowManual(false);
				}
				break;
			case ContaFile.MANUAL:
				contaFile.setManual(true);
				contaFile.setAllowLoad(false);
				contaFile.setAllowCifrasControl(false);
				contaFile.setAllowDocs(false);
				contaFile.setAllowCancel(false);
				
				if( !contaFile.getUser().trim().equals(user.trim()) ){
					contaFile.setAllowManual(true);
				}else{
					contaFile.setAllowManual(false);
				}
				
				break;
			case ContaFile.NOT_ASIGNED:
				if(contaFile.getLastAvailable()!=null && !contaFile.getLastAvailable().trim().isEmpty()){
					switch(contaFile.getStatus()){
						case ContaFile.NONE:
							contaFile.setManual(false);
							contaFile.setAllowLoad(true);
							contaFile.setAllowCifrasControl(false);
							contaFile.setAllowDocs(false);
							contaFile.setAllowCancel(false);
							
							if(contaFile.getUser()!=null){
								if( !contaFile.getUser().trim().equals(user.trim()) ){
									contaFile.setAllowManual(true);
								}else{
									contaFile.setAllowManual(false);
								}
							}else{
								contaFile.setAllowManual(true);
							}

							break;
						default:
							contaFile.setManual(true);
							contaFile.setAllowLoad(false);
							contaFile.setAllowCifrasControl(false);
							contaFile.setAllowDocs(false);
							contaFile.setAllowCancel(false);
							contaFile.setAllowManual(false);
							break;
					}
				}
				break;
		}
		
		
		
//		if(contaFile.getStatus() == ContaFile.NOT_ASIGNED){
//			contaFile.setAllowManual(true);
//		}else{
//			if(contaFile.getStatus()!=ContaFile.CONFIRMED || !contaFile.getUser().trim().equals(user.trim())){
//				contaFile.setAllowManual(true);
//			}else{
//				contaFile.setAllowManual(false);
//			}
//		}
		
	}
	
	private ContaFile verifyRespuestaSap(ContaFile contaFile){
		Portafolio portafolio = portafolioService.findByCvePortafolio(contaFile.getClavePortafolio());
		List<CifraControlDTO> cifras = cifraControlService.getCifrasControl(contaFile.getDateFile(), "PAP", portafolio.getClaveSap());
		List<RespuestaSap> resps = respuestaSapService.getRespuestaSap4RespuestasSap(createListOfXblnr(cifras));
		if(resps!=null && resps.size()>0){
			contaFile.setStatus(ContaFile.CONFIRMED);
			contaFileRepository.save(contaFile);
		}
		return contaFile;
	}
	
	private List<String> createListOfXblnr(List<CifraControlDTO> cifrasControl){
		List<String> xblnrs = new ArrayList<String>();
		for(CifraControlDTO cc : cifrasControl){
			xblnrs.add(cc.getXblnr());
		}
		return xblnrs;
	}
	
	public void updateLastAvailableFiles(List<ContaFile> contaFiles) {
		
		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;
		
		
		try{

			String server = loadProperties.getProperty("sap","sftp.server.cif.poliza");
			String port = loadProperties.getProperty("sap","sftp.port.cif.poliza");
			String user = loadProperties.getProperty("sap","sftp.user.cif.poliza");
			String pass = loadProperties.getProperty("sap","sftp.pass.cif.poliza");
			
			LOGGER.info("server: " +  server  + " ,port: " + port + " ,user:"+  user ); 
			
			Properties config = new Properties();
	        config.put("StrictHostKeyChecking", "no");
			
			JSch ssh = new JSch();
	        session = ssh.getSession( user, server, Integer.parseInt(port) );
	        session.setConfig(config);
	        session.setPassword(pass);
	        session.connect();
	        channel = session.openChannel("sftp");
	        channel.connect();
	 
	        sftpChannel = (ChannelSftp) channel;
			
			for(ContaFile contaFile : contaFiles){

				String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.cif.poliza"), contaFile.getDateFile());
				String srcFileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.file.name.poliza." + contaFile.getClavePortafolio().toLowerCase()), contaFile.getDateFile());
			
				LOGGER.info("srcDir:" + srcDir + " ,srcFileName:" + srcFileName); 
				try{
					sftpChannel.cd(srcDir);
				}catch(SftpException sfte){
					LOGGER.error("Error el directorio sftp " + srcDir + " no existe.");
				}
				
				
				contaFile = scanLastModifiedSftpFile(contaFile, srcDir, srcFileName, sftpChannel);
				
				
				
				fillUpdatableContaFiles(contaFile);
			}
			//TODO: EIBISA - Implementa Bitacora de actividades  
			bitacoraActividadesService.insertaBitacoraActividadDespues(28, "FTP", "conexion fpt");
	        
		}catch(Exception e){
			LOGGER.error("Error al conectar con SFTP", e);
		}finally{
			try{
				sftpChannel.exit();
		        channel.disconnect();
		        session.disconnect();
			}catch(Exception e){
				LOGGER.error("Error al cerrar el canal del ftp.", e);
			}
		}
		
	}
	
	public void updateLastAvailableFile(ContaFile contaFile, String portafolio) {
		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;
		
		try{
			
			String server = loadProperties.getProperty("sap","sftp.server.cif.poliza");
			String port = loadProperties.getProperty("sap","sftp.port.cif.poliza");
			String user = loadProperties.getProperty("sap","sftp.user.cif.poliza");
			String pass = loadProperties.getProperty("sap","sftp.pass.cif.poliza");
			

			LOGGER.info("server: " +  server  + " ,port: " + port + " ,user:"+  user ); 
			
			Properties config = new Properties();
	        config.put("StrictHostKeyChecking", "no");
			
			JSch ssh = new JSch();
	        session = ssh.getSession( user, server, Integer.parseInt(port) );
	        session.setConfig(config);
	        session.setPassword(pass);
	        session.connect();
	        channel = session.openChannel("sftp");
	        channel.connect();
	 
	        sftpChannel = (ChannelSftp) channel;
			
			String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.cif.poliza"), contaFile.getDateFile());
			String srcFileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.file.name.poliza." + portafolio.toLowerCase()), contaFile.getDateFile());
			

			LOGGER.info("srcDir:" + srcDir + " ,srcFileName:" + srcFileName); 

			sftpChannel.cd(srcDir);
			
			contaFile = scanLastModifiedSftpFile(contaFile, srcDir, srcFileName, sftpChannel);
			
			fillUpdatableContaFiles(contaFile);
			//TODO: EIBISA - Implementa Bitacora de actividades 
		//	bitacoraActividadesService.insertaBitacoraActividadDespues(11, null,null);
	        
		}catch(Exception e){
			LOGGER.error("Error al conectar con SFTP", e);
		}finally{
			try{
				sftpChannel.exit();
		        channel.disconnect();
		        session.disconnect();
			}catch(Exception e){
				LOGGER.error("Error al cerrar el canal del ftp.", e);
			}
		}
	}
	
	public ContaFile toggleAutomaticLoad(String date, String user, String portafolio) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date fechaContable = sdf.parse(date);
		ContaFile contaFile = contaFileRepository.findByDateFileAndClavePortafolio(fechaContable, portafolio);
		if(contaFile==null){
			contaFile = new ContaFile(fechaContable);
			contaFile.setType(ContaFile.MANUAL);
			contaFile.setManual(true);
			contaFile.setStatus(1);
			contaFile.setClavePortafolio(portafolio);
		}else{
			if(contaFile.getType() == ContaFile.MANUAL){
				if(contaFile.getDateProcessed()==null){
					contaFile.setType(ContaFile.NOT_ASIGNED);
				}else{
					contaFile.setType(ContaFile.AUTOMATIC);
				}
				contaFile.setManual(false);
			}else{
				contaFile.setType(ContaFile.MANUAL);
				contaFile.setManual(true);
					contaFile.setStatus(1);
				contaFile.setClavePortafolio(portafolio);
			}
		}
		contaFile.setUser(user);
//		contaFile.setDateProcessed(new Date());
		contaFile = contaFileRepository.save(contaFile);
		contaFile.getTypeStr();
		updateLastAvailableFile(contaFile, portafolio);
		updateAllowedOptions(contaFile, user);		
		return contaFile;
	}
	
	public byte[] getPolizaFile(String date, String filename) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date fechaContable = sdf.parse(date);
		
		String server = loadProperties.getProperty("sap","sftp.server.cif.poliza");
		String port = loadProperties.getProperty("sap","sftp.port.cif.poliza");
		String user = loadProperties.getProperty("sap","sftp.user.cif.poliza");
		String pass = loadProperties.getProperty("sap","sftp.pass.cif.poliza");
		String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("sap","xls.path.cif.poliza"), fechaContable);
		srcDir = FormatUtil.preProcessWellFormmedDir(srcDir);	
		
		LOGGER.info("server: " +  server  + " ,port: " + port + " ,user:"+  user + " ,srcDir:" + srcDir); 
		
		return copySftp2Baos(srcDir, filename, server, port, user, pass);
		
	}
	
	private byte[] copySftp2Baos(String srcDir, String srcFile, String server, String port, String user, String pass) throws Exception {

		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;
		InputStream bis = null;
		ByteArrayOutputStream baos = null;
		byte[] byteFile = null;
		
		try {
			LOGGER.info("tura + Archivo " +srcDir + srcFile+ " copiado con exito.");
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
			sftpChannel.cd("/");

			bis = sftpChannel.get(srcDir + srcFile);
			baos = new ByteArrayOutputStream();
			
			IOUtils.copy(bis, baos);
			
			byteFile = baos.toByteArray();

			

		} catch (Exception e) {
			throw e;
		} finally {
			try {
				sftpChannel.exit();
				channel.disconnect();
				session.disconnect();
				if (bis!= null)
					bis.close();
				if (baos!= null)
				baos.close();
			} catch (Exception e) {
				LOGGER.error("Error al cerrar la conexion del sftp.", e);
			}
		}
		

		return byteFile;

	}
	
	public ContaFile scanLastModifiedSftpFile(ContaFile contaFile, String scanDir, String srcFileName, ChannelSftp sftpChannel) {
		
		String lastFileName = "";
		int lastAvailableMtime = 0;
		String baseFileName = srcFileName;
		
		if(srcFileName.contains("#")){
			int index = srcFileName.indexOf('#');
			if(index != -1){
				baseFileName = srcFileName.substring(0, index);
			}
		}
		
		try{
			@SuppressWarnings("unchecked")
			Vector<LsEntry> entries = sftpChannel.ls(baseFileName + "*.*");
	
			Collections.sort(entries, new Comparator<LsEntry>(){
				public int compare(LsEntry e1, LsEntry e2){
				    return Long.compare(e2.getAttrs().getMTime(), e1.getAttrs().getMTime());
				} 
			});
			
			if(entries.isEmpty()){
				LOGGER.error("No se encontro ningun archivo que coincida con el nombre de archivo: " + srcFileName);
			}else{
				lastFileName = entries.get(0).getFilename();
				lastAvailableMtime = entries.get(0).getAttrs().getMTime();
			}
		}catch(Exception e){
			LOGGER.error("Hubo algun error al buscar el archivo archivo que coincida con el nombre de archivo: " + srcFileName);
			LOGGER.error(e.getMessage());
		}
		
		contaFile.setLastAvailable(lastFileName);
		contaFile.setLastAvailableMtime(lastAvailableMtime);
		//TODO: EIBISA - Implementa Bitacora de actividades 
		//bitacoraActividadesService.insertaBitacoraActividadDespues(12,null,null);
		return contaFile;
	}
}
