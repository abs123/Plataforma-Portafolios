package com.pro.pad.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.Estatus;
@Repository
public interface EstatusJPA extends JpaRepository<Estatus,Integer> {
	
	
	

	
}