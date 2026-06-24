package com.pro.pap.mercados.dao.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraDAO;
import com.pro.pap.mercados.entity.Bitacora;

@Repository
public class BitacoraDAOImpl extends BaseDAOImpl<Bitacora>  
implements BitacoraDAO  {

    private final static Logger LOGGER = LoggerFactory.getLogger(BitacoraDAOImpl.class);
	
	public BitacoraDAOImpl() {
		super(Bitacora.class);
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
	public List<Bitacora> buscarTodos() {
		List<Bitacora> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM Bitacora AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}
	@SuppressWarnings({ "unchecked" })
	public List<Bitacora> getEventos() {
		List<Bitacora> lista = null;
		List<String> listaString = null;
		Query query = getEntityManager().createQuery("SELECT distinct su.tipoEvento as tipoEvento FROM Bitacora AS su ORDER BY tipoEvento ASC");
		listaString = query.getResultList();
		if(listaString != null && listaString.size()>0){
			lista = new ArrayList<Bitacora>();
			for(String tipoEvento : listaString){
				Bitacora bitacora = new Bitacora();
				bitacora.setTipoEvento(tipoEvento);
				lista.add(bitacora);
			}
		}
		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<Bitacora> buscar(Map<String, Object> parametros) {
		List<Bitacora> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM Bitacora AS b WHERE 1 = 1 ");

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
		sb.append("SELECT count(*) FROM Bitacora b WHERE 1 = 1 ");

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

}
