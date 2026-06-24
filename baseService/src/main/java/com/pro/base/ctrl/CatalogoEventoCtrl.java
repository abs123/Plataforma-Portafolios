package com.pro.base.ctrl;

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

import com.pro.base.constantes.Constantes;
import com.pro.base.service.CatalogoEventoService;
import com.pro.base.vo.CatalogoEventoVO;
import com.pro.base.vo.FuenteDatosVO;

@Controller
public class CatalogoEventoCtrl {

	@RequestMapping("catalogoEvento")
	public String archivo() throws Exception {
		return "bitacora/catalogoEvento";
	}
	
	@Autowired 
	private CatalogoEventoService catalogoEventoService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(CatalogoEventoCtrl.class);
	
	
	@RequestMapping(value="/obtenerCatalogoEvento", method = RequestMethod.GET)
	public @ResponseBody List<CatalogoEventoVO> obtenerCatalogoEvento(HttpSession session) {
		logger.info("Entro "); 
		List<CatalogoEventoVO> listaCatalogoEventoVO =  catalogoEventoService.obtenerListaFuenteDatos(Constantes.EstatusActivo);
		logger.debug("lista: " + listaCatalogoEventoVO); 
		return listaCatalogoEventoVO; 
	}
	
	@RequestMapping(value = "/guardarCatalogoEvento", method = RequestMethod.POST)
	public @ResponseBody CatalogoEventoVO guardar(@RequestBody CatalogoEventoVO catalogoEventoVO, HttpSession session){
		logger.info(session.toString());
		Integer username = (Integer) session.getAttribute("AttrUserId");
		String user = (String)session.getAttribute("AttrUserName");
		logger.info(username.toString() + "   "+user);
		catalogoEventoVO.setNombre(user);
		catalogoEventoVO.setFechaModificacion(new Date());
		catalogoEventoVO = catalogoEventoService.guardar(catalogoEventoVO);
		
		return catalogoEventoVO;
	}
	
	
}
