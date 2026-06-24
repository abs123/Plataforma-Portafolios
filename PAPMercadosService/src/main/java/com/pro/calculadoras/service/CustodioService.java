package com.pro.calculadoras.service;

import java.util.Date;
import java.util.List;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.pap.mercados.entity.Portafolio;

public interface CustodioService {

	List<DerechosAplicadosVO> getListaDerechos(Date fechaInicial, Date fechaFinal, Portafolio portafolio,
			String usuarioCustodio);

	ArchivoVO obteneryCargarReporteCustodio(ArchivoVO archivoVO, ArchivoService archivoService, String usuarioCustodio)
			throws BusinessException;
	
}
