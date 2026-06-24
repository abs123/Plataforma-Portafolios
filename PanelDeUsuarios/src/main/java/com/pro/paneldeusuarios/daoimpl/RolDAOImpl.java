package com.pro.paneldeusuarios.daoimpl;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.RolDAO;
import com.pro.paneldeusuarios.dao.RolJPA;
import com.pro.paneldeusuarios.entity.Rol;


@Repository
@SuppressWarnings("unchecked")
public class RolDAOImpl implements RolDAO{

    Logger LOGGER = LoggerFactory.getLogger("RolDAOImpl");
    
	@Autowired
	RolJPA rolJPA;
	
	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;
	
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}
	
	public Rol findByIdRol(Integer idRol) throws Throwable{		
		Rol rol = null;
		
		rol = rolJPA.findByIdRol(idRol);
		
		return rol;		
	}

	@Override
	public List<Rol> findAllActivos() throws Throwable {
		return rolJPA.findByActivoOrderByDescripcion(true);
	}
	
	
	@Override
	public List<Rol> obtenerIdRolesPorUsuario(int idUsuario){
	
		List<Object[]> list = new ArrayList<Object[]>();
		
		List<Rol> roles = null;
		try{
			StringBuilder sql = new StringBuilder();
			sql.append(" select r.* from usuario u  ");
			sql.append(" left join usuario_rol ur on u.id_usuario = ur.id_usuario ");
			sql.append(" join cat_rol r on ur.id_rol = r.id_rol ");
			sql.append(" where  u.id_usuario =").append(idUsuario).append(" and r.activo  = 1");

			Query query = this.getEntityManager().createNativeQuery(sql.toString());

			List<Object> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				for(Object obj : temp){
					if(obj != null)
						list.add((Object[])obj);
					  
					
				}
			}

		}catch(Exception e){
			LOGGER.error("Exception ", e);
		} catch (Throwable e) {
			e.printStackTrace();
		}		

		if(list.size() > 0){
		    roles  = new ArrayList<Rol>();
			for (Object[] rolObj : list) {
				 Rol rol  = new Rol();
				 rol.setIdRol((int)rolObj[0]);
				 rol.setNombre((String)rolObj[1]);
				 rol.setDescripcion((String)rolObj[2]);
				 rol.setActivo((boolean)rolObj[3]);
				 roles.add(rol);
			}
		}
		
		
		return roles;
	}

	@Override
	public List<String> obtenerRolesPorUsuario(String username){
		LOGGER.debug("inicia obtenerRolesPorUsuario [" + username +"]");
		List<String> list = new ArrayList<String>();
		try{
			StringBuilder sql = new StringBuilder();
			sql.append(" select r.nombre from usuario u ");
			sql.append(" left join usuario_rol ur on u.id_usuario = ur.id_usuario ");
			sql.append(" join cat_rol r on ur.id_rol = r.id_rol ");
			sql.append(" where u.usuario='").append(username).append("'");

			Query query = this.getEntityManager().createNativeQuery(sql.toString());

			List<Object> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				for(Object obj : temp){
					if(obj != null)
						list.add(obj.toString());
				}
			}

		}catch(Exception e){
			LOGGER.error("Exception ", e);
		} catch (Throwable e) {
			e.printStackTrace();
		}		

		LOGGER.trace("termina obtenerRolesPorUsuario [" + list +"]");
		return list;
	}

	@Override
	public List<String> getCorreoByRol(String rol){
		LOGGER.debug("inicia obtenerCorreoByRol []");
		List<String> list = new ArrayList<String>();
		try{
			StringBuilder sql = new StringBuilder();
			sql.append(" select u.correo from usuario u ");
			sql.append(" left join usuario_rol ur on u.id_usuario = ur.id_usuario ");
			sql.append(" join cat_rol r on ur.id_rol = r.id_rol ");
			sql.append(" where r.nombre in (").append(rol).append(")");

			Query query = this.getEntityManager().createNativeQuery(sql.toString());

			List<Object> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				for(Object obj : temp){
					if(obj != null)
						list.add(obj.toString());
				}
			}

		}catch(Exception e){
			LOGGER.error("Exception ", e);
		} catch (Throwable e) {
			e.printStackTrace();
		}		

		return list;
	}
}
