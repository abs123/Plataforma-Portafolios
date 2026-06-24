package com.pro.pap.mercados.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.UsuarioCustodioDAO;

@Repository
public class UsuarioCustodioDAOImpl implements UsuarioCustodioDAO  {
	private final static Logger LOGGER = LoggerFactory.getLogger(UsuarioCustodioDAOImpl.class);

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	@Override
	public String buscarUsuarioCustodioXUsuarioSistema(String usuarioSistema) {
		LOGGER.info("buscando el usuario de custodio del usuario: " + usuarioSistema);
		String resultado  = "";
		
		try {
			StringBuffer sql = new StringBuffer();

			sql.append(" select CAST(u.usuario_custodio AS varchar) from SecurityUser  su ,usuario_custodio u  where su.id =  u.id_usuario and su.status =  1 and su.username  = '"+usuarioSistema + "';   ");
			
			LOGGER.info(sql.toString());
			
			Query query = entityManager.createNativeQuery(sql.toString());
			resultado= (String )query.getSingleResult().toString();
		} catch (Exception e) {
			LOGGER.error(e.getMessage());
		}
		
		
		LOGGER.info("buscando el usuario de custodio del usuario: " + usuarioSistema + " RESULTADO " +  resultado);
		
		return resultado;
	}
	
}
 