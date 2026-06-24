package com.pro.pad.dao;

import java.math.BigInteger;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.PermisosPad;



@Repository
public interface PermisosPadJPA extends JpaRepository<PermisosPad,Integer>{
	
	
	public PermisosPad findByUserNameAndIdPermisoAndIdArchivo (String userName,Integer idPermiso,BigInteger idArchivo );
		
	

}
