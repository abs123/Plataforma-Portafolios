package com.pro.pap.mercados.dao.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.TipoCambioDAO;
import com.pro.pap.mercados.dao.TipoCambioJPA;
import com.pro.pap.mercados.entity.TipoCambio;

@Repository
public class TipoCambioDAOImpl extends BaseDAOImpl<TipoCambio>  
implements TipoCambioDAO  {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(TipoCambioDAOImpl.class);
	
	public TipoCambioDAOImpl() {
		super(TipoCambio.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	@Autowired
	private TipoCambioJPA tipoCambioJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@Override
	public List<TipoCambio> buscar(Map<String, Object> parametros) {

		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {

		return 0;
	}
	
	@Override
	public void guardar(TipoCambio tipoCambio) {
		LOGGER.trace(" guarda objeto tipoCambio " + tipoCambio);
		tipoCambioJPA.save(tipoCambio);
		return;
	}

	@Override
	public List<TipoCambio> buscarByFechaTipoCambio(Date fechaTipoCambio) {
		
		List<TipoCambio> listaTipoCambio = tipoCambioJPA.findByFechaTipoCambio(fechaTipoCambio);
		
		return listaTipoCambio;
	}
	
	@Override
	public TipoCambio buscarByFechaTipoCambioAndMoneda(Date fechaTipoCambio, String divisa) {
		TipoCambio resultadoTipoCambio = tipoCambioJPA.findTop1ByFechaTipoCambioAndMonedaOrderByFechaDesc(fechaTipoCambio, divisa);		
		return resultadoTipoCambio;
	}
}
