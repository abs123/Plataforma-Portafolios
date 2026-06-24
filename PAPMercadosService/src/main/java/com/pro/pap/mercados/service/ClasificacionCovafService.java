package com.pro.pap.mercados.service;

import com.pro.pap.mercados.vo.ClasificacionCovafVO;

public interface ClasificacionCovafService extends BaseService<ClasificacionCovafVO> {

	void confirmarClasificacion(ClasificacionCovafVO clasificacionCovafVO, String usuarioSistema);

	void altaClasificacion(ClasificacionCovafVO clasificacionCovafVO, String usuarioSistema);
	
}
