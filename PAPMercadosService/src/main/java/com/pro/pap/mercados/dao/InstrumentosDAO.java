package com.pro.pap.mercados.dao;
  
import com.pro.pap.mercados.entity.InstrumentoPledIns; 


public interface InstrumentosDAO extends BaseDAO<InstrumentoPledIns>{

	void guardar(InstrumentoPledIns instrumentoPledge);
	
	void eliminar(InstrumentoPledIns instrumentoPledge);
}
