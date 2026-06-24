package com.pro.pap.ctrls.custodio;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.calculadoras.vo.MatrizTipoValorVO;
import com.pro.pap.mercados.service.ParametrizaMatricesService;

@Controller
public class ParametrizaMatricesCtrl {
	@Autowired
	ParametrizaMatricesService parametrizaMatricesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(EnvioCustodioCtrl.class);

	@RequestMapping("/parametrizacion")
	public String reporteOperacioneEfectivo() throws Exception {
		return "parametrizacion";
	}	

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerParametroMtriz", method = RequestMethod.POST)
	public @ResponseBody List<MatrizTipoValorVO> obtenerParametroMtriz(HttpSession session){
		LOGGER.info("entraa controller matices #####");
		return	parametrizaMatricesService.getmatrices();

	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/actualizaParametroMtriz", method = RequestMethod.POST)
	public @ResponseBody void actualizarParametroMtriz(@RequestBody MatrizTipoValorVO matrizTipoValorVO){
		LOGGER.info("entraa controller update matriz #####" + matrizTipoValorVO );
		parametrizaMatricesService.updatematrices(matrizTipoValorVO);

	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/agregaParametroMtriz", method = RequestMethod.POST)
	public @ResponseBody void agregaParametroMtriz(@RequestBody MatrizTipoValorVO matrizTipoValorVO, HttpSession session){
		LOGGER.info("entraa controller update matriz #####");
		parametrizaMatricesService.guardarMatriz(matrizTipoValorVO);

	}
}
