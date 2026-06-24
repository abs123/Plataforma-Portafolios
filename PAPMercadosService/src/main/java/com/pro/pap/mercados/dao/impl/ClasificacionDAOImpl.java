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

import com.pro.pap.mercados.dao.ClasificacionDAO;
import com.pro.pap.mercados.dao.ClasificacionJPA;
import com.pro.pap.mercados.entity.Clasificacion;

@Repository
public class ClasificacionDAOImpl extends BaseDAOImpl<Clasificacion>  
implements ClasificacionDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(ClasificacionDAOImpl.class);
	
	public ClasificacionDAOImpl() {
		super(Clasificacion.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private ClasificacionJPA clasificacionJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<Clasificacion> buscarTodos() {
		List<Clasificacion> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM Clasificacion AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@Override
	public List<Clasificacion> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Clasificacion buscarByClasificacionCovaf(String clasificacionCovaf){
		Clasificacion clasificacion = clasificacionJPA.findByClasificacionCovaf(clasificacionCovaf);
		return clasificacion;
	}
}
