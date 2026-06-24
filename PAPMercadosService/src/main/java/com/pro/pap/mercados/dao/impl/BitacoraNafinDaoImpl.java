package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraNafinDao;
import com.pro.pap.mercados.dao.BitacoraNafinJpa;
import com.pro.pap.mercados.entity.BitacoraNafin;

@Repository
public class BitacoraNafinDaoImpl extends BaseDAOImpl<BitacoraNafin> implements BitacoraNafinDao{
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	@Autowired
	BitacoraNafinJpa bitacoraNafinJpa;

	public BitacoraNafinDaoImpl() {
		super(BitacoraNafin.class);
	}

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	public List<BitacoraNafin> buscar(Map<String, Object> parametros) {
		return null;
	}

	public int contar(Map<String, Object> parametros) {
		return 0;
	}
	
	public int getNafinSequence(){
		String sql = "select next value for nafin_sequence";
		Query query = getEntityManager().createNativeQuery(sql);
		BigInteger seq = (BigInteger) query.getSingleResult();
		return seq.intValue();
	}
	

	public int getFolioFechaNuevo(){
		String sql = "select  isnull(max(foliofecha),0) + 1 from bitacora_nafin where dateFile=(select max(dateFile) from bitacora_nafin)";
		Query query = getEntityManager().createNativeQuery(sql);
		
		int  folio = (int) query.getSingleResult();

		return folio;
	}

	public BitacoraNafin getBitacoraNafinByDate(Date date) {
		return bitacoraNafinJpa.findByDateFile(date);
	}
	
	public BitacoraNafin saveBitacoraNafin(BitacoraNafin bitacoraNafin) {
		return bitacoraNafinJpa.save(bitacoraNafin);
	}

}
