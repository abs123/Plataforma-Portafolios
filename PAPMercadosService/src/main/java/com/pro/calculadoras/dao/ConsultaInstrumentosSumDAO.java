package com.pro.calculadoras.dao;

import java.util.List;
 
import com.pro.pap.mercados.entity.InstrumentoPledge;
import com.pro.pap.mercados.entity.InstrumentoPledgeDetail;
import com.pro.pap.mercados.entity.PledgeDetail;

public interface ConsultaInstrumentosSumDAO {

	List<InstrumentoPledge> buscaAllInstrumentosSum();	
	
	List<PledgeDetail> buscaAllInstrumentosDetail(int idInstrumento );

	int totalTitulosPD(String tv,String emisora, String serie) ;
	
	List<InstrumentoPledgeDetail>  AllInstrumentosDetail();
}
