package com.pro.pap.ctrls.cuenta;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.entity.EstatusAsiento;
import com.pro.pap.mercados.service.AsientoCovafService;
import com.pro.pap.mercados.service.ClasificacionCovafService;
import com.pro.pap.mercados.vo.AsientoCovafVO;
import com.pro.pap.mercados.vo.ClasificacionCovafVO;

@Controller
@SessionAttributes("AttrUserName")
public class CuentaController {

	private final static Logger LOGGER = LoggerFactory.getLogger(CuentaController.class);
	
	@Autowired
	AsientoCovafService asientoCovafService;
	
	@Autowired
	ClasificacionCovafService clasificacionCovafService;
	@Autowired
	BitacoraActividadService bitacoraActividadService;
  	 
	@RequestMapping("/consultaAsientoCovaf")
	public String consultaAsientoCovaf() {
		return "cuentas/consultaAsientoCovaf";
	}

	@RequestMapping("/consultaAsientoInstituto")
	public String consultaAsientoInfonavit() {
		return "cuentas/consultaAsientoInstituto";
	}

	@RequestMapping("/consultaClasificacionCovaf")
	public String consultaClasificacionCovaf() {
		return "cuentas/consultaClasificacionCovaf";
	}
	
	@RequestMapping(value = "/confirmarCuenta", produces="application/json")
	public @ResponseBody AsientoCovafVO confirmarCuenta(@ModelAttribute("AttrUserName") String usuarioSistema, @RequestBody AsientoCovafVO asientoCovafVO) {

		try {
			asientoCovafService.confirmarCuenta(asientoCovafVO, usuarioSistema, EstatusAsiento.CONFIRMADA_INFONAVIT);
			bitacoraActividadService.insertaBitacoraActividadDespues(38, "Confirmar", "Confirma movimiento");
		} catch (Exception e) {
			LOGGER.error("", e);
		}
		
		return asientoCovafVO;
	}
	
	@RequestMapping(value = "/confirmarClasificacion", produces="application/json")
	public @ResponseBody ClasificacionCovafVO confirmarClasificacion(@ModelAttribute("AttrUserName") String usuarioSistema, @RequestBody ClasificacionCovafVO clasificacionCovafVO) {
	
		clasificacionCovafVO.setClavePortafolio("FANVIT1");
		bitacoraActividadService.insertaBitacoraActividadDespues(38, "Confirmar", "Confirma clasificacion");
		clasificacionCovafService.confirmarClasificacion(clasificacionCovafVO, usuarioSistema);
		
		
		return clasificacionCovafVO;
	}
	
}