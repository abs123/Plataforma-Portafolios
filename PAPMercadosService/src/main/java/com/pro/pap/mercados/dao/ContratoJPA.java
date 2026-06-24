package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.Contrato;

@Repository
public interface ContratoJPA extends JpaRepository<Contrato, Integer>{
	

	Contrato findContratoByBolsa(String bolsa);
	
}
