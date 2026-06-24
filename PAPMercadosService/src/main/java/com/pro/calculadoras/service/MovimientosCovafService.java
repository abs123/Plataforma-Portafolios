package com.pro.calculadoras.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface MovimientosCovafService {

	public List<ConciliacionCarteraVO> getMovimientosByFechaArchivo(Date fechaArchivo);

	List<ConciliacionCarteraVO> getMovimientosSinTvByFechaArchivo(Date fechaArchivo);

	List<ConciliacionCarteraVO> getMovimientosSinTvDesAgrupadosByFechaArchivo(Date fechaArchivo);

	List<ConciliacionCarteraVO> getMovimientosAgrupadoByFechaArchivo(Date fechaArchivo);

}
