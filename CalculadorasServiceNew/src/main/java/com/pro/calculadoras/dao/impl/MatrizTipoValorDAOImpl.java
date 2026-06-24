package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.MatrizTipoValorDAO;
import com.pro.calculadoras.dao.MatrizTipoValorJPA;
import com.pro.calculadoras.model.MatrizTipoValor;
import com.pro.calculadoras.vo.MatrizTipoValorVO;


@Repository
public class MatrizTipoValorDAOImpl implements MatrizTipoValorDAO{

	@Autowired
	MatrizTipoValorJPA matrizTipoValorJPA;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(MatrizTipoValorDAOImpl.class);

	
	@Override
	public List<MatrizTipoValor> getMatrizTipoValor() {
		
		return matrizTipoValorJPA.findAll();
	}


	@Override
	public List<MatrizTipoValorVO> getMatrizTipo(String matriz) {
		List<MatrizTipoValor> listaPorMatriz =	matrizTipoValorJPA.findByTipoMatriz(matriz);
		List<MatrizTipoValorVO> listaVo = new ArrayList<MatrizTipoValorVO>();
		LOGGER.info("obtiene matriz por tipo matriz");
		if(listaPorMatriz != null && listaPorMatriz.size() > 0){
			for(MatrizTipoValor objmatrizVO: listaPorMatriz){
				MatrizTipoValorVO porta = new MatrizTipoValorVO(); 
				BeanUtils.copyProperties(objmatrizVO, porta);
				
				listaVo.add(porta);
			}
		}
 
		LOGGER.info(listaVo.toString());
		return listaVo;
	}

	

}
