package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.ClasificacionBitacora;

public interface ClasificacionBitacoraDAO extends BaseDAO<ClasificacionBitacora> {

	public List<ClasificacionBitacora> buscarTodos();

}
