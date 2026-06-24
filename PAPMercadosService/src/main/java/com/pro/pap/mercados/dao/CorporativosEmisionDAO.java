package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.CorporativosEmision;

public interface CorporativosEmisionDAO {
	void guardar(List<CorporativosEmision> datos);
	
	void tuncaTabla();

	List<CorporativosEmision> obtenerTodosRegistros();
}
