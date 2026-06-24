package com.pro.calculadoras.services;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface CargaCarteraLiquidadaService{


	Integer gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) throws BusinessException;

}
