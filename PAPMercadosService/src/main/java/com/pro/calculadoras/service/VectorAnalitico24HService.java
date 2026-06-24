package com.pro.calculadoras.service;

import java.util.List; 

import com.pro.calculadoras.vo.VectorAnalitico24HVO;
 

public interface VectorAnalitico24HService {
  
	public List<VectorAnalitico24HVO> getListVectorAnalitico(String tasa, String moneda, String fechaini, String fechafin, String calificacion);

}
