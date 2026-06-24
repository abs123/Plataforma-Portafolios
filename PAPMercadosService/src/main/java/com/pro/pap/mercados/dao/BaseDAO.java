package com.pro.pap.mercados.dao;

import java.util.List;
import java.util.Map;

public interface BaseDAO<T> {

	void actualizar(T entity);

	List<T> buscar(Map<String, Object> parametros);

	int contar(Map<String, Object>  parametros);

	void eliminar(T entity);
	
	void guardar(T entity);
	
}
