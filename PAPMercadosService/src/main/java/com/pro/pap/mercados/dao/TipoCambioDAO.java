package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.TipoCambio;

public interface TipoCambioDAO extends BaseDAO<TipoCambio> {

	void guardar(TipoCambio tipoCambio);

	List<TipoCambio> buscarByFechaTipoCambio(Date fechaTipoCambio);
	
	TipoCambio buscarByFechaTipoCambioAndMoneda(Date fechaTipoCambio, String divisa);	
}
