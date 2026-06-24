package com.pro.paneldeusuarios.daoimpl;


import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.pro.paneldeusuarios.dao.PasswordService;
import com.pro.paneldeusuarios.dao.UsuarioDAO;
import com.pro.paneldeusuarios.entity.Usuario;
import com.pro.pap.mercados.service.util.UtilPassword;


@Service("UsuarioPasswordServiceImpl")
public class PasswordServiceImpl implements PasswordService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PasswordServiceImpl.class);

	@Autowired
	UsuarioDAO securityUserDAO;


	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public boolean reseteaPassword(String usuarioSistema, String newPassword) throws Exception {
		boolean resultado = false;

		LOGGER.debug("usuario = " + usuarioSistema);
		String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
		String[] argumentos = newStrongPass.split(":");
		String salt = argumentos[1];
		String hash = argumentos[2];

		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);

		usuario.setIntentosFallidos(0);
		usuario.setFechaCambioPw(new Date());
		usuario.setEstatus(1);
		usuario.setSalt(salt);
		usuario.setPassword(hash);

		securityUserDAO.actualizar(usuario);

		resultado = true;

		return resultado;
	}

	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public void registraIntentoErroneo(String usuarioSistema) throws Exception {
		Integer intentos = 0;
		if (usuarioSistema != null ){
			LOGGER.debug("usuario = " + usuarioSistema);
			Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);
			if(usuario != null){
				if(usuario.getIntentosFallidos() != null)
					intentos = usuario.getIntentosFallidos();
				usuario.setIntentosFallidos( intentos + 1 );
				securityUserDAO.actualizar(usuario);
			}
		}
	}

	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public String generarPassword( String usuarioSistema ) throws Exception {
		String tempPassword = null;
		LOGGER.debug("usuario = " + usuarioSistema);

		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);

		if (usuario != null && usuario.getEstatus() == 1 ){
			tempPassword = UtilPassword.getRandomPassword();
			String newStrongPass = UtilPassword.generateStrongPasswordHash(tempPassword);
			String[] argumentos = newStrongPass.split(":");

			String salt = argumentos[1];
			String hash = argumentos[2];
			usuario.setSalt(salt);
			usuario.setPassword(hash);

			usuario.setIntentosFallidos(0);
			usuario.setFechaCambioPw(new Date());
			usuario.setCambiarPassword(true);

			securityUserDAO.actualizar(usuario);
		}

		return tempPassword;
	}

	@Override
	public String generarPassword2( String usuarioSistema ) throws Exception {
		String tempPassword = null;
		LOGGER.debug("usuario = " + usuarioSistema);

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
		LOGGER.debug("usuario = " + usuarioSistema);
		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);
		String strongPassword = "10000:" + usuario.getSalt() + ":" + usuario.getPassword();
		valido = UtilPassword.validatePassword(originalPassword, strongPassword);

		if(valido && usuario.getEstatus() == 1){
			String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
			String[] argumentos = newStrongPass.split(":");
			String salt = argumentos[1];
			String hash = argumentos[2];

			usuario.setIntentosFallidos(0);
			usuario.setFechaCambioPw(new Date());
			usuario.setEstatus(1);
			usuario.setSalt(salt);
			usuario.setPassword(hash);

			securityUserDAO.actualizar(usuario);
		}

		return valido;
	}
	@Override
	@Transactional(readOnly=false, propagation= Propagation.REQUIRES_NEW)
	public Boolean cambiaPassword(String usuarioSistema, String newPassword) throws Exception{
		boolean valido = true;
		LOGGER.debug("usuario = " + usuarioSistema);
		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);

		if(valido && usuario.getEstatus() == 1){
			String newStrongPass = UtilPassword.generateStrongPasswordHash(newPassword);
			String[] argumentos = newStrongPass.split(":");
			String salt = argumentos[1];
			String hash = argumentos[2];

			usuario.setIntentosFallidos(0);
			usuario.setFechaCambioPw(new Date());
			usuario.setEstatus(1);
			usuario.setSalt(salt);
			usuario.setPassword(hash);
			usuario.setCambiarPassword(true);

			securityUserDAO.actualizar(usuario);
		}

		return valido;
	}

	@Override
	public Boolean validaPassword(String usuarioSistema, String originalPassword) throws Exception{

		boolean valido = false;
		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);
		String strongPassword = "10000:" + usuario.getSalt() + ":" + usuario.getPassword();
		valido = UtilPassword.validatePassword(originalPassword, strongPassword);

		return valido;
	}

	@Override
	public void resetAttempsAndLastAccesDate(String usuarioSistema) throws Exception {
		LOGGER.debug("usuario = " + usuarioSistema);
		Usuario usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioSistema);

		if(usuario != null && usuario.getEstatus() == 1){

			usuario.setIntentosFallidos(0);
			usuario.setFechaUltimoAcceso(new Date());
			securityUserDAO.actualizar(usuario);
		}
		
	}

}
