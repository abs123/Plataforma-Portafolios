package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.FindAllOrdenesDAO;
import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.PortafolioMovimiento;

@Repository
public class FindAllOrdenesDAOImpl implements FindAllOrdenesDAO  {

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoDAOImpl.class);
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;


	public List<BitacoraOperaciones> findAllOrdenes(BitacoraOperaciones objBitacoraOperaciones) {
		LOGGER.info("llego al dao: " +  objBitacoraOperaciones.getIdEstatus());
		List<BitacoraOperaciones> listaOrdenes = new ArrayList();
		StringBuilder sq = new StringBuilder();
		
		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");


		sq.append(" select distinct pm.id_orden_crims,pm.cvePortafolio,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento, ");
		sq.append("	STRING_AGG(pm.tipoValor, ',') tipoValor,STRING_AGG(pm.emisora, ',') emisora,STRING_AGG(pm.serie, ',') serie, ");
		sq.append(" iif(pm.tipoMovimiento like '%R%' ,sum(0),avg(pm.PrecioSucio))PrecioSucio, ");
		sq.append(" sum(pm.Titulos) titulos,pm.Contraparte,pm.Usuario,AVG(ALL pm.tasa)tasa,avg(pm.Monto) monto, sum(pm.MontoSucio) montoSucio,");
		sq.append(" pm.hora_concertacion,pm.medio_concertacion,pm.extension_confirmacion,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,bi.id_estatus, ");
		sq.append(" (select top 1 correo from securityuser where usuariocrims = pm.usuario) correo,pm.MonedaOperacion  "); 

		sq.append(" ,iif((select count(bi.id_estatus) from bitacora_mejor_ejecucion bi , cat_evento_mejor_ejecucion evento "); 
		sq.append(" where evento.id_evento  =  bi.id_evento and bi.id_Evento  = "+ ConstantesMejorEjecucion.SE_SOLICITA_PRORROGA +" and bi.id_orden_crims = pm.id_orden_crims  "); 
		sq.append(" and bi.id_bitacora in (select  max(id_bitacora ) from bitacora_mejor_ejecucion bip where bip.id_orden_crims =  bi.id_orden_crims and bi.id_evento not in  ("+ ConstantesMejorEjecucion.CARGA_ARCHIVO +","+ ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ ConstantesMejorEjecucion.DESCARGA_ARCHIVO+")))=0,0,1) tieneProrroga "); 
		
		sq.append(" ,(select  count(*) from archivo_Mejor_Ejecucion ame where ame.id_orden_crims = pm.id_orden_crims) no_archivos "); 
		sq.append(" ,(select  count(*) from comentarios_mejor_ejecucion ame where ame.id_orden_crims = pm.id_orden_crims) no_comentarios "); 
		sq.append(" ,( select count(*) from bitacora_mejor_ejecucion bi inner join cat_evento_mejor_ejecucion evento  on bi.id_evento = evento.id_evento where id_orden_crims = pm.id_orden_crims ) no_logs "); 
		
		sq.append(" from bitacora_mejor_ejecucion bi ");
		sq.append(" inner join PortafolioMovimiento pm on pm.id_orden_crims = bi.id_orden_crims ");
		sq.append(" inner join cat_estatus_mejor_ejecucion estatus on bi.id_estatus = estatus.id_estatus ");
		sq.append(" where 1 = 1");

		if(objBitacoraOperaciones.getFechaOperacion() != null) {
			sq.append(" and fechaOperacion = '"+formato.format(objBitacoraOperaciones.getFechaOperacion())+"' ");
		}
		
		
		if(objBitacoraOperaciones.getFechaLiquidacion() != null) {
			sq.append(" and fechaLiquidacion = '"+formato.format(objBitacoraOperaciones.getFechaLiquidacion())+"' ");
		}
		
		
		if (objBitacoraOperaciones.getIdEstatus() == null) {
			sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep  ");
			sq.append(" where bmep.id_evento not in ("+ ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO + "," + ConstantesMejorEjecucion.CARGA_ARCHIVO + ") and bi.id_orden_crims  = bmep.id_orden_crims ) ");

			sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, ");
			sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion  ");
			sq.append(" order by bi.id_estatus ");



		} else {

			switch (objBitacoraOperaciones.getIdEstatus()) {
			case 1:

				sq.append(" and bi.id_estatus = 1 ");
				sq.append(" and bi.id_evento  =  " + ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS +" ");
				sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where  bmep.id_orden_crims = pm.id_orden_crims and bmep. id_Estatus in (2,3,4,5)) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, ");
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion ");
				break;

			case 2:
				sq.append(" and bi.id_estatus = 2 ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion  ");

				break;

			case 3:
				sq.append(" and bi.id_estatus = 3 ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion  ");

				break;

			case 4:
				sq.append(" and bi.id_estatus = 4 ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion ");

				break;

			case 5:
				sq.append(" and bi.id_estatus = 5 ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento,pm.MonedaOperacion  ");

				break;

			default:

			}
		}

		Query query = this.entityManager.createNativeQuery(sq.toString());
		//query.setParameter(1, idEstatus);

		List<Object[]> temp = query.getResultList();
		LOGGER.info("query obtener lista operaciones:  " + sq.toString());
		if (temp != null && temp.size() > 0) {

			listaOrdenes = new ArrayList<BitacoraOperaciones>();

			for (Object[] obj : temp) {
				BitacoraOperaciones resultado = new BitacoraOperaciones();



				resultado.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
				resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
				resultado.setFechaOperacion(obj[2] != null ? (Date) obj[2] : null);
				resultado.setFechaLiquidacion(obj[3] != null ? (Date) obj[3] : null);
				resultado.setTipoMovimiento(obj[4] != null ? (String) obj[4] : null);
				resultado.setTipoValor(obj[5] != null ? (String) obj[5] : null);
				resultado.setEmisora(obj[6] != null ? (String) obj[6] : null);
				resultado.setSerie(obj[7] != null ? (String) obj[7] : null);
				resultado.setPrecioSucio(obj[8] != null ? ((Number) obj[8]).doubleValue() : 0D);
				resultado.setTitulos(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
				resultado.setContraparte(obj[10] != null ? (String) obj[10] : null);
				resultado.setUsuario(obj[11] != null ? (String) obj[11] : null);
				resultado.setTasas(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
				resultado.setMonto(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
				resultado.setMontoSucio(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
				resultado.setHoraConcertacion(obj[15] != null ? (String) obj[15] : null);
				resultado.setMedioConcertacion(obj[16] != null ? (String) obj[16] : null);
				resultado.setExtensionConfirmacion(obj[17] != null ? (String) obj[17] : null);
				resultado.setTipoMercado(obj[18] != null ? (String) obj[18] : null);
				resultado.setTipoPostura(obj[19] != null ? (String) obj[19] : null);
				resultado.setTipoEjecucion(obj[20] != null ? (String) obj[20] : null);
				resultado.setIdEstatus(obj[21] != null ? (Byte) obj[21] : null);
				resultado.setCorreo(obj[22] != null ? (String) obj[22] : null); 
				resultado.setMonedaOperacion(obj[23] != null ? (String) obj[23] : null);
				
				//tiene prorroga
				Integer valorExisteProrroga  = obj[24] != null ? ((Integer) obj[24]) : 0;
				resultado.setExisteProrroga(valorExisteProrroga==0? false: true);
				
				//tiene archivos
				Integer valorArchivos  = obj[25] != null ? ((Integer) obj[25]) : 0;
				resultado.setMostrarBotonArchivos(valorArchivos==0? false: true);
				
				//tiene comentarios
				Integer valorComentarios  = obj[26] != null ? ((Integer) obj[26]) : 0;
				resultado.setMostrarBotonComentarios(valorComentarios==0? false: true);
				
				//tiene logs
				Integer valorlogs  = obj[27] != null ? ((Integer) obj[27]) : 0;
				resultado.setMostrarBotonLogs(valorlogs==0? false: true);

				resultado.setCheked(false);

				listaOrdenes.add(resultado);
			}
		}

		return listaOrdenes;
	}



	/**
	 * Obtener ordenes filtro fechaLiquidacion
	 * @param idEstatus
	 * @param fechaLiquidacion
	 * @return
	 */

	public List<BitacoraOperaciones> obtenerFechaLiquidacion(Date fechaLiquidacion, Byte idEstatus){
		LOGGER.info("llego al dao consulta fechaLiquidacion: " +  idEstatus + " fechaLiquidacion: " +  fechaLiquidacion);
		List<BitacoraOperaciones> listaOrdenes = new ArrayList();
		StringBuilder sq = new StringBuilder();
		SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");

		sq.append(" select distinct pm.id_orden_crims,pm.cvePortafolio,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento, ");
		sq.append("	STRING_AGG(pm.tipoValor, ',') tipoValor, ");
		sq.append(" iif(pm.tipoMovimiento like '%R%' ,sum(0),sum(pm.PrecioSucio))PrecioSucio, ");
		sq.append(" sum(pm.Titulos) titulos,pm.Contraparte,pm.Usuario,AVG(ALL pm.tasa)tasa,sum(pm.Monto) monto, ");
		sq.append(" pm.hora_concertacion,pm.medio_concertacion,pm.extension_confirmacion,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,bi.id_estatus, ");
		sq.append(" (select correo from securityuser where usuariocrims = pm.usuario) correo "); 

		sq.append(" from bitacora_mejor_ejecucion bi ");
		sq.append(" inner join PortafolioMovimiento pm on pm.id_orden_crims = bi.id_orden_crims ");
		sq.append(" inner join cat_estatus_mejor_ejecucion estatus on bi.id_estatus = estatus.id_estatus ");


		if (idEstatus == null) {

			sq.append(" WHERE bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep ");
			sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" ) )");
			sq.append(" order by bi.id_estatus ");


		} else {

			switch (idEstatus) {
			case 1:

				sq.append(" where bi.id_estatus = 1 and FechaLiquidacion = ? ");
				sq.append(" and bi.id_evento  =  " + ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS +" ");
				sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where  bmep.id_orden_crims =pm.id_orden_crims and bmep. id_Estatus in (2,3,4,5)) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, ");
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");
				break;

			case 2:
				sq.append(" where bi.id_estatus = 2 and FechaLiquidacion = ? ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");

				break;

			case 3:
				sq.append(" where bi.id_estatus = 3 and FechaLiquidacion = ? ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");

				break;

			case 4:
				sq.append(" where bi.id_estatus = 4 and FechaLiquidacion = ? ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");

				break;

			case 5:
				sq.append(" where bi.id_estatus = 5 and FechaLiquidacion = ? ");
				sq.append(" and bi.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where ");
				sq.append(" bmep.id_evento not in (" +ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO +" , "+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+" )");
				sq.append(" and bi.id_orden_crims  = bmep.id_orden_crims ) ");
				sq.append(" group by pm.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, "); 
				sq.append(" pm.extension_confirmacion,pm.MonedaInstrumento,cvePortafolio,fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento ,bi.id_evento ");

				break;

			default:

			}
		}

		Query query = this.entityManager.createNativeQuery(sq.toString());
		query.setParameter(1,formato.format(fechaLiquidacion));

		List<Object[]> temp = query.getResultList();
		LOGGER.info("query obtener lista operaciones:  " + sq.toString());
		if (temp != null && temp.size() > 0) {

			listaOrdenes = new ArrayList<BitacoraOperaciones>();

			for (Object[] obj : temp) {
				BitacoraOperaciones resultado = new BitacoraOperaciones();



				resultado.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
				resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
				resultado.setFechaOperacion(obj[2] != null ? (Date) obj[2] : null);
				resultado.setFechaLiquidacion(obj[3] != null ? (Date) obj[3] : null);
				resultado.setTipoMovimiento(obj[4] != null ? (String) obj[4] : null);
				resultado.setTipoValor(obj[5] != null ? (String) obj[5] : null);
				resultado.setPrecioSucio(obj[6] != null ? ((Number) obj[6]).doubleValue() : 0D);
				resultado.setTitulos(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
				resultado.setContraparte(obj[8] != null ? (String) obj[8] : null);
				resultado.setUsuario(obj[9] != null ? (String) obj[9] : null);
				resultado.setTasas(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
				resultado.setMonto(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
				resultado.setHoraConcertacion(obj[12] != null ? (String) obj[12] : null);
				resultado.setMedioConcertacion(obj[13] != null ? (String) obj[13] : null);
				resultado.setExtensionConfirmacion(obj[14] != null ? (String) obj[14] : null);
				resultado.setTipoMercado(obj[15] != null ? (String) obj[15] : null);
				resultado.setTipoPostura(obj[16] != null ? (String) obj[16] : null);
				resultado.setTipoEjecucion(obj[17] != null ? (String) obj[17] : null);
				resultado.setIdEstatus(obj[18] != null ? (Byte) obj[18] : null);
				resultado.setCorreo(obj[19] != null ? (String) obj[19] : null); 
				resultado.setCheked(false);

				listaOrdenes.add(resultado);
			}
		}

		return listaOrdenes;
	}


	



	public List<BitacoraOperaciones> obtenerLogBitacora(Long idOrdenCrims){
		
		LOGGER.info ("entro dao consultar log " + idOrdenCrims);
		List<BitacoraOperaciones> log = new ArrayList();
		StringBuilder sq = new StringBuilder();


		sq.append(" select bi.fecha_evento,evento.descripcion_evento,bi.usuario ");
		sq.append("from bitacora_mejor_ejecucion bi ");
		sq.append(" inner join cat_evento_mejor_ejecucion evento  on bi.id_evento = evento.id_evento where id_orden_crims = ? order by bi.fecha_evento ");

		Query query = this.entityManager.createNativeQuery(sq.toString());
		query.setParameter(1,idOrdenCrims);

		List<Object[]> temp = query.getResultList();
		LOGGER.info("query obtener lista operaciones:  " + sq.toString());
		if (temp != null && temp.size() > 0) {

			log = new ArrayList<BitacoraOperaciones>();

			for (Object[] obj : temp) {
				BitacoraOperaciones resultado = new BitacoraOperaciones();

				resultado.setFechaEvento(obj[0] != null ? (Date) obj[0] : null);
				resultado.setDescripcionEvento(obj[1] != null ? (String) obj[1] : null);
				resultado.setUsuario(obj[2] != null ? (String) obj[2] : null);
				
				
				log.add(resultado);





			}
			bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora_mejor_ejecucion", sq.toString());
		}
		return log;
	}


}
