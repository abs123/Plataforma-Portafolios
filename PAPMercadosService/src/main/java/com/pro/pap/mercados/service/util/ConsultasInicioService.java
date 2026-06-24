package com.pro.pap.mercados.service.util;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.pro.pap.mercados.entity.MatrizIndicador;
import com.pro.pap.mercados.entity.TasasDiezAnios;
import com.pro.pap.mercados.entity.TipoDeCambio;

@Service
public interface ConsultasInicioService {

	public	List<TasasDiezAnios> obtenerTasasDiezAnios();

	public  List<TipoDeCambio> obtenerTipoDeCambio();

	public List<MatrizIndicador> getResumenInicio() throws JsonGenerationException, JsonMappingException, java.io.IOException;

}
