package com.pro.pap.mercados.dao;

import java.util.Date;

import com.pro.pap.mercados.entity.BitacoraNafin;

public interface BitacoraNafinDao extends BaseDAO<BitacoraNafin>{

	public BitacoraNafin getBitacoraNafinByDate(Date date);
	
	public BitacoraNafin saveBitacoraNafin(BitacoraNafin bitacoraNafin);
	
	public int getNafinSequence();
	
	public int getFolioFechaNuevo();
	
}
