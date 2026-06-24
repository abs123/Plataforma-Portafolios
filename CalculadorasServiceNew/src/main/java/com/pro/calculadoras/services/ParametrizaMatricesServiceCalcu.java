package com.pro.calculadoras.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pro.calculadoras.vo.MatrizTipoValorVO;

@Service
public interface ParametrizaMatricesServiceCalcu {

	public List<MatrizTipoValorVO> getMatrizPorTipo(String tipo);
	

}
