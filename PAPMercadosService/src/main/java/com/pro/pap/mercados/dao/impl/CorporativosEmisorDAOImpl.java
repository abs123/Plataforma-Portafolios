package com.pro.pap.mercados.dao.impl;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.FlushModeType;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.CorporativosEmisorDAO;
import com.pro.pap.mercados.dao.CorporativosEmisorJPA;
import com.pro.pap.mercados.entity.CorporativosEmisor;


@Repository
public class CorporativosEmisorDAOImpl implements CorporativosEmisorDAO {
	
	public static int BATCH_SIZE = 30;
	
	@Autowired
	private CorporativosEmisorJPA corporativosEmisorJPA;
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}
	
	@Override
	@Transactional
	public void tuncaTabla() {
		getEntityManager().createNativeQuery("TRUNCATE TABLE corporativos_emisor").executeUpdate();		
	}


	@Override
	@Transactional
	public void guardar(List<CorporativosEmisor> datos) {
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
	public List<CorporativosEmisor> obtenerTodosRegistros() {
		return corporativosEmisorJPA.findAll();
	}

	@SuppressWarnings("unchecked")
	@Override
	public  Map<String, List<Object>> obtenerDatosPorFiltro(String tabla, String columna,
			List<Map<String, Object>> filtros, String tipoValores) {
		Map<String, List<Object>> resultado = null;
		List<Object> data = null;
		List<Object> labels = null;
		String queryStr = "SELECT " + columna;
			if(tipoValores.equals("instrumentos"))
				queryStr += ", COUNT(*) as 'Cantidad de Emisoras' ";
			else
				queryStr += ", SUM(" + tipoValores + ")  as 'posicion' ";

			queryStr += "FROM " + tabla + " ";
			queryStr += " WHERE (1=1) ";
			
			if(filtros != null && !filtros.isEmpty()){
				for(Map<String,Object> filtro: filtros){
					String columnaSql = (String)((Map<String, Object>)filtro.get("columna")).get("value");
					String operadorSql = (String)((Map<String, Object>)filtro.get("operador")).get("value");
					String valorColumnaSql = (String)((Map<String, Object>)filtro.get("texto")).get("value");
					
					if(columnaSql != null && operadorSql != null && (valorColumnaSql != null || !valorColumnaSql.equals(""))) {
						queryStr += " AND " + columnaSql +  ' ' +  operadorSql;
												
						if(operadorSql.equals("LIKE")) {
							queryStr += " '%"+ valorColumnaSql + "%'";
						}else {
							queryStr += " '"+ valorColumnaSql + "'";
						}
					}					
				}
			}
			
			queryStr += " GROUP BY " + columna;
			
		Query querySql = entityManager.createNativeQuery(queryStr);	
		
		List<Object[]> temp = querySql.getResultList();
		
		if(temp != null && temp.size() > 0){	
			data = new ArrayList<Object>();
			labels = new ArrayList<Object>();
			for(Object[] obj:temp){
				labels.add( (String) obj[0]);
				data.add( obj[1] != null ? obj[1] : null);				
			}			
		}
		
		if(data != null && labels != null){
			resultado = new HashMap<String, List<Object>>();
			resultado.put("labels", labels);
			resultado.put("series", data);
		}		
			
		return resultado;
	}
	
	@Override
	public  Map<String, List<Object>> obtenerDatosPorFiltro(String columna, List<Map<String,Object>> filtros) {
		Map<String, List<Object>> resultado = null;
		List<Object> data = null;
		List<Object> labels = null;
		String queryStr = "SELECT " + columna;
			queryStr += ", COUNT(*) as 'Cantidad de Emisoras' ";
			queryStr += " FROM  corporativos_emisor ";
			
			queryStr += " WHERE (1=1) ";
			
			if(filtros != null){
				for(Map<String,Object> filtro: filtros){
					String columnaSql = (String)((Map<String, Object>)filtro.get("columna")).get("value");
					String operadorSql = (String)((Map<String, Object>)filtro.get("operador")).get("value");
					String valorColumnaSql = (String)((Map<String, Object>)filtro.get("texto")).get("value");
					
					if(columnaSql != null && operadorSql != null && (valorColumnaSql != null || !valorColumnaSql.equals(""))) {
						if(!valorColumnaSql.equals("En transito"))
							queryStr += " AND " + columnaSql +  ' ' +  operadorSql;
						else 
							queryStr += " AND " + columnaSql +  ' ' +  " is NULL";
						
						if(operadorSql.equals("LIKE")) {
							queryStr += " '%"+ valorColumnaSql + "%'";
						}else {
							queryStr += " '"+ valorColumnaSql + "'";
						}
					}					
				}
			}
			
			queryStr += " GROUP BY " + columna;
			
		Query querySql = entityManager.createNativeQuery(queryStr);	
		
		List<Object[]> temp = querySql.getResultList();
		
		if(temp != null && temp.size() > 0){	
			data = new ArrayList<Object>();
			labels = new ArrayList<Object>();
			for(Object[] obj:temp){
				labels.add( (String) obj[0]);
				data.add( obj[1] != null ? obj[1] : null);				
			}
			
		}
		
		if(data != null && labels != null){
			resultado = new HashMap<String, List<Object>>();
			resultado.put("labels", labels);
			resultado.put("series", data);
		}		
			
		return resultado;
	}
	
	
	
	@Override
	public List<CorporativosEmisor> obtenerCorporativosPorFiltro(String columna, List<Map<String,Object>> filtros){
		List<CorporativosEmisor> result = null;
		DecimalFormat numDec = new DecimalFormat("#.####");
			
		String queryStr = "SELECT  emisora, FANVIT, sector_consar, sector, ultima_actualizacion, posicion_cartera, porcentaje" ;
		queryStr += " FROM  corporativos_emisor ";		
		queryStr += " WHERE (1=1)";
		
		if(filtros != null){
//			for(Map<String,String> filtro: filtros){				
//				if(filtro.get("filtro") != null)
//					queryStr += " AND " + filtro.get("columna") + " = '" +  filtro.get("filtro") + "'";
//			}
		}
		
		Query querySql = entityManager.createNativeQuery(queryStr);	
		List<Object[]> datos = querySql.getResultList();
		
		if(datos != null && datos.size() > 0){				
			result = new ArrayList<CorporativosEmisor>();
			
			for (Object[] elemento: datos) {
				CorporativosEmisor corporativo = new CorporativosEmisor();
				corporativo.setEmisora((String)elemento[0]);
				corporativo.setFanvit((String)elemento[1]);
				corporativo.setSectorConsar((String)elemento[2]);
				corporativo.setSector((String)elemento[3]);
				corporativo.setUltimaActualizacion((String)elemento[4]);
				corporativo.setPosicionCartera(elemento[5] instanceof Double ? ((BigDecimal)elemento[5]).doubleValue() : null);
				corporativo.setPorcentaje(elemento[6] instanceof Double ? ((BigDecimal)elemento[6]).doubleValue() : null);
				result.add(corporativo);
			}			
		}		
		return result;
	}
	
	@Override
	public  List<String> obtenerValoresPorColumna(String tabla, String columna) {
		String queryStr= "";
		
		if(columna.equals("ultima_actualicacion")){
			queryStr = "SELECT CASE WHEN " + columna + " IS NULL THEN 'En transito'";
			queryStr += " ELSE " + columna + " END";
			queryStr += " FROM " + tabla;
			queryStr += " GROUP BY " + columna;			
		}else{
			queryStr = "SELECT " + columna;
			queryStr += " FROM " + tabla;
			queryStr += " GROUP BY " + columna;
		}		
		
		Query querySql = entityManager.createNativeQuery(queryStr);			
		List<String> temp = querySql.getResultList();		
		
		return temp;
	}

}
