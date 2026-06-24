
package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.calculadoras.entity.VectorAnalitico24HIns;
import com.pro.pap.mercados.entity.PledgeDetail;

public interface PledgeDetailDAO  extends BaseDAO<PledgeDetail>{

	void guardar(PledgeDetail pledgeDetail);
	
	void eliminar(PledgeDetail pledgeDetail);

	List<VectorAnalitico24HIns> getDatosAEnviarCovaf();
}
