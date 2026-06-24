package com.pro.pap.security;


import java.util.Date;

import com.pro.pap.mercados.entity.SecurityUser;

public interface CuentaUsuarioService {

	public void updateFailAttempts(String username);

	public void resetFailAttempts(String username);
		
	public SecurityUser getUserAttempts(String username);
	
	public void ultimoAcceso(Date date,String username);
	
	public boolean bloqueadaPorIntentos(String username);
	
	
	
	

}