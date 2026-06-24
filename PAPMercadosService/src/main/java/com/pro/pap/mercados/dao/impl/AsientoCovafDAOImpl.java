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

import com.pro.pap.mercados.dao.AsientoCovafDAO;
import com.pro.pap.mercados.dao.AsientoCovafJPA;
import com.pro.pap.mercados.entity.AsientoBitacora;
import com.pro.pap.mercados.entity.AsientoCovaf;

@Repository
public class AsientoCovafDAOImpl extends BaseDAOImpl<AsientoCovaf>  
implements AsientoCovafDAO  {

    private final static Logger LOGGER = LoggerFactory.getLogger(AsientoBitacoraDAOImpl.class);
	
	public AsientoCovafDAOImpl() {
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

	@SuppressWarnings({ "unchecked" })
	public List<AsientoCovaf> buscarTodos() {
		List<AsientoCovaf> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM AsientoCovaf AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<AsientoCovaf> buscar(Map<String, Object> parametros) {
		List<AsientoCovaf> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM AsientoCovaf AS b WHERE 1 = 1 ");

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
				sb.append("and b.idEstatusAsiento= '" + parametros.get("estatus") + "'");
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
		sb.append("SELECT count(*) FROM AsientoCovaf AS b WHERE 1 = 1 ");

		if(parametros != null){
			if(parametros.containsKey("fecha")){
				sb.append("and REPLACE(CONVERT (char(10), b.fecha, 111), '/', '-') = '" + parametros.get("fecha") + "'");
			}

			if(parametros.containsKey("estatus")){
				sb.append("and b.idEstatusAsiento= '" + parametros.get("estatus") + "'");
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
	public AsientoCovaf buscarByCuenta(String Mayor, 
			String N2,
			String N3,
			String N4,
			String N5,
			String N6) {
		AsientoCovaf 
		asientoCovaf = asientoCovafJPA.findByMayorAndN2AndN3AndN4AndN5AndN6(Mayor, N2, N3, N4, N5, N6);

		return asientoCovaf;
	}

	public void guardar(AsientoCovaf asientoCovaf){
		asientoCovafJPA.save(asientoCovaf);
	}
	public void actualizar(AsientoCovaf asientoCovaf){
		asientoCovafJPA.save(asientoCovaf);
	}

	@Override
	public AsientoBitacora buscarByIdAsiento(Integer idAsientoCovaf) {
		AsientoBitacora asientoBitacora = null;
		StringBuffer sb = new StringBuffer();
		sb.append("FROM AsientoBitacora AS ab ");
		sb.append(" LEFT JOIN FETCH ab.securityUser ");
		sb.append(" WHERE 1 = 1 ");
		sb.append(" AND ab.idAsientoCovaf = ").append(idAsientoCovaf);
		sb.append(" AND ab.idEstatusAsiento = 2");
		sb.append(" ORDER BY ab.fecha DESC ");


		Query query = getEntityManager().createQuery(sb.toString());
		query.setMaxResults(1);
		
		asientoBitacora = (AsientoBitacora)query.getSingleResult();

		return asientoBitacora;
	}
}
