package com.pro.pap.mercados.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.PortafolioJpa;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;

@Service("portafolioService")
@Transactional
public class PortafolioServiceImpl implements PortafolioService{
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioServiceImpl.class);

	@Autowired
	PortafolioJpa portafolioJpa;

	@Override
	public Portafolio findByCvePortafolio(String cvePortafolio) {
		return portafolioJpa.findByCvePortafolio(cvePortafolio);
	}
	@Override
	public Portafolio findByCveCustodio(String cveCustodio) {
		return portafolioJpa.findByCveCustodio(cveCustodio);
	}
	@Override
	public List<Portafolio> findByActivo(Boolean activo) {
		LOGGER.info("Entra consulta de portafolios service*");
		List<Portafolio> portafolios = portafolioJpa.findByActivo(activo);
		Portafolio portafolio = new Portafolio();
		portafolio.setCvePortafolio("TODOS");
		portafolios.add(0, portafolio);
		
		return portafolios;
	}
	
	@Override
	public List<Portafolio> findByActivoPortafolio(Boolean activo) {
		
		List<Portafolio> portafolios = portafolioJpa.findByActivo(activo);
		
		
		return portafolios;
	}

}
