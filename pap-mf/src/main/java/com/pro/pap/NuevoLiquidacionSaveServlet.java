package com.pro.pap;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.pro.base.LoadProperties;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mf.config.AbstractHttpServlet;
import com.pro.pap.services.covaf.PortafolioMovimientosService;

@WebServlet("/nuevoliquidacionSaveServlet")
public class NuevoLiquidacionSaveServlet extends AbstractHttpServlet {

	private static final long serialVersionUID = 4000496349928069135L;

	private final static Logger LOGGER = LoggerFactory.getLogger(NuevoLiquidacionSaveServlet.class);

	@Autowired
	private PapParametrosSistemaService parametrosSistemaService;
	
	@Autowired
	private PortafolioMovimientosService portafolioMovimientosService;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	@Autowired
	private LoadProperties loadProperties;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		SimpleDateFormat formatoFecha =  new SimpleDateFormat("dd-MM-yyyy", new Locale("es","MX"));	
		String fechaSistema = formatoFecha.format(parametrosSistemaService.getFechaSistema());

		Map<String, String> params = new HashMap<String , String>();
		String html = "";

		try{
			

			SimpleDateFormat sdf= new SimpleDateFormat("ddMMyy");
			SimpleDateFormat sdfhr= new SimpleDateFormat("hhmmss");

			String filename = "SI" + sdf.format(parametrosSistemaService.getFechaSistema()) + "_" + sdfhr.format(new Date()) + ".txt";

			portafolioMovimientosService.createCovafFiles(filename);
			portafolioMovimientosService.uploadCovafFiles2Sftp(filename);
			portafolioMovimientosService.uploadAscii2Riesgos(filename);
			
			LOGGER.info("El envio a covaf fue realizado exitosamente.");

			try{	
				String [] files= new String[1];
				files[0] =  loadProperties.getProperty("ascii", "rutaAsciiCovaf") + filename;

				html = "<p>Estimados:</p><br><p>Se enviaron exitosamente las operaciones a COVAF del d&iacute;a " 
						+ fechaSistema + ". </p><br>";	
				params.put("fecha", fechaSistema);
				params.put("msg", html);
				emailService.sendEmailByEventoCorreo(EmailService.ENVIO_ASCII_COVAF, params, null, null);

				LOGGER.info("Correo Enviado.");

			}catch(Exception e){
				LOGGER.info("Fallo el envio de correo.");
			}
		}catch(Exception e){
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			html = "<p>Alerta:</p><br><p>Ocurri&oacute; error en el env&iacute;o de operaciones a COVAF del d&iacute;a "
					+ fechaSistema + ". </p><br>";	
			params = new HashMap<String , String>();
			params.put("fecha", fechaSistema);
			params.put("msg", html);
			emailService.sendEmailByEventoCorreo(EmailService.ENVIO_ASCII_COVAF, params, null, null);
			LOGGER.info("Hubo un error en la operacion. Contacte al area de soporte.");
			LOGGER.error("", e);
		}
	}
}
