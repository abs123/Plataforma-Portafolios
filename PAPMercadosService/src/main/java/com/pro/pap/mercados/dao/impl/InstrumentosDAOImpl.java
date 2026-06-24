package com.pro.pap.mercados.dao.impl;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.InstrumentosDAO;
import com.pro.pap.mercados.dao.InstrumentosJPA;
import com.pro.pap.mercados.entity.InstrumentoPledIns;

@Repository
public class InstrumentosDAOImpl extends BaseDAOImpl<InstrumentoPledIns> implements InstrumentosDAO {

	public InstrumentosDAOImpl() {
		super(InstrumentoPledIns.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;

	@Override
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@Autowired
	private InstrumentosJPA instrumentosJPA;

	@Override
	public void guardar(InstrumentoPledIns instrumentoPledge) {
		
		instrumentosJPA.save(instrumentoPledge);
	}
	@Override
	public void eliminar(InstrumentoPledIns instrumentoPledge){
		instrumentosJPA.delete(instrumentoPledge);
	}

	@Override
	public List<InstrumentoPledIns> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

}
