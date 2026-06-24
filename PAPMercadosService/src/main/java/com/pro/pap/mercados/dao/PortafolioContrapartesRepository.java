package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioContrapartes;

@Repository("portafolioContrapartesRepository")
public interface PortafolioContrapartesRepository extends JpaRepository<PortafolioContrapartes, Long>{

	public PortafolioContrapartes findByIdCrimsAndCvePortafolio(String idcrims, String cvePortafolio);
	public List<PortafolioContrapartes> findByIdCustodioAndCvePortafolio(String idCustodio, String cvePortafolio);
	
}
