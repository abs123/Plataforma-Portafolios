package com.pro.pap.ctrls.utils;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.pro.pap.mercados.entity.MatrizIndicador;
import com.pro.pap.mercados.entity.TasasDiezAnios;
import com.pro.pap.mercados.entity.TipoDeCambio;
import com.pro.pap.mercados.service.util.ConsultasInicioService;



@Controller
public class ConsultasInicioCtrl {

	@Autowired
	ConsultasInicioService consultaInicioService;

	 final static Logger LOGGER = LoggerFactory.getLogger(ConsultasInicioCtrl.class);
	 
		@ResponseStatus(HttpStatus.OK)
		@RequestMapping(value = "/obtenerResumen", method = RequestMethod.POST)
		public @ResponseBody List<MatrizIndicador> obtenerResumen(HttpSession session) throws JsonGenerationException, JsonMappingException, IOException{
			LOGGER.info("entraa controller #####");
			
			return consultaInicioService.getResumenInicio();

		}

		@ResponseStatus(HttpStatus.OK)
		@RequestMapping(value = "/obtenerTasasDiezAnios", method = RequestMethod.POST)
		public @ResponseBody List<TasasDiezAnios> obtenerTasasDiezAnios(HttpSession session){
			LOGGER.info("entraa controller #####");
			return	consultaInicioService.obtenerTasasDiezAnios();

		}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerTipoDeCambio", method = RequestMethod.POST)
	public @ResponseBody List<TipoDeCambio> obtenerTipoDeCambio(HttpSession session){
		LOGGER.info("entraa controller #####");
		return	consultaInicioService.obtenerTipoDeCambio();


	}

}
