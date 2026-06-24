package com.pro.pad.service;

import java.util.List;

import com.pro.pad.vo.ProveedoresVO;

public interface ProveedoresService {
	
	public void guardar(ProveedoresVO proveedoresVO) ;
	
	public void eliminar(ProveedoresVO proveedoresVO) ;
	
	public List<ProveedoresVO> obtenerProveedores ();

}
