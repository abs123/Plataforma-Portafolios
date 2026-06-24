package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.AsientosInstitutoReglas;


@Repository(value="asientosInstitutoReglasDAO")
public interface AsientosInstitutoReglasDAO extends BaseDAO<AsientosInstitutoReglas> {

	public List<AsientosInstitutoReglas> buscarTodos();
	AsientosInstitutoReglas buscarByCuenta(String Mayor, String N2, String N3, String N4, String N5, String N6);
	List<AsientosInstitutoReglas> buscarAll();

}
