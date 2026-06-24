package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

public interface MatrizDispersionService {


	public boolean guardar(MatrizDispersionVO matrizDispersionVO);
	
	public List<MatrizDispersionVO> obtenerMatrizDispersion(MatrizDispersionVO matrizDispersionVO);

	public List<MatrizDispersionVO> buscarMatrizDispersion(MatrizDispersionVO matrizDispersionVO);

}
