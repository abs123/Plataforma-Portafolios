package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.Portafolio;

@Repository
public interface PortafolioJpa extends JpaRepository<Portafolio, Long>{

	public Portafolio findByCvePortafolio(String cvePortafolio);
	public Portafolio findByCveCustodio(String cveCustodio);
	public List<Portafolio> findByActivo(Boolean activo);
	
}
