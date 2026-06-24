package com.pro.paneldeusuarios.dao;


import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.pro.paneldeusuarios.entity.Rol;


public interface RolJPA extends CrudRepository<Rol, Integer>  {

	public List<Rol> findByActivoOrderByDescripcion(Boolean activo);
	
	public Rol findByIdRol(Integer idRol);

	public Rol findRolByNombre(String nombre);
}
