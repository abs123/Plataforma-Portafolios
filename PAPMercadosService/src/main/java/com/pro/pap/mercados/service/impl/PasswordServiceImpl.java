package com.pro.pap.mercados.service.impl;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.SecurityUserDAO;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.PasswordService;
import com.pro.pap.mercados.service.util.UtilPassword;


@Service
public class PasswordServiceImpl implements PasswordService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PasswordServiceImpl.class);

	@Autowired
	SecurityUserDAO securityUserDAO;


	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public boolean reseteaPassword(String usuarioSistema, String newPassword) throws Exception {
		boolean resultado = false;

		LOGGER.debug("SecurityUser = " + usuarioSistema);
		String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
		String[] argumentos = newStrongPass.split(":");
		String salt = argumentos[1];
		String hash = argumentos[2];

		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);

		SecurityUser.setIntentosFallidos(0);
		SecurityUser.setFechaCambioPwd(new Date());
		SecurityUser.setStatus(1);
		SecurityUser.setSalt(salt);
		SecurityUser.setHashedPassword(hash);

		securityUserDAO.actualizar(SecurityUser);

		resultado = true;

		return resultado;
	}

	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public void registraIntentoErroneo(String usuarioSistema) throws Exception {
		Integer intentos = 0;
		if (usuarioSistema != null ){
			LOGGER.debug("SecurityUser = " + usuarioSistema);
			SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);
			if(SecurityUser != null){
				if(SecurityUser.getIntentosFallidos() != null)
					intentos = SecurityUser.getIntentosFallidos();
				SecurityUser.setIntentosFallidos( intentos + 1 );
				securityUserDAO.actualizar(SecurityUser);
			}
		}
	}

	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public String generarPassword( String usuarioSistema ) throws Exception {
		String tempPassword = null;
		LOGGER.debug("SecurityUser = " + usuarioSistema);

		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);

		if (SecurityUser != null && SecurityUser.getStatus() == 1 ){
			tempPassword = UtilPassword.getRandomPassword();
			String newStrongPass = UtilPassword.generateStrongPasswordHash(tempPassword);
			String[] argumentos = newStrongPass.split(":");

			String salt = argumentos[1];
			String hash = argumentos[2];
			SecurityUser.setSalt(salt);
			SecurityUser.setHashedPassword(hash);

			SecurityUser.setIntentosFallidos(0);
			SecurityUser.setFechaCambioPwd(new Date());
			

			securityUserDAO.actualizar(SecurityUser);
		}

		return tempPassword;
	}

	@Override
	public String generarPassword2( String usuarioSistema ) throws Exception {
		String tempPassword = null;
		LOGGER.debug("SecurityUser = " + usuarioSistema);

		tempPassword = UtilPassword.getRandomPassword();
		String newStrongPass = UtilPassword.generateStrongPasswordHash(tempPassword);
		tempPassword = tempPassword + ":" + newStrongPass;

		return tempPassword;
	}

	@Override
	public String generatePasswordWithPassword(String newPassword) throws Exception{

		String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
		newPassword = newPassword + ":" + newStrongPass;

		return newPassword;
	}


	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public Boolean cambiaPassword(String usuarioSistema, String originalPassword, String newPassword) throws Exception{
		boolean valido = false;
		LOGGER.debug("SecurityUser = " + usuarioSistema);
		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);
		String strongPassword = "10000:" + SecurityUser.getSalt() + ":" + SecurityUser.getHashedPassword();
		valido = UtilPassword.validatePassword(originalPassword, strongPassword);

		if(valido && SecurityUser.getStatus() == 1){
			String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
			String[] argumentos = newStrongPass.split(":");
			String salt = argumentos[1];
			String hash = argumentos[2];

			SecurityUser.setIntentosFallidos(0);
			SecurityUser.setFechaCambioPwd(new Date());
			SecurityUser.setStatus(1);
			SecurityUser.setSalt(salt);
			SecurityUser.setHashedPassword(hash);

			securityUserDAO.actualizar(SecurityUser);
		}

		return valido;
	}
	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public Boolean cambiaPassword(String usuarioSistema, String newPassword) throws Exception{
		boolean valido = true;
		LOGGER.debug("SecurityUser = " + usuarioSistema);
		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);

		if(valido && SecurityUser.getStatus() == 1){
			String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
			String[] argumentos = newStrongPass.split(":");
			String salt = argumentos[1];
			String hash = argumentos[2];

			SecurityUser.setIntentosFallidos(0);
			SecurityUser.setFechaCambioPwd(new Date());
			SecurityUser.setStatus(1);
			SecurityUser.setSalt(salt);
			SecurityUser.setHashedPassword(hash);
			

			securityUserDAO.actualizar(SecurityUser);
		}

		return valido;
	}

	@Override
	public Boolean validaPassword(String usuarioSistema, String originalPassword) throws Exception{

		boolean valido = false;
		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);
		String strongPassword = "10000:" + SecurityUser.getSalt() + ":" + SecurityUser.getHashedPassword();
		valido = UtilPassword.validatePassword(originalPassword, strongPassword);

		return valido;
	}

	@Override
	public void resetAttempsAndLastAccesDate(String usuarioSistema) throws Exception {
		LOGGER.debug("SecurityUser = " + usuarioSistema);
		SecurityUser SecurityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);

		if(SecurityUser != null && SecurityUser.getStatus() == 1){

			SecurityUser.setIntentosFallidos(0);
			SecurityUser.setFechaUltimoAcceso(new Date());
			securityUserDAO.actualizar(SecurityUser);
		}
		
	}

}
