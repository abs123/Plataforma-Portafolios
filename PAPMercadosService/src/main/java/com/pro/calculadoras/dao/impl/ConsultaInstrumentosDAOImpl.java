package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.ConsultaInstrumentosDAO;

import com.pro.calculadoras.entity.VectorAnalitico24HIns; 

@Repository
public class ConsultaInstrumentosDAOImpl implements ConsultaInstrumentosDAO {
	private static final Logger logger = LoggerFactory.getLogger(ConsultaInstrumentosDAOImpl.class);


	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	@SuppressWarnings("unchecked")
	@Override
	public List<VectorAnalitico24HIns> buscaAllInstrumentos(){

		List<VectorAnalitico24HIns> listaCartera24H = new ArrayList<VectorAnalitico24HIns>();	 

		String sql = "select distinct TV, '' emisora, '' serie, '' Fecha_vcto from VectorAnaliticoMD where  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) GROUP BY TV ";
	
		Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				VectorAnalitico24HIns vectorAnalitico24H  = new VectorAnalitico24HIns(); 
				vectorAnalitico24H.setTv(obj[0] != null ? (String)obj[0] : null);
				vectorAnalitico24H.setEmisora(obj[1] != null ? (String)obj[1] : null);
				vectorAnalitico24H.setSerie(obj[2] != null ? (String)obj[2] : null);  
				listaCartera24H.add(vectorAnalitico24H);
			}
		}

		return listaCartera24H;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> buscaListTipoValor(){
		List<String> result = new ArrayList<String>();
		
		String sql = "select TV from VectorAnaliticoMD where  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) GROUP BY TV ";
		logger.info("tipo Valor list --"+sql);
		
		Query query = entityManager.createNativeQuery(sql);
		List<String> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(String obj:temp){
				if(obj!=null){
					result.add(obj);
				}
			}
		}

		return result;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<VectorAnalitico24HIns> buscaAllEmisoras(String tv){
		
		List<VectorAnalitico24HIns> listaCartera24H = new ArrayList<VectorAnalitico24HIns>();

		String sql = "select '' TV, EMISORA,'' SERIE, '' Fecha_vcto from VectorAnaliticoMD where tv='" + tv + "' AND  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) GROUP BY  EMISORA";
		logger.info("emisora sql-->"+sql);
		Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				VectorAnalitico24HIns vectorAnalitico24H  = new VectorAnalitico24HIns(); 
				vectorAnalitico24H.setTv(obj[0] != null ? (String)obj[0] : null);
				vectorAnalitico24H.setEmisora(obj[1] != null ? (String)obj[1] : null);
				vectorAnalitico24H.setSerie(obj[2] != null ? (String)obj[2] : null);  
				listaCartera24H.add(vectorAnalitico24H);
			}
		}

		return listaCartera24H;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<VectorAnalitico24HIns> buscaAllSeries(String tv, String emisora){
		
		List<VectorAnalitico24HIns> listaCartera24H = new ArrayList<VectorAnalitico24HIns>();

		String sql = "select  '' TV, '' EMISORA, SERIE, '' Fecha_vcto from VectorAnaliticoMD where tv='" + tv + "' AND emisora='" + emisora + "' AND  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) GROUP BY SERIE";
		logger.info("serie sql-->"+sql);
		Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				VectorAnalitico24HIns vectorAnalitico24H  = new VectorAnalitico24HIns(); 
				vectorAnalitico24H.setTv(obj[0] != null ? (String)obj[0] : null);
				vectorAnalitico24H.setEmisora(obj[1] != null ? (String)obj[1] : null);
				vectorAnalitico24H.setSerie(obj[2] != null ? (String)obj[2] : null);  
				listaCartera24H.add(vectorAnalitico24H);
			}
		}

		return listaCartera24H;
	}
	
	
	

	@Override
	public List<String> buscaListEmisora(String tv) {
		List<String> result = new ArrayList<String>();
 
		String sql = "select emisora from VectorAnaliticoMD where tv='"+tv+"' and  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) GROUP BY emisora ";
	
		Query query = entityManager.createNativeQuery(sql);
		logger.info("emisora list --"+sql);
		List<String> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(String obj:temp){
				if(obj!=null){
					result.add(obj);
				}
			}
		}

		return result;
	}

	@Override
	public List<String> buscaListSerie(String tv, String emisora) {
		List<String> result = new ArrayList<String>();

		String sql = "select serie from VectorAnaliticoMD where fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) and tv='"+tv+"' and emisora='"+emisora+"' GROUP BY serie ";
	
		logger.info("serie-->"+sql);
		Query query = entityManager.createNativeQuery(sql);
		List<String> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
 
			for(String obj:temp){
				if(obj!=null){
					result.add(obj);
				}
			}
		}

		return result;
	}

	@Override
	public Date buscaFechaVencimiento(String tv, String emisora, String serie) {
		 
		String sql = "select top 1 Fecha_vcto from VectorAnaliticoMD where tv='"+tv+"' and emisora='"+emisora+"' and  fecha_archivo = (select max(fecha_archivo) from VectorAnaliticoMD) and serie = '"+serie+"' GROUP BY Fecha_vcto ";
	
		logger.info("fecha vcto-->"+sql);
		Query query = entityManager.createNativeQuery(sql);
		 Date f = (Date) query.getSingleResult();

			return f == null ? null : new Date(f.getTime());
		 
 	}
	
	@Override
	public int titulosCartera24H(String tv, String emisora, String serie) {

		String sql ="select isnull(sum(titulos),0) titulos from cartera24h where  Tipo_inver='D'  and tv ='"+tv+"' and emisora='"+emisora+"' and serie= '"+serie+"' AND fecha_archivo= (select max(fecha_archivo) from cartera24h  where tv ='"+tv+"' and emisora='"+emisora+"' and serie= '"+serie+"')";
		logger.info("sql cartera24h-->"+sql);
		Query query = entityManager.createNativeQuery(sql);
		
		Number  titulos = (Number) query.getSingleResult();
		logger.info("titulos cartera 24h--<"+titulos.intValue() );

		return titulos.intValue() ;
 
	}
}
