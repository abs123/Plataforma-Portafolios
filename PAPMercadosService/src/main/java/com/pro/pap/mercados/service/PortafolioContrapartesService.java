package com.pro.pap.mercados.service;

import com.pro.pap.mercados.entity.PortafolioContrapartes;

public interface PortafolioContrapartesService {
	
	public PortafolioContrapartes findByIdCrimsAndCvePortafolio(String idcrims, String cvePortafolio);

	PortafolioContrapartes findByIdCustodioAndCvePortafolio(String idCustodio, String cvePortafolio);
	
}
