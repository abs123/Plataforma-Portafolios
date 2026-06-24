package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.ClasificacionVO;

public interface ClasificacionService extends BaseService<ClasificacionVO> {

	List<ClasificacionVO> buscarTodos();
	
}
