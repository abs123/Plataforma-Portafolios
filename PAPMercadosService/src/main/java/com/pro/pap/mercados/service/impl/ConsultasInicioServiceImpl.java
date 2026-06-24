package com.pro.pap.mercados.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.mercados.dao.ConsultaInicioDAO;
import com.pro.pap.mercados.entity.MatrizIndicador;
import com.pro.pap.mercados.entity.TasasDiezAnios;
import com.pro.pap.mercados.entity.TipoDeCambio;
import com.pro.pap.mercados.service.util.ConsultasInicioService;

@Service
public class ConsultasInicioServiceImpl implements  ConsultasInicioService{

	@Autowired
	ConsultaInicioDAO consultaInicioDAO;

	@Override
	public List<MatrizIndicador> getResumenInicio() throws JsonGenerationException, JsonMappingException, IOException {
		
		return consultaInicioDAO.getResumenInicio();

	}


	@Override
	public List<TasasDiezAnios >obtenerTasasDiezAnios() {
		List<TasasDiezAnios> lista = new ArrayList<TasasDiezAnios>();
		try {
			lista = consultaInicioDAO.getTasasDiezAnios();
		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;
	}

	@Override
	public List<TipoDeCambio >obtenerTipoDeCambio() {
		List<TipoDeCambio> lista = new ArrayList<TipoDeCambio>();
		try {
			lista = consultaInicioDAO.getTipoDeCambio();
		} catch (Exception e) {
			// TODO: handle exception
		}

		return lista;

	}
}
