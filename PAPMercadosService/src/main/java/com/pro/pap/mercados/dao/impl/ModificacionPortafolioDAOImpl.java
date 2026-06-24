/**
 * 
 */
package com.pro.pap.mercados.dao.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.ModificacionPortafolioDAO;
import com.pro.pap.mercados.dao.ModificacionPortafolioJpa;
import com.pro.pap.mercados.entity.ModificacionPortafolio;


@Repository
public class ModificacionPortafolioDAOImpl extends BaseDAOImpl<ModificacionPortafolio> implements ModificacionPortafolioDAO {
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	@Autowired
	ModificacionPortafolioJpa modificacionPortafolioJpa;	
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	@Override
	public ModificacionPortafolio getModificacionPortafolioById(Long idModificacion) {
		return modificacionPortafolioJpa.findByIdModificacion(idModificacion);
	}
	@Override
	public List<ModificacionPortafolio> getModificacionPortafolioByFechaOperacionAndUsuario(Date fechaOperacion,
			String usuario) {
		return modificacionPortafolioJpa.getModificacionPortafolioByFechaOperacionAndUsuario(fechaOperacion, usuario);
	}
	
	@Override
	public ModificacionPortafolio save(ModificacionPortafolio movimiento){
		
		return modificacionPortafolioJpa.save(movimiento);
	}
	
	@Override
	public void update(ModificacionPortafolio movimiento){
		modificacionPortafolioJpa.updatePortafolio(movimiento.getFechaModificacion(), movimiento.getMonto(), 
				movimiento.getPrecioLimpio(), movimiento.getUsuarioModificacion(), movimiento.getIdModificacion());
	}
	
	public ModificacionPortafolioDAOImpl() {
		super(ModificacionPortafolio.class);
	}

	public List<ModificacionPortafolio> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return null;
	}
}
