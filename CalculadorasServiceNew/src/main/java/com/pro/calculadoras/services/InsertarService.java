package com.pro.calculadoras.services;

public interface InsertarService {

	public boolean addBatch(String cadena);
	
	public boolean insertarBatch(String tabla, int clave,String archnom);	
	
//	public void closeCon();
	
}
