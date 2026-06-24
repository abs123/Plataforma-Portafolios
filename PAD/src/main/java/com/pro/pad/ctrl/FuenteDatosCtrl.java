package com.pro.pad.ctrl;


import java.util.Date;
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

import com.pro.base.service.FuenteDatosService;
import com.pro.base.vo.FuenteDatosVO;

@Controller
public class FuenteDatosCtrl {
	
	@RequestMapping("fuenteDatos")
	public String archivo() throws Exception {
		return "pad/fuenteDatos";
	}
	
	@Autowired 
	private FuenteDatosService fuenteDatosService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(FuenteDatosCtrl.class);
	
	/**
	 * METODO GUARDAR FUENTE DE DATOS
	 * @param fuenteDatosVO
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/guardarFuenteDatos", method = RequestMethod.POST)
	public @ResponseBody FuenteDatosVO guardar(@RequestBody FuenteDatosVO fuenteDatosVO, HttpSession session){
		logger.info(session.toString());
		Integer username = (Integer) session.getAttribute("AttrUserId");
		String user = (String)session.getAttribute("AttrUserName");
		logger.info(username.toString() + "   "+user);
		fuenteDatosVO.setActivo(1);
		fuenteDatosVO.setIdUsuarioModificacion(username);
		fuenteDatosVO.setFechaModificacion(new Date());
		fuenteDatosService.guardar(fuenteDatosVO);
		
		return fuenteDatosVO;
	}
	
	
	/**
	 * METODO ELIMINAR FUENTE DE DATOS
	 * @param fuenteDatosVO
	 * @return
	 */
	
	@RequestMapping(value="/eliminarFuenteDatos", method = RequestMethod.POST)
	public @ResponseBody FuenteDatosVO eliminar(@RequestBody FuenteDatosVO fuenteDatosVO) {
		logger.info("Entro idFuenteDatos:" + fuenteDatosVO.getIdFuenteDatos());
		fuenteDatosService.eliminar(fuenteDatosVO);
		return fuenteDatosVO;
		
		
		
	}
	
	
	@RequestMapping(value="/obtenerFuenteDatos", method = RequestMethod.GET)
	public @ResponseBody List<FuenteDatosVO> obtenerFuenteDatos(HttpSession session) {
		logger.info("Entro "); 
		return fuenteDatosService.obtenerListaFuenteDatos();
	}
}
