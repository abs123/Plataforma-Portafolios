package com.pro.base.dao;

import org.springframework.stereotype.Repository;

import com.pro.base.entity.BitacoraActividadDetalle;
@Repository
public interface BitacoraActividadDetalleDAO {
		
	 public void saveLogActivity(BitacoraActividadDetalle registraLog);

}
