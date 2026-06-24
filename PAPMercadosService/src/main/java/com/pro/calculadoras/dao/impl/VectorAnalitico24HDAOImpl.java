package com.pro.calculadoras.dao.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.VectorAnalitico24HDao;
import com.pro.calculadoras.entity.VectorAnalitico24H; 

@Repository
public class VectorAnalitico24HDAOImpl implements VectorAnalitico24HDao {

	private final static Logger LOGGER = LoggerFactory.getLogger(VectorAnalitico24HDAOImpl.class);
 
	@PersistenceContext(unitName = "calc")
	private EntityManager entityManager;

	@Override
	public List<VectorAnalitico24H> findListVectorAnalitico(String tasa, String moneda, String fechaini,
			String fechafin, String calificacion) {
		List<VectorAnalitico24H> listVector24 = new ArrayList<VectorAnalitico24H>();
 
		StringBuffer sql = new StringBuffer();
 
		if(moneda.equals("Real")){
			moneda="<>";
		}else{
			moneda="=";
		}
		
		
		sql.append(
				"select  Fecha_archivo,  AVG("+tasa+") as promedioSobretasa,  MIN("+tasa+") as minSobretasa ,  MAX("+tasa+") as maxSobretasa from VectorAnalitico24H  \n");
		sql.append(" where   moneda_emision "+moneda+" 'MUD' and Fitch='"+calificacion+"' and Fecha_archivo between '"+fechaini+"' and '"+fechafin+"' \n"); 
		
		sql.append("GROUP BY Fecha_archivo \n");

		LOGGER.info("query--<" + sql.toString());

		Query query = entityManager.createNativeQuery(sql.toString());
		// query.setParameter("fechaArchivo", fechaArchivo);
		List<Object[]> temp = query.getResultList();

		if (temp != null && temp.size() > 0) {

			for (Object[] obj : temp) {
				VectorAnalitico24H vector24H = new VectorAnalitico24H();
				vector24H.setFechaArchivo(obj[0] != null ? (Date) obj[0] : null);
				vector24H.setSobretasaProm(obj[1] != null ? ((BigDecimal) obj[1]).doubleValue() : null);
				vector24H.setSobretasaMin(obj[2] != null ? ((BigDecimal) obj[2]).doubleValue() : null);

				vector24H.setSobretasaMax(obj[3] != null ? ((BigDecimal) obj[3]).doubleValue() : null);
				listVector24.add(vector24H);
			}
		}

		return listVector24;
	}

}
