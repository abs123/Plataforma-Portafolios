package com.pro.pap.mercados.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.Fanvit1RiesgosOperativosDAO;
import com.pro.pap.mercados.dao.Fanvit1RiesgosOperativosJPA;
import com.pro.pap.mercados.entity.Fanvit1RiesgosOperativos;

@Repository
public class Fanvit1RiesgosOperativosDaoImpl implements Fanvit1RiesgosOperativosDAO {
	
	@Autowired
	private Fanvit1RiesgosOperativosJPA fanvit1RiesgosOperativosJPA;
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	public EntityManager getEntityManager() {
		return this.entityManager;
	}
	
	@Override
	public Fanvit1RiesgosOperativos guardar(Fanvit1RiesgosOperativos fanvit1RiesgosOperativos){
		return fanvit1RiesgosOperativosJPA.save(fanvit1RiesgosOperativos);
	}
	
	@Override
    public List<Fanvit1RiesgosOperativos> getByRangoFecha(String fecha1,String fecha2){
    	return fanvit1RiesgosOperativosJPA.getByRangoFecha(fecha1,fecha2);
    }
	
	@Override
	public List<Fanvit1RiesgosOperativos> buscar(Map<String, Object> parametros) {
		
		Long firstResult = 0L;
		Long itemsPerPage = 0L;
		Long pageNumber = 0L;
		List<Fanvit1RiesgosOperativos> listaFanvit1RiesgosOperativos = null ;
		StringBuilder sb = new StringBuilder();
		sb.append(" \n SELECT ");
		sb.append(" \n  * from  fanvit1_riesgos_operativos as t ");
		sb.append(" \n WHERE 1 = 1 ");

		if(parametros != null){
			if(parametros.containsKey("itemsPerPage")){
				itemsPerPage = (Long)parametros.get("itemsPerPage");
			}
			if(parametros.containsKey("pageNumber")){
				pageNumber = (Long)parametros.get("pageNumber");
			}
			firstResult = (pageNumber-1)*itemsPerPage;
			sb.append(this.getWhere(parametros));
		}
		sb.append(" ORDER BY t.fecha DESC ");
		
		Query query = this.getEntityManager().createNativeQuery(sb.toString());		
		
		query.setFirstResult(firstResult.intValue());
		if(itemsPerPage > 0)
			query.setMaxResults(itemsPerPage.intValue());

		@SuppressWarnings("unchecked")
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			listaFanvit1RiesgosOperativos = new ArrayList<Fanvit1RiesgosOperativos>();
			for(Object[] obj:temp){
				Fanvit1RiesgosOperativos fanvit1RiesgosOperativos = new Fanvit1RiesgosOperativos();
				
				fanvit1RiesgosOperativos.setIdFanvit1RiesgosOperativos(obj[0]!=null?(Integer)obj[0]:null);
				fanvit1RiesgosOperativos.setFecha(obj[1]!=null?(Date)obj[1]:null);
				fanvit1RiesgosOperativos.setTipo(obj[2]!=null?(String)obj[2]:"");
				fanvit1RiesgosOperativos.setEvento(obj[3]!=null?(String)obj[3]:"");
				fanvit1RiesgosOperativos.setCausa(obj[4]!=null?(String)obj[4]:"");
				fanvit1RiesgosOperativos.setOrigen(obj[5]!=null?(String)obj[5]:"");
				fanvit1RiesgosOperativos.setNdpdo(obj[6]!=null?(String)obj[6]:"");
				fanvit1RiesgosOperativos.setGravedad(obj[7]!=null?(String)obj[7]:"");
				fanvit1RiesgosOperativos.setRefman(obj[8]!=null?(String)obj[8]:"");
				fanvit1RiesgosOperativos.setMitigantes(obj[9]!=null?(String)obj[9]:"");
				fanvit1RiesgosOperativos.setControles(obj[10]!=null?(String)obj[10]:"");
				fanvit1RiesgosOperativos.setSolucion(obj[11]!=null?(String)obj[11]:"");;
				fanvit1RiesgosOperativos.setResponsables(obj[12]!=null?(String)obj[12]:"");
				fanvit1RiesgosOperativos.setConsecuencias(obj[13]!=null?(String)obj[13]:"");
				fanvit1RiesgosOperativos.setCosto(obj[14]!=null?(String)obj[14]:"");
				fanvit1RiesgosOperativos.setPdmnf(obj[15]!=null?(String)obj[15]:"");
				fanvit1RiesgosOperativos.setRiesrep(obj[16]!=null?(String)obj[16]:"");
				
				listaFanvit1RiesgosOperativos.add(fanvit1RiesgosOperativos);
			}
		}

		
		return listaFanvit1RiesgosOperativos;
		
	}
	
	@Override
	public int contar(Map<String, Object> parametros) {

		StringBuffer sb = new StringBuffer();

		sb.append(" SELECT count(*) ");
		sb.append(" \n FROM fanvit1_riesgos_operativos AS t");
		sb.append(" \n WHERE 1 = 1  ");

		if(parametros != null){
			sb.append(this.getWhere(parametros));
		}

		Query query = getEntityManager().createNativeQuery(sb.toString());

		Integer lresultado = (Integer)query.getSingleResult();

		return lresultado.intValue();
	}
	
	
	
	private String getWhere(Map<String, Object> parametros){

		StringBuilder sb = new StringBuilder();
		if(parametros != null){

			sb.append(parametros.containsKey("fecha") ? "\n AND t.fecha = '" + parametros.get("fecha") + "'" : "");
			
			
		}

		return sb.toString();
	}

}
