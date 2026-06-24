package com.pro.pad.ctrl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pad.service.PeriodicidadService;
import com.pro.pad.vo.PeriodicidadVO;
@Controller

public class PeriodicidadCtrl {
	
	@RequestMapping("periodicidad")
	public String archivo() throws Exception {
		return "pad/periodicidad";
	}
	
	@Autowired 
	private PeriodicidadService periodicidadService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(PeriodicidadCtrl.class);

	@RequestMapping (value="/guardarPeriodicidad",method = RequestMethod.POST )

	public @ResponseBody PeriodicidadVO guardar(@RequestBody  PeriodicidadVO periodicidadVO, HttpSession session){
		logger.info("Entro a guardar"+periodicidadVO.getPeriodicidad()); 
		periodicidadVO.setActivo(1);
		try {
			periodicidadService.guardar(periodicidadVO);
		} catch (Exception e) {
			periodicidadVO =null;
		}
		
	return periodicidadVO;
	}
	
	@RequestMapping (value="/eliminarPeriodicidad",method = RequestMethod.POST )
	public @ResponseBody PeriodicidadVO eliminar(@RequestBody  PeriodicidadVO periodicidadVO, HttpSession session){
		logger.info("Entro  a borrar"+periodicidadVO.getIdPeriodicidad());
		periodicidadService.eliminar(periodicidadVO);
		return periodicidadVO;
	}
	
	@RequestMapping(value="/obtenerPeriodicidad", method = RequestMethod.GET)
	public @ResponseBody List<PeriodicidadVO> obtenerPeriodicidad() {
		logger.info("Entro "); 
		return periodicidadService.obtenerPeriodicidad();
	}
}
