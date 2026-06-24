package com.pro.pap.mercados.dao;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.CifraControlNafin;

public interface CifraControlNafinJpa extends JpaRepository<CifraControlNafin, Long>{
	
	public CifraControlNafin findByFechaContable(Date fechaContable);
	
	public void deleteByFechaContable(Date fechaContable);
	
}
