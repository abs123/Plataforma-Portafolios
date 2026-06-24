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

import com.pro.pap.mercados.dao.ClasificacionPolizasDAO;
import com.pro.pap.mercados.dao.ClasificacionPolizasJPA;
import com.pro.pap.mercados.entity.ClasificacionPolizas;

@Repository
public class ClasificacionPolizasDAOImpl extends BaseDAOImpl<ClasificacionPolizas>  
implements ClasificacionPolizasDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(ClasificacionPolizasDAOImpl.class);
	
	public ClasificacionPolizasDAOImpl() {
		super(ClasificacionPolizas.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private ClasificacionPolizasJPA clasificacionPolizasJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<ClasificacionPolizas> buscarTodos() {
		List<ClasificacionPolizas> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM ClasificacionPolizas AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<ClasificacionPolizas> buscar(Map<String, Object> parametros) {
		List<ClasificacionPolizas> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM ClasificacionPolizas AS b WHERE 1 = 1 ");

		Long firstResult = 0L;
		Long itemsPerPage = 10L;
		Long pageNumber = 1L;
		if(parametros != null){
			if(parametros.containsKey("itemsPerPage")){
				itemsPerPage = (Long)parametros.get("itemsPerPage");
				LOGGER.info("itemsPerPage"+itemsPerPage);
			}
			if(parametros.containsKey("pageNumber")){
				pageNumber = (Long)parametros.get("pageNumber");
				LOGGER.info("pageNumber"+pageNumber);
			}
			firstResult = (pageNumber-1)*itemsPerPage;

			if(parametros.containsKey("fecha")){
				sb.append("and REPLACE(CONVERT (char(10), b.fecha, 111), '/', '-') = '" + parametros.get("fecha") + "'");
			}

			if(parametros.containsKey("tipoEvento")){
				sb.append("and b.tipoEvento= '" + parametros.get("tipoEvento") + "'");
			}

			if(parametros.containsKey("usuario")){
				sb.append("and b.usuario = '" + parametros.get("usuario") + "'" );
			}

		}
		LOGGER.info("firstResult"+firstResult);
		LOGGER.info("itemsPerPage"+itemsPerPage);
		sb.append(" ORDER BY b.fecha DESC");
		Query query = getEntityManager().createQuery(sb.toString());
		query.setFirstResult(firstResult.intValue());
		query.setMaxResults(itemsPerPage.intValue());
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	public int contar(Map<String, Object> parametros) {
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT count(*) FROM ClasificacionPolizas b WHERE 1 = 1 ");

		if(parametros != null){
			if(parametros.containsKey("fecha")){
				sb.append("and REPLACE(CONVERT (char(10), b.fecha, 111), '/', '-') = '" + parametros.get("fecha") + "'");
			}

			if(parametros.containsKey("tipoEvento")){
				sb.append("and b.tipoEvento= '" + parametros.get("tipoEvento") + "'");
			}

			if(parametros.containsKey("usuario")){
				sb.append("and b.usuario = '" + parametros.get("usuario") + "'");
			}

		}
		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
	}

	@Override
	public ClasificacionPolizas busacarByClasificacionCovaf(String clasificacionCofav) {
		ClasificacionPolizas 
		clasificacionPolizas = clasificacionPolizasJPA.findByClasificacionCovaf(clasificacionCofav);

		return clasificacionPolizas;
	}
	
	@Override
	public ClasificacionPolizas buscarByConsecutivo(String consecutivo) {
		ClasificacionPolizas clasificacionPolizas = clasificacionPolizasJPA.findByConsecutivo(consecutivo);
		return clasificacionPolizas;
	}
	
	public void guardar(ClasificacionPolizas clasificacionPolizas){
		clasificacionPolizasJPA.save(clasificacionPolizas);
	}

}
