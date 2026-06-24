package com.pro.paneldeusuarios.dao;


import java.util.Set;

import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.entity.Rol;


@Repository
public interface UsuarioRolDAO {

	
	public Set<Rol> buscarRolesSeleccionadosPorUsuario(Integer usuario) throws Exception ;

	Set<Rol> buscarRolesPorUsuario(Integer usuario) throws Exception;




}
