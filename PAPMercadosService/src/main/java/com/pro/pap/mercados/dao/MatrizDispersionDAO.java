package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.vo.MatrizDispersionVO;
@Repository
public interface MatrizDispersionDAO {
	public List<MatrizDispersion> consultaMatrizDispersionFindAll();


	public List<MatrizDispersion> consultaMatrizDispersionConPuente(Integer mayor_c, Integer s1_c, Integer s2_c, Integer s3_c,
			Integer s4_c, Integer s5_c, Integer mayor_a, Integer s1_a, Integer s2_a, Integer s3_a, Integer s4_a,
			Integer s5_a);

	public MatrizDispersion consultaMatriz(Integer mayor_c, Integer s1_c, Integer s2_c, Integer s3_c, Integer s4_c,
			Integer s5_c, Integer mayor_a, Integer s1_a, Integer s2_a, Integer s3_a, Integer s4_a, Integer s5_a,Integer conceptoNafin,String textoNafin);


	public List<MatrizDispersion> consultaMatrizDispersionConPuenteInvertido(Integer mayor_c,Integer s1_c,Integer s2_c,Integer s3_c,Integer s4_c,Integer s5_c,
			Integer mayor_a,Integer s1_a, Integer s2_a, Integer s3_a,Integer s4_a,Integer s5_a);


	public List<MatrizDispersion> consultaMatrizDispersionSinPuente(Integer mayor_c, Integer s1_c, Integer s2_c,
			Integer s3_c, Integer s4_c, Integer s5_c);


	List<MatrizDispersion> buscarMatrizDispersion(MatrizDispersionVO matrizDispersionVO);

;
	 
}
