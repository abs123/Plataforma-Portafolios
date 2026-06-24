package com.pro.pap.mercados.service;

import com.pro.pap.mercados.vo.AsientoCovafVO;

public interface AsientoCovafService extends BaseService<AsientoCovafVO> {


	void altaCuenta(AsientoCovafVO asientoCovafVO, String usuarioSistema) throws Exception;

	void confirmarCuenta(AsientoCovafVO asientoCovafVO, String usuarioSistema, Integer estusActualizar)
			throws Exception;
	
}
