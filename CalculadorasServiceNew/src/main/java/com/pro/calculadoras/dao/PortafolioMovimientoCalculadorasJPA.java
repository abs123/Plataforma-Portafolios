package com.pro.calculadoras.dao;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.calculadoras.model.PortafolioMovimientoCalculadoras;

public interface PortafolioMovimientoCalculadorasJPA extends JpaRepository<PortafolioMovimientoCalculadoras, Long>{
	
	public void deleteAllByFechaOperacion(Date fechaOperacion);
}
