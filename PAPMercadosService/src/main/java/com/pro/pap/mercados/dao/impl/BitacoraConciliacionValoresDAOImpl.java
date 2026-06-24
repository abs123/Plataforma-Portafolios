package com.pro.pap.mercados.dao.impl;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraConciliacionValoresDAO;
import com.pro.pap.mercados.entity.BitacoraConciliacionValores;

@Repository
public class BitacoraConciliacionValoresDAOImpl extends BaseDAOImpl<BitacoraConciliacionValores>  
implements BitacoraConciliacionValoresDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(BitacoraConciliacionValoresDAOImpl.class);

	public BitacoraConciliacionValoresDAOImpl() {
		super(BitacoraConciliacionValores.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<BitacoraConciliacionValores> buscarTodos() {
		List<BitacoraConciliacionValores> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM BitacoraConciliacionValores AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<BitacoraConciliacionValores> buscar(Map<String, Object> parametros) {
		List<BitacoraConciliacionValores> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM BitacoraConciliacionValores AS b WHERE 1 = 1 ");

		Long firstResult = 0L;
		Long itemsPerPage = 10L;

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

	public BitacoraConciliacionValores buscarUnoPorFecha(Date fecha) {
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
		BitacoraConciliacionValores bitacoraConciliacionValores = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM BitacoraConciliacionValores AS b WHERE 1 = 1 ");
		sb.append(" AND fecha = '" + formatoFecha.format(fecha) + "'");
		sb.append(" ORDER BY b.fechaEjeucion DESC");

		Long firstResult = 0L;
		Long itemsPerPage = 1L;

		try{
			Query query = getEntityManager().createQuery(sb.toString());
			query.setFirstResult(firstResult.intValue());
			query.setMaxResults(itemsPerPage.intValue());
			bitacoraConciliacionValores = (BitacoraConciliacionValores) query.getSingleResult();
		}catch(NoResultException e){

		}
		LOGGER.info("termina");

		return bitacoraConciliacionValores;
	}

	@SuppressWarnings("unchecked")
	public List<BitacoraConciliacionValores> buscarPorFecha(Date fecha) {
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
		List<BitacoraConciliacionValores> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM BitacoraConciliacionValores AS b WHERE 1 = 1 ");
		sb.append(" AND fecha = '" + formatoFecha.format(fecha) + "'");
		sb.append(" ORDER BY b.fechaEjeucion DESC");

		Long firstResult = 0L;
		Long itemsPerPage = 1L;

		Query query = getEntityManager().createQuery(sb.toString());
		query.setFirstResult(firstResult.intValue());
		query.setMaxResults(itemsPerPage.intValue());
		lista = query.getResultList();
		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<BitacoraConciliacionValores> buscarPorFechaAndGeneroError(Date fecha, Boolean generoError) {
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
		List<BitacoraConciliacionValores> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM BitacoraConciliacionValores AS b WHERE 1 = 1 ");
		sb.append(" AND fecha = '" + formatoFecha.format(fecha) + "'");
		sb.append(" AND generoError = " + generoError);
		sb.append(" ORDER BY b.fechaEjeucion DESC");

		Long firstResult = 0L;
		Long itemsPerPage = 1L;

		Query query = getEntityManager().createQuery(sb.toString());
		query.setFirstResult(firstResult.intValue());
		query.setMaxResults(itemsPerPage.intValue());
		lista = query.getResultList();
		LOGGER.info("termina");

		return lista;
	}

	public int contar(Map<String, Object> parametros) {
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT count(*) FROM AsientoBitacora b WHERE 1 = 1 ");

		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<BitacoraConciliacionValores> buscarPorFechas(Date fechaInicio, Date fechaFin) {
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
		List<BitacoraConciliacionValores> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT * FROM bitacora_conciliacion_valores AS bc WHERE 1 = 1 ");
		sb.append(" AND bc.fecha_ejecucion = ");
		sb.append(" (select top 1 bcv.fecha_ejecucion FROM bitacora_conciliacion_valores AS bcv WHERE bcv.fecha = bc.fecha ORDER BY fecha_ejecucion desc)");
		sb.append(" AND bc.fecha BETWEEN '" + formatoFecha.format(fechaInicio) + "' AND '" + formatoFecha.format(fechaFin) + "'" );

		sb.append(" ORDER BY bc.fecha DESC");

		Query query = getEntityManager().createNativeQuery(sb.toString(),BitacoraConciliacionValores.class);

		lista = query.getResultList();
		LOGGER.info("termina");

		return lista;
	}

}
