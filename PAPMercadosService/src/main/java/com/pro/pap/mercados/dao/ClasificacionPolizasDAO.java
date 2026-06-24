package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.ClasificacionPolizas;


@Repository(value="asientosInstitutoReglasDAO")
public interface ClasificacionPolizasDAO extends BaseDAO<ClasificacionPolizas> {

	public List<ClasificacionPolizas> buscarTodos();
	ClasificacionPolizas busacarByClasificacionCovaf(String clasificacionCovaf);
	ClasificacionPolizas buscarByConsecutivo(String consecutivo);

}
