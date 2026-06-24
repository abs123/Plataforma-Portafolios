package com.pro.base.service;

import java.math.BigInteger;
import java.util.List;

import com.pro.base.vo.FuenteDatosVO;

public interface FuenteDatosService {
	
	public void guardar(FuenteDatosVO fuenteDatosVO) ;
	
	public void eliminar(FuenteDatosVO fuenteDatosVO) ;
	
	public FuenteDatosVO obtenerFuenteDatos (BigInteger idFuenteDatos);
	
	public FuenteDatosVO obtenerFuenteDatosxProveedor (String proveedor);
	
	public List<FuenteDatosVO> obtenerListaFuenteDatos();
	
	public List<FuenteDatosVO> obtenerListaFuenteDatosXStatus(Integer status) ;

}
