package com.pro.pap.mercados.dao.impl;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.MatrizDispersionDAO;
import com.pro.pap.mercados.dao.MatrizDispersionJPA;
import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

@Repository
public class MatrizDispersionDAOImpl implements MatrizDispersionDAO {
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoDAOImpl.class);

	@Autowired
	MatrizDispersionJPA matrizDispersionJPA;

	@Override
	public List<MatrizDispersion> consultaMatrizDispersionFindAll() {
		
		return  matrizDispersionJPA.findAll();
	}
	
	@Override
	public List<MatrizDispersion> consultaMatrizDispersionConPuente(Integer mayor_c,Integer s1_c,Integer s2_c,Integer s3_c,Integer s4_c,Integer s5_c,
			Integer mayor_a,Integer s1_a, Integer s2_a, Integer s3_a,Integer s4_a,Integer s5_a  ) {
		LOGGER.info("mayor_cargo:[" + mayor_c + "]s1:["+ s1_c +"]s2:["+ s2_c+"]s3:["+s3_c+"]s4:["+s4_c+"]s5:["+s5_c + "]" +
			"mayor_a:[" + mayor_a + "][s1_a: " + s1_a + "][s2_a: " + s2_a + "][s3_a: " +s3_a + "]"+ "s4_a:[" + s4_a + "]s5_a: [" + s5_a +"]");
		List<MatrizDispersion> listaMatrizDispersion = new ArrayList <MatrizDispersion>();
			StringBuilder sq = new StringBuilder();

			sq.append(" select id,concepto_nafin,operacion_nafin,mayor_c,s1_c,s2_c,s3_c,s4_c,s5_c,tipo_ente_cargo,ente_cargo, ");
			sq.append(" mayor_a,s1_a,s2_a,s3_a,s4_a,s5_a,tipo_ente_abono,ente_abono,texto_nafin,1 puente from matriz_dispersion ");
			sq.append(" where ( (mayor_c = ? and s1_c = ? and s2_c = ? and s3_c = ? and s4_c = ? and s5_c = ? )  ");
			sq.append(" and  (mayor_a = ? and s1_a = ? and s2_a = ? and s3_a = ? and s4_a = ? and s5_a = ?)  ) ");
			sq.append(" or ( mayor_a = 1101 and (mayor_c = ? and s1_c = ? and s2_c = ? and s3_c = ? and s4_c = ? and s5_c = ?) ) ");
			sq.append(" order by mayor_c asc , s1_c asc, s2_c asc , s3_c asc,s4_c asc, s5_c asc , mayor_a asc,s1_a asc,s2_a asc,s3_a asc,s4_a asc,s5_a asc ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, mayor_c);
			query.setParameter(2, s1_c);
			query.setParameter(3, s2_c);
			query.setParameter(4, s3_c);
			query.setParameter(5, s4_c);
			query.setParameter(6, s5_c);
			query.setParameter(7, mayor_a);
			query.setParameter(8, s1_a);
			query.setParameter(9, s2_a);
			query.setParameter(10, s3_a);
			query.setParameter(11, s4_a);
			query.setParameter(12, s5_a);
			query.setParameter(13, mayor_c);
			query.setParameter(14, s1_c);
			query.setParameter(15, s2_c);
			query.setParameter(16, s3_c);
			query.setParameter(17, s4_c);
			query.setParameter(18, s5_c);
			List<Object[]> temp = query.getResultList();

			LOGGER.info("query matriz dispersion:  " + sq.toString());

			
			
			if (temp != null && temp.size() > 0) {
				
				for (Object[] obj : temp) {

					MatrizDispersion resultado = new MatrizDispersion();
					resultado.setId(obj[0] != null ? ((Integer) obj[0]): null);
					resultado.setConceptoNafin(obj[1] != null ? ((Integer) obj[1]): null);
					resultado.setOperacionNafin(obj[2] != null ? ((Integer) obj[2]) : null);
					resultado.setMayorC(obj[3] != null ? (Integer) obj[3] : null);
					resultado.setS1C(obj[4] != null ? (Integer) obj[4] : null);
					resultado.setS2C(obj[5] != null ? (Integer) obj[5] : null);
					resultado.setS3C(obj[6] != null ? (Integer) obj[6] : null);
					resultado.setS4C(obj[7] != null ? (Integer) obj[7] : null);
					resultado.setS5C(obj[8] != null ? (Integer) obj[8] : null);
					resultado.setTipoEnteCargo(obj[9] != null ? (Integer) obj[9] : null);
					resultado.setEnteCargo(obj[10] != null ? (String) obj[10] : null);
					resultado.setMayorA(obj[11] != null ? (Integer) obj[11] : null);
					resultado.setS1A(obj[12] != null ? (Integer) obj[12] : null);
					resultado.setS2A(obj[13] != null ? (Integer) obj[13] : null);
					resultado.setS3A(obj[14] != null ? (Integer) obj[14] : null);
					resultado.setS4A(obj[15] != null ? (Integer) obj[15] : null);
					resultado.setS5A(obj[16] != null ? (Integer) obj[16] : null);
					resultado.setTipoEnteAbono(obj[17] != null ? (Integer) obj[17] : null);
					resultado.setEnteAbono(obj[18] != null ? (String) obj[18] : null);
					resultado.setTextoNafin(obj[19] != null ? (String) obj[19] : null);
					
					listaMatrizDispersion.add(resultado);
					
				}
			}

		return listaMatrizDispersion;

	}
	
	//Invertido 
	public List<MatrizDispersion> consultaMatrizDispersionConPuenteInvertido(Integer mayor_c,Integer s1_c,Integer s2_c,Integer s3_c,Integer s4_c,Integer s5_c,
			Integer mayor_a,Integer s1_a, Integer s2_a, Integer s3_a,Integer s4_a,Integer s5_a  ) {
		LOGGER.info("mayor:[" + mayor_c + "]s1:["+ s1_c +"]s2:["+ s2_c+"]s3:["+s3_c+"]s4:["+s4_c+"]s5:["+s5_c + "]");
		List<MatrizDispersion> listaMatrizDispersion = new ArrayList <MatrizDispersion>();
			StringBuilder sq = new StringBuilder();

			sq.append(" select id,concepto_nafin,operacion_nafin,mayor_c,s1_c,s2_c,s3_c,s4_c,s5_c,tipo_ente_cargo,ente_cargo, ");
			sq.append(" mayor_a,s1_a,s2_a,s3_a,s4_a,s5_a,tipo_ente_abono,ente_abono,texto_nafin,1 puente from matriz_dispersion ");
			sq.append(" where (mayor_c = ? and s1_c = ? and s2_c = ? and s3_c = ? and s4_c = ? and s5_c = ?) or ");
			sq.append(" (mayor_a = ? and s1_a = ? and s2_a = ? and s3_a = ? and s4_a = ? and s5_a = ?) ");
			sq.append(" and mayor_c = 1101 or mayor_a = 1101");
			sq.append(" order by mayor_c asc , s1_c asc, s2_c asc , s3_c asc,s4_c asc, s5_c asc , mayor_a asc,s1_a asc,s2_a asc,s3_a asc,s4_a asc,s5_a asc ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, mayor_a);
			query.setParameter(2, s1_a);
			query.setParameter(3, s2_a);
			query.setParameter(4, s3_a);
			query.setParameter(5, s4_a);
			query.setParameter(6, s5_a);
			query.setParameter(7, mayor_c);
			query.setParameter(8, s1_c);
			query.setParameter(9, s2_c);
			query.setParameter(10, s3_c);
			query.setParameter(11, s4_c);
			query.setParameter(12, s5_c);
			List<Object[]> temp = query.getResultList();

			LOGGER.info("query matriz dispersion:  " + sq.toString());

			
			
			if (temp != null && temp.size() > 0) {
				
				for (Object[] obj : temp) {

					MatrizDispersion resultado = new MatrizDispersion();
					resultado.setId(obj[0] != null ? ((Integer) obj[0]): null);
					resultado.setConceptoNafin(obj[1] != null ? ((Integer) obj[1]): null);
					resultado.setOperacionNafin(obj[2] != null ? ((Integer) obj[2]) : null);
					resultado.setMayorC(obj[3] != null ? (Integer) obj[3] : null);
					resultado.setS1C(obj[4] != null ? (Integer) obj[4] : null);
					resultado.setS2C(obj[5] != null ? (Integer) obj[5] : null);
					resultado.setS3C(obj[6] != null ? (Integer) obj[6] : null);
					resultado.setS4C(obj[7] != null ? (Integer) obj[7] : null);
					resultado.setS5C(obj[8] != null ? (Integer) obj[8] : null);
					resultado.setTipoEnteCargo(obj[9] != null ? (Integer) obj[9] : null);
					resultado.setEnteCargo(obj[10] != null ? (String) obj[10] : null);
					resultado.setMayorA(obj[11] != null ? (Integer) obj[11] : null);
					resultado.setS1A(obj[12] != null ? (Integer) obj[12] : null);
					resultado.setS2A(obj[13] != null ? (Integer) obj[13] : null);
					resultado.setS3A(obj[14] != null ? (Integer) obj[14] : null);
					resultado.setS4A(obj[15] != null ? (Integer) obj[15] : null);
					resultado.setS5A(obj[16] != null ? (Integer) obj[16] : null);
					resultado.setTipoEnteAbono(obj[17] != null ? (Integer) obj[17] : null);
					resultado.setEnteAbono(obj[18] != null ? (String) obj[18] : null);
					resultado.setTextoNafin(obj[19] != null ? (String) obj[19] : null);
					
					listaMatrizDispersion.add(resultado);
					
				}
			}

		return listaMatrizDispersion;

	}
	
	public List<MatrizDispersion>  consultaMatrizDispersionSinPuente(Integer mayor,Integer s1,Integer s2,Integer s3,Integer s4,Integer s5) {
		LOGGER.info("mayor:[" + mayor + "]s1:["+ s1 +"]s2:["+ s2+"]s3:["+s3+"]s4:["+s4+"]s5:["+s5 + "]");
		List<MatrizDispersion> listaMatrizDispersion = new ArrayList <MatrizDispersion>();
			StringBuilder sq = new StringBuilder();
			sq.append(" select top 1 id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, ");
			sq.append(" mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 0 puente ");
			sq.append(" from matriz_dispersion where  ");
			sq.append(" mayor_c = ? and s1_c = ? and s2_c = ? and s3_c = ? and s4_c = ? and s5_c = ? ; ");
			sq.append(" ");
			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, mayor);
			query.setParameter(2, s1);
			query.setParameter(3, s2);
			query.setParameter(4, s3);
			query.setParameter(5, s4);
			query.setParameter(6, s5);
			
			List<Object[]> temp = query.getResultList();

			LOGGER.info("query matriz dispersion:  " + sq.toString());

			
			
			if (temp != null && temp.size() > 0) {
				
				for (Object[] obj : temp) {

					MatrizDispersion resultado = new MatrizDispersion();
					resultado.setId(obj[0] != null ? ((Integer) obj[0]): null);
					resultado.setConceptoNafin(obj[1] != null ? ((Integer) obj[1]): null);
					resultado.setOperacionNafin(obj[2] != null ? ((Integer) obj[2]) : null);
					resultado.setMayorC(obj[3] != null ? (Integer) obj[3] : null);
					resultado.setS1C(obj[4] != null ? (Integer) obj[4] : null);
					resultado.setS2C(obj[5] != null ? (Integer) obj[5] : null);
					resultado.setS3C(obj[6] != null ? (Integer) obj[6] : null);
					resultado.setS4C(obj[7] != null ? (Integer) obj[7] : null);
					resultado.setS5C(obj[8] != null ? (Integer) obj[8] : null);
					resultado.setTipoEnteCargo(obj[9] != null ? (Integer) obj[9] : null);
					resultado.setEnteCargo(obj[10] != null ? (String) obj[10] : null);
					resultado.setMayorA(obj[11] != null ? (Integer) obj[11] : null);
					resultado.setS1A(obj[12] != null ? (Integer) obj[12] : null);
					resultado.setS2A(obj[13] != null ? (Integer) obj[13] : null);
					resultado.setS3A(obj[14] != null ? (Integer) obj[14] : null);
					resultado.setS4A(obj[15] != null ? (Integer) obj[15] : null);
					resultado.setS5A(obj[16] != null ? (Integer) obj[16] : null);
					resultado.setTipoEnteAbono(obj[17] != null ? (Integer) obj[17] : null);
					resultado.setEnteAbono(obj[18] != null ? (String) obj[18] : null);
					resultado.setTextoNafin(obj[19] != null ? (String) obj[19] : null);
					
					listaMatrizDispersion.add(resultado);
					
				}
			}

		return listaMatrizDispersion;

	}
	
	
	public List<MatrizDispersion>  consultaMatrizDispersionSinPuenteAbono (Integer mayor,Integer s1,Integer s2,Integer s3,Integer s4,Integer s5) {
		LOGGER.info("mayor:[" + mayor + "]s1:["+ s1 +"]s2:["+ s2+"]s3:["+s3+"]s4:["+s4+"]s5:["+s5 + "]");
		List<MatrizDispersion> listaMatrizDispersion = new ArrayList <MatrizDispersion>();
			StringBuilder sq = new StringBuilder();
			sq.append(" select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, ");
			sq.append(" mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 0 puente ");
			sq.append(" from matriz_dispersion where mayor_c <> 1101 and mayor_a <>  1101 ");
			sq.append(" and mayor_a = 2106 and s1_a = 4 and s2_c = 1 and s3_c = 1 and s4_c = 0 and s5_c = 0 ; ");
			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, mayor);
			query.setParameter(2, s1);
			query.setParameter(3, s2);
			query.setParameter(4, s3);
			query.setParameter(5, s4);
			query.setParameter(6, s5);
			
			List<Object[]> temp = query.getResultList();

			LOGGER.info("query matriz dispersion:  " + sq.toString());

			
			
			if (temp != null && temp.size() > 0) {
				
				for (Object[] obj : temp) {

					MatrizDispersion resultado = new MatrizDispersion();
					resultado.setId(obj[0] != null ? ((Integer) obj[0]): null);
					resultado.setConceptoNafin(obj[1] != null ? ((Integer) obj[1]): null);
					resultado.setOperacionNafin(obj[2] != null ? ((Integer) obj[2]) : null);
					resultado.setMayorC(obj[3] != null ? (Integer) obj[3] : null);
					resultado.setMayorC(obj[4] != null ? (Integer) obj[4] : null);
					resultado.setS2C(obj[5] != null ? (Integer) obj[5] : null);
					resultado.setS2C(obj[6] != null ? (Integer) obj[6] : null);
					resultado.setS4C(obj[7] != null ? (Integer) obj[7] : null);
					resultado.setS5C(obj[8] != null ? (Integer) obj[8] : null);
					resultado.setTipoEnteCargo(obj[9] != null ? (Integer) obj[9] : null);
					resultado.setEnteCargo(obj[10] != null ? (String) obj[10] : null);
					resultado.setMayorA(obj[11] != null ? (Integer) obj[11] : null);
					resultado.setS1A(obj[12] != null ? (Integer) obj[12] : null);
					resultado.setS2A(obj[13] != null ? (Integer) obj[13] : null);
					resultado.setS3A(obj[14] != null ? (Integer) obj[14] : null);
					resultado.setS4A(obj[15] != null ? (Integer) obj[15] : null);
					resultado.setS5A(obj[16] != null ? (Integer) obj[16] : null);
					resultado.setTipoEnteAbono(obj[17] != null ? (Integer) obj[17] : null);
					resultado.setEnteAbono(obj[18] != null ? (String) obj[18] : null);
					resultado.setTextoNafin(obj[19] != null ? (String) obj[19] : null);
					
					listaMatrizDispersion.add(resultado);
					
				}
			}

		return listaMatrizDispersion;

	}
	
	public MatrizDispersion consultaMatriz(Integer mayorCargo,Integer s1C,Integer s2C,Integer s3C,Integer s4C,Integer s5C,Integer mayorAbono,
			Integer s1A ,Integer s2A, Integer s3A,Integer s4A,Integer s5A,Integer conceptoNafin,String textoNafin ){
		
		LOGGER.info("Datos consulta matriz mayorCargo:[" + mayorCargo +"]s1C:[" + s1C+"]s2c:[" +s2C + "]s3C:[" +s3C +"]" + "s4C:[" + s4C +"]S5c[" +s5C
				+ "mayorAbono:[" + mayorAbono +"]s1a:[" +s1A + "s2a:[" +s2A +"]" + "s3a:[" + s3A + "s4a:[" + s4A + "s5a:[" +s5A + "]"
				+ "concepto:[" + conceptoNafin +"]Texto:[" + textoNafin +"]") ;
		MatrizDispersion matrizDispersion =
				matrizDispersionJPA.consultaMatriz(mayorCargo,s1C,s2C,s3C,s4C,s5C,mayorAbono,s1A,s2A,s3A,s4A,s5A,conceptoNafin,textoNafin);

		return matrizDispersion;
	}
	
	
	
	
	
	public List<MatrizDispersion> buscarMatrizDispersion(MatrizDispersionVO  matrizDispersionVO) {
		List<MatrizDispersion> listaMatrizDispersion = new ArrayList <MatrizDispersion>();
		StringBuilder sq = new StringBuilder();
		LOGGER.info("Buscar por concepto cargo:[" + matrizDispersionVO.getConceptoNafin()+"] tipo_ente_cargo:["  + matrizDispersionVO.getTipoEnteCargo() + "] ente_cargo:["  + matrizDispersionVO.getEnteCargo()+"]");
		LOGGER.info("concepto abono:[" + matrizDispersionVO.getConceptoNafin()+"] tipo_ente_abono:["  + matrizDispersionVO.getTipoEnteAbono() + "] ente_abono:["  + matrizDispersionVO.getEnteAbono()+"]");
		sq.append(" select id,concepto_nafin,operacion_nafin,mayor_c,s1_c,s2_c,s3_c,s4_c,s5_c,tipo_ente_cargo,ente_cargo, ");
		sq.append(" mayor_a,s1_a,s2_a,s3_a,s4_a,s5_a,tipo_ente_abono,ente_abono,texto_nafin from matriz_dispersion ");
		sq.append(" where (concepto_nafin = ? and tipo_ente_cargo = ? and ente_cargo = ?) ");
		sq.append(" OR (concepto_nafin = ? and tipo_ente_abono = ? and ente_abono = ?)");
		Query query = entityManager.createNativeQuery(sq.toString());
		query.setParameter(1, matrizDispersionVO.getConceptoNafin());
		query.setParameter(2, matrizDispersionVO.getTipoEnteCargo());
		query.setParameter(3, matrizDispersionVO.getEnteCargo());
		query.setParameter(4, matrizDispersionVO.getConceptoNafin());
		query.setParameter(5, matrizDispersionVO.getTipoEnteAbono());
		query.setParameter(6, matrizDispersionVO.getEnteAbono());
		
		List<Object[]> temp = query.getResultList();

		LOGGER.info("query matriz dispersion:  " + sq.toString());

		
		
		if (temp != null && temp.size() > 0) {
			
			for (Object[] obj : temp) {

				MatrizDispersion resultado = new MatrizDispersion();
				resultado.setId(obj[0] != null ? ((Integer) obj[0]): null);
				resultado.setConceptoNafin(obj[1] != null ? ((Integer) obj[1]): null);
				resultado.setOperacionNafin(obj[2] != null ? ((Integer) obj[2]) : null);
				resultado.setMayorC(obj[3] != null ? (Integer) obj[3] : null);
				resultado.setS1C(obj[4] != null ? (Integer) obj[4] : null);
				resultado.setS2C(obj[5] != null ? (Integer) obj[5] : null);
				resultado.setS3C(obj[6] != null ? (Integer) obj[6] : null);
				resultado.setS4C(obj[7] != null ? (Integer) obj[7] : null);
				resultado.setS5C(obj[8] != null ? (Integer) obj[8] : null);
				resultado.setTipoEnteCargo(obj[9] != null ? (Integer) obj[9] : null);
				resultado.setEnteCargo(obj[10] != null ? (String) obj[10] : null);
				resultado.setMayorA(obj[11] != null ? (Integer) obj[11] : null);
				resultado.setS1A(obj[12] != null ? (Integer) obj[12] : null);
				resultado.setS2A(obj[13] != null ? (Integer) obj[13] : null);
				resultado.setS3A(obj[14] != null ? (Integer) obj[14] : null);
				resultado.setS4A(obj[15] != null ? (Integer) obj[15] : null);
				resultado.setS5A(obj[16] != null ? (Integer) obj[16] : null);
				resultado.setTipoEnteAbono(obj[17] != null ? (Integer) obj[17] : null);
				resultado.setEnteAbono(obj[18] != null ? (String) obj[18] : null);
				resultado.setTextoNafin(obj[19] != null ? (String) obj[19] : null);
				
				listaMatrizDispersion.add(resultado);
				
			}
		}

	return listaMatrizDispersion;
	}
	
	
	
	
	
	
	
	
	
	
	

}
