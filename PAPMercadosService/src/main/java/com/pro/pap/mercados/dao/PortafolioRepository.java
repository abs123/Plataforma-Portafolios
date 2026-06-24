package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.Portafolio;

@Repository("portafolioRepository")
public interface PortafolioRepository extends JpaRepository<Portafolio, Integer>{
	
	public Portafolio findByCvePortafolio(String cvePortafolio);
	
}
