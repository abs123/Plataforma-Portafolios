package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.Bitacora;

public interface BitacoraDAO extends BaseDAO<Bitacora> {

	public List<Bitacora> buscarTodos();
	public List<Bitacora> getEventos();

}
