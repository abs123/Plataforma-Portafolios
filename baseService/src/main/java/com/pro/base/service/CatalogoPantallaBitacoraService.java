package com.pro.base.service;

import java.util.List;

import com.pro.base.dto.CatalogoPantallaBitacoraVO;
import com.pro.base.entity.CatalogoPantallaBitacora;


public interface CatalogoPantallaBitacoraService {
	
	public   CatalogoPantallaBitacora    ObtieneIdPantalla(String url);
	
	public List<CatalogoPantallaBitacoraVO> obtenerListaPantalla(Integer activos);

	public List<CatalogoPantallaBitacoraVO> obtenerListaModulo(Integer activos);

}
