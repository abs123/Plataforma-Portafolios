package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.Conciliacion;

public interface ConciliacionService {

	public Long getIdConciliacion(Date fecha, String clavePortafolio);

	public String saveConciliacion(String username, Date fecha, List<Conciliacion> listConciliacion, String status, String clavePortafolio);

	public void addTotales(List<Conciliacion> lista);
	
	public String getNaturalezaCuentaOperacion(int ordenGrupo);

}
