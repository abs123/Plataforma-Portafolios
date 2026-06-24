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

import com.pro.pap.mercados.dao.EstatusClasificacionDAO;
import com.pro.pap.mercados.dao.EstatusClasificacionJPA;
import com.pro.pap.mercados.entity.EstatusClasificacion;

@Repository
public class EstatusClasificacionDAOImpl extends BaseDAOImpl<EstatusClasificacion>  
implements EstatusClasificacionDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(EstatusClasificacionDAOImpl.class);
	
	public EstatusClasificacionDAOImpl() {
		super(EstatusClasificacion.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private EstatusClasificacionJPA estatusClasificacionJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<EstatusClasificacion> buscarTodos() {
		List<EstatusClasificacion> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM EstatusClasificacion AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@Override
	public List<EstatusClasificacion> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}
}
