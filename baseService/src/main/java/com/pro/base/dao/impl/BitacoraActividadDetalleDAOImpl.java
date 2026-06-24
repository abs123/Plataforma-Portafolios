package com.pro.base.dao.impl;

import java.util.ConcurrentModificationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.BitacoraActividadDetalleDAO;
import com.pro.base.dao.BitacoraActividadDetalleJPA;
import com.pro.base.entity.BitacoraActividadDetalle;

@Repository
public class BitacoraActividadDetalleDAOImpl  implements BitacoraActividadDetalleDAO{
	
	private static final Logger logger = LoggerFactory.getLogger(BitacoraActividadDetalleDAOImpl.class);
	
	@Autowired
	BitacoraActividadDetalleJPA registraLogJPA;

	 

	@Transactional
	public void saveLogActivity(BitacoraActividadDetalle registraLog) {
	 try {
		 
		registraLogJPA.save(registraLog);
		 
		
	 }catch(ConcurrentModificationException  e) {
			logger.error("Error:  " + e.getMessage());
			e.printStackTrace();
}  
		
	}

}
