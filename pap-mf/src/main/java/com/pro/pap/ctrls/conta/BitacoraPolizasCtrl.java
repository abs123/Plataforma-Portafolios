package com.pro.pap.ctrls.conta;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.services.conta.BitacoraPolizasService;

@Controller
public class BitacoraPolizasCtrl {
	
	private static final Logger logger = LoggerFactory.getLogger(BitacoraPolizasCtrl.class);
	
	@Autowired
	private BitacoraPolizasService bitacoraPolizasService;

	@RequestMapping("/bitacorapolizas")
	public String bitacoraPolizas() throws Exception {
		return "conta/bitacorapolizas";
	}
	
	@RequestMapping("/bitacorapolizasNew")
	public String bitacoraPolizasNew() throws Exception {
		return "conta/bitacorapolizasNew";
	}
	
	@RequestMapping(value = "/obtener/lista/fechas", method = RequestMethod.GET, produces = "text/html; charset=utf-8")	
	public @ResponseBody String getListFechas( @RequestParam("date1") String date1, @RequestParam("date2") String date2, @RequestParam("portafolio") String portafolio, HttpServletResponse response, HttpSession session )  {		
		try{
			String user = (String) session.getAttribute("AttrUserName");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			List<Date> dates = bitacoraPolizasService.getDatesBetween(sdf.parse(date1), sdf.parse(date2));
			logger.info("entro a " + portafolio);
			List<ContaFile> contaFiles = bitacoraPolizasService.getListOfFiles(dates, user, portafolio);
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(contaFiles);
		}catch(Exception e){
			logger.error("Error al obtener fechas contables.", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}
	
	@RequestMapping(value = "/cambiar/tipo/carga", method = RequestMethod.GET, produces = "text/html; charset=utf-8")	
	public @ResponseBody String changeLoadType( @RequestParam("date") String date, @RequestParam("portafolio") String portafolio, HttpServletResponse response, HttpSession session)  {		
		try{
			String user = (String) session.getAttribute("AttrUserName");
			ContaFile contaFile = bitacoraPolizasService.toggleAutomaticLoad(date, user, portafolio);
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(contaFile);
		}catch(Exception e){
			logger.error("Error al obtener fechas contables.", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/archivo/covaf/poliza", method = RequestMethod.GET)
	public void obtenerArchivoCovafPoliza(@RequestParam("date") String date, @RequestParam("file") String file, HttpServletResponse response) throws Exception {
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\"" + file + "\"");
		os.write(bitacoraPolizasService.getPolizaFile(date, file));
		os.close();
	}
	
}
