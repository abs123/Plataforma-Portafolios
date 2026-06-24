package com.pro.mejorEjecucion.controller;

/*import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.WebMvcProperties.View;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.pro.mejorEjecucion.dao.CalculadorasDao;
import com.pro.mejorEjecucion.dao.MercadoDao;
import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.pojo.Portafolio;
import com.pro.mejorEjecucion.service.MercadoService;
import com.pro.mejorEjecucion.service.ReporteService;


@Controller
//@CrossOrigin(origins = "http://localhost:9000")
public class ControllerPrincipal {
	@Autowired
	ReporteService reporteService;
    
	@Autowired
	MercadoService mercadoService;
	

	

	@RequestMapping(value="/")
	public String inicio(ModelMap model){
		return "index";
	}
	
	@RequestMapping(value="/principal/obtenerPortafolio",method=RequestMethod.POST)
	public @ResponseBody Object obtenerPorFecha(@RequestBody String fecha) throws ParseException{
		
		
		       
		return reporteService.reporte(fecha);
	}
	
	

	@RequestMapping(value="/principal/generarReporte",method=RequestMethod.POST)
	public   void obtenerGenerarReporte(@RequestBody String fecha ,HttpServletResponse response) throws ParseException, IOException{
		
			
			byte[] fileInputStream =  reporteService.generarReportt(fecha);
			

			OutputStream os = response.getOutputStream();

			os.write(fileInputStream);
			os.close();
			
					
			

	}
	

}
*/