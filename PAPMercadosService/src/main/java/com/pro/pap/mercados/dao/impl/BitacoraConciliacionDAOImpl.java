package com.pro.pap.mercados.dao.impl;


import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraConciliacionDAO;
import com.pro.pap.mercados.entity.BitacoraConciliacion;
import com.pro.pap.mercados.entity.PortafolioMovimiento;


@Repository
public class BitacoraConciliacionDAOImpl extends BaseDAOImpl<BitacoraConciliacion>  
implements BitacoraConciliacionDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(BitacoraConciliacionDAOImpl.class);

	public BitacoraConciliacionDAOImpl() {
		super(BitacoraConciliacion.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}
	
	public List<BitacoraConciliacion> obtenerListaConciliacion(Date fechaConciliacion) {
		LOGGER.info("Llego dao: " + fechaConciliacion );
		List<BitacoraConciliacion> listaConciliacion = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select id, fechaConciliacion, fechaAprobacion, diferencial, username, descripcion, clave_portafolio   ");
			sq.append(" from bitacoraConciliacion where status='AUTH' and fechaConciliacion = ?  order by fechaConciliacion desc ");

			

			LOGGER.info("query obtener datos conciliacion:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaConciliacion);

			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaConciliacion = new ArrayList<BitacoraConciliacion>();
				for (Object[] obj : temp) {

					BitacoraConciliacion resultado = new BitacoraConciliacion();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setFechaConciliacion(obj[1] != null ? (Date) obj[1] : null);
					resultado.setFechaAprobacion(obj[2] != null ? (Date) obj[2] : null);
					resultado.setDiferencial(obj[3] != null ? ((Number) obj[3]).doubleValue() : 0D);
					resultado.setUsername(obj[4] != null ? (String) obj[4] : null);
					resultado.setDescripcion(obj[5] != null ? ((String) obj[5]) : null);
					resultado.setClavePortafolio(obj[6] != null ? ((String) obj[6]) : null);
					listaConciliacion.add(resultado);
				}
			}

		} catch (Exception e) {

		}

		return listaConciliacion;

	}
	
	
	public List<BitacoraConciliacion> obtenerListaConciliacionFA(Date fechaAprobacion) {
		LOGGER.info("Llego dao: " + fechaAprobacion );
		List<BitacoraConciliacion> listaConciliacion = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select id, fechaConciliacion, fechaAprobacion, diferencial, username, descripcion, clave_portafolio   ");
			sq.append(" from bitacoraConciliacion where status='AUTH' and fechaAprobacion = ?  order by fechaConciliacion desc ");

			

			LOGGER.info("query obtener datos conciliacion:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaAprobacion);

			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaConciliacion = new ArrayList<BitacoraConciliacion>();
				for (Object[] obj : temp) {

					BitacoraConciliacion resultado = new BitacoraConciliacion();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setFechaConciliacion(obj[1] != null ? (Date) obj[1] : null);
					resultado.setFechaAprobacion(obj[2] != null ? (Date) obj[2] : null);
					resultado.setDiferencial(obj[3] != null ? ((Number) obj[3]).doubleValue() : 0D);
					resultado.setUsername(obj[4] != null ? (String) obj[4] : null);
					resultado.setDescripcion(obj[5] != null ? ((String) obj[5]) : null);
					resultado.setClavePortafolio(obj[6] != null ? ((String) obj[6]) : null);
					listaConciliacion.add(resultado);
				}
			}

		} catch (Exception e) {

		}

		return listaConciliacion;

	}
	
	
	

	

}
