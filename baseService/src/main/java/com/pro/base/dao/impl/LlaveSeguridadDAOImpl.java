package com.pro.base.dao.impl;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.LlaveSeguridadDAO;
import com.pro.base.dao.LlavesSeguridadJPA;
import com.pro.base.entity.LlaveSeguridad;


@Qualifier("llaveSeguridadDAO")
@Repository

public class LlaveSeguridadDAOImpl implements LlaveSeguridadDAO {
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	private final static Logger LOGGER = LoggerFactory.getLogger(LlaveSeguridadDAO.class);

	@Autowired
	LlavesSeguridadJPA llavesSeguridadJPA;

	@Override
	public List<LlaveSeguridad> getLLaves() {
		
		return llavesSeguridadJPA.findAll();
	}	
	
	@Override
	public LlaveSeguridad getLLavesLlave(String llave) {
		
		return llavesSeguridadJPA.findByLlave(llave);
	}	
	
	
	@Override
	public void insertaLlave(LlaveSeguridad llaveSeguridad) {
		llavesSeguridadJPA.save(llaveSeguridad);
	}

	public void eliminarLLaves(Integer id) {
		llavesSeguridadJPA.delete(id);
		
	}	
	

}
