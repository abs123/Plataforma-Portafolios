package com.pro.paneldeusuarios.daoimpl;



import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.UsuarioDAO;
import com.pro.paneldeusuarios.dao.UsuarioJPA;
import com.pro.paneldeusuarios.entity.Usuario;



@Repository
public class UsuarioDAOImply implements UsuarioDAO  {

	private static Logger LOGGER = LoggerFactory.getLogger(UsuarioDAOImply.class);
	
	Usuario obtenerUsuario = new Usuario();

	
	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;

	@Autowired
	private UsuarioJPA usuarioJPA;

	public EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<Usuario> buscarTodos() {
		List<Usuario> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM Usuario AS su  LEFT JOIN FETCH su.roles  as roless ");
		lista = query.getResultList();

		LOGGER.info("", lista);

		return lista;
	}
	
	
	@SuppressWarnings({ "unchecked" })
	@Override
	public List<Usuario> buscarTodosPorRol(Integer rol) {
		List<Usuario> lista = null;
	    List<Object[]> listaObject = usuarioJPA.buscarTodosPorRol(rol);
	    if(listaObject.size() > 0){
	    	lista = new ArrayList<Usuario>();
	    	for (Object[] object : listaObject) {
				 Usuario usuario = new Usuario();
				 usuario.setIdUsuario(object[0]!=null?(Integer)object[0]:null);
				 usuario.setUsuario(object[1]!=null?(String)object[1]:null);
				 usuario.setFechaCambioPw(object[5]!=null?(Date)object[5]:null);
				 usuario.setEstatus(object[6]!=null?(Integer)object[6]:null);
				 usuario.setIntentosFallidos(object[7]!=null?(Integer)object[7]:null);
				 usuario.setTemporizadorBloqueo(object[8]!=null?(Date)object[8]:null);
				 usuario.setNombre(object[9]!=null?(String)object[9]:null);
				 usuario.setPaterno(object[10]!=null?(String)object[10]:null);
				 usuario.setMaterno(object[11]!=null?(String)object[11]:null);
				 usuario.setCorreo(object[12]!=null?(String)object[12]:null);
				 usuario.setFechaAlta(object[13]!=null?(Date)object[13]:null);
				 usuario.setFechaUltimoAcceso(object[14]!=null?(Date)object[14]:null);
				 usuario.setCambiarPassword(object[15]!=null?(Boolean)object[15]:false);
				 usuario.setTramitesAsignados(object[17]!=null?(Integer)object[17]:null);
				 lista.add(usuario);
				 
			}
	    }

		return lista;
	}

	public Usuario buscarByIdUsuarioSistema(String usuarioSistema){
		Usuario usuarioCustodio = usuarioJPA.buscarPorNombreDeUsuario(usuarioSistema);
		return usuarioCustodio;
	}

	public Usuario buscarById(Integer idUsuario){
		Usuario usuario = usuarioJPA.findByIdUsuario(idUsuario);
		return usuario;
	}

	public Usuario buscarByIdProspecto(Integer idProspecto){
		Usuario usuario = usuarioJPA.findByIdProspecto(idProspecto);
		return usuario;
	}

  
	public void guardar(Usuario usuario){
        this.obtenerUsuario = new Usuario();
		this.obtenerUsuario = usuarioJPA.save(usuario);

		return;
	}
	
	@Autowired
	public Usuario guardarUsuario(){

		

		return this.obtenerUsuario ;
	}
	


	public void actualizar(Usuario usuario){

		 usuarioJPA.save(usuario);

		return;
	}


	@SuppressWarnings("unchecked")
	public List<Usuario> buscar(Map<String, Object> parametros) {
		List<Usuario> listaSecurityUser = null ;
		StringBuilder sb = new StringBuilder();
		sb.append(" SELECT su FROM Usuario AS su");
		if(parametros != null)
			sb.append(parametros.containsKey("idRol") ? "\n JOIN FETCH su.roles  r " : "");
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

		sb.append(" SELECT count(*) FROM Usuario AS su");
		if(parametros != null)
			sb.append(parametros.containsKey("idRol") ? "\n JOIN  su.roles  r " : "");
		sb.append(" \n WHERE 1 = 1");

		if(parametros != null){
			sb.append(this.getWhere(parametros));
		}

		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
	}

	private String getWhere(Map<String, Object> parametros){

		StringBuilder sb = new StringBuilder();
		if(parametros != null){

			sb.append(parametros.containsKey("status") ? "\n AND su.estatus = " + parametros.get("status") : "");
			sb.append(parametros.containsKey("username") ? "\n AND su.usuario like '%" + parametros.get("username") + "%'" : "");
			sb.append(parametros.containsKey("nombre") ? "\n AND su.nombre like '%" + parametros.get("nombre") + "%'" : "");
			sb.append(parametros.containsKey("correo") ? "\n AND su.correo like '%" + parametros.get("correo") + "%'" : "");
			sb.append(parametros.containsKey("fechaAlta") ? "\n AND convert(varchar(10), su.fechaAlta, 112)  = '" + parametros.get("fechaAlta") + "'" : "");
			sb.append(parametros.containsKey("fechaUltimoAcceso") ? "\n AND convert(varchar(10), su.fechaUltimoAcceso, 112)  = '" + parametros.get("fechaUltimoAcceso") + "'" : "");
			sb.append(parametros.containsKey("intentosFallidos") ? "\n AND su.intentosFallidos  " + parametros.get("intentosFallidos") : "");
			sb.append(parametros.containsKey("idRol") ? "\n AND r.idRol = " + parametros.get("idRol") : "");

		}

		return sb.toString();
	}

	@Override
	public Usuario buscarUsuarioPorId(int id) {
		// TODO Auto-generated method stub
		return usuarioJPA.buscarUsuarioPorId(id);
	}


	@Override
	public List<Usuario> buscarUsuariosCreadosHoy() {
		// TODO Auto-generated method stub
		return usuarioJPA.buscarUsuariosCreadosHoy();
	}



}
