package com.pro.pap.mercados.dao;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.BitacoraOperaciones;

public interface BitacoraOperacionesJPA extends JpaRepository<BitacoraOperaciones,BigInteger> {

	
	List<BitacoraOperaciones> findByIdOrdenCrimsOrderByFechaEvento(Long idOrdenCrims);

}
