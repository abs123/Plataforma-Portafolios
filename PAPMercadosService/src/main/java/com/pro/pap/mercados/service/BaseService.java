package com.pro.pap.mercados.service;

import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.vo.SecurityUserVO;

public interface BaseService<VO> {

	void actualizar(VO entity);

	List<VO> buscar(Map<String, Object> parametros);

	int contar(Map<String, Object>  parametros);

	void eliminar(VO entity);
	
	void guardar(VO entity);

	
	
}
