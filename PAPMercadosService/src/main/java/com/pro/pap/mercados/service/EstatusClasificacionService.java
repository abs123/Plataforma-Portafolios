package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.EstatusClasificacionVO;

public interface EstatusClasificacionService extends BaseService<EstatusClasificacionVO> {

	List<EstatusClasificacionVO> buscarTodos();
	
}
