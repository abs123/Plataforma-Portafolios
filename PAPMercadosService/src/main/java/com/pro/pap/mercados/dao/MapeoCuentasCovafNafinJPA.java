package com.pro.pap.mercados.dao;

import java.math.BigInteger;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;

public interface MapeoCuentasCovafNafinJPA  extends JpaRepository<MapeoCuentasCovafNafin, BigInteger> {

	public List<MapeoCuentasCovafNafin> findAll();

	@Query(value=" select id,mayor_covaf,n2,n3,n4,n5,n6,mayor_nafin,s1,s2,s3,s4,s5,descripcion,grupo_instr from mapeo_cuentas_covaf_nafin "
			+ " where mayor_covaf = ? and n2= ? and n3 = ? and n4 = ? and n5 = ? and n6 = ? and "
			+ " mayor_nafin = ? and s1 = ? and s2 = ? and s3= ? and s4 = ? and s5 = ? ", nativeQuery = true)
	public MapeoCuentasCovafNafin consultaMapeoCovafNafin(Integer mayorCovaf,Integer n2,Integer n3,Integer n4,Integer n5,Integer n6,Integer mayor_nafin,
			Integer s1,Integer s2,Integer s3,Integer s4,Integer s5 );


	@Query(value=" select id,mayor_covaf,n2,n3,n4,n5,n6,mayor_nafin,s1,s2,s3,s4,s5,descripcion,grupo_instr from mapeo_cuentas_covaf_nafin "
			+ " where mayor_covaf = ? and n2= ? and n3 = ? and n4 = ? and n5 = ? and n6 = ? and "
			+ " mayor_nafin = ? and s1 = ? and s2 = ? and s3= ? and s4 = ? and s5 = ? and descripcion = ? ", nativeQuery = true)
	public MapeoCuentasCovafNafin consultaMapeoCovafNafinEditar(Integer mayorCovaf,Integer n2,Integer n3,Integer n4,Integer n5,Integer n6,Integer mayor_nafin,
			Integer s1,Integer s2,Integer s3,Integer s4,Integer s5,String descripcion );


	@Query(value=" select id,mayor_covaf,n2,n3,n4,n5,n6,mayor_nafin,s1,s2,s3,s4,s5,descripcion,grupo_instr from mapeo_cuentas_covaf_nafin "
			+ " where mayor_nafin = ? and s1 = ? and s2 = ? and s3=? and s4=? and s5 =?", nativeQuery = true)
	public List<MapeoCuentasCovafNafin> buscarMapeoCovafNafin(Integer mayor_nafin,Integer s1,Integer s2,Integer s3,Integer s4,Integer s5);


}
