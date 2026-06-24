package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.vo.MatrizDispersionVO;



public interface MatrizDispersionJPA extends JpaRepository<MatrizDispersion,Integer>  {
	public List<MatrizDispersion> findAll();

	@Query(value=" select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, "
			+ " tipo_ente_abono, ente_abono, texto_nafin "
			+ " from matriz_dispersion where mayor_c = ? and s1_c = ? and s2_c = ? and s3_c = ? and s4_c = ? and s5_c = ? "
			+ " and mayor_a = ? and s1_a = ? and s2_a = ? and s3_a = ? and s4_a = ? and s5_a = ? and concepto_nafin = ? and texto_nafin = ? " , nativeQuery = true)
	public MatrizDispersion consultaMatriz(Integer mayorCargo, Integer s1C, Integer s2C,Integer s3C,Integer s4C, Integer s5C, Integer mayorAbono,
			Integer s1A, Integer s2A, Integer s3A, Integer s4A, Integer s5A,Integer conceptoNafin,String textoNafin);
	
	
	public List<MatrizDispersion> findByConceptoNafinAndTipoEnteCargoAndEnteCargo(Integer conceptoNafin,Integer tipoEnteCargo,String enteCargo);
}
