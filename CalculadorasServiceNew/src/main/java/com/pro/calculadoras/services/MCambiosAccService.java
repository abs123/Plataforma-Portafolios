package com.pro.calculadoras.services;

import com.pro.base.vo.ArchivoVO;

public interface MCambiosAccService {
	
	Boolean gestionaInserM_Cambios_ACC(ArchivoVO archivoVO);

	void gestionaInserM_Cambios_ACC(String nombreCorto, String tabla, int columnas, String fecha, int ct_arch_cve,
			String extension, ArchivoVO archivoVO, ArchivoService archivoService);
	 
}
