package com.pro.pad.daoimpl;



import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;

import com.pro.pad.dao.EstatusDAO;
import com.pro.pad.dao.EstatusJPA;
import com.pro.pad.entity.Estatus;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;



public class EstatusDAOImpl extends BaseDAOImpl<Estatus> implements EstatusDAO  {
	
	public EstatusDAOImpl  () {
		super (Estatus.class);
	}
	
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	@Autowired
	private EstatusJPA estatusJPA;
	
	public void guardar(Estatus registro) {
		if(registro != null) {
			estatusJPA.save(registro);
		}
	}
	
	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}
}
