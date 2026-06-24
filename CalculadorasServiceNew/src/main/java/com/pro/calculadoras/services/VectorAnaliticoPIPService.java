package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.vo.ArchivoVO;

public interface VectorAnaliticoPIPService {

	public void gestionaInsert(ArchivoVO archivo, String fecha);
	
	public boolean insertaTabla(String[][] array, String tabla, int columnas, int ct_arch_cve,
			String archnomreal, String fecha) throws FileNotFoundException;
}
