package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.calculadoras.model.MatrizTipoValor;
import com.pro.calculadoras.vo.MatrizTipoValorVO;




public interface  MatrizTipoValorJPA extends  JpaRepository<MatrizTipoValor, Integer> {
	
	
	public List<MatrizTipoValor> findAll();
	
	public List<MatrizTipoValor> findByTipoMatriz(String matriz);
	
	
	
	
	
	
}
