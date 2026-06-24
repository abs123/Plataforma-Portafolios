package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface CargaMovimientosCovafService {

	Integer gestionaPosition(ArchivoVO archivoVO, Boolean reproceso, ArchivoService archivoService);

	Integer gestionaInsert(ArchivoVO procesoPadre, ArchivoService archivoService);

	Integer procesaMovimientosCovaf(ArchivoVO archivoVO, ArchivoService archivoService)
			throws FileNotFoundException, BusinessException;

}
