package com.pro.paneldeusuarios.daoimpl;


import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.UsuarioRolDAO;
import com.pro.paneldeusuarios.entity.Rol;



@Repository
public class UsuarioRolDAOImpl implements UsuarioRolDAO{

	Logger LOGGER = LoggerFactory.getLogger("UsuarioRolDAOImpl");

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;

	@Override
	public Set<Rol> buscarRolesSeleccionadosPorUsuario(Integer usuario) throws Exception {
		Set<Rol> roles = null;
		try{			
			StringBuilder hql= new StringBuilder();
			hql.append(" SELECT x.idRol as idRol, x.nombre as nombre, x.descripcion as descripcion, x.activo, x.seleccionado  \n");
			hql.append(" FROM ( \n");
			hql.append(" 	SELECT cr.id_rol as idRol, cr.nombre as nombre, cr.descripcion as descripcion, cr.activo,   \n");
			hql.append(" 	CONVERT(bit, CASE WHEN ctr.id_rol is null THEN 0 ELSE 1 END) as seleccionado  \n");
			hql.append(" 	FROM cat_rol ctr  \n");
			hql.append(" 	JOIN usuario_rol ur on ctr.id_rol = ur.id_rol and ur.id_usuario = ").append(usuario);
			hql.append(" 	RIGHT JOIN cat_rol cr on cr.id_rol = ur.id_rol  and cr.activo = 1 \n");
			hql.append(" ) x \n");
			hql.append(" WHERE  x.activo = 1 \n");
			hql.append(" ORDER BY  x.descripcion \n");

			Query query = entityManager.createNativeQuery(hql.toString());

			List<Object[]> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				roles = new LinkedHashSet<Rol>();

				for(Object[] obj:temp){

					Rol rol = new Rol();
					rol.setIdRol(obj[0] != null ? ((Number)obj[0]).intValue() : null);
					rol.setNombre(obj[1] != null ? ((String)obj[1]) : null);
					rol.setDescripcion(obj[2] != null ? ((String)obj[2]) : null);
					rol.setActivo(obj[3] != null ? ((Boolean)obj[3]) : null);
					rol.setSeleccionado(obj[4] != null ? (Boolean)obj[4] : null);
					roles.add(rol);
				}

			}

		}catch(Exception e){
			LOGGER.error("",e);
		}
		return roles;
	}
	/*
	 select 
	  --*, 
	  cm.id_menu, cm.titulo, 
	  CASE WHEN me.url is not null THEN me.url ELSE 
		CASE WHEN cm.url is not null THEN cm.url ELSE cm.titulo END
	  END,
	  cm.url, 
	  me.loguear, cem.nombre
	  from cat_menu cm, menu_evento me, cat_evento_menu cem
	  where 
	  cm.id_menu = me.id_menu
	  and me.id_evento = cem.id_evento
	*/
	@Override
	public Set<Rol> buscarRolesPorUsuario(Integer usuario) throws Exception {
		Set<Rol> roles = null;
		try{			
			StringBuilder hql= new StringBuilder();
			hql.append(" SELECT ctr.id_rol as idRol, ctr.nombre as nombre, ctr.descripcion as descripcion, ctr.activo, \n");
			hql.append(" CONVERT(bit, CASE WHEN ctr.id_rol is null THEN 0 ELSE 1 END) as seleccionado    \n");
			hql.append(" FROM cat_rol ctr  \n");
			hql.append(" JOIN usuario_rol ur on ctr.id_rol = ur.id_rol and ur.id_usuario = ").append(usuario);
			hql.append(" WHERE ctr.activo = 1 ");

			Query query = entityManager.createNativeQuery(hql.toString());

			List<Object[]> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				roles = new HashSet<Rol>();

				for(Object[] obj:temp){

					Rol rol = new Rol();
					rol.setIdRol(obj[0] != null ? ((Number)obj[0]).intValue() : null);
					rol.setNombre(obj[1] != null ? ((String)obj[1]) : null);
					rol.setDescripcion(obj[2] != null ? ((String)obj[2]) : null);
					rol.setActivo(obj[3] != null ? ((Boolean)obj[3]) : null);
					rol.setSeleccionado(obj[4] != null ? (Boolean)obj[4] : null);
					roles.add(rol);
				}

			}

		}catch(Exception e){
			LOGGER.error("",e);
		}
		return roles;
	}


}
