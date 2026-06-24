package com.pro.pap.mercados.service;

import com.pro.pap.mercados.entity.PortafolioContratoDerivados;

public interface PortafolioContratoDerivadosService {
	
	public PortafolioContratoDerivados findByTipoValor(String tipoValor);
	
}
