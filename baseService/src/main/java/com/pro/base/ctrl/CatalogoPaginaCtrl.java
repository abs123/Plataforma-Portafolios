package com.pro.base.ctrl;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.base.constantes.Constantes;
import com.pro.base.dto.CatalogoPantallaBitacoraVO;
import com.pro.base.service.CatalogoPantallaBitacoraService;

@Controller
public class CatalogoPaginaCtrl {

	@RequestMapping("catalogoPagina")
	public String archivo() throws Exception {
		return "bitacora/catalogoPagina";
	}
	
	@Autowired 
	private CatalogoPantallaBitacoraService catPantallaBitacoraService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(CatalogoPaginaCtrl.class);
	
	
	@RequestMapping(value="/obtenerCatalogoPagina", method = RequestMethod.GET)
	public @ResponseBody List<CatalogoPantallaBitacoraVO> obtenerCatalogoPagina(HttpSession session) {
		logger.info("Entro "); 
		List<CatalogoPantallaBitacoraVO> listaCatalogoEventoVO =  catPantallaBitacoraService.obtenerListaPantalla(Constantes.EstatusActivo);
		logger.debug("lista: " + listaCatalogoEventoVO); 
		return listaCatalogoEventoVO; 
	}

}
