package com.pro.pap.mercados.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.BitacoraNafinValidarCuentasDao;

import com.pro.pap.mercados.service.BitacoraNafinValidarCuentasService;


@Service
public class BitacoraNafinValidarCuentasServiceImpl implements BitacoraNafinValidarCuentasService{
	
	
	@Autowired
	BitacoraNafinValidarCuentasDao bitacoraNafinValidarCuentasDao;
	
	public String getFechaUltimaValidar() {
		return bitacoraNafinValidarCuentasDao.getFechaUltimaValidar();
	}
	
}
