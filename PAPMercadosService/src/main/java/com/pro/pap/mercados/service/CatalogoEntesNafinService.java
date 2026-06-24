package com.pro.pap.mercados.service;


import java.util.List;
import com.pro.pap.mercados.vo.CatalogoEntesNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

public interface CatalogoEntesNafinService {
	
	public List<CatalogoEntesNafinVO> obtenerCatalogEntesNafinCargo(MatrizDispersionVO matrizDispersionVO);

	public boolean guardar(CatalogoEntesNafinVO catalogoEntesNafinVO);

	/**
	 * Obtener catalogo de entes abono
	 * @param matrizDispersionVO
	 * @return
	 */
	public List<CatalogoEntesNafinVO> obtenerCatalogEntesNafinAbono(MatrizDispersionVO matrizDispersionVO);

	public List<CatalogoEntesNafinVO> obtenerEntesNafin();


	
	

}
