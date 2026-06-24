package com.pro.pap.mercados.dao;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.CarteraLiquidada;

@Repository
public interface CarteraLiquidadaJPA extends JpaRepository<CarteraLiquidada, Integer>{
	
	public CarteraLiquidada findByFechaCarteraLiquidada(Date fechaCarteraLiquidada);
	
	public CarteraLiquidada findByFechaCarteraLiquidadaAndBolsa(Date fechaCarteraLiquidada, String bolsa);
	
}
