package com.pro.pap.mercados.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.pro.pap.mercados.dao.MapeoCuentasCovafNafinDAO;
import com.pro.pap.mercados.dao.MapeoCuentasCovafNafinJPA;
import com.pro.pap.mercados.entity.CatalogoEntesNafin;
import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

@Repository
public class MapeoCuentasCovafNafinDaoImpl implements MapeoCuentasCovafNafinDAO{
	
	
	private EntityManager entityManager;
	
	@Autowired
	MapeoCuentasCovafNafinJPA mapeoCuentasCovafNafinJPA;
	
	@Override
	public List<MapeoCuentasCovafNafin> consultaMapeoCovafNafin() {

			return  mapeoCuentasCovafNafinJPA.findAll();
	}

	@Override
	public MapeoCuentasCovafNafin consultaMapeo(Integer mayorCovaf,Integer n2,Integer n3,Integer n4,Integer n5,Integer n6,Integer mayor_nafin,
			Integer s1,Integer s2,Integer s3,Integer s4,Integer s5 ){
		MapeoCuentasCovafNafin mapeoCuentasCovafNafin =
				mapeoCuentasCovafNafinJPA.consultaMapeoCovafNafin(mayorCovaf,n2, n3, n4, n5, n6, mayor_nafin,
						 s1, s2, s3, s4, s5 );

		return mapeoCuentasCovafNafin;
	}
	
	public MapeoCuentasCovafNafin consultaMapeoEditar(Integer mayorCovaf,Integer n2,Integer n3,Integer n4,Integer n5,Integer n6,Integer mayor_nafin,
			Integer s1,Integer s2,Integer s3,Integer s4,Integer s5,String descripcion){
		MapeoCuentasCovafNafin mapeoCuentasCovafNafin =
				mapeoCuentasCovafNafinJPA.consultaMapeoCovafNafinEditar(mayorCovaf,n2, n3, n4, n5, n6, mayor_nafin,
						 s1, s2, s3, s4, s5,descripcion );

		return mapeoCuentasCovafNafin;
	}
	
	
	public List<MapeoCuentasCovafNafin> buscarMapeoCuentasCovafNafin(MatrizDispersionVO matrizDipsersionVO ){
		List<MapeoCuentasCovafNafin> mapeoCuentasCovafNafin =
				mapeoCuentasCovafNafinJPA.buscarMapeoCovafNafin(matrizDipsersionVO.getMayorC(),matrizDipsersionVO.getS1C(), matrizDipsersionVO.getS2C(), matrizDipsersionVO.getS3C(), 
						matrizDipsersionVO.getS4C(), matrizDipsersionVO.getS5C() );

		return mapeoCuentasCovafNafin;
	}
	
	
	
	
	
	

}
