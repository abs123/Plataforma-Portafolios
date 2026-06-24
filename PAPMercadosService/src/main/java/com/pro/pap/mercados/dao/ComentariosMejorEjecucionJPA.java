package com.pro.pap.mercados.dao;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.ComentariosMejorEjecucion;

public interface ComentariosMejorEjecucionJPA extends JpaRepository<ComentariosMejorEjecucion,BigInteger> {

	List<ComentariosMejorEjecucion> findById(BigInteger id);

	List<ComentariosMejorEjecucion> findByIdOrdenCrims(Long idOrdenCrims);
}
