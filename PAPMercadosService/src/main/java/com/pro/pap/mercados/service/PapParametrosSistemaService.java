package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

public interface PapParametrosSistemaService {
	
	Date getFechaSistema();

	Date getFechaSistemaxDiasDiferencia(int difDays);
	
	Date getFechaSistemaxDiasFuturosDiferencia(int difDays);

	Date getFechaHabilAnterior();

	Date getFechaHabilAnterior(Date date);

	Date getMaxFechaLiquidacion();

	List<Date> getListaFechasDesdeFechaHastaFechaSistema(Date fechaInicial);
	
	boolean ishabil(Date fecha) ;
}
