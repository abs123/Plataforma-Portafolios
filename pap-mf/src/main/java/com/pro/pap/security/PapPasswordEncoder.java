package com.pro.pap.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.pro.pap.mercados.service.util.UtilPassword;




@Component
public class PapPasswordEncoder implements PasswordEncoder {
	


	private static final Logger logger = LoggerFactory.getLogger(PapPasswordEncoder.class);
	
	public String encode(CharSequence rawPassword) {
		try {
			return UtilPassword.generateStrongPasswordHash(rawPassword.toString());
		} catch (Exception e) {
			logger.error("Error al generar el password.", e);
		}
		return null;
	}
	
	public boolean matches(CharSequence rawPassword, String encodedPassword) {
		try{
			
			 boolean valid = UtilPassword.validatePassword(rawPassword.toString(),encodedPassword);
			 
			return valid;
		}catch(Exception e){
			logger.error("Error de login.");
			
			return false;
		}
	}
	
}
