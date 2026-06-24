package com.pro.paneldeusuarios.service;

import java.util.List;
import java.util.Map;

public interface BaseService<VO> {

	void actualizar(VO entity);

	List<VO> buscar(Map<String, Object> parametros);

	int contar(Map<String, Object>  parametros);

	void eliminar(VO entity);
	
	void guardar(VO entity);
	
}
