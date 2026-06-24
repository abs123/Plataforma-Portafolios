package com.pro.calculadoras.services;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface CarteraTesoreriaService {


	void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) throws BusinessException;
}
