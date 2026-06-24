package com.pro.pap.mercados.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.PortafolioContratoDerivadosRepository;
import com.pro.pap.mercados.entity.PortafolioContratoDerivados;
import com.pro.pap.mercados.service.PortafolioContratoDerivadosService;

@Service("portafolioContratoDerivadosService")
@Transactional
public class PortafolioContratoDerivadosServiceImpl implements PortafolioContratoDerivadosService {

	@Autowired
	PortafolioContratoDerivadosRepository portafolioContratoDerivadosRepository;
	
	public PortafolioContratoDerivados findByTipoValor(String tipoValor) {
		return portafolioContratoDerivadosRepository.findByTipoValor(tipoValor);
	}

}
