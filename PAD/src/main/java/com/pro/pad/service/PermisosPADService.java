package com.pro.pad.service;

import java.math.BigInteger;
import java.util.List;

import com.pro.pad.vo.PermisosPadVO;

public interface PermisosPADService {
	
	public List<PermisosPadVO>obtenerUsuarioPermisos() ;
	
	public void guardar(PermisosPadVO permisosPadVO) ;
	
	public void eliminar (PermisosPadVO permisosPadVO) ;
	
	public List<PermisosPadVO>obtenerArchivosUsuarioPermisos(String userName) ;
	
	public PermisosPadVO buscar(String userName, Integer idPermiso, BigInteger idArchivo);

}
