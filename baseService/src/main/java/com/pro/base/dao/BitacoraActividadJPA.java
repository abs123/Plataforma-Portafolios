package com.pro.base.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.pro.base.entity.BitacoraActividad;
 
@Repository
public interface BitacoraActividadJPA  extends JpaRepository<BitacoraActividad, Long> {
	

	   
	 
}
