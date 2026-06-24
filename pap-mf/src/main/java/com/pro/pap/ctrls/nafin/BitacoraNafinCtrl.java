package com.pro.pap.ctrls.nafin;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.pro.pap.mercados.entity.BitacoraNafin;
import com.pro.pap.mercados.service.BitacoraNafinService;
import com.pro.pap.mercados.service.DownloadFileService;


@Controller
public class BitacoraNafinCtrl {
	
	private static final Logger logger = LoggerFactory.getLogger(BitacoraNafinCtrl.class);
	
	@Autowired
	BitacoraNafinService bitacoraNafinService;
	
	@Autowired
	DownloadFileService downloadFileService;

	@RequestMapping("/bitacoranafin")
	public String bitacoraPolizas() throws Exception {
		return "nafin/bitacoranafin";
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/toggle/nafin/check", method = RequestMethod.GET)
	public @ResponseBody String toggleNafinCheck(@RequestParam("date") String fechaRaw) throws Exception{
				
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date requestDate = sdf.parse(fechaRaw);
		Map<String, Object> map = new HashMap<>();
		boolean checked = false;
		
		BitacoraNafin bitacoraNafin = bitacoraNafinService.getBitacoraNafin4FechaContable(requestDate);
		if(bitacoraNafin!=null){
			checked = !bitacoraNafin.isChecked();
			bitacoraNafin.setChecked(checked);
			bitacoraNafinService.saveBitacoraNafin(bitacoraNafin);
		}
		
		map.put("checked", checked);
		
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);
	}
	
	@RequestMapping(value = "/obtener/bitacora/nafin", method = RequestMethod.GET, produces = "text/html; charset=utf-8")	
	public @ResponseBody String getBitacoraNafin( @RequestParam("date1") String date1, @RequestParam("date2") String date2, HttpServletResponse response, HttpSession session )  {		
		try{
//			String user = (String) session.getAttribute("AttrUserName");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			List<Date> dates = bitacoraNafinService.getDatesBetween(sdf.parse(date1), sdf.parse(date2));
			List<BitacoraNafin> contaFiles = bitacoraNafinService.getListOfBitacoraNafin(dates);
			
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(contaFiles);
		}catch(Exception e){
			logger.error("Error al obtener fechas contables.", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}
	
//	@RequestMapping(value = "/cambiar/tipo/carga", method = RequestMethod.GET, produces = "text/html; charset=utf-8")	
//	public @ResponseBody String changeLoadType( @RequestParam("date") String date, HttpServletResponse response, HttpSession session)  {		
//		try{
//			String user = (String) session.getAttribute("AttrUserName");
//			ContaFile contaFile = bitacoraPolizasService.toggleAutomaticLoad(date, user);
//			ObjectMapper mapper = new ObjectMapper();
//			return mapper.writeValueAsString(contaFile);
//		}catch(Exception e){
//			logger.error("Error al obtener fechas contables.", e);
//			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//			return "[]";
//		}
//	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/archivo/nafin/poliza", method = RequestMethod.GET)
	public void obtenerArchivoCovafPoliza(@RequestParam("date") String date, @RequestParam("file") String file, HttpServletResponse response) throws Exception {
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\"" + file + "\"");
		os.write(bitacoraNafinService.getPolizaFile(date, file));
		os.close();
	}
	

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping("/enviar/cifradoNafin")
	public @ResponseBody String enviarCifradoNafin(@RequestParam("fecha") String fecha) {
		List<String> errors = new ArrayList<String>();
		Map<String, Object> map = new HashMap<>();

		try {
			String status = null; 
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date fecha1 = sdf.parse(fecha);
			logger.info("fecha1--<" + fecha1);
			int result = downloadFileService.downloadFile(fecha1);

			if (result == 2) {
				status = "el envio cifrado se realizo correctamente";
				errors.add(status);
			}

			if (errors.size() != 0) {
				map.put("errors", errors);
			}

			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(map);

		} catch (Exception e) {
			return "no se encuentra el directorio";
		}
	}
	
}
