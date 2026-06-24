package com.pro.pap.mercados.dao.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.PapParametrosSistemaDAO;

@Repository("papParametrosSistemaDAO")
public class PapParametrosSistemaDAOImpl implements PapParametrosSistemaDAO{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PapParametrosSistemaDAOImpl.class);
	 
	
	@PersistenceContext(unitName="pap")
    private EntityManager entityManager;

	@Override
	public Date getFechaSistema() {
		Query query = entityManager.createNativeQuery("select top 1 fechasistema from papparametrossistema");
		Date f = (Date) query.getSingleResult();
	 
		return new Date(f.getTime());
		
		
	}

	@Override
	public Date getMaxFechaLiquidacion() {
		Query query = entityManager.createNativeQuery("select isnull(max(fechaLiquidacion), (select fechaSistema from PAPParametrosSistema) )  from PortafolioMovimiento where fechaoperacion = (select fechaSistema from PAPParametrosSistema ) ");
		Date f = (Date) query.getSingleResult();
		return new Date(f.getTime());
	}
	
	@Override
	public Date getFechaSistemaxDiasDiferencia(int difDays){
		LOGGER.info("diasDiferencia:  "  + difDays);
		if(difDays < 0){
			LOGGER.info("entra en el if de obtener dias" );
			//la tabla dias inhabiles contiene  los fines de semana 
			Query query = entityManager.createNativeQuery("select max(f.fecha)  from fechas f " + 
					"where  not exists (select * from catalogodiasInhabiles cdi where cdi.fecha = f.fecha )"+ 
					"and f.fecha <= (select  DATEADD(DAY,?,fechasistema) from papparametrossistema fsistema)").setParameter(1, difDays);
					
			Date f = (Date) query.getSingleResult();
			return new Date(f.getTime());
		}else{
			LOGGER.info("entra en el else de obtener dias" );
			return getFechaSistema();
		}
	}
	
	@Override
	public Date getFechaSistemaxDiasFuturosDiferencia(int difDays){
		LOGGER.info("diasDiferencia:  "  + difDays);
		if(difDays > 0){
			//la tabla dias inhabiles contiene  los fines de semana 
			Query query = entityManager.createNativeQuery("select max(f.fecha)  from fechas f " + 
					"where  not exists (select * from catalogodiasInhabiles cdi where cdi.fecha = f.fecha )"+ 
					"and f.fecha <= (select  DATEADD(DAY,?,fechasistema) from papparametrossistema fsistema)").setParameter(1, difDays);
					
			Date f = (Date) query.getSingleResult();
			return new Date(f.getTime());
		}else{
			return getFechaSistema();
		}
	}

	@Override
	public Date getFechaHabilAnterior(){
		Query query = entityManager.createNativeQuery("select top 1 fecha from fechas where fecha < (select fechasistema from papparametrossistema) and fecha not in (select fecha from catalogodiasInhabiles) order by fecha desc");
		Date f = (Date) query.getSingleResult();
		return new Date(f.getTime());
	}
	
	@Override
	public Date getFechaHabilSiguiente(Date fecha){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Query query = entityManager.createNativeQuery("select top 1 fecha from fechas where fecha > '" + sdf.format(fecha) + "' and fecha not in (select fecha from catalogodiasInhabiles) order by fecha asc");
		Date f = (Date) query.getSingleResult();
		return new Date(f.getTime());
	}
	
	@Override
	public Date getFechaHabilAnterior(Date date){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Query query = entityManager.createNativeQuery("select top 1 fecha from fechas where fecha < '" + sdf.format(date) + "' and fecha not in (select fecha from catalogodiasInhabiles) order by fecha desc");
		Date f = (Date) query.getSingleResult();
		return new Date(f.getTime());
	}
	
	@Override
	public List<Date> getListaFechasDesdeFechaHastaFechaSistema(Date fechaInicial) {
		LOGGER.info( "entro " + fechaInicial); 
		List<Date> listaFechas = new ArrayList<>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Query query = entityManager.createNativeQuery("SET DATEFIRST 1; select fecha "
				+ "from fechas where fecha >= ? and fecha <= (select fechaSistema from papparametrossistema) "
				+ "and DATEPART(dw, fecha)  not in (6,7)").setParameter(1, fechaInicial, TemporalType.DATE);
		LOGGER.info("query matriz dispersion:  " + query);
		List<Object> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object obj : temp){
				if(obj != null) {

					try {
						LOGGER.info("" + obj);
						Date f = sdf.parse(obj.toString());
					
						listaFechas.add(f);
					} catch (Exception e) {
						LOGGER.error("Error al obtener la lista de fechas a procesar:" +  e.toString());
						e.printStackTrace();
					}
				}
			}
		}else {
			listaFechas.add(fechaInicial);
		}
		return listaFechas;
	}


	@Override
	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}
	
	
	public boolean ishabil(Date fecha) {
		LOGGER.info("es habil fecha: " + fecha);
		boolean habil = false;
		try {
			Query query = this.entityManager.createNativeQuery("select top 1 fecha from fechas where DATEPART(dw,fecha) not in (1,7) and fecha not in (select fecha from catalogodiasInhabiles where fecha = ?) AND fecha = ? order by fecha desc");
					query.setParameter(1, fecha, TemporalType.DATE);
					query.setParameter(2, fecha, TemporalType.DATE);
			Object obj = query.getSingleResult();
			if (obj != null) {
				habil = true;
			}
		} catch (Exception e) {
			LOGGER.info(e.getMessage());
			e.getStackTrace();
		} 
		LOGGER.info("es habil fecha: " + fecha + ", respuesta:  " + habil);
		return habil;
	}
    
}
