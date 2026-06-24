package com.pro.pap.mercados.service;

import java.util.Date;

import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface ConciliacionCarteraService extends BaseService<ConciliacionCarteraVO> {

	public BitacoraConciliacionValoresVO generarConciliacionCartera(Date fechaTe, String usuario, String comentario)
			throws Exception;
	
}
