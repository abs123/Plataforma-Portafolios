package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.AsientoBitacora;
import com.pro.pap.mercados.entity.AsientoCovaf;

public interface AsientoCovafDAO extends BaseDAO<AsientoCovaf> {

	public List<AsientoCovaf> buscarTodos();
	AsientoCovaf buscarByCuenta(String Mayor, String N2, String N3, String N4, String N5, String N6);
	AsientoBitacora buscarByIdAsiento(Integer idAsientoCovaf);
}
