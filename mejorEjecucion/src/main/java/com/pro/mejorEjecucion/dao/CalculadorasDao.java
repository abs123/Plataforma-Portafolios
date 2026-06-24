package com.pro.mejorEjecucion.dao;

import java.util.List;

import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.pojo.Portafolio;

public interface CalculadorasDao {

	List<DesviacionEstandarCalculada> listDesviacionEstandarCalculada(List<Portafolio> listPortafolio,
			String fechaOperacion);

}
