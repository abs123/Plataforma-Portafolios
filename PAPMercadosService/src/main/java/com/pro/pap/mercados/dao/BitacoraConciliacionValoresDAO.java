package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraConciliacionValores;

public interface BitacoraConciliacionValoresDAO extends BaseDAO<BitacoraConciliacionValores> {

	public List<BitacoraConciliacionValores> buscarTodos();
	
	List<BitacoraConciliacionValores> buscarPorFecha(Date fecha);
	
	List<BitacoraConciliacionValores> buscarPorFechas(Date fechaInicio, Date fechaFin);

	List<BitacoraConciliacionValores> buscarPorFechaAndGeneroError(Date fecha, Boolean generoError);

	public BitacoraConciliacionValores buscarUnoPorFecha(Date fecha);
}
