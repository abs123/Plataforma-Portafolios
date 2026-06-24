package com.pro.pap.mercados.dao.impl;


import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.AsientoCovafJPA;
import com.pro.pap.mercados.dao.ConciliacionCarteraDAO;
import com.pro.pap.mercados.entity.AsientoCovaf;

@Repository
public class ConciliacionCarteraDAOImpl extends BaseDAOImpl<AsientoCovaf>  
implements  ConciliacionCarteraDAO  {

    private final static Logger LOGGER = LoggerFactory.getLogger(AsientoBitacoraDAOImpl.class);
	
	public ConciliacionCarteraDAOImpl() {
		super(AsientoCovaf.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private AsientoCovafJPA asientoCovafJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@Override
	public List<AsientoCovaf> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}




}
