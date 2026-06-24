package com.pro.calculadoras.dao.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.ConsultaInstrumentosSumDAO;
import com.pro.pap.mercados.entity.InstrumentoPledge;
import com.pro.pap.mercados.entity.InstrumentoPledgeDetail;
import com.pro.pap.mercados.entity.PledgeDetail;

@Repository
public class ConsultaInstrumentosSumDAOImpl implements ConsultaInstrumentosSumDAO {

	private static final Logger logger = LoggerFactory.getLogger(ConsultaInstrumentosDAOImpl.class);

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;


	@SuppressWarnings("unchecked")
	@Override
	public List<InstrumentoPledge> buscaAllInstrumentosSum(){ 
	 	List<InstrumentoPledge> listaInstrumentoPledge = new ArrayList<InstrumentoPledge>();
	 	String sql="select TipoValor, Emisora, Serie, isnull(sum(QRY),0) AS total, IP.ID_I_P , IP.fecha_vencimiento, finperiodoinversion, montoComp,montoInicial,suscripciones from INSTRUMENTO_PLEDGE IP left join PLEDGE_DETAIL PD on IP.ID_I_P = PD.ID_I_P group by TipoValor, Emisora, Serie, IP.ID_I_P, IP.fecha_vencimiento, finperiodoinversion,montoComp,montoInicial,suscripciones		";
	 	
	 	Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				InstrumentoPledge instrumentoPledge = new InstrumentoPledge(); 				
				instrumentoPledge.setTipoValor(obj[0] != null ? (String)obj[0] : null);
				instrumentoPledge.setEmisora(obj[1] != null ? (String)obj[1] : null);
				instrumentoPledge.setSerie(obj[2] != null ? (String)obj[2] : null); 
				instrumentoPledge.setTotal(obj[3] != null ? (int)obj[3] : null);
				instrumentoPledge.setIdInstrumento(obj[4] != null ? (int)obj[4] : null);
				instrumentoPledge.setFechaVen(obj[5] != null ? (Date)obj[5] : null);
				instrumentoPledge.setFechaPeriodoInversion(obj[6] != null ? (Date)obj[6] : null);
				instrumentoPledge.setMontoComp(obj[7] != null ? (int)obj[7] : null);
				instrumentoPledge.setMontoInicial(obj[8] != null ? (int)obj[8] : null);
				instrumentoPledge.setSuscripcion(obj[9] != null ? (int)obj[9] : null);
				listaInstrumentoPledge.add(instrumentoPledge);
			}
		}

		return listaInstrumentoPledge;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<PledgeDetail> buscaAllInstrumentosDetail(int idInstrumento ){ 
	 	List<PledgeDetail> listapledgeDetail = new ArrayList<PledgeDetail>();
		String sql = "SELECT TIPOVALOR2, EMISORA2, SERIE2,  QRY , ID, fecha_vencimiento FROM   PLEDGE_DETAIL  WHERE  ID_I_P ="+idInstrumento;
		Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				PledgeDetail pledgeDetail = new PledgeDetail(); 
				pledgeDetail.setTipoValor2(obj[0] != null ? (String)obj[0] : null);
				pledgeDetail.setEmisora2(obj[1] != null ? (String)obj[1] : null);
				pledgeDetail.setSerie2(obj[2] != null ? (String)obj[2] : null); 
				pledgeDetail.setQry(obj[3] != null ? (int)obj[3] : null);			
				pledgeDetail.setIdpledgeD(obj[4] != null ? ((BigInteger)obj[4]).intValue() : null);
				pledgeDetail.setInstrumento(idInstrumento);
				pledgeDetail.setFechaVen(obj[5] != null ? (Date)obj[5] : null);

				listapledgeDetail.add(pledgeDetail);
			}
		}

		return listapledgeDetail;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public int totalTitulosPD(String tv,String emisora, String serie ){ 

		String sql = "select isnull(sum(qry),0) titulos from pledge_detail where TipoValor2='"+tv+"' and Emisora2='"+emisora+"' and Serie2='"+serie+"'";		
		logger.info("sql pledge dtail-->"+sql);
		Query query = entityManager.createNativeQuery(sql);		
		Number  titulos = (Number) query.getSingleResult();
		logger.info(" total titulos pledge detail--<"+titulos);
		return  titulos.intValue();
	 
	}
	
	
	

	@SuppressWarnings("unchecked")
	@Override
	public List<InstrumentoPledgeDetail>  AllInstrumentosDetail(){ 
	 	List<InstrumentoPledgeDetail> listapledgeDetail = new ArrayList<InstrumentoPledgeDetail>();
		String sql = "select IP.ID_I_P, TipoValor, Emisora, Serie,TipoValor2,Emisora2,serie2,IP.fecha_vencimiento,finperiodoinversion, montoComp,montoInicial, suscripciones  from  INSTRUMENTO_PLEDGE IP,PLEDGE_DETAIL PD where IP.ID_I_P=PD.ID_I_P order by IP.ID_I_P";
		Query query = entityManager.createNativeQuery(sql);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				InstrumentoPledgeDetail instPledgeDetail = new InstrumentoPledgeDetail(); 
				instPledgeDetail.setTipoValor(obj[1] != null ? (String)obj[1] : null);
				instPledgeDetail.setEmisora(obj[2] != null ? (String)obj[2] : null);
				instPledgeDetail.setSerie(obj[3] != null ? (String)obj[3] : null);
				instPledgeDetail.setTipoValor2(obj[4] != null ? (String)obj[4] : null);
				instPledgeDetail.setEmisora2(obj[5] != null ? (String)obj[5] : null);
				instPledgeDetail.setSerie2(obj[6] != null ? (String)obj[6] : null); 
				instPledgeDetail.setFechaVenc(obj[7] != null ? (Date)obj[7] : null);
				instPledgeDetail.setFechaPeriodoInversion(obj[8] != null ? (Date)obj[8] : null);				 
				instPledgeDetail.setMontoComp(obj[9] != null ? (int)obj[9] : null);
				instPledgeDetail.setMontoInicial(obj[10] != null ? (int)obj[10] : null);
				instPledgeDetail.setSuscripcion(obj[11] != null ? (int)obj[11] : null);
				listapledgeDetail.add(instPledgeDetail);
			}
		}

		return listapledgeDetail;
	}
	
}
