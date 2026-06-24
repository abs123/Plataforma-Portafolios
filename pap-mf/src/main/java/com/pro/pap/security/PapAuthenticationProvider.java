package com.pro.pap.security;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;


import pro.pt.web.NativeLoginService;

@Component("authenticationProvider")
public class PapAuthenticationProvider extends DaoAuthenticationProvider {

	@Autowired
	CuentaUsuarioService cuentaUsuarioService;


	@Autowired
	NativeLoginService nativeLoginService;



	@Autowired
	public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
		super.setPasswordEncoder(passwordEncoder);
	}

	@Autowired
	@Qualifier("userDetailsService")
	@Override
	public void setUserDetailsService(UserDetailsService userDetailsService) {
		super.setUserDetailsService(userDetailsService);
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
				

		try {

			Authentication auth = super.authenticate(authentication);
			
			if (auth.isAuthenticated()) {
				//guardar la fecha del acceso
				cuentaUsuarioService.ultimoAcceso(new Date(),authentication.getName());
				//filto de la aplicacion
				nativeLoginService.login(authentication.getName(), authentication.getCredentials().toString());
			}


			return auth;

		} catch (BadCredentialsException e) {
            //contamos los errores del login
			cuentaUsuarioService.updateFailAttempts(authentication.getName());
			throw e;

		} catch (LockedException e) {

			throw e;
		}catch(DisabledException e){
			throw e;
		}

	}

}
