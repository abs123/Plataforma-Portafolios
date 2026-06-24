package com.pro.calculadoras.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.model.MatrizTipoValor;
import com.pro.calculadoras.vo.MatrizTipoValorVO;


@Repository
public interface MatrizTipoValorDAO {

	public List<MatrizTipoValor>getMatrizTipoValor();

	public List<MatrizTipoValorVO> getMatrizTipo(String matriz);

	
}
