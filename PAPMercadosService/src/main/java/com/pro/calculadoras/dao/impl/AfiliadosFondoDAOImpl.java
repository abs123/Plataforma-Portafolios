package com.pro.calculadoras.dao.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.AfiliadosFondoDAO;
import com.pro.calculadoras.dao.AfiliadosFondoJPA;
import com.pro.calculadoras.entity.AfiliadosFondo;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;

@Repository
public class AfiliadosFondoDAOImpl extends BaseDAOImpl<AfiliadosFondo> 
implements AfiliadosFondoDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(AfiliadosFondoDAOImpl.class);
	
//	public AfiliadosFondoDAOImpl(Class<AfiliadosFondo> entityClass) {
//		super(entityClass);
//		// TODO Auto-generated constructor stub
//	}
	
	public AfiliadosFondoDAOImpl() {
		super(AfiliadosFondo.class);
	}
	
	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;
	
	@Override
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}
	
	@Autowired
	private AfiliadosFondoJPA afiliadosFondoJPA;

	@Override
	public List<AfiliadosFondo> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void eliminar(AfiliadosFondo entity) {
		// TODO Auto-generated method stub

	}

	@Override
	public void guardar(AfiliadosFondo afiliadosFondo) {
		LOGGER.trace(" guarda objeto AfiliadosFondo " + afiliadosFondo);
		afiliadosFondoJPA.saveAndFlush(afiliadosFondo);
	}

	@Override
	public List<AfiliadosFondo> buscaByFechaArchivo(Date fechaArchivo) {
		List<AfiliadosFondo> listaAfiliados = afiliadosFondoJPA.findByFechaArchivo(fechaArchivo);
		return listaAfiliados;
	}

	@Override
	public AfiliadosFondo buscaByFechaArrchivoAndFondo(Date fecha, String fondo) {
		AfiliadosFondo resultadoAfiliados = afiliadosFondoJPA.findByFechaArchivoAndFondo(fecha, fondo);
		return resultadoAfiliados;
	}

	
}
