package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.SaldoFinalJpa;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.SaldoFinal;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.SaldoFinalService;
import com.pro.pap.mercados.service.util.FormatUtil;

@Service
public class SaldoFinalServiceImpl implements SaldoFinalService{

	private final static Logger LOGGER = LoggerFactory.getLogger(SaldoFinalServiceImpl.class);
	
	@Autowired
	SaldoFinalJpa saldoFinalJpa;
	
	@Autowired
	@Qualifier(value="emailService")
	EmailService emailService;

	@Autowired
	PortafolioService portafolioService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	public Map<String,Object> findByFecha(Date fecha){
		
		Map<String,Object> map = new HashMap<String,Object>();
		
		boolean prev = false;
		
		List<SaldoFinal> saldos = new ArrayList<SaldoFinal>();

		List<Portafolio> portafolios = portafolioService.findByActivo(true);
		for(int x=0; x<portafolios.size(); x++){
			if(!portafolios.get(x).getCvePortafolio().equalsIgnoreCase("TODOS")) {
				SaldoFinal saldo = saldoFinalJpa.findByFechaAndPortafolio(fecha, portafolios.get(x).getCvePortafolio());
				if(saldo==null){
					saldo = new SaldoFinal(fecha, portafolios.get(x).getCvePortafolio());
				}else{
					prev = true;
				}
				saldos.add(saldo);
			}
		}
		
		map.put("prev", prev);
		map.put("saldos", saldos);
		
		return map;
	}
	
	public List<SaldoFinal> saveSaldosFinales(List<SaldoFinal> saldos, String username) throws Exception{
		
				
		Date fecha = saldos.get(0).getFecha();
		Date now = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MMMM-yyyy", new Locale("es","MX"));
		DecimalFormat df = new DecimalFormat("#.00");
		DecimalFormat dfhtml = new DecimalFormat("$ ###,###,###,###.00");
		String comentario = saldos.get(0).getComentario() == null ? "" : saldos.get(0).getComentario();
		
		String localPath = FormatUtil.preProcessDateProperty(loadProperties.getProperty("saldofinal","local.saldo.path"), fecha);
		String localFile = FormatUtil.preProcessDateProperty(loadProperties.getProperty("saldofinal","local.saldo.file"), fecha);
		localPath = FormatUtil.preProcessWellFormmedDir(localPath);
		
		createDirectories(localPath);
		
		File file = new File(localPath + localFile);
		PrintWriter out = null;
		
		String html = "<p>Estimados:</p><br><p>Adjunto saldo final de efectivo del d&iacute;a de hoy.</p><br><table style=\"border-collapse:collapse;\"><tr style=\"background-color:#00B0F0;\"><th style=\"padding:10px; border: 1px solid #000000;\">Fecha</th><th style=\"padding:10px; border: 1px solid #000000;\">Portafolio</th> <th style=\"padding:10px; border: 1px solid #000000;\">Saldo&nbsp;Final</th></tr>";
		
		try{
			
			out = new PrintWriter(file);
			
			for(SaldoFinal saldo: saldos){
				saldo.setUsername(username);
				saldo.setFecharegistro(now);
				
				out.print(sdf.format(saldo.getFecha()));
				out.print("\t");
				out.print(saldo.getPortafolio());
				out.print("\t");
				out.println(df.format(saldo.getMonto().doubleValue()));
				
				html += "<tr><td style=\"padding:10px; border: 1px solid #000000;\">" + sdf2.format(saldo.getFecha()) + " </td>";
				html += "<td style=\"padding:10px; border: 1px solid #000000;\">" + saldo.getPortafolio() + " </td>"; 
				html += "<td style=\"padding:10px; border: 1px solid #000000; text-align:right;\">" + dfhtml.format(saldo.getMonto().doubleValue()) + " </td></tr>";
			}
			
			html += "</table><br><br><p>" + comentario + "</p>";
			
			
		}catch(Exception e){
			LOGGER.error("Ocurrio un error al crear el archivo.", e);
			throw e;
		}finally {
			try{
				out.flush();
				out.close();
			}catch(Exception e){}
		}

		Boolean enviar  = Boolean.valueOf(loadProperties.getProperty("saldofinal","sftp.covaf.saldo.enviar"));

		if(enviar)
			upload2CovafSftp(localPath, localFile, fecha);
		
		List<SaldoFinal> saldosSaved = saveSaldosFinales(saldos);
		
		//Envio de correo
		Map<String, String> params = new HashMap<String , String>();
		params.put("msg", html);
		try{
			emailService.sendEmailByEventoCorreo(EmailService.ENVIO_SALDO_FINAL, params, null, null);
			//TOD IEBISA BitacoraActivides
			bitacoraActividadesService.insertaBitacoraActividadDespues(32, null, null);
			
		}catch(Exception e){
			LOGGER.error("Error al enviar por correo.", e);
		}
		
		return saldosSaved;
	}

	@Transactional
	public List<SaldoFinal> saveSaldosFinales(List<SaldoFinal> saldos){
		return saldoFinalJpa.save(saldos);
	}
	
	@Transactional
	public void deleteByFecha(Date fecha) {
		saldoFinalJpa.deleteByFecha(fecha);
	}
	
	private void upload2CovafSftp(String localPath, String localFile, Date fecha) throws Exception{
		try{
			String server = loadProperties.getProperty("saldofinal","sftp.covaf.saldo.server");
			String port = loadProperties.getProperty("saldofinal","sftp.covaf.saldo.port");
			String user = loadProperties.getProperty("saldofinal","sftp.covaf.saldo.user");
			String pass = loadProperties.getProperty("saldofinal","sftp.covaf.saldo.pass");
			String sftpPath = FormatUtil.preProcessDateProperty(loadProperties.getProperty("saldofinal","sftp.covaf.saldo.path"), fecha);
			String sftpFile = FormatUtil.preProcessDateProperty(loadProperties.getProperty("saldofinal","sftp.covaf.saldo.file"), fecha);
			sftpPath = FormatUtil.preProcessWellFormmedDir(sftpPath);
			
			LOGGER.info("Abriendo canal SFTP...");
			 
	        Properties config = new Properties();
	        config.put("StrictHostKeyChecking", "no");
	 
	        JSch ssh = new JSch();
	        Session session = ssh.getSession( user, server, Integer.parseInt(port) );
	        session.setConfig(config);
	        session.setPassword(pass);
	        session.connect();
	        Channel channel = session.openChannel("sftp");
	        channel.connect();
	 
	        ChannelSftp sftp = (ChannelSftp) channel;
	        sftp.cd(sftpPath);
	        
	        LOGGER.info( "Subiendo archivo: " + sftpPath + sftpFile );
	        
	        File f1 = new File(localPath + localFile);
	        sftp.put(new FileInputStream(f1), sftpFile);
	        
	        sftp.exit();
	        channel.disconnect();
	        session.disconnect();
	        //TODO IEBISA BitacoraActividade
	        bitacoraActividadesService.insertaBitacoraActividadDespues(28, null, null);
	        LOGGER.info( "Se subio el archivo: " + sftpFile + " exitosamente.");
		}catch(Exception e){
			LOGGER.error("Error al subir el archivo a COVAF", e);
			throw e;
		}
	}
	
	private void createDirectories(String... dirs) throws Exception {
		for (int x = 0; x < dirs.length; x++) {
			File dir = new File(dirs[x]);
			if (!dir.exists()) {
				dir.mkdirs();
			}
		}
	}
}
