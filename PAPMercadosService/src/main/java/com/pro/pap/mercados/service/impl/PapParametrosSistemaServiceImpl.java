package com.pro.pap.mercados.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.PapParametrosSistemaDAO;
import com.pro.pap.mercados.service.PapParametrosSistemaService;

@Service
public class PapParametrosSistemaServiceImpl implements PapParametrosSistemaService {

	@Autowired
	private PapParametrosSistemaDAO papParametrosSistemaDAO;

	@Override
	public Date getFechaSistema() {
		return papParametrosSistemaDAO.getFechaSistema();
	}
	
	@Override
	public Date getMaxFechaLiquidacion() {
		return papParametrosSistemaDAO.getMaxFechaLiquidacion();
	}
	
	@Override
	public Date getFechaSistemaxDiasDiferencia(int difDays) {
		return papParametrosSistemaDAO.getFechaSistemaxDiasDiferencia(difDays);
	}
	
	@Override
	public Date getFechaSistemaxDiasFuturosDiferencia(int difDays) {
		return papParametrosSistemaDAO.getFechaSistemaxDiasFuturosDiferencia(difDays);
	}

	@Override
	public Date getFechaHabilAnterior() {
		return papParametrosSistemaDAO.getFechaHabilAnterior();
	}

	@Override
	public Date getFechaHabilAnterior(Date date) {
		return papParametrosSistemaDAO.getFechaHabilAnterior(date);
	}
	
	@Override
	public List<Date> getListaFechasDesdeFechaHastaFechaSistema(Date fechaInicial) {
		return papParametrosSistemaDAO.getListaFechasDesdeFechaHastaFechaSistema(fechaInicial);
	}

	@Override
	public boolean ishabil(Date fecha) {
		return papParametrosSistemaDAO.ishabil(fecha);
	}
	
	

}
