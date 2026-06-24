package com.pro.pap.mercados.service.impl;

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
import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.BitacoraNafinDao;
import com.pro.pap.mercados.entity.BitacoraNafin;
import com.pro.pap.mercados.service.BitacoraNafinService;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.vo.Inhabil;

@Service
public class BitacoraNafinServiceImpl implements BitacoraNafinService{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(BitacoraNafinServiceImpl.class);
	
	@Autowired
	BitacoraNafinDao bitacoraNafinDao;
	
	@Autowired
	CalendarService calendarService;
	
	@Autowired
	LoadProperties loadProperties;
	
 
	
	public List<Date> getDatesBetween(Date date1, Date date2) throws Exception{
		List<Inhabil> inhabiles = calendarService.getAllDiasInhabilesEntreSemanaEntreFechas(date1, date2);
		List<Date> dates = new ArrayList<Date>();
		if(date2.getTime() >= date1.getTime()){
			Calendar cal = Calendar.getInstance();
			cal.setTime(date1);
			while(!(cal.getTime().getTime() > date2.getTime())){
				if(isEndOfMonth(cal) || !isWeekend(cal) && !isDiaIhnabil(cal.getTime(), inhabiles)){
					dates.add(cal.getTime());
				}
				cal.add(Calendar.DAY_OF_MONTH, 1);
			}
		}
		return dates;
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

	public List<BitacoraNafin> getListOfBitacoraNafin(List<Date> dates) {
		List<BitacoraNafin> list = new ArrayList<BitacoraNafin>();
		for(Date date : dates){
			BitacoraNafin bn = bitacoraNafinDao.getBitacoraNafinByDate(date);
			if(bn == null){
				bn = new BitacoraNafin(date);
			}
			list.add(bn);
		}
		updateLastAvailableFiles(list);
		updateAllowedOptions(list);
		return list;
	}

	private void updateAllowedOptions(List<BitacoraNafin> list) {
		for(BitacoraNafin bn : list){
			if(bn.getStatus() == BitacoraNafin.GENERATED){
				bn.setAllowCifrasControl(true);
			}
			if(bn.getFileMTime().intValue() != bn.getLastAvailableMtime().intValue()){
				bn.setUpdatable(true);
			}
		}
	}

	private void updateLastAvailableFiles(List<BitacoraNafin> list) {
		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;
		
		try{
			
			String server = loadProperties.getProperty("nafin", "sftp.nafin.server.cif.poliza");
			String port = loadProperties.getProperty("nafin", "sftp.nafin.port.cif.poliza");
			String user = loadProperties.getProperty("nafin", "sftp.nafin.user.cif.poliza");
			String pass = loadProperties.getProperty("nafin", "sftp.nafin.pass.cif.poliza");
			
			LOGGER.info("server = " + server +  "    port = " + port +"  user = " + user+ "   pass = " +pass );
			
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
	        
	        for(BitacoraNafin bn : list){
	        	try {
					String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.path.cif.poliza"), bn.getDateFile());
					String srcFileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.file.name.poliza"), bn.getDateFile());
					LOGGER.info("srcDir = " + srcDir);
					LOGGER.info("srcFileName = " + srcFileName);
					sftpChannel.cd(srcDir);
					bn = scanLastModifiedSftpFile(bn, srcDir, srcFileName, sftpChannel);
				}catch(Exception e) {
					LOGGER.error("Error: ", e.getMessage());
					e.printStackTrace();
				}
	        }
	        
		}catch(Exception e){
			LOGGER.error("Error al conectar con SFTP", e);
		}finally{
			try{
				if (sftpChannel != null )
				{
					sftpChannel.exit();
				}
				if (channel != null )
				{
					channel.disconnect();
				}
				if (session != null )
				{
					session.disconnect();
				}
		        
			}catch(Exception e){
				LOGGER.error("Error al cerrar el canal del ftp.", e);
			}
		}
	}
	
	private void updateLastAvailableFiles(BitacoraNafin bitacoraNafin) {
		Session session = null;
		Channel channel = null;
		ChannelSftp sftpChannel = null;

		try{
			
			String server = loadProperties.getProperty("nafin", "sftp.nafin.server.cif.poliza");
			String port = loadProperties.getProperty("nafin", "sftp.nafin.port.cif.poliza");
			String user = loadProperties.getProperty("nafin", "sftp.nafin.user.cif.poliza");
			String pass = loadProperties.getProperty("nafin", "sftp.nafin.pass.cif.poliza");
			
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
	        
	       
			String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.path.cif.poliza"), bitacoraNafin.getDateFile());
			String srcFileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.file.name.poliza"), bitacoraNafin.getDateFile());
			
			sftpChannel.cd(srcDir);
			
			bitacoraNafin = scanLastModifiedSftpFile(bitacoraNafin, srcDir, srcFileName, sftpChannel);
				
	       
	        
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
	
	private BitacoraNafin scanLastModifiedSftpFile(BitacoraNafin bitacoraNafin, String scanDir, String srcFileName, ChannelSftp sftpChannel) {
		
		String lastFileName = "";
		int lastAvailableMtime = 0;
		String baseFileName = srcFileName;
		
		if(srcFileName.contains("#")){
			baseFileName = srcFileName.replaceAll("#", "*");
		}
		
		try{
			@SuppressWarnings("unchecked")
			Vector<LsEntry> entries = sftpChannel.ls(baseFileName);
	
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
		
		bitacoraNafin.setLastAvailable(lastFileName);
		bitacoraNafin.setLastAvailableMtime(lastAvailableMtime);
		
		return bitacoraNafin;
	}

	@Transactional
	public BitacoraNafin saveBitacoraNafin(BitacoraNafin bitacoraNafin) {
		return bitacoraNafinDao.saveBitacoraNafin(bitacoraNafin);
	}

	public BitacoraNafin getBitacoraNafin4FechaContable(Date fechaContable) {
		BitacoraNafin bitacoraNafin = bitacoraNafinDao.getBitacoraNafinByDate(fechaContable);
		if(bitacoraNafin == null){
			bitacoraNafin = new BitacoraNafin(fechaContable);
		}
		updateLastAvailableFiles(bitacoraNafin);
		return bitacoraNafin;
	}

	public int getNafinSequence() {
		return bitacoraNafinDao.getNafinSequence();
	}
	public int getFolioFechaNuevo() {
		return bitacoraNafinDao.getFolioFechaNuevo();
	}

	@Override
	@Transactional
	public void updateBitacoraNafin(BitacoraNafin bitacoraNafin) {
		// TODO Auto-generated method stub
		bitacoraNafinDao.actualizar(bitacoraNafin);
	}
	
	public byte[] getPolizaFile(String date, String filename) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date fechaContable = sdf.parse(date);
		
		String server = loadProperties.getProperty("nafin", "sftp.nafin.server.cif.poliza");
		String port =  loadProperties.getProperty("nafin", "sftp.nafin.port.cif.poliza");
		String user = loadProperties.getProperty("nafin", "sftp.nafin.user.cif.poliza");
		String pass = loadProperties.getProperty("nafin", "sftp.nafin.pass.cif.poliza");
		String srcDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin", "xls.nafin.path.cif.poliza"), fechaContable);
		srcDir = FormatUtil.preProcessWellFormmedDir(srcDir);		
		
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

}
