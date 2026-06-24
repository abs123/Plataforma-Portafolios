package com.pro.calculadoras.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.CarteraLiquidadaCustodioDAO;
import com.pro.calculadoras.entity.CarteraLiquidadaCustodio;

@Repository
public class CarteraLiquidadaCustodioDAOImpl implements CarteraLiquidadaCustodioDAO{

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	private final Logger LOGGER = LoggerFactory.getLogger(CarteraLiquidadaCustodioDAOImpl.class);
	
	@SuppressWarnings("unchecked")
	@Override
	public List<CarteraLiquidadaCustodio> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<CarteraLiquidadaCustodio> listaCarteraLiquidadaCustodio = new ArrayList<CarteraLiquidadaCustodio>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("'' as Fondo,  \n");
		sql.append("'' as tipoInversion,  \n");
		sql.append("mc.tv as tipoValor,  \n");
		sql.append("CASE WHEN mc.Emisora = 'BONDESD' OR mc.Emisora = 'BONDESF' OR mc.Emisora = 'CETES' OR mc.Emisora = 'UDIBONOS' OR mc.Emisora = 'UDIBONO' OR mc.Emisora = 'BONOS' THEN 'GOBFED' ELSE mc.Emisora END AS Emisora, \n");
		sql.append("mc.Serie,  \n");
		sql.append("sum(mc.Posicion) as titulos, \n");
		sql.append("mc.Fecha_archivo as fechaArchivo, \n");
		sql.append("'' AS operacion \n");
		sql.append("from CarteraLiquidadaCustodio AS mc where mc.Fecha_archivo = :fechaArchivo \n"); 
		sql.append("AND mc.Fondo != 'FANVIT24H' \n"); 
		sql.append("group by mc.tv , mc.emisora, mc.Serie, mc.Fecha_archivo \n");
		sql.append("order by mc.tv , mc.Emisora desc \n");
		LOGGER.debug(sql.toString());
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				CarteraLiquidadaCustodio carteraLiquidadaCustodio = new CarteraLiquidadaCustodio();
				carteraLiquidadaCustodio.setFondo(obj[0] != null ? (String)obj[0] : null);
				carteraLiquidadaCustodio.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				carteraLiquidadaCustodio.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				carteraLiquidadaCustodio.setEmisora(obj[3] != null ? (String)obj[3] : null);
				carteraLiquidadaCustodio.setSerie(obj[4] != null ? (String)obj[4] : null);
				carteraLiquidadaCustodio.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				carteraLiquidadaCustodio.setFechaArchivo(obj[6] != null ? (Date)obj[6] : null);
				carteraLiquidadaCustodio.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaCarteraLiquidadaCustodio.add(carteraLiquidadaCustodio);
			}
		}

		return listaCarteraLiquidadaCustodio;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<CarteraLiquidadaCustodio> getMovimientosByFechaArchivoposteriorCambio1ISP(Date fechaArchivo){
		List<CarteraLiquidadaCustodio> listaCarteraLiquidadaCustodio = new ArrayList<CarteraLiquidadaCustodio>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT  \n");
		sql.append("'' as Fondo,  \n");
		sql.append("'' as tipoInversion,  \n");
		sql.append("case when mc.tv = '1I' then '1ISP' else mc.tv end as tipoValor,  \n");
		sql.append("CASE WHEN mc.Emisora = 'BONDESD' OR mc.Emisora = 'BONDESF' OR mc.Emisora = 'CETES' OR mc.Emisora = 'UDIBONOS' OR mc.Emisora = 'UDIBONO' OR mc.Emisora = 'BONOS' THEN 'GOBFED' ELSE mc.Emisora END AS Emisora, \n");
		sql.append("mc.Serie,  \n");
		sql.append("sum(mc.Posicion) as titulos, \n");
		sql.append("mc.Fecha_archivo as fechaArchivo, \n");
		sql.append("'' AS operacion \n");
		sql.append("from CarteraLiquidadaCustodio AS mc where mc.Fecha_archivo = :fechaArchivo \n"); 
		sql.append("AND mc.Fondo != 'FANVIT24H' \n"); 
		sql.append("group by case when mc.tv = '1I' then '1ISP' else mc.tv end, mc.emisora, mc.Serie, mc.Fecha_archivo \n");
		sql.append("order by case when mc.tv = '1I' then '1ISP' else mc.tv end, mc.Emisora desc \n");
		LOGGER.debug(sql.toString());
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaArchivo", fechaArchivo);
		
		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			
			for(Object[] obj:temp){
				CarteraLiquidadaCustodio carteraLiquidadaCustodio = new CarteraLiquidadaCustodio();
				carteraLiquidadaCustodio.setFondo(obj[0] != null ? (String)obj[0] : null);
				carteraLiquidadaCustodio.setTipoInversion(obj[1] != null ? (String)obj[1] : null);
				carteraLiquidadaCustodio.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				carteraLiquidadaCustodio.setEmisora(obj[3] != null ? (String)obj[3] : null);
				carteraLiquidadaCustodio.setSerie(obj[4] != null ? (String)obj[4] : null);
				carteraLiquidadaCustodio.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				carteraLiquidadaCustodio.setFechaArchivo(obj[6] != null ? (Date)obj[6] : null);
				carteraLiquidadaCustodio.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaCarteraLiquidadaCustodio.add(carteraLiquidadaCustodio);
			}
		}

		return listaCarteraLiquidadaCustodio;
	}
}
