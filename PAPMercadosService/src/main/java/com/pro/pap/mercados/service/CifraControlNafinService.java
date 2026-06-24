package com.pro.pap.mercados.service;

import java.util.Date;

import com.pro.pap.mercados.entity.CifraControlNafin;

public interface CifraControlNafinService {

	public CifraControlNafin save(CifraControlNafin cifraControlNafin);
	
	public void delete4FechaContable(Date fechaContable);
	
	public CifraControlNafin getCifraControlNafin4FechaContable(Date fechaContable);
	
}
