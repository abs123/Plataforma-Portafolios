package com.pro.pap.ctrls.custodio;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.base.dto.LlaveSeguridadVO;
import com.pro.base.service.LlaveSeguridadService;


@Controller

public class LlavesSeguridadCtrl {
	@Autowired 
	private LlaveSeguridadService llavesSeguridadService;

	private static final Logger LOGGER = LoggerFactory.getLogger(EnvioCustodioCtrl.class);

	@RequestMapping("/llavesSeguridadAdmin")
	public String reporteOperacioneEfectivo() throws Exception {
		return "llavesSeguridadAdmin";
	}	

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerllaves", method = RequestMethod.POST)
	public @ResponseBody List<LlaveSeguridadVO> obtenerLLaves(HttpSession session){
		LOGGER.info("entraa controller llaves #####");
		return	llavesSeguridadService.obtenerLLaves();

	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/agregarLLaveSeguridad", method = RequestMethod.POST)
	public  void guardarLlaves(@RequestBody LlaveSeguridadVO llaveSeguridadVO, HttpSession session){
		LOGGER.info("entraa controller llaves #####");
		
		llaveSeguridadVO.setUsuario((String) session.getAttribute("AttrUserName"));
		llavesSeguridadService.insertarLlave(llaveSeguridadVO);

	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/editarLLaveSeguridad", method = RequestMethod.POST)
	public  void editarLLaveSeguridad(@RequestBody LlaveSeguridadVO llaveSeguridadVO, HttpSession session){
		LOGGER.info("entraa controller llaves #####");
		
		llaveSeguridadVO.setUsuario((String) session.getAttribute("AttrUserName"));
		llavesSeguridadService.editarLlave(llaveSeguridadVO);

	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/eliminarLLaveSeguridad", method = RequestMethod.POST)
	public  void eliminarLLaveSeguridad(@RequestBody LlaveSeguridadVO llaveSeguridadVO, HttpSession session){
		LOGGER.info("entraa controller eliminar llaves #####");
		
		llaveSeguridadVO.setUsuario((String) session.getAttribute("AttrUserName"));
		llavesSeguridadService.eliminarLLave(llaveSeguridadVO);

	}
}
