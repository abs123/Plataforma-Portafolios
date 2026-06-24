package com.pro.pap.mercados.service;

import java.text.ParseException;
import java.util.Map;

public interface GraficasTazasService {
	
	public Map<String,Object> getGraficasTazas(String tasa, String moneda, String fechaini, String fechafin, String calificacion) throws ParseException ;

}
