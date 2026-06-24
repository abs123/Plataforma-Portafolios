package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.SaldoFinal;

public interface SaldoFinalService {

	public Map<String, Object> findByFecha(Date fecha);
	
	public List<SaldoFinal> saveSaldosFinales(List<SaldoFinal> saldos, String userName) throws Exception;
	
	public void deleteByFecha(Date fecha);
	
}
