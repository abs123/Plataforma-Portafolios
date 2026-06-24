package com.pro.pap.mercados.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.PortafolioContrapartesRepository;
import com.pro.pap.mercados.entity.PortafolioContrapartes;
import com.pro.pap.mercados.service.PortafolioContrapartesService;

@Service("portafolioContrapartesService")
@Transactional
public class PortafolioContrapartesServiceImpl implements PortafolioContrapartesService{

	@Autowired
	PortafolioContrapartesRepository portafolioContrapartesRepository;

	public PortafolioContrapartes findByIdCrimsAndCvePortafolio(String idcrims, String cvePortafolio) {
		return portafolioContrapartesRepository.findByIdCrimsAndCvePortafolio(idcrims, cvePortafolio);
	}
	
	@Override
	public PortafolioContrapartes findByIdCustodioAndCvePortafolio(String idCustodio, String cvePortafolio) {
		List<PortafolioContrapartes> contrapartes =
				portafolioContrapartesRepository.findByIdCustodioAndCvePortafolio(idCustodio, cvePortafolio);
		return contrapartes != null && contrapartes.size() > 0 ? contrapartes.get(0) : null;
		
	}

}
