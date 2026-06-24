package com.pro.calculadoras.services;

import java.util.List;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface DetalleBalanzaService {

	void gestionaInsert(ArchivoVO procesoPadre, List<ArchivoVO> subprocesos, String numProcesos, Boolean reproceso,
			ArchivoService archivoService) throws BusinessException;

}
