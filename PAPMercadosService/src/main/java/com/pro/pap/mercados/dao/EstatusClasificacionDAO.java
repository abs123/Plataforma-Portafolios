package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.EstatusClasificacion;

public interface EstatusClasificacionDAO extends BaseDAO<EstatusClasificacion> {

	public List<EstatusClasificacion> buscarTodos();

}
