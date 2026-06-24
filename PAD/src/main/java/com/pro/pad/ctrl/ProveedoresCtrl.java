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

import com.pro.pad.service.ProveedoresService;
import com.pro.pad.vo.ProveedoresVO;

@Controller
public class ProveedoresCtrl {
	
	@RequestMapping("proveedores")
	public String archivo() throws Exception {
		return "pad/proveedores";
	}
	
	@Autowired 
	private ProveedoresService proveedoresService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(ProveedoresCtrl.class);
	
	/**
	 * METODO GUARDAR FUENTE DE DATOS
	 * @param proveedoresVO
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/guardarProveedores", method = RequestMethod.POST)
	public @ResponseBody ProveedoresVO guardar(@RequestBody ProveedoresVO proveedoresVO, HttpSession session){
		logger.info(proveedoresVO.getNombre());
		proveedoresVO.setActivo(1);
		 
		proveedoresService.guardar(proveedoresVO);
		
		return proveedoresVO;
	}
	
	
	/**
	 * METODO ELIMINAR FUENTE DE DATOS
	 * @param fuenteDatosVO
	 * @return
	 */
	
	@RequestMapping(value="/eliminarProveedores", method = RequestMethod.POST)
	public @ResponseBody ProveedoresVO Proveedores(@RequestBody ProveedoresVO proveedoresVO) {
		logger.info("Entro a borrado idFuenteDatos:" + proveedoresVO.getIdproveedor());
		proveedoresService.eliminar(proveedoresVO);
		return proveedoresVO;
		
		
		
	}
	
	
	@RequestMapping(value="/obtenerProveedores", method = RequestMethod.GET)
	public @ResponseBody List<ProveedoresVO> obtenerProveedores(HttpSession session) {
		logger.info("Entro "); 
		return proveedoresService.obtenerProveedores();
	}
}
