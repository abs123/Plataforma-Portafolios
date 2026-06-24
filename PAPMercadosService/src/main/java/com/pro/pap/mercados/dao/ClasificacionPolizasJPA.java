package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.ClasificacionPolizas;

public interface ClasificacionPolizasJPA extends JpaRepository<ClasificacionPolizas, Integer>{

	ClasificacionPolizas findByClasificacionCovaf(String clasificacionCofav);
	
	public ClasificacionPolizas findByConsecutivo(String consecutivo);
	
}
