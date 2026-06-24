package com.pro.calculadoras.services;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface CurvasService {
	
	void procesar(ArchivoVO procesoPadre, ArchivoService archivoService) throws BusinessException;
	
}
