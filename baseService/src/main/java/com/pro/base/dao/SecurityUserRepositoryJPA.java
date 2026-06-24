package com.pro.base.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.SecurityUserLogin;


@Repository
public interface SecurityUserRepositoryJPA  extends JpaRepository<SecurityUserLogin,Long>{

	         
	 @Query(value="SELECT top 1  su.Username,su.nombres, su.IdRole, su.Id, su.IntentosFallidos, su.correo, su.status, sr.Nombre as nombreRol,su.fecha_ultimo_acceso "
	 		    + "FROM  SecurityUser su , SecurityRole sr "
	 		    + "WHERE su.Username =:nombreUsuario  AND su.IdRole = sr.Id  ORDER BY  fecha_ultimo_acceso DESC ", nativeQuery = true)
	     String[] findUserByName(@Param("nombreUsuario") String nombre);        
	 
}
