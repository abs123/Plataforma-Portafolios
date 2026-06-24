package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.entity.Portafolio;

public interface PortafolioService {
	
	Portafolio findByCvePortafolio(String cvePortafolio);

	List<Portafolio> findByActivo(Boolean activo);

	Portafolio findByCveCustodio(String cveCustodio);

	List<Portafolio> findByActivoPortafolio(Boolean activo);
	
}
