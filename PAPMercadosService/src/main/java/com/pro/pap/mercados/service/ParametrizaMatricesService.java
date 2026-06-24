package com.pro.pap.mercados.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pro.calculadoras.vo.MatrizTipoValorVO;

@Service
public interface ParametrizaMatricesService {
	public List<MatrizTipoValorVO> getmatrices();
	
	public void updatematrices(MatrizTipoValorVO matrizTipoValorVO);

	void guardarMatriz(MatrizTipoValorVO matrizTipoValorVO);
	
	
	
}
