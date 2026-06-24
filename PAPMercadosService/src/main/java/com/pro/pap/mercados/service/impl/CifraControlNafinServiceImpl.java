package com.pro.pap.mercados.service.impl;

import java.util.Date;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.CifraControlNafinJpa;
import com.pro.pap.mercados.entity.CifraControlNafin;
import com.pro.pap.mercados.service.CifraControlNafinService;

@Service
public class CifraControlNafinServiceImpl implements CifraControlNafinService{

	@Autowired
	CifraControlNafinJpa cifraControlNafinJpa;
	
	@Transactional
	public CifraControlNafin save(CifraControlNafin cifraControlNafin) {
		return cifraControlNafinJpa.save(cifraControlNafin);
	}

	@Transactional
	public void delete4FechaContable(Date fechaContable) {
		cifraControlNafinJpa.deleteByFechaContable(fechaContable);		
	}

	public CifraControlNafin getCifraControlNafin4FechaContable(Date fechaContable) {
		return cifraControlNafinJpa.findByFechaContable(fechaContable);
	}

}
