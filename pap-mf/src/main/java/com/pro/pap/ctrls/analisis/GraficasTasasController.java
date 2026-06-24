package com.pro.pap.ctrls.analisis;

import java.text.ParseException; 
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.pro.calculadoras.service.VectorAnalitico24HService;
import com.pro.pap.mercados.service.GraficasTazasService;  

@Controller
public class GraficasTasasController {

	private static Logger LOGGER = LoggerFactory.getLogger(GraficasTasasController.class);
 
	

	@Autowired
	VectorAnalitico24HService pipService;
	@Autowired
	GraficasTazasService graficaDashBoardSerrvice;
	
	@RequestMapping(value = "/graficasTasas")
	public ModelAndView graficas()  {
		
		LOGGER.info("tasas");
		
		return new ModelAndView("analisis/graficasTasas");
		 
	}
	

	

	@RequestMapping(value = "/revisor/getGraficasTasas", method = RequestMethod.GET)
	public @ResponseBody Map<String, Object> charts(@RequestParam("tasa") String tasa, @RequestParam("moneda") 	String moneda ,
			@RequestParam("fechaini") String fechaini, @RequestParam("fechafin") String fechafin, @RequestParam("calificacion") String calificacion) throws ParseException{ 
		LOGGER.info("tasa-->"+tasa+"moneda-->"+moneda+"calificacion-->"+calificacion+"fechaini-->"+fechaini+"fechafin-->"+fechafin);
		  
		LOGGER.info("get Graficas tazas");
		return graficaDashBoardSerrvice.getGraficasTazas(tasa,moneda,fechaini,fechafin,calificacion);
	}

	

}
