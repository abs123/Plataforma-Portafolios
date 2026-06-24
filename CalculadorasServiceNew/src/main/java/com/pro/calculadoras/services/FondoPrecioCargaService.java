package com.pro.calculadoras.services;

import com.pro.base.vo.ArchivoVO;

public interface FondoPrecioCargaService {

	Integer procesaFondoPrecioCarga(ArchivoVO archivoVO);

	Integer gestionaInsert_fondo_precio(ArchivoVO archivoVO, ArchivoService archivoService);

}
