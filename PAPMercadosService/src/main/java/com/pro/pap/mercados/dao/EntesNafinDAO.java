package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.stereotype.Repository;


import com.pro.pap.mercados.entity.CatalogoEntesNafin;


@Repository
public interface EntesNafinDAO {
	public List<CatalogoEntesNafin> getcatalogoEntesNafin();

	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinCargo(Integer clave);

	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinByNumero(String numero);

	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinByPatron(String patron);

	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinAbono(Integer clave);

	public CatalogoEntesNafin obtenerCatalogoAbono(Integer clave, String numero, String nombre, String patron, String serie);



	
}
