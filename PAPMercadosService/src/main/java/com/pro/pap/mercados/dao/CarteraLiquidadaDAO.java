package com.pro.pap.mercados.dao;

import java.util.Date;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.CarteraLiquidada;

@Repository
public interface CarteraLiquidadaDAO {

	public void guardar(CarteraLiquidada carteraLiquidada);

	public CarteraLiquidada bucarByIdCarteraLiquidada(Integer idCarteraLiquidada);
	
	public CarteraLiquidada bucarByFechaCarteraLiquidada(Date fechaCarteraliquidada);

	CarteraLiquidada bucarByFechaCarteraLiquidadaAndBolsa(Date fechaCarteraLiquidada, String bolsa);

}
