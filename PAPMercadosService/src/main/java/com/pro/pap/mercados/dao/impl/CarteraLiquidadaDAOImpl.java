package com.pro.pap.mercados.dao.impl;

import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.CarteraLiquidadaDAO;
import com.pro.pap.mercados.dao.CarteraLiquidadaJPA;
import com.pro.pap.mercados.entity.CarteraLiquidada;



@Repository
public class CarteraLiquidadaDAOImpl implements CarteraLiquidadaDAO{
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	CarteraLiquidadaJPA carteraLiquidadaJPA;
	 
	@Override
	public void guardar(CarteraLiquidada carteraLiquidada) {
		carteraLiquidadaJPA.save(carteraLiquidada);
	}

	@Override
	public CarteraLiquidada bucarByIdCarteraLiquidada(Integer idCarteraLiquidada) {
		
		return carteraLiquidadaJPA.findOne(idCarteraLiquidada);
	}

	@Override
	public CarteraLiquidada bucarByFechaCarteraLiquidada(Date fechaCarteraLiquidada) {
		return carteraLiquidadaJPA.findByFechaCarteraLiquidada(fechaCarteraLiquidada);
	}

	@Override
	public CarteraLiquidada bucarByFechaCarteraLiquidadaAndBolsa(Date fechaCarteraLiquidada, String bolsa) {
		return carteraLiquidadaJPA.findByFechaCarteraLiquidadaAndBolsa(fechaCarteraLiquidada, bolsa);
	}

}
