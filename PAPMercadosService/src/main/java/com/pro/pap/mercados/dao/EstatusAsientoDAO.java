package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.EstatusAsiento;

public interface EstatusAsientoDAO extends BaseDAO<EstatusAsiento> {

	public List<EstatusAsiento> buscarTodos();

}
