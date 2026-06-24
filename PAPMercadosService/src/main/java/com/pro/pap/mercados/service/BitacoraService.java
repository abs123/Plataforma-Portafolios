package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.BitacoraVO;

public interface BitacoraService extends BaseService<BitacoraVO> {

	public List<BitacoraVO> buscarTodos();
	public List<BitacoraVO> getEventos();

}
