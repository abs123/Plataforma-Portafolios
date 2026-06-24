package com.pro.pad.service;

import java.util.List;

import com.pro.pad.vo.PeriodicidadVO;

public interface PeriodicidadService {
	public void guardar(PeriodicidadVO periodicidadVO) ;

	public void eliminar(PeriodicidadVO periodicidadVO) ;
	
	public List<PeriodicidadVO> obtenerPeriodicidad() ;

}
