package com.pro.base.dao;

import java.math.BigInteger;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.BitacoraActividadDetalle;
@Repository
public interface BitacoraActividadDetalleJPA  extends JpaRepository<BitacoraActividadDetalle, BigInteger>{
}

 
