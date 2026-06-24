package com.pro.paneldeusuarios.dao;

import java.util.List;
import java.util.Map;

import com.pro.paneldeusuarios.entity.SecurityUsers;

public interface BaseDAO<T> {

	T actualizar(T entity);

	List<T> buscar(Map<String, Object> parametros);

	int contar(Map<String, Object>  parametros);

	void eliminar(T entity);
	
	void guardar(T entity);
	
}
