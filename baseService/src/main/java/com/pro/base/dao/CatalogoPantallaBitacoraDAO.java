package com.pro.base.dao;

import java.util.List;

import com.pro.base.entity.CatalogoPantallaBitacora;

 
public interface CatalogoPantallaBitacoraDAO {
	
	 CatalogoPantallaBitacora  ObtieneIdPantalla(String url);
	 
	 public List<CatalogoPantallaBitacora> buscarListaPantallasModulo(Integer activo);

	List<CatalogoPantallaBitacora> buscarListaModulo(Integer activo);
	
}
