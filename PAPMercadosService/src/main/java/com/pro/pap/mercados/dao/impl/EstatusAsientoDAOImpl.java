package com.pro.pap.mercados.dao.impl;


import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.EstatusAsientoDAO;
import com.pro.pap.mercados.dao.EstatusAsientoJPA;
import com.pro.pap.mercados.entity.EstatusAsiento;

@Repository
public class EstatusAsientoDAOImpl extends BaseDAOImpl<EstatusAsiento>  
implements EstatusAsientoDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(EstatusAsientoDAOImpl.class);
	
	public EstatusAsientoDAOImpl() {
		super(EstatusAsiento.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private EstatusAsientoJPA estatusAsientoJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<EstatusAsiento> buscarTodos() {
		List<EstatusAsiento> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM EstatusAsiento AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@Override
	public List<EstatusAsiento> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}
}
