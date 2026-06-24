package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.EstatusAsientoVO;

public interface EstatusAsientoService extends BaseService<EstatusAsientoVO> {

	List<EstatusAsientoVO> buscarTodos();
	
}
