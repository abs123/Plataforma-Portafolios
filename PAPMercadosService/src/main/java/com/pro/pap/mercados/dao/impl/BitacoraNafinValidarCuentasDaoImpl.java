package com.pro.pap.mercados.dao.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraNafinValidarCuentasDao;
import com.pro.pap.mercados.entity.BitacoraNafin;

@Repository
public class BitacoraNafinValidarCuentasDaoImpl extends BaseDAOImpl<BitacoraNafin> implements BitacoraNafinValidarCuentasDao{
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	

	public BitacoraNafinValidarCuentasDaoImpl() {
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


	public String getFechaUltimaValidar(){
		String sql = "select max(dateFile) from bitacora_nafin";
		Query query = getEntityManager().createNativeQuery(sql);
		
		String  fecha =( (Date) query.getSingleResult()).toString();

		return fecha;
	}

	
	

}
