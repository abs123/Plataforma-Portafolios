package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.MovimientosCovaf;
import com.pro.calculadoras.dao.MovimientosCovafDAO;

@Repository
public class MovimientosCovafDAOImpl implements MovimientosCovafDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	@SuppressWarnings("unchecked")
	@Override
	public List<MovimientosCovaf> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<MovimientosCovaf> listaMovimientosCovaf = new ArrayList<MovimientosCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("mc.fondo,  \n");
		sql.append("CASE WHEN mc.tipoInversion = 'Directo'  THEN 'D' ELSE 'R' END AS tipoInversion,  \n");
		sql.append("mc.tv as tipoValor, mc.emisora, mc.serie,  \n");
		sql.append("mc.titulos as titulos, mc.fechaLiquidacion, mc.fecha_archivo, mc.tipoMovimiento, \n");
		sql.append("CASE WHEN mc.tipomovimiento = 'Vencimiento de Emisora'   THEN 'Venta' ELSE mc.tipomovimiento END AS operacion \n");
		sql.append("from MovimientosCovaf AS mc where mc.fecha_archivo = :fechaArchivo \n"); 
		sql.append("and mc.fondo != 'FANVIT24H' \n");  
		sql.append("order by mc.fondo, mc.tipoInversion, mc.tv, mc.emisora, mc.serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				MovimientosCovaf movimientosCovaf = new MovimientosCovaf();
				movimientosCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				movimientosCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				movimientosCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				movimientosCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				movimientosCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				movimientosCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				movimientosCovaf.setFechaLiquidacion(obj[6] != null ? (Date)obj[6] : null);
				movimientosCovaf.setFechaArchivo(obj[7] != null ? (Date)obj[7] : null);
				movimientosCovaf.setTipoMovimiento(obj[8] != null ? (String)obj[8] : null);
				movimientosCovaf.setOperacion(obj[9] != null ? (String)obj[9] : null);
				listaMovimientosCovaf.add(movimientosCovaf);
			}
		}

		return listaMovimientosCovaf;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<MovimientosCovaf> getMovimientosAgrupadoByFechaArchivo(Date fechaArchivo){
		List<MovimientosCovaf> listaMovimientosCovaf = new ArrayList<MovimientosCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("mc.fondo,  \n");
		sql.append("CASE WHEN mc.tipoInversion = 'Directo'  THEN 'D' ELSE 'R' END AS tipoInversion,  \n");
		sql.append("mc.tv as tipoValor, mc.emisora, mc.serie,  \n");
		sql.append("sum(mc.titulos) as titulos, mc.fechaLiquidacion, mc.fecha_archivo, mc.tipoMovimiento, \n");
		sql.append("'MovimientoCovaf' operacion \n");
		
		sql.append("from MovimientosCovaf AS mc where mc.fecha_archivo = :fechaArchivo \n"); 
		sql.append("and mc.fondo != 'FANVIT24H' \n");  
		sql.append("group by mc.fondo, mc.tipoMovimiento, CASE WHEN mc.tipoInversion = 'Directo'  THEN 'D' ELSE 'R' END, mc.tv, mc.emisora, mc.serie, mc.fecha_archivo, mc.fechaLiquidacion ");
		sql.append("order by mc.fondo, mc.tipoMovimiento, CASE WHEN mc.tipoInversion = 'Directo'  THEN 'D' ELSE 'R' END, mc.tv, mc.emisora, mc.serie desc \n");

		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				MovimientosCovaf movimientosCovaf = new MovimientosCovaf();
				movimientosCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				movimientosCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				movimientosCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				movimientosCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				movimientosCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				movimientosCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				movimientosCovaf.setFechaLiquidacion(obj[6] != null ? (Date)obj[6] : null);
				movimientosCovaf.setFechaArchivo(obj[7] != null ? (Date)obj[7] : null);
				movimientosCovaf.setTipoMovimiento(obj[8] != null ? (String)obj[8] : null);
				movimientosCovaf.setOperacion(obj[9] != null ? (String)obj[9] : null);
				listaMovimientosCovaf.add(movimientosCovaf);
			}
		}

		return listaMovimientosCovaf;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<MovimientosCovaf> getMovimientosSinTvDesAgrupadosByFechaArchivo(Date fechaArchivo){
		List<MovimientosCovaf> listaMovimientosCovaf = new ArrayList<MovimientosCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("mc.fondo,  \n");
		sql.append("'' AS tipoInversion,  \n");
		sql.append("'' as tipoValor, mc.emisora, mc.serie,  \n");
		sql.append("mc.titulos as titulos, mc.fechaLiquidacion, mc.fecha_archivo, '' as tipoMovimiento, \n");
		sql.append("'' AS operacion \n");
		sql.append("from MovimientosCovaf AS mc where mc.fecha_archivo = :fechaArchivo \n"); 
		sql.append("order by mc.fondo, mc.tipoInversion, mc.tv, mc.emisora, mc.serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				MovimientosCovaf movimientosCovaf = new MovimientosCovaf();
				movimientosCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				movimientosCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				movimientosCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				movimientosCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				movimientosCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				movimientosCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				movimientosCovaf.setFechaLiquidacion(obj[6] != null ? (Date)obj[6] : null);
				movimientosCovaf.setFechaArchivo(obj[7] != null ? (Date)obj[7] : null);
				movimientosCovaf.setTipoMovimiento(obj[8] != null ? (String)obj[8] : null);
				movimientosCovaf.setOperacion(obj[9] != null ? (String)obj[9] : null);
				listaMovimientosCovaf.add(movimientosCovaf);
			}
		}

		return listaMovimientosCovaf;
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<MovimientosCovaf> getMovimientosSinTvByFechaArchivo(Date fechaArchivo){
		List<MovimientosCovaf> listaMovimientosCovaf = new ArrayList<MovimientosCovaf>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("'' AS fondo,  \n");
		sql.append("'' AS tipoInversion,  \n");
		sql.append("'' as tipoValor, \n");
		sql.append("CASE WHEN mc.Emisora = 'BONDELD'  THEN 'BONDESD' ELSE mc.Emisora END AS Emisora, \n");
		sql.append("mc.Serie,  \n");
		sql.append("sum(mc.titulos) as titulos, mc.fechaLiquidacion, mc.fecha_archivo, '' as tipoMovimiento, \n");
		sql.append("'' AS operacion \n");
		sql.append("from MovimientosCovaf AS mc where mc.fecha_archivo = :fechaArchivo \n"); 
		sql.append("group by mc.emisora, mc.serie, mc.fecha_archivo, mc.fechaLiquidacion ");
		sql.append("order by mc.emisora, mc.serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				MovimientosCovaf movimientosCovaf = new MovimientosCovaf();
				movimientosCovaf.setFondo(obj[0] != null ? (String)obj[0] : null);
				movimientosCovaf.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				movimientosCovaf.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				movimientosCovaf.setEmisora(obj[3] != null ? (String)obj[3] : null);
				movimientosCovaf.setSerie(obj[4] != null ? (String)obj[4] : null);
				movimientosCovaf.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				movimientosCovaf.setFechaLiquidacion(obj[6] != null ? (Date)obj[6] : null);
				movimientosCovaf.setFechaArchivo(obj[7] != null ? (Date)obj[7] : null);
				movimientosCovaf.setTipoMovimiento(obj[8] != null ? (String)obj[8] : null);
				movimientosCovaf.setOperacion(obj[9] != null ? (String)obj[9] : null);
				listaMovimientosCovaf.add(movimientosCovaf);
			}
		}

		return listaMovimientosCovaf;
	}
}
