package com.pro.pap.mercados.dao;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.BitacoraNafin;

public interface BitacoraNafinJpa extends JpaRepository<BitacoraNafin, Long>{
	
	public BitacoraNafin findByDateFile(Date date);
	
}
