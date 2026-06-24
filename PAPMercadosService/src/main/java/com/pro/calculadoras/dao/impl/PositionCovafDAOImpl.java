package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.PositionCovafDAO;
import com.pro.calculadoras.entity.PositionCovaf;

@Repository
public class PositionCovafDAOImpl implements PositionCovafDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	@SuppressWarnings("unchecked")
	@Override
	public List<PositionCovaf> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<PositionCovaf> listaPositionCovaf = new ArrayList<PositionCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("mc.Fondo,  \n");
		sql.append("CONVERT(VARCHAR, mc.UdfChar1)  tipoInversion,  \n");
		sql.append("mc.Tv as tipoValor, mc.Emisora, mc.Serie,  \n");
		sql.append("mc.QtySod as titulos, \n");
		sql.append("mc.Fecha_archivo as fechaArchivo, \n");
		sql.append("'Comparar' AS operacion \n");
		sql.append("from PositionCovaf AS mc where mc.Fecha_archivo = :fechaArchivo \n"); 
		sql.append("and mc.Fondo != 'FANVIT24H' \n");
		sql.append("order by mc.Fondo, mc.UdfChar1, mc.Tv, mc.Emisora, mc.Serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				PositionCovaf positionCovaf = new PositionCovaf();
				positionCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				positionCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				positionCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				positionCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				positionCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				positionCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				positionCovaf.setFechaArchivo(obj[6] != null ? (Date)obj[6] : null);
				positionCovaf.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaPositionCovaf.add(positionCovaf);
			}
		}

		return listaPositionCovaf;
	}
}
