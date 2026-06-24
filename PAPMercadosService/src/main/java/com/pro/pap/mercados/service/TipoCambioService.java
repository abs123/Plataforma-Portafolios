package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.TipoCambioVO;

public interface TipoCambioService extends BaseService<TipoCambioVO> {

	void guardar(TipoCambioVO tipoCambioVO);
	
	List<TipoCambioVO> buscaPorFecha(Date fecha);
	
	TipoCambioVO buscaPorFechaTipoCambioYDivisa(Date fechaTipoCambio, String divisa);

}