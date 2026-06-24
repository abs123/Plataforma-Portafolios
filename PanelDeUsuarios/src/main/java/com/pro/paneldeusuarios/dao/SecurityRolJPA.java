package com.pro.paneldeusuarios.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pro.paneldeusuarios.entity.SecurityRol;

public interface SecurityRolJPA extends JpaRepository <SecurityRol,Integer>{
	
	@Query(value=" select * from SecurityRole where Estatus = 1",nativeQuery=true)
	public List<SecurityRol> getAllActive();
	
	

}
