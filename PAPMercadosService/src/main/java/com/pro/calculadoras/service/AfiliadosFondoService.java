package com.pro.calculadoras.service;

import java.util.Date;
import java.util.List;

import com.pro.calculadoras.vo.AfiliadosFondoVO;
import com.pro.pap.mercados.service.BaseService;

public interface AfiliadosFondoService extends BaseService<AfiliadosFondoVO> {

	void guardar(AfiliadosFondoVO afiliados);
	
	List<AfiliadosFondoVO> buscaPorFecha(Date fecha);
	
	AfiliadosFondoVO buscaPorFechaArchivoYFondo(Date fechaArchivo, String fondo);
}
