package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface ConcentradoBrokersService {
	
	public boolean insertaTablaPS(String array[][], String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException;

	void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) throws BusinessException;	

}
