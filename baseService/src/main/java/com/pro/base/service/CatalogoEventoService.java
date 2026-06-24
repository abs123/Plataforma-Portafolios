package com.pro.base.service;

import java.util.List;

import com.pro.base.vo.CatalogoEventoVO;

public interface CatalogoEventoService {

	public List<CatalogoEventoVO> obtenerListaFuenteDatos(Integer activos);
	
	public CatalogoEventoVO guardar (CatalogoEventoVO catalogoEventoVO);  
	
}
