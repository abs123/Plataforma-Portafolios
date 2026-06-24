package com.pro.pap.mercados.dao.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.FlushModeType;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.CorporativosEmisionDAO;
import com.pro.pap.mercados.dao.CorporativosEmisionJPA;
import com.pro.pap.mercados.entity.CorporativosEmision;

@Repository
public class CorporativosEmisionDAOImpl implements CorporativosEmisionDAO {
	
	public static int BATCH_SIZE = 50;
	private static final Logger LOGGER = LoggerFactory.getLogger(CorporativosEmisionDAOImpl.class);
	
	@Autowired
	CorporativosEmisionJPA corporativosEmisionJPA;
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@Override
	@Transactional
	public void guardar(List<CorporativosEmision> datos) {
		EntityManager em = getEntityManager();
		em.setFlushMode(FlushModeType.COMMIT);

		if(datos != null && datos.size() > 0)
			this.tuncaTabla();
		
		for(int i = 0; i< datos.size(); i++){
			em.persist(datos.get(i));
			
			if (i % BATCH_SIZE == 0 ) {
                em.flush();
                em.clear();
            }		
		}
		em.flush();
        em.clear();
	}

	@Override
	@Transactional
	public void tuncaTabla() {
		getEntityManager().createNativeQuery("TRUNCATE TABLE corporativos_emision").executeUpdate();		
	}

	@Override
	public List<CorporativosEmision> obtenerTodosRegistros() {
		return corporativosEmisionJPA.findAll();
	}	
}
