package com.pro.pap.ctrls.movimientos;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.entity.GarantiaPrestamoValores;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivados;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;
import com.pro.pap.mercados.entity.PrestamoValores;
import com.pro.pap.mercados.service.GarantiaPrestamoValoresService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosAIMService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.PrestamoValoresService;
import com.pro.pap.services.covaf.PortafolioMovimientosService;

@Controller
public class EnvioAsciiCovafCtrl {

	private static final Logger LOGGER = LoggerFactory.getLogger(EnvioAsciiCovafCtrl.class);

	@Autowired
	PortafolioMovimientoService portafolioMovimientoService;

	@Autowired
	PortafolioMovimientoDerivadosService portafolioMovimientoDerivadosService;

	@Autowired
	PortafolioMovimientoDerivadosAIMService portafolioMovimientoDerivadosAimService;

	@Autowired
	PrestamoValoresService prestamoValoresService;

	@Autowired
	GarantiaPrestamoValoresService garantiaPrestamoValoresService;

	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;

	@Autowired 
	private PortafolioMovimientosService portafolioMovimientosService; 
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	@Autowired
	private LoadProperties loadProperties;

	@RequestMapping("/envioasciicovaf")
	public String garantiasPrestamoValores() throws Exception {
		return "movimientos/envioasciicovaf";
	}

	@RequestMapping("/envioasciicovafNew")
	public String garantiasPrestamoValoresNew() throws Exception {
		return "movimientos/envioasciicovafNew";
	}
	
	@RequestMapping("/envioFAIL")
	public String envioFAIL() throws Exception{
		return "envioFAIL";
	}


	/**
	 * Obtener lista movimientos para envio a covaf
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/obtenerListaEnvioCovaf")
	public @ResponseBody Map<String, Object> getMovimientosCovaf() throws Exception{
		LOGGER.info("Entro obtener lista envio covaf");
		Map<String, Object> map = new HashMap<String, Object>();

		Date fechaSistema = papParametrosSistemaService.getFechaSistema();
		List<PortafolioMovimiento> movsModulo1 = portafolioMovimientoService.findAllEnvioCovafModulo1(fechaSistema);
		List<PortafolioMovimiento> movsModulo3 = portafolioMovimientoService.findAllEnvioCovafModulo3(fechaSistema);
		List<PortafolioMovimientoDerivados> movsModulo7 = portafolioMovimientoDerivadosService.findAllEnvioCovafModulo7(fechaSistema);
		List<PortafolioMovimientoDerivadosAIM> movsModulo8 = portafolioMovimientoDerivadosAimService.findAllEnvioCovafModulo8(fechaSistema);
		List<PortafolioMovimientoDerivadosAIM> movsModulo20 = portafolioMovimientoDerivadosAimService.findAllEnvioCovafModulo20(fechaSistema);
		List<PortafolioMovimiento> movsModuloEfectivo = portafolioMovimientoService.findAllEnvioCovafEfectivo(fechaSistema);
		List<PrestamoValores> movsPrestamos = prestamoValoresService.findAllEnvioCovafPrestamoValores(fechaSistema);
		List<GarantiaPrestamoValores> movsGarantias = garantiaPrestamoValoresService.findAllEnvioCovafGarantiaPrestamoValores(fechaSistema);

		map.put("movsModulo1", movsModulo1);
		map.put("movsModulo3", movsModulo3);
		map.put("movsModulo7", movsModulo7);
		map.put("movsModulo8", movsModulo8);
		map.put("movsModulo20", movsModulo20);
		map.put("movsModuloEfectivo", movsModuloEfectivo);
		map.put("movsPrestamos", movsPrestamos);
		map.put("movsGarantias", movsGarantias);

		return map;
	}

	/**
	 * Envio archivo ascci covaf
	 * @param session
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/envioAscciCovaf", method = RequestMethod.GET)
	public @ResponseBody void  envioAscciCovaf(){
		LOGGER.info("--> envio archivo ascci covaf");

		SimpleDateFormat formatoFecha =  new SimpleDateFormat("dd-MM-yyyy", new Locale("es","MX"));	
		String fechaSistema = formatoFecha.format(papParametrosSistemaService.getFechaSistema());

		Map<String, String> params = new HashMap<String , String>();
		String html = "";

		try {
			SimpleDateFormat sdf= new SimpleDateFormat("ddMMyy");
			SimpleDateFormat sdfhr= new SimpleDateFormat("hhmmss");

			String filename = "SI" + sdf.format(papParametrosSistemaService.getFechaSistema()) + "_" + sdfhr.format(new Date()) + ".txt";
			bitacoraActividadesService.insertaBitacoraActividadDespues(41, "envio archivo ascci", filename);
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

		}catch(Exception e) {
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


	/**
	 * ascciCovaf
	 * @throws IOException 
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/asciicovaf", method = RequestMethod.GET)
	
	public @ResponseBody void  descargaArchivo(HttpServletResponse response) throws IOException{
		LOGGER.info("entro controller descarga archivo");
		ServletOutputStream  os = response.getOutputStream();
		String filename = "";
		
		try{
			
			
			//TODO:HIV
			Date fechaSist = papParametrosSistemaService.getFechaSistema();
			
			
			SimpleDateFormat sdf= new SimpleDateFormat("ddMMyy");
			SimpleDateFormat sdfhr= new SimpleDateFormat("hhmmss");
			filename = "SI" + sdf.format(fechaSist) + "_" + sdfhr.format(new Date()) + ".txt";
			
			response.setContentType("text/plain");
			response.setHeader("Content-Disposition","attachment;filename=" + filename);
			
			List<PortafolioMovimiento> list = portafolioMovimientosService.getMovimientosCovaf();
			
			for(PortafolioMovimiento line : list){
				os.println(line.getRecord());
			}
			bitacoraActividadesService.insertaBitacoraActividadDespues(27, "Descarga de Archivo", filename);
		}catch(Exception e){
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			os.print("Hubo un error en la operacion. Contacte al area de soporte.");
			LOGGER.error("", e);
		}

	}





}
