package com.pro.pap.mercados.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.BitacoraConciliacionBancariaDAO;
import com.pro.pap.mercados.dao.BitacoraConciliacionBancariaJPA;
import com.pro.pap.mercados.dao.util.SqlUtils;
import com.pro.pap.mercados.entity.BitacoraConciliacionBancaria;

@Repository
public class BitacoraConciliacionBancariaDaoimpl implements BitacoraConciliacionBancariaDAO {
	
	@Autowired
	private BitacoraConciliacionBancariaJPA bitacoraConciliacionBancariaJPA;
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	 
	
	
	@Override
	public BitacoraConciliacionBancaria guardar(BitacoraConciliacionBancaria bitacoraConciliacionBancaria) {
		
		return bitacoraConciliacionBancariaJPA.saveAndFlush(bitacoraConciliacionBancaria);
		
	}
	
	
	@Override
	public Map<String, Object> getByRango(Map<String, Object> filtro) {

		Map<String, Object> resultado = new HashMap<String, Object>();

		StringBuilder sb = new StringBuilder();
		
		

		sb.append("select * from bitacora_conciliacion_bancaria  ").append(SqlUtils.filtro(filtro));
		
		 

		Query query = entityManager.createNativeQuery(sb.toString());
		
		

		@SuppressWarnings("unchecked")
		List<Object[]> reslista =  query.getResultList();
		List<BitacoraConciliacionBancaria> lista = null;
        if(reslista!=null) {
        	lista = new ArrayList<BitacoraConciliacionBancaria>();
        	for (Object[] object : reslista) {
        		BitacoraConciliacionBancaria bitacoraConciliacionBancaria = new BitacoraConciliacionBancaria();
        		
        		bitacoraConciliacionBancaria.setFechaArchivo(object[0]!=null?(Date)object[0]:null);
        		bitacoraConciliacionBancaria.setFechaModificacion(object[1]!=null?(Date)object[1]:null);
        		bitacoraConciliacionBancaria.setEstatus(object[2]!=null?(boolean)object[2]:null);
        		bitacoraConciliacionBancaria.setConciliacionBancaria(object[3]!=null?(String)object[3]:null);
        		bitacoraConciliacionBancaria.setDocumentosBa(object[4]!=null?(String)object[4]:null);
        		bitacoraConciliacionBancaria.setUsuarioModifica(object[5]!=null?(String)object[5]:null);
        		
        		lista.add(bitacoraConciliacionBancaria);
    			
    		}
        }
		
		
		
		
		filtro.put("filtrar", false);
		
		resultado.put("paginas", SqlUtils.calcularPaginas(getCount("select count(*) from bitacora_conciliacion_bancaria "+SqlUtils.filtro(filtro)), filtro.containsValue("rows")?(Integer)filtro.get("rows"):10));
		//resultado.put("totalFilas", getCount(sb.toString()));
	  
		
//		Gson gson = new Gson(); 
		/*Type  founderListType = new TypeToken<ArrayList<BitacoraConciliacionBancaria>>(){}.getType();
		
		String f  =  gson.toJson(lista,founderListType);*/
		
		 
       
		resultado.put("lista",lista);

		return resultado;

	}
	
	private Integer getCount(String q) {
		
		Query query = entityManager.createNativeQuery(q);
		Integer cantidad = (Integer) query.getSingleResult();
		return cantidad;
		
	}
	
	
	@Override
	public BitacoraConciliacionBancaria getById(Date date) {
		return bitacoraConciliacionBancariaJPA.findOne(date);
	}

}
