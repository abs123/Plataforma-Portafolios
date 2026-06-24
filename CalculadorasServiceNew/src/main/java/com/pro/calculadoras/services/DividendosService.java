package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.vo.ArchivoVO;

public interface DividendosService {
	
	public boolean insertaTablaDividendos(String nombrearchLoc, String tabla,int columnas, int ct_arch_cve,String archnomreal,
			String fecha) throws FileNotFoundException;

	void insertarDividendos(ArchivoVO archivoVO, ArchivoService archivoService);	

}
