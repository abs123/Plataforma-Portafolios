package com.pro.pap.mercados.dao.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.VectorAnalitico24HIns;
import com.pro.pap.mercados.dao.PledgeDetailDAO;
import com.pro.pap.mercados.dao.PledgeDetailJPA;
import com.pro.pap.mercados.entity.PledgeDetail;

@Repository
public class PledgeDetailDAOImpl extends BaseDAOImpl<PledgeDetail> implements PledgeDetailDAO {
	private final static Logger LOGGER = LoggerFactory.getLogger(PledgeDetailDAOImpl.class);
	
	public PledgeDetailDAOImpl() {
		super(PledgeDetail.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;

	@Override
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@Autowired
	private PledgeDetailJPA pledgeDetailJPA;

	@Override
	public void guardar(PledgeDetail pledgeDetail) {

		pledgeDetailJPA.save(pledgeDetail);
	}
	
	
	@Override
	public List<VectorAnalitico24HIns> getDatosAEnviarCovaf(){
		
		List<VectorAnalitico24HIns> listaCartera24H = new ArrayList<VectorAnalitico24HIns>();
		String sql = "select TipoValor2, Emisora2, Serie2, sum(QRY) from PLEDGE_DETAIL group by TipoValor2, Emisora2, Serie2";
		
		Query query = entityManager.createNativeQuery(sql);
		@SuppressWarnings("unchecked")
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				VectorAnalitico24HIns vectorAnalitico24H  = new VectorAnalitico24HIns(); 
				vectorAnalitico24H.setTv(obj[0] != null ? (String)obj[0] : null);
				vectorAnalitico24H.setEmisora(obj[1] != null ? (String)obj[1] : null);
				vectorAnalitico24H.setSerie(obj[2] != null ? (String)obj[2] : null); 
				vectorAnalitico24H.setTitulos((obj[3] != null ? (Integer)obj[3] : null));
				
				listaCartera24H.add(vectorAnalitico24H);
			}
		}

		return listaCartera24H;
		
	}

	@Override
	public List<PledgeDetail> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	@Override
	public void eliminar(PledgeDetail pledgeDetail) {
		LOGGER.info(" eliminar PledgeDetail " + pledgeDetail);
		pledgeDetailJPA.delete(pledgeDetail.getIdpledgeD());
	}


}
