package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraNafin;

public interface BitacoraNafinService {
	
	public List<Date> getDatesBetween(Date date1, Date date2) throws Exception;

	public List<BitacoraNafin> getListOfBitacoraNafin(List<Date> dates);
	
	public BitacoraNafin saveBitacoraNafin(BitacoraNafin bitacoraNafin);
	
	public void updateBitacoraNafin(BitacoraNafin bitacoraNafin);
	
	public BitacoraNafin getBitacoraNafin4FechaContable(Date fechaContable);
	
	public int getNafinSequence();
	
	public int getFolioFechaNuevo();

	public byte[] getPolizaFile(String date, String file) throws Exception;

}
