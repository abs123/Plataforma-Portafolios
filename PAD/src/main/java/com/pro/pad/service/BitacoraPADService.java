package com.pro.pad.service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import com.pro.pad.vo.BitacoraPADVO;

public interface BitacoraPADService {
	
	public void eliminar (BitacoraPADVO bitacoraPADVO) ;
	
	public List<BitacoraPADVO>obtenerBitacora(Date fecha) ;
	
	public Integer obtenerTotalRegistros(BitacoraPADVO bitacoraPADVO);

	public String obtenerQueryTotalRegistros(BitacoraPADVO bitacoraPADVO);

	public BitacoraPADVO obtenerEstatusCarga(BigInteger idArchivo,Date fecha);
}
