package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

public interface MIndService {

	public void gestionaInsert(String nombre, String tabla,	int columnas, String fecha, int ct_arch_cve,String extension);
	
	public boolean insertaTablaPS(String nombrearchLoc, String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException;
	
}
