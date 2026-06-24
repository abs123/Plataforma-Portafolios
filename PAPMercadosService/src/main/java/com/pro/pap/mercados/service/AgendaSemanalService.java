package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.AgendasemanalVO;

public interface AgendaSemanalService extends   Runnable{

	void escaneraArchivos();

	void setFechaProcesando(Date fechaProcesando);

	List<AgendasemanalVO> getAgendaSemanalPorFecha(Date fechaABuscar);

}
