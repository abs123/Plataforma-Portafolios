package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.CarteraLiquidadaCovafDAO;
import com.pro.calculadoras.entity.CarteraLiquidadaCovaf;

@Repository
public class CarteraLiquidadaCovafDAOImpl implements CarteraLiquidadaCovafDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	@SuppressWarnings("unchecked")
	@Override
	public List<CarteraLiquidadaCovaf> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<CarteraLiquidadaCovaf> listaCarteraLiquidadaCovaf = new ArrayList<CarteraLiquidadaCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("'' as Fondo, \n");
		sql.append("'' as tipoInversion, \n");
		sql.append("mc.Tv as tipoValor,  \n");
		sql.append("CASE WHEN mc.Emisora = 'BONDESD' OR mc.Emisora = 'BONDESF' OR mc.Emisora = 'CETES' OR mc.Emisora = 'UDIBONOS' OR mc.Emisora = 'UDIBONO' OR mc.Emisora = 'BONOS' OR mc.Emisora = 'BONDESG' THEN 'GOBFED'  ELSE mc.Emisora END AS Emisora, \n");
		sql.append("mc.Serie,  \n");
		sql.append("sum(mc.titulosFechaLiquidacion) as titulos, \n");
		sql.append("mc.Fecha_archivo as fechaArchivo, \n");
		sql.append("'' AS operacion  \n");
		sql.append("from CarteraLiquidadaCovaf AS mc where mc.Fecha_archivo = :fechaArchivo and fondo NOT IN ('FINVIT') \n"); 
		sql.append("group by mc.Tv, mc.emisora, mc.serie, mc.Fecha_archivo ");
		sql.append("order by mc.Tv, mc.Emisora, mc.Serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				CarteraLiquidadaCovaf CarteraLiquidadaCovaf = new CarteraLiquidadaCovaf();
				CarteraLiquidadaCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				CarteraLiquidadaCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				CarteraLiquidadaCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				CarteraLiquidadaCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				CarteraLiquidadaCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				CarteraLiquidadaCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				CarteraLiquidadaCovaf.setFechaArchivo(obj[6] != null ? (Date)obj[6] : null);
				CarteraLiquidadaCovaf.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaCarteraLiquidadaCovaf.add(CarteraLiquidadaCovaf);
			}
		}

		return listaCarteraLiquidadaCovaf;
	}
	

	@SuppressWarnings("unchecked")
	@Override
	public Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo){
		Boolean tiene = false;
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT count(*) as numero \n"); 
		sql.append("from CarteraLiquidadaCovaf c  where fechaArchivo = :fechaArchivo \n"); 
		sql.append("group by fondo, TipoInversion, tv, emisora, serie, fecha_archivo  \n");
		sql.append("having count(*) > 1  \n");
		Query query = entityManager.createQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		List<Object[]> temp = query.getResultList();
		Integer contador = 0;
		
		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				contador = obj[0] != null ? ((Number)obj[0]).intValue() : 0;
				if(contador > 0){
					tiene = true;
					break;							
				}
			}
		}
		
		return tiene;
	}
}
