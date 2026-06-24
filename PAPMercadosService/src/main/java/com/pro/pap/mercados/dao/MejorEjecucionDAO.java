package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.MejorEjecucion;

public interface MejorEjecucionDAO {

	MejorEjecucion guardar(MejorEjecucion mejorEjecucion);

	List<MejorEjecucion> getByFechaOperacion(MejorEjecucion mejorEjecucion);

	boolean borrarPorFecha(MejorEjecucion mejorEjecucion);

	MejorEjecucion getByIdPortafolioMovimiento(Integer idPortafolioMovimiento);

}
