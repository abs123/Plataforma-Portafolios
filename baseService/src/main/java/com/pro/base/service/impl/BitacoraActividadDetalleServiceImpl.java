package com.pro.base.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.BitacoraActividadDetalleDAO;
import com.pro.base.entity.BitacoraActividadDetalle;
import com.pro.base.service.BitacoraActividadDetalleService;

@Service()
public class BitacoraActividadDetalleServiceImpl implements BitacoraActividadDetalleService {

	private static final Logger logger = LoggerFactory.getLogger(BitacoraActividadDetalleServiceImpl.class);

	@Autowired
	private BitacoraActividadDetalleDAO registraLogDao;

	@Transactional
	public boolean saveLog(BitacoraActividadDetalle log) {
		boolean resultado = false; 
		 

		try {
			logger.debug("Registro a persistir : " +log);
			
			registraLogDao.saveLogActivity(log);
			resultado = true; 
			 
		} catch (DataAccessException e) {
			logger.error("Error: saveLog" + e.getMessage());

			e.printStackTrace();
		}
		return resultado; 
	}

}
