package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.SaldoFinal;

@Repository
public interface SaldoFinalJpa extends JpaRepository<SaldoFinal, Long>{
	
	public void deleteByFecha(Date fecha);
	
	public List<SaldoFinal> findByFecha(Date fecha);
	
	public SaldoFinal findByFechaAndPortafolio(Date fecha, String portafolio);
	
}
