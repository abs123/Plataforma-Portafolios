package com.pro.calculadoras.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface CarteraLiquidadaCovafService {

	List<ConciliacionCarteraVO> getCarteraByFechaArchivo(Date fechaArchivo);

	Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo);
	
}
