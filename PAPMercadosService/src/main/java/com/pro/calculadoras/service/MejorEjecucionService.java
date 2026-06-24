package com.pro.calculadoras.service;

import java.util.List;

import com.pro.pap.mercados.vo.MejorEjecucionVO;

public interface MejorEjecucionService {

	MejorEjecucionVO guardar(MejorEjecucionVO mejorEjecucionVO);

	List<MejorEjecucionVO> getByFechaOperacion(MejorEjecucionVO mejorEjecucionVO);

	boolean borrarPorFecha(MejorEjecucionVO mejorEjecucion);

	MejorEjecucionVO getByIdPortafolioMovimiento(Integer idPortafolioMovimiento);
	

}
