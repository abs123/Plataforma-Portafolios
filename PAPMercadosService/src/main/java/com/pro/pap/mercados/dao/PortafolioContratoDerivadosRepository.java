package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioContratoDerivados;

@Repository("portafolioContratoDerivadosRepository")
public interface PortafolioContratoDerivadosRepository extends JpaRepository<PortafolioContratoDerivados, Long>{

	public PortafolioContratoDerivados findByTipoValor(String tipoValor);
	
}
