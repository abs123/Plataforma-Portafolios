package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.Clasificacion;

public interface ClasificacionDAO extends BaseDAO<Clasificacion> {

	public List<Clasificacion> buscarTodos();

	Clasificacion buscarByClasificacionCovaf(String clasificacionCovaf);

}
