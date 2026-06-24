package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.TipoCambio;

public interface TipoCambioJPA extends JpaRepository<TipoCambio, Integer>{

	public List<TipoCambio> findByFechaTipoCambio(Date fechaTipoCambio);
	
	public TipoCambio findTop1ByFechaTipoCambioAndMonedaOrderByFechaDesc(Date fechaTipoCambio, String moneda);	
	
}
