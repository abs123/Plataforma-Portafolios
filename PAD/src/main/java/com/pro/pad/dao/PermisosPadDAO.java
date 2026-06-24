/**
 * 
 */
package com.pro.pad.dao;

import java.util.List;

import com.pro.pad.entity.PermisosPad;

/**
 * @author IEMARB01
 *
 */
public interface PermisosPadDAO {
	
	public List<PermisosPad> obtenerUsuarioPermisos(Integer estatus) ;
	
	public List<PermisosPad> obtenerArchivosUsuarioPermisos(String userName) ;

}
