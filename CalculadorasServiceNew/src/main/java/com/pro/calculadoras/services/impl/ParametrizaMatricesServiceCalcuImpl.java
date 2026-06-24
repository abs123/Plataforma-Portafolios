package com.pro.calculadoras.services.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.MatrizTipoValorDAO;
import com.pro.calculadoras.dao.MatrizTipoValorJPA;
import com.pro.calculadoras.services.ParametrizaMatricesServiceCalcu;
import com.pro.calculadoras.vo.MatrizTipoValorVO;


@Service
public class ParametrizaMatricesServiceCalcuImpl implements ParametrizaMatricesServiceCalcu {

	@Autowired
	MatrizTipoValorDAO mtrizTipoValorDAO;
	
	@Autowired 
	MatrizTipoValorJPA mtrizTipoValorJPA;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ParametrizaMatricesServiceCalcuImpl.class);

	@Override
	public List<MatrizTipoValorVO> getMatrizPorTipo(String tipo) {
	
		
		return mtrizTipoValorDAO.getMatrizTipo(tipo);
	}

}
