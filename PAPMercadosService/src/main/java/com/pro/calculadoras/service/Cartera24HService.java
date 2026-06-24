package com.pro.calculadoras.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface Cartera24HService {

	Double getCostoTotalAquisicion(Date fecha, String cartera);

	List<ConciliacionCarteraVO> getCartera24ByFechaArchivo(Date fechaArchivo);

	List<ConciliacionCarteraVO> getCartera24DesagrupadoByFechaArchivo(Date fechaArchivo);

	Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo);
	
}
