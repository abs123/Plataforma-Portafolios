package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.AsientoBitacora;

public interface AsientoBitacoraDAO extends BaseDAO<AsientoBitacora> {

	public List<AsientoBitacora> buscarTodos();

}
