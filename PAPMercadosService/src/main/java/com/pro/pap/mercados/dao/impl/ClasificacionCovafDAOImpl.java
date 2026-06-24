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

import com.pro.pap.mercados.dao.ClasificacionCovafDAO;
import com.pro.pap.mercados.dao.ClasificacionCovafJPA;
import com.pro.pap.mercados.entity.ClasificacionBitacora;
import com.pro.pap.mercados.entity.ClasificacionCovaf;

@Repository
public class ClasificacionCovafDAOImpl extends BaseDAOImpl<ClasificacionCovaf>  
implements ClasificacionCovafDAO  {

    private final static Logger LOGGER = LoggerFactory.getLogger(ClasificacionCovafDAOImpl.class);
	
	public ClasificacionCovafDAOImpl() {
		super(ClasificacionCovaf.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private ClasificacionCovafJPA asientoCovafJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<ClasificacionCovaf> buscarTodos() {
		List<ClasificacionCovaf> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM ClasificacionCovaf AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<ClasificacionCovaf> buscar(Map<String, Object> parametros) {
		List<ClasificacionCovaf> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append(" SELECT b FROM ClasificacionCovaf AS b WHERE 1 = 1 ");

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

			if(parametros.containsKey("estatus")){
				sb.append("and b.idEstatusClasificacion= '" + parametros.get("estatus") + "'");
			}

			if(parametros.containsKey("usuario")){
				sb.append("and b.idUsuario = '" + parametros.get("usuario") + "'" );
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
		sb.append("SELECT count(*) FROM ClasificacionCovaf AS b WHERE 1 = 1 ");

		if(parametros != null){
			if(parametros.containsKey("fecha")){
				sb.append("and REPLACE(CONVERT (char(10), b.fecha, 111), '/', '-') = '" + parametros.get("fecha") + "'");
			}

			if(parametros.containsKey("estatus")){
				sb.append("and b.idEstatusClasificacion= '" + parametros.get("estatus") + "'");
			}

			if(parametros.containsKey("usuario")){
				sb.append("and b.idUsuario = '" + parametros.get("usuario") + "'");
			}

		}
		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
	}

	@Override
	public ClasificacionCovaf busacarByClasificacionCovaf(String clasificacionCovaf) {
		ClasificacionCovaf 
		asientoCovaf = asientoCovafJPA.findByClasificacionCovaf(clasificacionCovaf);

		return asientoCovaf;
	}
	
	@Override
	public ClasificacionCovaf buscarByConsecutivo(String consecutivo) {
		ClasificacionCovaf asientoCovaf = asientoCovafJPA.findByConsecutivo(consecutivo);
		return asientoCovaf;
	}

	public void guardar(ClasificacionCovaf asientoCovaf){
		asientoCovafJPA.save(asientoCovaf);
	}

	@Override
	public ClasificacionCovaf busacarByIdClasificacionCovaf(Integer idClasificacionCovaf) {

		ClasificacionCovaf clasificacionCovaf = null;
		StringBuffer sb = new StringBuffer();
		sb.append("FROM ClasificacionCovaf AS cc   ");
		sb.append(" LEFT JOIN FETCH cc.clasificacionDescInfonavit ");
		sb.append(" LEFT JOIN FETCH cc.securityUser ");
		sb.append(" WHERE 1 = 1 ");
		sb.append(" AND cc.idClasificacionCovaf = ").append(idClasificacionCovaf);
		sb.append(" ORDER BY cc.fecha DESC ");

		Query query = getEntityManager().createQuery(sb.toString());
		
		clasificacionCovaf = (ClasificacionCovaf)query.getSingleResult();
		
		return clasificacionCovaf;
	}

	@Override
	public ClasificacionBitacora buscarClasificacionBitacoraByIdClasificacion(Integer idClasificacionCovaf) {
		ClasificacionBitacora clasificacionBitacora = null;
		StringBuffer sb = new StringBuffer();
		sb.append("FROM ClasificacionBitacora AS cb WHERE 1 = 1 ");
		sb.append(" AND cb.idClasificacionCovaf = ").append(idClasificacionCovaf);
		sb.append(" ORDER BY cb.fecha DESC ");


		Query query = getEntityManager().createQuery(sb.toString());
		query.setMaxResults(1);
		
		clasificacionBitacora = (ClasificacionBitacora)query.getSingleResult();

		return clasificacionBitacora;
	}
}
