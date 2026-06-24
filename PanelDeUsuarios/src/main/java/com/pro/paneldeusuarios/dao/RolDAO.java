package com.pro.paneldeusuarios.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.entity.Rol;


@Repository
public interface RolDAO {

	public Rol findByIdRol(Integer idRol) throws Throwable;
	
	public List<Rol> findAllActivos() throws Throwable;

	List<String> obtenerRolesPorUsuario(String username);

	List<String> getCorreoByRol(String rol);

	List<Rol> obtenerIdRolesPorUsuario(int idUsuario);

}
