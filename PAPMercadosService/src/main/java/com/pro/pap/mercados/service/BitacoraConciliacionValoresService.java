package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;

public interface BitacoraConciliacionValoresService extends BaseService<BitacoraConciliacionValoresVO> {
	
	List<BitacoraConciliacionValoresVO> buscarPorFechas(List<Date> fechas);
	
	List<BitacoraConciliacionValoresVO> buscarPorFechas(Date fechaInicio, Date fechaFin, List<Date> fechas);

	List<BitacoraConciliacionValoresVO> buscarPorFechaAndGeneroError(Date fecha, Boolean generoError);

	BitacoraConciliacionValoresVO buscarUnoPorFecha(Date fecha);
}
