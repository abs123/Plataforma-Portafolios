package com.pro.pap.security;

import java.util.Calendar;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Service;
import com.pro.pap.mercados.dao.SecurityUserDAO;
import com.pro.pap.mercados.entity.SecurityUser;

@Service
public class CuentaUsuarioServiceImpl implements CuentaUsuarioService {

	//errores de login maximos permitidos
	private static final int MAX_ATTEMPTS = 5;
	//tiempo maximo de bloqueo
	private static final int MAX_BLOCK_MINUTES = 10;

	@Autowired
	SecurityUserDAO securityUserDao;

	@Override
	public void updateFailAttempts(String username) {

		SecurityUser user = getUserAttempts(username);
          
		
		if (isUserExists(username)) {
			//si falla el login sumamos en la base de datos
			securityUserDao.updateFailAttempts(username);
		}

		if (isUserExists(username) && user.getIntentosFallidos() + 1 >= MAX_ATTEMPTS) {

			// bloqueamos al usuario si los intentos pasan lo permitido
			securityUserDao.updateLocket(tiempoDeBloqueo(), username);
			// lanzamos la excepcin de cuenta bloqueada
			throw new LockedException("User Account is locked!");
		}

	}
	
	@Override
	public boolean bloqueadaPorIntentos(String username){
		SecurityUser usuario = getUserAttempts(username);
		boolean activo  = true;
		
		if(isUserExists(username) && usuario.getIntentosFallidos() >= MAX_ATTEMPTS){

			if (usuario.getTemporizadorBloqueo().before(new Date())) {

				resetFailAttempts(username);
				activo =true;
			}else{
				activo =false;
			}
			
		}
		
		return activo;
		
	}
	
	

	@Override
	public void resetFailAttempts(String username) {

		//ponemos los intenotos fallidos en 0
		securityUserDao.resetFileAttempts(username);

	}

	private boolean isUserExists(String username) {
      //comprobamos si el usuario existe
		boolean result = false;

		int count = securityUserDao.userCount(username);
		if (count > 0) {
			result = true;
		}

		return result;
	}

	private Date tiempoDeBloqueo() {
		//tiempo de bloqueo de la cuenta
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		//configuracion en minutos del tiempo de bloqueo
		cal.add(Calendar.MINUTE, MAX_BLOCK_MINUTES);

		Date tiempoDeBloqueo = new Date();
		tiempoDeBloqueo.setTime(cal.getTimeInMillis());
		return tiempoDeBloqueo;
	}



	@Override
	public SecurityUser getUserAttempts(String username) {
		// llamamos el objeto usuario
		return securityUserDao.buscarByUsuarioSistema(username);
	}

	@Override
	public void ultimoAcceso(Date date,String username) {
		
		securityUserDao.ultimoAcceso(date, username);
	}

}

