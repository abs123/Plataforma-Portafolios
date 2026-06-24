package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.CatalogoEntesNafinVO;
import com.pro.pap.mercados.vo.MapeoCuentasCovafNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

public interface MapeoCuentasCovafNafinService {
	
	public List<MapeoCuentasCovafNafinVO> obtenerMapeoCuentasCovafNafin();

	public boolean guardar(MapeoCuentasCovafNafinVO mapeoCuentasCovafNafinVO);

	List<MapeoCuentasCovafNafinVO> buscarMapeoCuentasCovafNafin(MatrizDispersionVO matrizDispersionVO);

	
	
}
