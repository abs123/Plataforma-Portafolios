package com.pro.paneldeusuarios.dao;



public interface PasswordService {
		
	public boolean reseteaPassword( String usuario, String newPassword ) throws  Exception;
	public Boolean validaPassword( String usuario, String newPassword )throws Exception;
	void registraIntentoErroneo(String usuario) throws Exception;
	void resetAttempsAndLastAccesDate(String usuario) throws Exception;
	Boolean cambiaPassword(String usuario, String originalPassword, String newPassword) throws Exception;
	String generarPassword(String usuario) throws Exception;
	Boolean cambiaPassword(String usuario, String newPassword) throws Exception;
	String generarPassword2(String usuario) throws Exception;
	String generatePasswordWithPassword(String newPassword) throws Exception;

}
