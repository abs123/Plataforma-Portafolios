package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.MovimientosCustodio;
import com.pro.calculadoras.dao.MovimientosCustodioDAO;

@Repository
public class MovimientosCustodioDAOImpl implements MovimientosCustodioDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;





	@SuppressWarnings("unchecked")
	@Override
	public List<MovimientosCustodio> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<MovimientosCustodio> listaMovimientosCustodio = new ArrayList<MovimientosCustodio>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("fondo,  \n");
		sql.append("'' as tipoInversion,  \n");
		sql.append("'' as tipoValor, \n");
		sql.append("CASE WHEN mc.Emisora = 'BONDELD'  THEN 'BONDESD' ELSE mc.Emisora END AS Emisora, \n");
		sql.append("mc.Serie,  \n");
		sql.append("SUM(mc.posicion) as titulos, mc.Liquidacion, mc.fecha_archivo,mc.derecho as tipoMovimiento, \n");
		sql.append("'Derecho' AS operacion \n");
		sql.append("from DerechosAplicados AS mc where mc.posicion > 0 and mc.fecha_archivo = :fechaArchivo and mc.derecho != 'AMORTIZACION' \n"); 
		sql.append("group by mc.fondo, mc.Emisora, mc.Serie, mc.Fecha_archivo, mc.Liquidacion,mc.derecho ");
		sql.append("order by mc.fondo, mc.emisora, mc.serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				MovimientosCustodio movimientosCustodio = new MovimientosCustodio();
				movimientosCustodio.setFondo(obj[0] != null ? (String)obj[0] : null);
				movimientosCustodio.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				movimientosCustodio.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				movimientosCustodio.setEmisora(obj[3] != null ? (String)obj[3] : null);
				movimientosCustodio.setSerie(obj[4] != null ? (String)obj[4] : null);
				movimientosCustodio.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				movimientosCustodio.setFechaLiquidacion(obj[6] != null ? (Date)obj[6] : null);
				movimientosCustodio.setFechaArchivo(obj[7] != null ? (Date)obj[7] : null);
				movimientosCustodio.setTipoMovimiento(obj[8] != null ? (String)obj[8] : null);
				movimientosCustodio.setOperacion(obj[9] != null ? (String)obj[9] : null);
				listaMovimientosCustodio.add(movimientosCustodio);
			}
		}

		return listaMovimientosCustodio;
	}
}
