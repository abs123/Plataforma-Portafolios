package com.pro.mejorEjecucion.dao;

import java.util.List;

import com.pro.mejorEjecucion.pojo.Portafolio;

public interface MercadoDao {

	List<Portafolio> getPortafolio(String fecha);

}
