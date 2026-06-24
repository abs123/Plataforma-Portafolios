package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

@Repository
public interface MapeoCuentasCovafNafinDAO {
	public List<MapeoCuentasCovafNafin> consultaMapeoCovafNafin();

	MapeoCuentasCovafNafin consultaMapeo(Integer mayorCovaf, Integer n2, Integer n3, Integer n4, Integer n5, Integer n6,
			Integer mayor_nafin, Integer s1, Integer s2, Integer s3, Integer s4, Integer s5);

	public MapeoCuentasCovafNafin consultaMapeoEditar(Integer mayor_covaf, Integer n2, Integer n3, Integer n4,
			Integer n5, Integer n6, Integer mayor_nafin, Integer s1, Integer s2, Integer s3, Integer s4, Integer s5,
			String descripcion);

	public List<MapeoCuentasCovafNafin> buscarMapeoCuentasCovafNafin(MatrizDispersionVO matrizDispersionVO);

	
}
