package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.ClasificacionBitacora;
import com.pro.pap.mercados.entity.ClasificacionCovaf;

public interface ClasificacionCovafDAO extends BaseDAO<ClasificacionCovaf> {

	public List<ClasificacionCovaf> buscarTodos();

	ClasificacionCovaf busacarByClasificacionCovaf(String clasificacionCovaf);
	ClasificacionCovaf busacarByIdClasificacionCovaf(Integer idClasificacionCovaf);

	ClasificacionBitacora buscarClasificacionBitacoraByIdClasificacion(Integer idClasificacionCovaf);

	ClasificacionCovaf buscarByConsecutivo(String consecutivo);

}
