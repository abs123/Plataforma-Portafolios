package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.MonitoreoOrdenesDAO;
import com.pro.pap.mercados.entity.BitacoraOperaciones;


@Repository
public class MonitoreoOrdenesDAOImpl implements MonitoreoOrdenesDAO {

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoDAOImpl.class);
    @Autowired
	private BitacoraActividadService bitacoraActividadesService;

	/**
	 * Obtener listado de ordenes monitoreo de ordenes por estatus 
	 * @return
	 */
	
	@Override
	public List<BitacoraOperaciones> obtenerMonitoreoOrdenes(Integer idEstatus) {
		LOGGER.info("idEstatus: [" + idEstatus + "]");
		List<BitacoraOperaciones> listaOrdenes = null;
		StringBuilder sq = new StringBuilder();
		try {

			sq.append("declare @tiempo1N int,@tiempo2N int; ");
			sq.append("select @tiempo1N =tiempo  from configuracion_mejor_ejecucion where acronimo = '1N'; ");
			sq.append("select @tiempo2N =tiempo  from configuracion_mejor_ejecucion where acronimo = '1NP';  ");
			sq.append("select *, iif(tiempoRestante<=0, '00:00', concat(right(concat('00' , tiempoRestante/60),2) ,':',right(concat('00' , tiempoRestante%60),2))) tiempo from (  ");
			sq.append("select distinct bi.id_orden_crims,pm.cvePortafolio,pm.usuario,  pm.TipoMovimiento,STRING_AGG(pm.tipoValor, ',') tipoValor,iif(pm.tipoMovimiento like 'R' ,sum(0),avg(pm.PrecioSucio))PrecioSucio,AVG(ALL pm.tasa)tasa, sum(pm.Titulos) ");                             
			sq.append(" titulos,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura, ");
			sq.append("pm.tipo_ejecucion,pm.FechaOperacion,  pm.hora_concertacion,pm.medio_concertacion,pm.extension_confirmacion,avg(pm.Monto) monto,sum(pm.MontoSucio) montoSucio,pm.MonedaInstrumento,  estatus.descripcion as estatus,bi.id_estatus ");
			sq.append(" ,DATEDIFF(minute,dateadd(day,(select coalesce( count(*),0) from CatalogoDiasInhabiles where  fecha between bi.fecha_evento and getdate()),bi.fecha_evento),getdate()) minutosTranscurridos  ");
			sq.append(",coalesce(case when bi.id_estatus  = 1 then @tiempo1N-DATEDIFF(minute,dateadd(day,(select coalesce( count(*),0) from CatalogoDiasInhabiles where  fecha between bi.fecha_evento and getdate()),bi.fecha_evento),getdate()) ");
			sq.append("when bi.id_estatus  = 3 then @tiempo2N-DATEDIFF(minute,dateadd(day,(select coalesce( count(*),0) from CatalogoDiasInhabiles where  fecha between bi.fecha_evento and getdate()),bi.fecha_evento),getdate()) end,0)tiempoRestante ");
			sq.append("from bitacora_mejor_ejecucion bi ");
			sq.append("inner join cat_estatus_mejor_ejecucion estatus on bi.id_estatus = estatus.id_estatus ");
			sq.append("inner join portafoliomovimiento pm on pm.id_orden_crims = bi.id_orden_crims ");
			sq.append("inner join cat_evento_mejor_ejecucion evento on bi.id_evento = evento.id_evento ");

			if (idEstatus == null) {
				sq.append(" WHERE bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep  ");
				sq.append(" where bmep.id_evento not in ("+ ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO + "," + ConstantesMejorEjecucion.CARGA_ARCHIVO + ") and bi.id_orden_crims  = bmep.id_orden_crims ) ");
				sq.append("	group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion, "); 
				sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");

			} else {

				switch (idEstatus) { 
				case 1 :

					sq.append(" where bi.id_estatus = 1   and bi.id_evento  =  " + ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS +" ");
					sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where  bmep.id_orden_crims = bi.id_orden_crims and bmep. id_Estatus in (2,3,4,5))   ");
					sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion,  ");
					sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
				 
					break;

				case 2:
					sq.append(" where bi.id_estatus = 2 ");
					sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
					sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
					sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
					sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion,  ");
					sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
				
					break;

				case 3:
					sq.append(" where bi.id_estatus = 3 ");
					sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
					sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
					sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
					sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion,  ");
					sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
				 
					break;

				case 4 :
					sq.append(" where bi.id_estatus = 4 ");
					sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
					sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
					sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
					sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion,  ");
					sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
					 
					break;

				case 5 :
					sq.append(" where bi.id_estatus = 5 ");
					sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
					sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
					sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
					sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion,  ");
					sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
					
					break;	



				}
				
			}

			sq.append(" ) as a order by FechaOperacion desc  ");
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora_mejor_ejecucion", sq.toString());



			LOGGER.info("query obtener lista operaciones:  " + sq.toString());

			Query query = this.entityManager.createNativeQuery(sq.toString());
			List<Object[]> temp = query.getResultList();
			
			
			
			if (temp != null && temp.size() > 0) {
				
				LOGGER.info("query :" + temp.size());

				listaOrdenes = new ArrayList<>();



				for (Object[] obj : temp) {
					BitacoraOperaciones resultado = new BitacoraOperaciones();

					resultado.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setUsuario(obj[2] != null ? (String) obj[2] : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setPrecioSucio(obj[5] != null ? ((Number) obj[5]).doubleValue() : 0D);
					resultado.setTasas(obj[6] != null ? ((Number) obj[6]).doubleValue() : 0D);
					resultado.setTitulos(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setContraparte(obj[8] != null ? (String) obj[8] : null);
					resultado.setTipoMercado(obj[9] != null ? (String) obj[9] : null);
					resultado.setTipoPostura(obj[10] != null ? (String) obj[10] : null);
					resultado.setTipoEjecucion(obj[11] != null ? (String) obj[11] : null);
					resultado.setFechaOperacion(obj[12] != null ? (Date) obj[12] : null);
					resultado.setHoraConcertacion(obj[13] != null ? (String) obj[13] : null);
					resultado.setMedioConcertacion(obj[14] != null ? (String) obj[14] : null);
					resultado.setExtensionConfirmacion(obj[15] != null ? (String) obj[15] : null);
					resultado.setMonto(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonedaInstrumento(obj[18] != null ? (String) obj[18] : null);
					resultado.setEstatus(obj[19] != null ? (String) obj[19] : null);
					resultado.setIdEstatus(obj[20] != null ? (Byte) obj[20] : null);
					resultado.setTiempoOrden(obj[23] != null ? (String) obj[23] : null);
					listaOrdenes.add(resultado);
					LOGGER.info("tamanio lista ordenes:" + listaOrdenes.size());
					
					

				}
			
			}else {
				LOGGER.info("query sin datos");
			}
			
		}catch (Exception e){
			LOGGER.error(e.getMessage());
			e.printStackTrace();	
		}
		return listaOrdenes;
	}
}
