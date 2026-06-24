package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.AsientosInstitutoReglas;

public interface AsientosInstitutoReglasJPA extends JpaRepository<AsientosInstitutoReglas, Integer>{

	AsientosInstitutoReglas findByMayorAndN2AndN3AndN4AndN5AndN6(String Mayor, 
																 String N2,
																 String N3,
																 String N4,
																 String N5,
																 String N6);
	
}
