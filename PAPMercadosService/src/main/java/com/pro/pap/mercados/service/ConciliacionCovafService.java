package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface ConciliacionCovafService extends BaseService<ConciliacionCarteraVO> {
	
	BitacoraConciliacionValoresVO generarConciliacionCovaf(String usuarioEjecuta, Date fechaTe, String usuario, String comentario,
			List<ConciliacionCarteraVO> movimietosPositionTeso_4, List<ConciliacionCarteraVO> movimientosPAI_4)
			throws Exception;
	
}
