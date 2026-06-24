package com.pro.base.dao;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.FuenteDatos;

@Repository
public interface FuenteDatosJPA extends JpaRepository<FuenteDatos,BigInteger> {
	
	public FuenteDatos findByIdFuenteDatos (BigInteger idFuenteDatos);
	
	public FuenteDatos findByProveedor (String proveedor);
	
	public List<FuenteDatos> findAllByActivo (Integer status); 
	
	
	
}
