package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.vo.ArchivoVO;

public interface DuracionSobretasasService {
	
	public boolean insertaTablaPS(String nombrearchLoc, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException;

	void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService);

}
