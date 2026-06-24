package com.pro.base.dao.impl;

import java.math.BigInteger;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.FuenteDatosDAO;
import com.pro.base.entity.FuenteDatos;




@Repository
public class FuenteDatosDAOImpl extends BaseDAOImpl <FuenteDatos> implements FuenteDatosDAO {

	public FuenteDatosDAOImpl () {
		super (FuenteDatos.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;


	private static final Logger logger = (Logger) LoggerFactory.getLogger(FuenteDatosDAOImpl.class);


	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	
	
	
	/**
	 * BAJA DE FUENTE DE DATOS
	 */
	@Transactional
	public Boolean eliminarXId(Integer activo, BigInteger idFuenteDatos) {
		try {
			String updateSql = " update fuente_datos set activo = " + activo +" where id_fuente_datos = " + idFuenteDatos; 
			Query query = entityManager.createNativeQuery(updateSql);
			query.executeUpdate();
			return true;
		} catch (Exception e) {
			logger.error(e.toString());
			e.printStackTrace();
			return false; 
		}
		
	}
}

