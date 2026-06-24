package com.pro.paneldeusuarios.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.paneldeusuarios.entity.SecurityFunction;

public interface SecurityFunctionJPA extends JpaRepository<SecurityFunction,Integer>{
	
	@Query(value=""
			+ "SELECT securityfunction.*, "
			+ "       ( CASE "
			+ "           WHEN (SELECT Count(*) idfunction "
			+ "                 FROM   securityrolefunction "
			+ "                 WHERE  idfunction = securityfunction.id "
			+ "                        AND idrole = ?1) > 0 THEN 1 "
			+ "           ELSE 0 "
			+ "         END ) activo "
			+ "FROM   securityfunction",nativeQuery=true)
	public List<Object[]> getByIdRol(Integer idRol);
	
	
	@Query(value=""
			+ "select COUNT(*) from SecurityRoleFunction where idRole = ?1 and idFunction = ?2",nativeQuery=true)
	public Integer contarElementosExistentes(Integer idRole,Integer idFuncion);
	
	@Modifying
	@Query(value=""
			+ "INSERT INTO SecurityRoleFunction "
			+ "( IdRole, IdFunction) "
			+ "VALUES( ?1, ?2)",nativeQuery=true)
	public void guardarSeleccion(Integer idRole,Integer idFuncion);
	
	@Modifying
	@Query(value=""
			+ "DELETE FROM SecurityRoleFunction where idRole = ?1 and idFunction = ?2",nativeQuery=true)
	public void eliminar(Integer idRole,Integer idFuncion);
	
	

}
