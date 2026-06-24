package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;

public interface PapParametrosSistemaDAO {

	Date getFechaSistema();

	Date getFechaSistemaxDiasDiferencia(int difDays);
	
	Date getFechaSistemaxDiasFuturosDiferencia(int difDays);

	Date getFechaHabilAnterior();

	Date getFechaHabilAnterior(Date date);

	Date getFechaHabilSiguiente(Date fecha);

	void setEntityManager(EntityManager entityManager);

	Date getMaxFechaLiquidacion();

	List<Date> getListaFechasDesdeFechaHastaFechaSistema(Date fechaInicial);

	boolean ishabil(Date fecha);

}
