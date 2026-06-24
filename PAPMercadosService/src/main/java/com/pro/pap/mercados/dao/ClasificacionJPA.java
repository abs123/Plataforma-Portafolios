package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.Clasificacion;

public interface ClasificacionJPA extends JpaRepository<Clasificacion, Integer>{

	public Clasificacion findByClasificacionCovaf(String clasificacionCovaf);
	
}	
