package com.pro.paneldeusuarios.daoimpl;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.SecurityUsersDAO;
import com.pro.paneldeusuarios.dao.SecurityUsersJPA;
import com.pro.paneldeusuarios.entity.SecurityUsers;




@Repository
public class SecurityUsersDAOImpl extends BaseDAOImpl<SecurityUsers>  implements SecurityUsersDAO  {
	

	
	public SecurityUsersDAOImpl() {
		super(SecurityUsers.class);
	}


	@Autowired
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;

	@Autowired
	private SecurityUsersJPA usuarioCustodioJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<SecurityUsers> buscarTodos() {
		List<SecurityUsers> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM SecurityUsers AS su ORDER BY su.username ASC ");
		lista = query.getResultList();


		return lista;
	}

	@SuppressWarnings({ "unchecked" })
	public List<SecurityUsers> buscarTodosByNombre() {
		List<SecurityUsers> lista = null;
		List<String> listaString = null;
		Query query = getEntityManager().createQuery("SELECT distinct su.username FROM SecurityUsers AS su ORDER BY su.username ASC ");

		listaString = query.getResultList();
		if(listaString != null && listaString.size()>0){
			lista = new ArrayList<SecurityUsers>();
			for(String usuario : listaString){
				SecurityUsers securityUser = new SecurityUsers();
				securityUser.setUsername(usuario);
				lista.add(securityUser);
			}
		}
		

		return lista;
	}


	public SecurityUsers buscarByIdUsuarioSistema(Integer idUsuarioSistema){
		SecurityUsers usuarioCustodio = usuarioCustodioJPA.id(idUsuarioSistema);
		return usuarioCustodio;
	}
	public SecurityUsers buscarByUsuarioSistema(String usuarioSistema){
		SecurityUsers usuarioCustodio = usuarioCustodioJPA.username(usuarioSistema);
		return usuarioCustodio;
	}


	public List<SecurityUsers> buscar(Map<String, Object> parametros) {
		List<SecurityUsers> listaSecurityUser = null ;
		StringBuilder sb = new StringBuilder();
		sb.append(" SELECT su FROM SecurityUsers AS su");
		if(parametros != null)
			sb.append(parametros.containsKey("idRol") ? "\n JOIN FETCH su.rol  r " : "");
		sb.append(" \n WHERE 1 = 1");
		Long firstResult = 0L;
		Long itemsPerPage = 0L;
		Long pageNumber = 0L;

		if(parametros != null){
			if(parametros.containsKey("itemsPerPage")){
				itemsPerPage = (Long)parametros.get("itemsPerPage");
			}
			if(parametros.containsKey("pageNumber")){
				pageNumber = (Long)parametros.get("pageNumber");
			}
			firstResult = (pageNumber-1)*itemsPerPage;

			sb.append(this.getWhere(parametros));

		}
		Query query = getEntityManager().createQuery(sb.toString());
		query.setFirstResult(firstResult.intValue());
		if(itemsPerPage > 0)
			query.setMaxResults(itemsPerPage.intValue());

		try{
			listaSecurityUser = query.getResultList();
		}catch(NoResultException  e){

		}
		return listaSecurityUser;
	}

	public int contar(Map<String, Object> parametros) {

		StringBuffer sb = new StringBuffer();

		sb.append(" SELECT count(*) FROM SecurityUsers AS su");
		if(parametros != null)
			sb.append(parametros.containsKey("idRol") ? "\n JOIN  su.rol  r " : "");
		sb.append(" \n WHERE 1 = 1");

		if(parametros != null){
			sb.append(this.getWhere(parametros));
		}

		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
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
	
	@Override
	public SecurityUsers actualizar(SecurityUsers securityUsers) {
		return usuarioCustodioJPA.save(securityUsers);
	}
	
	

	private String getWhere(Map<String, Object> parametros){

		StringBuilder sb = new StringBuilder();
		if(parametros != null){

			sb.append(parametros.containsKey("status") ? "\n AND su.status = " + parametros.get("status") : "");
			sb.append(parametros.containsKey("username") ? "\n AND su.username like '%" + parametros.get("username") + "%'" : "");
			sb.append(parametros.containsKey("nombre") ? "\n AND su.nombres like '%" + parametros.get("nombre") + "%'" : "");
			sb.append(parametros.containsKey("correo") ? "\n AND su.correo like '%" + parametros.get("correo") + "%'" : "");
			sb.append(parametros.containsKey("fechaAlta") ? "\n AND convert(varchar(10), su.fechaAlta, 112)  = '" + parametros.get("fechaAlta") + "'" : "");
			sb.append(parametros.containsKey("fechaUltimoAcceso") ? "\n AND convert(varchar(10), su.fechaUltimoAcceso, 112)  = '" + parametros.get("fechaUltimoAcceso") + "'" : "");
			sb.append(parametros.containsKey("intentosFallidos") ? "\n AND su.intentosFallidos  " + parametros.get("intentosFallidos") : "");
			sb.append(parametros.containsKey("idRol") ? "\n AND r.id = " + parametros.get("idRol") : "");

		}

		return sb.toString();
	}
	
	



	



}