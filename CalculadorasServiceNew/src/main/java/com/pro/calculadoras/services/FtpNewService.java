package com.pro.calculadoras.services;

public interface FtpNewService {
	
	@SuppressWarnings("unchecked")
	public boolean existeArchivo(String strRuta, String nombre);
	
	public boolean copiaArchivo(String origen, String destino);	

}
