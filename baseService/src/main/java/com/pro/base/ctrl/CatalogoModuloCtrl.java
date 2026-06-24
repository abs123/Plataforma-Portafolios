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
import com.pro.base.dto.CatalogoPantallaBitacoraVO;
import com.pro.base.service.CatalogoPantallaBitacoraService;
import com.pro.base.service.CatalogoEventoService;
import com.pro.base.vo.CatalogoEventoVO;
import com.pro.base.vo.FuenteDatosVO;

@Controller
public class CatalogoModuloCtrl {

	@RequestMapping("catalogoModulo")
	public String archivo() throws Exception {
		return "bitacora/catalogoModulo";
	}
	
	@Autowired 
	private CatalogoPantallaBitacoraService catPantallaBitacoraService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(CatalogoModuloCtrl.class);
	
	@RequestMapping(value="/obtenerCatalogoModulo", method = RequestMethod.GET)
	public @ResponseBody List<CatalogoPantallaBitacoraVO> obtenerCatalogoModulo(HttpSession session) {
		logger.info("Entro "); 
		List<CatalogoPantallaBitacoraVO> listaCatalogoEventoVO =  catPantallaBitacoraService.obtenerListaModulo(Constantes.EstatusActivo);
		logger.debug("lista: " + listaCatalogoEventoVO); 
		return listaCatalogoEventoVO; 
	}
	
	
}
