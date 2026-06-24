package com.pro.pap.mercados.dao;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.ArchivoMejorEjecucion;

public interface ArchivosMejorEjecucionJPA extends JpaRepository<ArchivoMejorEjecucion,BigInteger>{

	List<ArchivoMejorEjecucion> findById(BigInteger id);

	List<ArchivoMejorEjecucion> findByIdOrdenCrims(Long idOrdenCrims);
}
