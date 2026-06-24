package com.pro.paneldeusuarios.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.paneldeusuarios.entity.SecurityPermission;

public interface SecurityPermissionJPA extends JpaRepository<SecurityPermission,Integer> {
	
	@Query(value=""
			+ "SELECT SecurityPermission.*, "
			+ "       ( CASE "
			+ "           WHEN (SELECT Count(*) "
			+ "                 FROM   SecurityFunctionPermission "
			+ "                 WHERE  SecurityFunctionPermission.idPage = SecurityPermission.Id and SecurityFunctionPermission.idFuncion = ?1) > 0 THEN 1 "
			+ "           ELSE 0 "
			+ "         END ) activo "
			+ "FROM   SecurityPermission",nativeQuery=true)
	public List<Object[]> getByFunction(Integer idFunction);
	
	@Modifying
	@Query(value=""
			+"  DELETE FROM SecurityFunctionPermission " 
			+"  WHERE  idFuncion = ?1 AND idPage = ?2 ",nativeQuery=true)
	public void eliminar(Integer idFnction,Integer idPage);
	
	@Modifying
	@Query(value=""
			+ " INSERT INTO SecurityFunctionPermission " 
			+"  (IdFuncion, IdPage) " 
			+"  VALUES( ?1, ?2) ",nativeQuery=true)
	public void guardarRelacion(Integer idFnction,Integer idPage);

}
