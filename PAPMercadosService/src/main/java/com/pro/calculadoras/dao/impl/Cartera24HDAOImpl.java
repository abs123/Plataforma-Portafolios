package com.pro.calculadoras.dao.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.Cartera24HDAO;
import com.pro.calculadoras.dao.Cartera24HJPA;
import com.pro.calculadoras.entity.Cartera24H;

@Repository
public class Cartera24HDAOImpl implements Cartera24HDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;

	@Autowired
	Cartera24HJPA cartera24HJPA;

	@Override
	public Double getCostoTotalAdquisicion(Date fecha, String cartera) {
		Double resultado = new Double(0);;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		StringBuffer sql = new StringBuffer();

		sql.append("SELECT ISNULL(SUM(Resultado_por_valuacion),0)  FROM CARTERA24H WHERE TV IN (").append(cartera).append(") AND FECHA_ARCHIVO = '").append(sdf.format(fecha)).append("'");

		Query query = entityManager.createNativeQuery(sql.toString());
		try{

			resultado = Double.valueOf(query.getSingleResult().toString());
		}catch(NumberFormatException nfe){
			nfe.printStackTrace();
		}
		return resultado;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Cartera24H> getCartera24ByFechaArchivo(Date fechaArchivo){
		List<Cartera24H> listaCartera24H = new ArrayList<Cartera24H>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT c.fondo, tipoInversion, tipoValor, emisora, serie, sum(c.titulos)  \n"); 
		sql.append("from Cartera24H c where fechaArchivo = :fechaArchivo \n"); 
		sql.append("and c.fondo != 'FANVIT24H' \n");  
		sql.append("GROUP BY fondo, tipoInversion, tipoValor, emisora, serie  \n");
		sql.append("ORDER BY fondo, tipoInversion, tipoValor, emisora, serie desc \n");
		Query query = entityManager.createQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){

			for(Object[] obj:temp){
				Cartera24H cartera24H = new Cartera24H();
				cartera24H.setFondo(obj[0] != null ? (String)obj[0] : null);
				cartera24H.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				cartera24H.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				cartera24H.setEmisora(obj[3] != null ? (String)obj[3] : null);
				cartera24H.setSerie(obj[4] != null ? (String)obj[4] : null);
				cartera24H.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				listaCartera24H.add(cartera24H);
			}
		}

		return listaCartera24H;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Cartera24H> getCartera24DesagrupadoByFechaArchivo(Date fechaArchivo){
		List<Cartera24H> listaCartera24H = new ArrayList<Cartera24H>();
		StringBuffer sql = new StringBuffer();
		sql.append("from Cartera24H c where fechaArchivo = :fechaArchivo \n"); 
		sql.append("and c.fondo != 'FANVIT24H' \n");  
		sql.append("order by fondo, tipoInversion, tipoValor, emisora, serie desc \n");
		Query query = entityManager.createQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		listaCartera24H = (List<Cartera24H>)query.getResultList();

		return listaCartera24H;
	}



	@Override
	public Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo){
		Boolean tiene = false;
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT count(*) as numero \n"); 
		sql.append("from Cartera24H c  where fechaArchivo = :fechaArchivo \n"); 
		sql.append("group by fondo, tipo_inver, tv, emisora, serie, fecha_archivo  \n");
		sql.append("having tipo_inver='D' and count(*) > 1  \n");
		Query query = entityManager.createQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);

		Object obj = null;

		try{
			obj = query.getSingleResult();
		}catch(NoResultException nre){
			//			nre.printStackTrace();
		}
		
		int contador = 0;

		contador = (int) (obj != null ? ((Number)obj).longValue(): 0);
		if(contador > 0)
			tiene = true;

		return tiene;
	}

}
