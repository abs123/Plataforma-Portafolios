package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.ClasificacionCovaf;

public interface ClasificacionCovafJPA extends JpaRepository<ClasificacionCovaf, Integer>{

	ClasificacionCovaf findByClasificacionCovaf(String clasificacionCovaf);
	
	public ClasificacionCovaf findByConsecutivo(String consecutivo);
	
}
