package com.pro.pap.mercados.dao.impl;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.email.daoimpl.EventoPlantillaDAOImpl;
import com.pro.pap.mercados.dao.SecurityUserDAO;
import com.pro.pap.mercados.dao.SecurityUserJPA;
import com.pro.pap.mercados.entity.SecurityUser;

@Repository
public class SecurityUserDAOImpl extends BaseDAOImpl<SecurityUser>  
implements SecurityUserDAO  {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(EventoPlantillaDAOImpl.class);
	
	public SecurityUserDAOImpl() {
		super(SecurityUser.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private SecurityUserJPA usuarioCustodioJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}
	

	
	

	@SuppressWarnings({ "unchecked" })
	public List<SecurityUser> buscarTodos() {
		List<SecurityUser> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM SecurityUser AS su ORDER BY su.username ASC ");
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings({ "unchecked" })
	public List<SecurityUser> buscarTodosByNombre() {
		List<SecurityUser> lista = null;
		List<String> listaString = null;
		Query query = getEntityManager().createQuery("SELECT distinct su.username FROM SecurityUser AS su ORDER BY su.username ASC ");

		listaString = query.getResultList();
		if(listaString != null && listaString.size()>0){
			lista = new ArrayList<SecurityUser>();
			for(String usuario : listaString){
				SecurityUser securityUser = new SecurityUser();
				securityUser.setUsername(usuario);
				lista.add(securityUser);
			}
		}
		LOGGER.info("termina");
		

		return lista;
	}


	public SecurityUser buscarByIdUsuarioSistema(Integer idUsuarioSistema){
		SecurityUser usuarioCustodio = usuarioCustodioJPA.id(idUsuarioSistema);
		return usuarioCustodio;
	}
	public SecurityUser buscarByUsuarioSistema(String usuarioSistema){
		SecurityUser usuarioCustodio = usuarioCustodioJPA.username(usuarioSistema);
		return usuarioCustodio;
	}


	public List<SecurityUser> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void updateFailAttempts(String username) {
		//se suman los intentos erroneos de login
		usuarioCustodioJPA.updateFailAttempts(username);
	}

	@Override
	public void updateLocket( Date temporizador, String username) {
		//bloqueamos o desbloqueamos una cuenta
		usuarioCustodioJPA.updateLocket( temporizador, username);
	}

	@Override
	public void resetFileAttempts(String username) {
		//volvemos los contadores de intentos errroneos a 0
		usuarioCustodioJPA.resetFailAttempts(username);
	}

	@Override
	public Integer userCount(String username) {
	   return usuarioCustodioJPA.userCount(username);
	}

	@Override
	public void ultimoAcceso(Date date,String username) {
		//guardamos la fecha del accesso
		usuarioCustodioJPA.ultimoAcceso(date, username);
	}
	
	
	public SecurityUser obtenerNombreRol(String username)  {

		LOGGER.info("Header entro consultar rol usuario: " + username);
		SecurityUser resultado = null;

		try{
			StringBuilder sq = new StringBuilder();


			sq.append(" select sr.id, sr.nombre from SecurityRole sr inner join securityUser su on sr.id = su. IdRole ");
			sq.append(" where su.username =  '"+username+"' ");

			Query query = entityManager.createNativeQuery(sq.toString());
			List<Object[]> temp = query.getResultList();
			if (temp != null && temp.size() > 0) {
				resultado = new SecurityUser();
				for (Object[] obj : temp) {


					resultado.setId(obj[0] != null ? (Integer) obj[0] : null);
					resultado.setNombreRol(obj[1] != null ? (String) obj[1] : null);
				}
			}

		}catch(Exception e){
			LOGGER.error("", e);
		}
		return resultado;
	}
}
