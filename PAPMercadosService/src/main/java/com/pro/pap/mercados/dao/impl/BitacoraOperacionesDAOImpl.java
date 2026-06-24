
package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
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
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.BitacoraOperacionesDAO;
import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Repository
public class BitacoraOperacionesDAOImpl implements BitacoraOperacionesDAO {
    
	@PersistenceContext(unitName = "pap")
    private EntityManager entityManager;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesDAOImpl.class);
	
	
    @Transactional
    @Override
    public Boolean actualizaEstatus(PortafolioMovimientoVO portafolioMovimientoVO) {

		String updateSql = "update bitacora_mejor_ejecucion set id_estatus = "+portafolioMovimientoVO.getIdEstatus()+" WHERE Id = " + portafolioMovimientoVO.getId() ;

		Query query = entityManager.createNativeQuery(updateSql);

		query.executeUpdate();

		return true;
	}



	@Override
	public List<BitacoraOperaciones> obtenOperacionParaCierreEnTiempo(Date fecha)throws Exception {
		LOGGER.info("llego con fecha "+ fecha);
		
		List<BitacoraOperaciones> listaBitacoraOperaciones  = null;
		BitacoraOperaciones bitacoraOperaciones =  null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		
		try {
			StringBuilder sq = new StringBuilder();
			
			sq.append(" declare @tiempoC1 int,  @diasC1 int , @horasC1 int, @fecha DateTime; ");
			sq.append(" select @tiempoC1 =tiempo  from configuracion_mejor_ejecucion where acronimo = '3N'; ");
			sq.append(" set @diasC1 = iif(@tiempoC1>1440,@tiempoC1/1440,0); ");
			sq.append(" set @horasC1 = iif(@tiempoC1>1440,@tiempoC1%@diasC1,@tiempoC1);  ");
			sq.append(" set @fecha =  '"+ sdf.format(fecha) +"';  ");

			sq.append(" select bmec.id_orden_crims, ");
			sq.append(" coalesce((select count(*) from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims ),0) numArchivos ");
			sq.append(" from bitacora_mejor_ejecucion bmec  ");
			sq.append(" where bmec.id_Estatus in (1) and bmec.id_evento  = "+ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS+"  ");
			sq.append(" and  dateadd(MINUTE, @horasC1 , dateadd(day,(select coalesce(@diasC1 + count(*),@diasC1) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@diasC1,fecha_evento)),fecha_evento)) < @fecha ");
			sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where id_Estatus in (2,3,4) and bmec.id_orden_crims  = bmep.id_orden_crims ) ");
			sq.append(" and bmec.id_orden_crims is not null and bmec.id_orden_crims <> 0 ");
			
			LOGGER.info("query obtenOperacionParaCierreEnTiempo fecha( " +fecha+ "):  " + sq);
			
			Query query = entityManager.createNativeQuery(sq.toString());
			
			List<Object[]> temp = query.getResultList();
			
			if (temp != null && temp.size() > 0) {
				listaBitacoraOperaciones  = new ArrayList<>();
				for (Object[] obj : temp) {
					bitacoraOperaciones = new BitacoraOperaciones();
					bitacoraOperaciones.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					if (obj[1] != null  && (Integer) obj[1] >0 ) {
						bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.CERRADA_COMPLETA_EN_TIEMPO);
						bitacoraOperaciones.setIdEstatus((byte)4);
					}else {
						bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.CERRADA_INCOMPLETA);
						bitacoraOperaciones.setIdEstatus((byte)2);
					}
					bitacoraOperaciones.setFechaEvento(fecha);
					bitacoraOperaciones.setUsuario("Sistema");
					
					listaBitacoraOperaciones.add(bitacoraOperaciones);
				
					
					

				}
			}
		}catch(Exception e) {
			e.getStackTrace();
			LOGGER.error("Error " + e.getMessage());
			throw e;
		}
		
		return listaBitacoraOperaciones;
	}


	@Override
	public List<BitacoraOperaciones> obtenOperacionParaCierreEnProrroga(Date fecha)throws Exception {
		LOGGER.info("llego con fecha "+ fecha);
		
		List<BitacoraOperaciones> listaBitacoraOperaciones  = null;
		BitacoraOperaciones bitacoraOperaciones =  null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		
		try {
			StringBuilder sq = new StringBuilder();
			
			sq.append(" declare @tiempoC2 int,  @diasC2 int , @horasC2 int, @fecha DateTime; ");
			sq.append(" select @tiempoC2 =tiempo  from configuracion_mejor_ejecucion where acronimo = '1NP'; ");
			sq.append(" set @diasC2 = iif(@tiempoC2>1440,@tiempoC2/1440,0); ");
			sq.append(" set @horasC2 = iif(@tiempoC2>1440,@tiempoC2%@diasC2,@tiempoC2);  ");
			sq.append(" set @fecha =  '"+ sdf.format(fecha) +"';");

			sq.append(" select bmec.id_orden_crims, ");
			sq.append(" coalesce((select count(*) from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims ),0) numArchivos ");
			sq.append(" from bitacora_mejor_ejecucion bmec  ");
			sq.append(" where bmec.id_Estatus in (3) and bmec.id_evento = "+ConstantesMejorEjecucion.SE_HABILITA_ORDEN_PRORROGA+" ");
			sq.append(" and  dateadd(MINUTE, @horasC2 , dateadd(day,(select coalesce(@diasC2 + count(*),@diasC2) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@diasC2,fecha_evento)),fecha_evento)) < @fecha ");
			sq.append(" and bmec.id_bitacora in (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where id_evento not in ("+ConstantesMejorEjecucion.PRIMER_NOTIFICACION_PRORROGA+","+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+","+ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO+") and bmec.id_orden_crims  = bmep.id_orden_crims ) ");
			sq.append(" and bmec.id_orden_crims is not null and bmec.id_orden_crims <> 0 ");
			LOGGER.info("query obtenOperacionParaCierreEnprorroga fecha( " +fecha+ "):  " + sq);
			
			Query query = this.entityManager.createNativeQuery(sq.toString());
			
			List<Object[]> temp = query.getResultList();
			
			if (temp != null && temp.size() > 0) {
				listaBitacoraOperaciones  = new ArrayList<>();
				for (Object[] obj : temp) {
					bitacoraOperaciones = new BitacoraOperaciones();
					bitacoraOperaciones.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					if (obj[1] != null  && (Integer) obj[1] >0) {
						bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.CERRADA_COMPLETA_EN_PRORROGA);

						bitacoraOperaciones.setIdEstatus((byte)5);
					}else {
						bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.CERRADA_INCOMPLETA);
						bitacoraOperaciones.setIdEstatus((byte)2);
					}
					bitacoraOperaciones.setFechaEvento(fecha);
					bitacoraOperaciones.setUsuario("Sistema");
					listaBitacoraOperaciones.add(bitacoraOperaciones);

				}
			}
		}catch(Exception e) {
			e.getStackTrace();
			LOGGER.error("Error " + e.getMessage());
			throw e;
		}
		
		return listaBitacoraOperaciones;
	}

	@Override
	public List<BitacoraOperaciones> obtenNotificacionesEnTiempo(Date fecha)throws Exception {
LOGGER.info("se buscan las operaciones para enviar notificaciones en tiempo con fecha "+ fecha);
		
		List<BitacoraOperaciones> listaBitacoraOperaciones  = null;
		BitacoraOperaciones bitacoraOperaciones =  null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		
		try {
			StringBuilder sq = new StringBuilder();
			
			sq.append(" declare @tiempo1N int,  @dias1N int , @horas1N int ,@tiempo2N int,  @dias2N int , @horas2N int,@tiempo3N int,  @dias3N int , @horas3N int, @id_evento int, @fecha DateTime; ");

			sq.append(" select @tiempo1N =tiempo  from configuracion_mejor_ejecucion where acronimo = '1N'; ");
			sq.append(" select @tiempo2N =tiempo  from configuracion_mejor_ejecucion where acronimo = '2N'; ");
			sq.append(" select @tiempo3N =tiempo  from configuracion_mejor_ejecucion where acronimo = '3N'; ");
			sq.append(" set @dias1N = iif(@tiempo1N>1440,@tiempo1N/1440,0); ");
			sq.append(" set @horas1N = iif(@tiempo1N>1440,@tiempo1N%@dias1N,@tiempo1N); ");
			sq.append(" set @dias2N = iif(@tiempo2N>1440,@tiempo2N/1440,0); ");
			sq.append(" set @horas2N = iif(@tiempo2N>1440,@tiempo2N%@dias2N,@tiempo2N); ");
			sq.append(" set @dias3N = iif(@tiempo3N>1440,@tiempo3N/1440,0); ");
			sq.append(" set @horas3N = iif(@tiempo3N>1440,@tiempo3N%@dias3N,@tiempo3N); ");
			sq.append(" set @id_evento = "+ ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS+"; ");
			sq.append(" set @fecha =  '"+ sdf.format(fecha) +"'; ");

			sq.append(" select bmec.id_estatus,pm.usuario usuarioCrims,bmec.id_orden_crims, ");
			sq.append(" (select top 1 correo from securityuser where usuariocrims = pm.usuario) correo, evento.id_evento id_evento ");
			sq.append(" ,concat(right(concat('00' , cme.tiempo/60),2) ,':',right(concat('00' , cme.tiempo%60),2)) tiempo,   cme.descripcion ");		
			sq.append(" from bitacora_mejor_ejecucion bmec ,configuracion_mejor_ejecucion cme, portafoliomovimiento pm,cat_evento_mejor_ejecucion evento  ");
			sq.append(" where pm.id_orden_crims = bmec.id_orden_crims ");
			sq.append(" and bmec.id_Estatus =1 and bmec.id_evento  = @id_evento ");
			sq.append(" and cme.acronimo = '1N' and evento.descripcion_evento =  cme.descripcion ");
			sq.append(" and  dateadd(MINUTE, @horas1N , dateadd(day,(select coalesce(@dias1N + count(*),@dias1N) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@dias1N,fecha_evento)),fecha_evento)) < @fecha ");
			sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where bmec.id_orden_crims  = bmep.id_orden_crims and bmep.id_evento in (select id_evento from cat_evento_mejor_ejecucion where descripcion_evento in (select descripcion from configuracion_mejor_ejecucion where acronimo in ('1N', '2N', '3N')))) ");  
			sq.append(" and not exists (select * from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims) ");
			sq.append(" group by bmec.id_estatus,pm.usuario,bmec.id_orden_crims,cme.tiempo,evento.id_evento, cme.descripcion ");
			
			sq.append(" union  ");
			sq.append(" select bmec.id_estatus,pm.usuario usuarioCrims,bmec.id_orden_crims, ");
			sq.append(" (select top 1  correo from securityuser where usuariocrims = pm.usuario) correo, evento.id_evento id_evento  ");
			sq.append(" ,concat(right(concat('00' , cme.tiempo/60),2) ,':',right(concat('00' , cme.tiempo%60),2)) tiempo,   cme.descripcion ");
			sq.append(" from bitacora_mejor_ejecucion bmec ,configuracion_mejor_ejecucion cme, portafoliomovimiento pm ,cat_evento_mejor_ejecucion evento ");
			sq.append(" where pm.id_orden_crims = bmec.id_orden_crims ");
			sq.append(" and bmec.id_Estatus in (1) and bmec.id_evento  = @id_evento ");
			sq.append(" and cme.acronimo = '2N' and evento.descripcion_evento =  cme.descripcion ");
			sq.append(" and  dateadd(MINUTE, @horas2N , dateadd(day,(select coalesce(@dias2N + count(*),@dias2N) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@dias2N,fecha_evento)),fecha_evento)) < @fecha ");
			sq.append(" and exists (select * from bitacora_mejor_ejecucion bmep where bmec.id_orden_crims  = bmep.id_orden_crims and bmep.id_evento  in (select id_evento from cat_evento_mejor_ejecucion where descripcion_evento in (select descripcion from configuracion_mejor_ejecucion where acronimo in ('1N')))) ");
			sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where bmec.id_orden_crims  = bmep.id_orden_crims and bmep.id_evento in (select id_evento from cat_evento_mejor_ejecucion where descripcion_evento in (select descripcion from configuracion_mejor_ejecucion where acronimo in ( '2N', '3N')))) ");
			sq.append(" and not exists (select * from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims) ");
			//sq.append(" and not exists (select * from comentarios_mejor_ejecucion cme where cme.id_orden_crims = bmec.id_orden_crims) ");
			sq.append(" group by bmec.id_estatus,pm.usuario,bmec.id_orden_crims,cme.tiempo,evento.id_evento,   cme.descripcion ");
			
			sq.append(" union  ");
			sq.append(" select bmec.id_estatus,pm.usuario usuarioCrims,bmec.id_orden_crims, ");
			sq.append(" (select top 1  correo from securityuser where usuariocrims = pm.usuario) correo, evento.id_evento id_evento  ");
			sq.append(" ,concat(right(concat('00' , cme.tiempo/60),2) ,':',right(concat('00' , cme.tiempo%60),2)) tiempo,   cme.descripcion ");
			sq.append(" from bitacora_mejor_ejecucion bmec ,configuracion_mejor_ejecucion cme, portafoliomovimiento pm  ,cat_evento_mejor_ejecucion evento ");
			sq.append(" where pm.id_orden_crims = bmec.id_orden_crims ");
			sq.append(" and bmec.id_Estatus in (1) and bmec.id_evento  = @id_evento ");
			sq.append(" and cme.acronimo = '3N' and evento.descripcion_evento =  cme.descripcion ");
			sq.append(" and  dateadd(MINUTE, @horas3N , dateadd(day,(select coalesce(@dias3N + count(*),@dias3N) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@dias3N,fecha_evento)),fecha_evento)) <= @fecha ");

			sq.append(" and evento.id_evento not in ( ");
			sq.append(" select bmep.id_evento from bitacora_mejor_ejecucion bmep,cat_evento_mejor_ejecucion evento  where bmep.id_orden_crims  =bmec.id_orden_crims  and bmep.id_evento = evento.id_evento   ");
			sq.append(" and evento.descripcion_evento in (select descripcion from configuracion_mejor_ejecucion where acronimo in ('1N', '2N'))) ");
			
			
			sq.append(" and not exists (select * from bitacora_mejor_ejecucion bmep where bmec.id_orden_crims  = bmep.id_orden_crims and bmep.id_evento in (select id_evento from cat_evento_mejor_ejecucion where descripcion_evento in ( cme.descripcion))) ");
			sq.append(" and not exists (select * from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims) ");
			sq.append(" group by bmec.id_estatus,pm.usuario,bmec.id_orden_crims,cme.tiempo,evento.id_evento,   cme.descripcion ");
			
			LOGGER.info("query obtenNotificacionesEnTiempo fecha( " +fecha+ "), descripcion (Se recibe operacion de CRIMS):  " + sq);
			
			Query query = this.entityManager.createNativeQuery(sq.toString());
			
			List<Object[]> temp = query.getResultList();
			
			if (temp != null && temp.size() > 0) {
				listaBitacoraOperaciones  = new ArrayList<>();
				for (Object[] obj : temp) {
					bitacoraOperaciones = new BitacoraOperaciones();
					
					bitacoraOperaciones.setIdEstatus(obj[0] != null ? (Byte) obj[0]  : 0);
					bitacoraOperaciones.setUsuarioCrims(obj[1] != null ? (String) obj[1] : null);
					bitacoraOperaciones.setIdOrdenCrims(obj[2] != null ? ((BigInteger) obj[2]).longValue() : 0L);
					bitacoraOperaciones.setCorreo(obj[3] != null ? (String) obj[3] : null);
					bitacoraOperaciones.setIdEvento(obj[4] != null ? (Integer) obj[4] : null);
					
					bitacoraOperaciones.setTiempo(obj[5] != null ? (String) obj[5] : null);
					bitacoraOperaciones.setDescripcionEvento(obj[6] != null ? (String) obj[6] : null);
					bitacoraOperaciones.setFechaEvento(fecha);
					bitacoraOperaciones.setUsuario("Sistema");
					
					listaBitacoraOperaciones.add(bitacoraOperaciones);
					
				}
			}
		}catch(Exception e) {
			e.getStackTrace();
			LOGGER.error("Error " + e.getMessage());
			throw e;
		}
		
		return listaBitacoraOperaciones;
	}


	@Override
	public List<BitacoraOperaciones> obtenNotificacionesEnProrroga(Date fecha)throws Exception {
		LOGGER.info("se buscan las operaciones para enviar notificaciones en prorroga con fecha "+ fecha);
		
		List<BitacoraOperaciones> listaBitacoraOperaciones  = null;
		BitacoraOperaciones bitacoraOperaciones =  null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd H:mm:ss");
		try {
			StringBuilder sq = new StringBuilder();
			
			
			
			sq.append("declare @tiempo1N int,  @dias1N int , @horas1N int ,@tiempo2N int,  @dias2N int , @horas2N int,@tiempo3N int,  @dias3N int , @horas3N int, @id_evento int, @fecha DateTime; ");

			sq.append("select @tiempo1N =tiempo  from configuracion_mejor_ejecucion where acronimo = '1N'; ");
			sq.append("select @tiempo2N =tiempo  from configuracion_mejor_ejecucion where acronimo = '2N';  ");
			sq.append("select @tiempo3N =tiempo  from configuracion_mejor_ejecucion where acronimo = '3N'; ");
			sq.append("set @dias1N = iif(@tiempo1N>1440,@tiempo1N/1440,0); ");
			sq.append("set @horas1N = iif(@tiempo1N>1440,@tiempo1N%@dias1N,@tiempo1N); ");
			sq.append("set @dias2N = iif(@tiempo2N>1440,@tiempo2N/1440,0); ");
			sq.append("set @horas2N = iif(@tiempo2N>1440,@tiempo2N%@dias2N,@tiempo2N); ");
			sq.append("set @dias3N = iif(@tiempo3N>1440,@tiempo3N/1440,0);  ");
			sq.append("set @horas3N = iif(@tiempo3N>1440,@tiempo3N%@dias3N,@tiempo3N); ");
			sq.append("set @id_evento = "+ConstantesMejorEjecucion.SE_HABILITA_ORDEN_PRORROGA+" ; ");
			sq.append("set @fecha =  '"+ sdf.format(fecha) +"'; ");

			sq.append("select bmec.id_estatus,pm.usuario usuarioCrims,bmec.id_orden_crims, ");
			sq.append("(select top 1 correo from securityuser where usuariocrims = pm.usuario) correo, evento.id_evento ");
			sq.append(",concat(right(concat('00' , cme.tiempo/60),2) ,':',right(concat('00' , cme.tiempo%60),2)) tiempo,   cme.descripcion ");
			sq.append("from bitacora_mejor_ejecucion bmec ,configuracion_mejor_ejecucion cme, portafoliomovimiento pm, cat_evento_mejor_ejecucion evento ");
			sq.append("where pm.id_orden_crims = bmec.id_orden_crims ");
			sq.append("and bmec.id_Estatus =3 and bmec.id_evento  = @id_evento ");
			sq.append("and cme.acronimo = '1NP' and cme.descripcion = evento.descripcion_evento  ");
			sq.append("and  dateadd(MINUTE, @horas1N , dateadd(day,(select coalesce(@dias1N + count(*),@dias1N) from CatalogoDiasInhabiles where  fecha between fecha_evento and   dateadd(day,@dias1N,fecha_evento)),fecha_evento)) < @fecha ");
			sq.append("and not exists (select * from archivo_mejor_ejecucion ame where ame.id_orden_crims = bmec.id_orden_crims)");
			sq.append("and bmec.id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep where id_evento not in ("+ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO+","+ConstantesMejorEjecucion.CARGA_ARCHIVO+","+ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP+","+ConstantesMejorEjecucion.DESCARGA_ARCHIVO+") and bmec.id_orden_crims  = bmep.id_orden_crims ) ");
			sq.append("group by bmec.id_estatus,pm.usuario,bmec.id_orden_crims,cme.tiempo,cme.descripcion,evento.id_evento,   cme.descripcion ");
			
			
			
			LOGGER.info("query obtenOperacionParaCierreEnProrroga fecha( " +fecha+ ") descripcion (Se habilita orden en prórroga):  " + sq);
			
			Query query = this.entityManager.createNativeQuery(sq.toString());
			
			List<Object[]> temp = query.getResultList();
			
			if (temp != null && temp.size() > 0) {
				listaBitacoraOperaciones  = new ArrayList<>();
				for (Object[] obj : temp) {
					bitacoraOperaciones = new BitacoraOperaciones();
					bitacoraOperaciones.setIdEstatus(obj[0] != null ? (Byte) obj[0]  : 0);
					bitacoraOperaciones.setUsuarioCrims(obj[1] != null ? (String) obj[1] : null);
					bitacoraOperaciones.setIdOrdenCrims(obj[2] != null ? ((BigInteger) obj[2]).longValue() : 0L);
					bitacoraOperaciones.setCorreo(obj[3] != null ? (String) obj[3] : null);
					bitacoraOperaciones.setIdEvento(obj[4] != null ? (Integer) obj[4] : null);
					bitacoraOperaciones.setTiempo(obj[5] != null ? (String) obj[5] : null);
					bitacoraOperaciones.setDescripcionEvento(obj[6] != null ? (String) obj[6] : null);
					
					bitacoraOperaciones.setFechaEvento(fecha);
					bitacoraOperaciones.setUsuario("Sistema");
					
					
					listaBitacoraOperaciones.add(bitacoraOperaciones);

				}
			}
		}catch(Exception e) {
			e.getStackTrace();
			LOGGER.error("Error " + e.getMessage());
			throw e;
		}
		
		return listaBitacoraOperaciones;
	}
	
	
	
	/**
	 * Obtener orden por idCrims bitacora de operaciones
	 */
	public BitacoraOperaciones obtenerOrden(Long idOrdenCrims) {
		LOGGER.info("Llego dao obtener orden: " + idOrdenCrims );
		BitacoraOperaciones resultado = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {
			StringBuilder sq = new StringBuilder();

						
			sq.append(" select distinct bi.id_orden_crims,pm.cvePortafolio,pm.usuario,  pm.TipoMovimiento, ");
			sq.append(" STRING_AGG(pm.tipoValor, ',') tipoValor,STRING_AGG(pm.Emisora, ',') emisora,STRING_AGG(pm.serie, ',') serie, ");
			sq.append(" iif(pm.tipoMovimiento like '%R%' ,sum(0),avg(pm.PrecioSucio))PrecioSucio, ");
			sq.append(" AVG(ALL pm.tasa)tasa, sum(pm.Titulos) titulos,pm.Contraparte,pm.tipo_mercado,pm.tipo_postura, ");
			sq.append(" pm.tipo_ejecucion,pm.FechaOperacion,  pm.hora_concertacion,pm.medio_concertacion,pm.extension_confirmacion,avg(pm.Monto) monto,sum(pm.MontoSucio)montoSucio,pm.MonedaOperacion,pm.FechaLiquidacion,");
			sq.append(" estatus.descripcion as estatus, ");
			sq.append(" (select correo from securityuser where usuariocrims = pm.usuario) correo, ");
			sq.append(" (select top 1 id_estatus from bitacora_mejor_ejecucion bmep where id_evento in ("+ConstantesMejorEjecucion.SE_RECIBE_OPERACION_CRIMS+","+ConstantesMejorEjecucion.SE_HABILITA_ORDEN_PRORROGA+")  and id_orden_crims = bi.id_orden_crims order by id_bitacora desc )   ");
			sq.append(" from bitacora_mejor_ejecucion bi ");
			sq.append(" inner join cat_estatus_mejor_ejecucion estatus on bi.id_estatus = estatus.id_estatus ");
			sq.append(" inner join portafoliomovimiento pm on pm.id_orden_crims = bi.id_orden_crims ");
			sq.append(" inner join cat_evento_mejor_ejecucion evento on bi.id_evento = evento.id_evento ");
			sq.append(" where pm.id_orden_crims =  	? ");
			sq.append(" group by bi.id_orden_crims,pm.cvePortafolio, pm.usuario ,pm.TipoMovimiento,pm.Contraparte, ");
			sq.append(" pm.tipo_mercado,pm.tipo_postura,pm.tipo_ejecucion,pm.FechaOperacion,pm.hora_concertacion,pm.medio_concertacion, ");
			sq.append(" pm.extension_confirmacion,pm.MonedaOperacion,pm.fechaliquidacion,estatus.descripcion ,bi.id_estatus ,bi.fecha_evento,evento.id_evento ");
			
			
			
			LOGGER.info("query obtener orden por idCrims:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, idOrdenCrims);

			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				resultado = new BitacoraOperaciones();
				for (Object[] obj : temp) {
					resultado.setIdOrdenCrims(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setUsuario(obj[2] != null ? ((String) obj[2]) : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setEmisora(obj[5] != null ? (String) obj[5] : null);
					resultado.setSerie(obj[6] != null ? (String) obj[6] : null);
					
					resultado.setPrecioSucio(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setTasas(obj[8] != null ? ((Number) obj[8]).doubleValue() : 0D);
					resultado.setTitulos(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setContraparte(obj[10] != null ? (String) obj[10] : null);
					resultado.setTipoMercado(obj[11] != null ? (String) obj[11] : null);
					resultado.setTipoPostura(obj[12] != null ? (String) obj[12] : null);
					resultado.setTipoEjecucion(obj[13] != null ? (String) obj[13] : null);
					resultado.setFechaOperacion(obj[14] != null ? (Date) obj[14] : null);
					resultado.setHoraConcertacion(obj[15] != null ? (String) obj[15] : null);
					resultado.setMedioConcertacion(obj[16] != null ? (String) obj[16] : null);
					resultado.setExtensionConfirmacion(obj[17] != null ? (String) obj[17] : null);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setMonedaOperacion(obj[20] != null ? (String) obj[20] : null);
					resultado.setFechaLiquidacion(obj[21] != null ? (Date) obj[21] : null);
					resultado.setEstatus(obj[22] != null ? (String) obj[22] : null);
					resultado.setCorreo(obj[23] != null ? (String) obj[23] : null);
					resultado.setIdEstatus(obj[24] != null ? (Byte) obj[24] : null);
					

					
				}
			}

		} catch (Exception e) {

		}
		return resultado;



	}
	
	
	
	//Metodo validar que exista prorroga 
	public BitacoraOperaciones validarProrroga (Long idOrdenCrims) {
	LOGGER.info("Llego dao validar que exista prorroga: " + idOrdenCrims );
	BitacoraOperaciones resultado = null;
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

	try {
		StringBuilder sq = new StringBuilder();

		
		sq.append(" select bi.id_estatus,evento.descripcion_evento,bi.id_orden_crims ");
		sq.append(" from bitacora_mejor_ejecucion bi ");
		sq.append(" inner join cat_evento_mejor_ejecucion evento on bi.id_evento = evento.id_evento ");
		sq.append(" where id_orden_crims = ? ");
		sq.append(" and id_bitacora = (select max(id_bitacora) from bitacora_mejor_ejecucion bmep  where  bi.id_orden_crims  = bmep.id_orden_crims )  and ");
		sq.append(" evento.id_evento = "+ConstantesMejorEjecucion.SE_SOLICITA_PRORROGA+" ");
		
		LOGGER.info("query validar exista prorroga:  " + sq.toString());

		Query query = entityManager.createNativeQuery(sq.toString());
		query.setParameter(1, idOrdenCrims);

		List<Object[]> temp = query.getResultList();

		if (temp != null && temp.size() > 0) {
			resultado = new BitacoraOperaciones();
			for (Object[] obj : temp) {
				
				resultado.setIdEstatus(obj[0] != null ? (Byte) obj[0] : null);
				resultado.setDescripcionEvento(obj[1] != null ? ((String) obj[1]) : null);
				resultado.setIdOrdenCrims(obj[2] != null ? ((BigInteger) obj[2]).longValue() : 0L);
			}
		}

	} catch (Exception e) {

	}
	return resultado;



}
	

	//Metodo validar que exista una solcitud de prorroga 
	public boolean validarSolicitudProrroga (Long idOrdenCrims) {
	LOGGER.info("Llego dao validar que exista solicitud de  prorroga: " + idOrdenCrims );
	boolean resultado =  false; 

	try {
		StringBuilder sq = new StringBuilder();

		sq.append(" select bi.* from bitacora_mejor_ejecucion bi , cat_evento_mejor_ejecucion evento ");
		sq.append(" where evento.id_evento  =  bi.id_evento and bi.id_Evento  = ? and bi.id_orden_crims = ?  ");
		sq.append(" and bi.id_bitacora in (select  max(id_bitacora ) from bitacora_mejor_ejecucion bip where bip.id_orden_crims =  bi.id_orden_crims and bi.id_evento not in  (?,?,?,?)) ");
		
		LOGGER.info("query validar exista prorroga(  " + ConstantesMejorEjecucion.SE_SOLICITA_PRORROGA + "," +idOrdenCrims + "," +ConstantesMejorEjecucion.CARGA_ARCHIVO+ "," + ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO+ "," +ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP + "," + ConstantesMejorEjecucion.DESCARGA_ARCHIVO +"): "+ sq.toString());

		Query query = entityManager.createNativeQuery(sq.toString());
		query.setParameter(1, ConstantesMejorEjecucion.SE_SOLICITA_PRORROGA);
		query.setParameter(2, idOrdenCrims);
		query.setParameter(3, ConstantesMejorEjecucion.CARGA_ARCHIVO);
		query.setParameter(4, ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO);
		query.setParameter(5, ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP);
		query.setParameter(6, ConstantesMejorEjecucion.DESCARGA_ARCHIVO);
		
		

		List<Object[]> temp = query.getResultList();

		if (temp != null && temp.size() > 0) {
			resultado = true;
			LOGGER.info("ya existe una solicitud de prorroga para el idcrims " + idOrdenCrims);
		}

	} catch (Exception e) {
		e.getStackTrace();
		LOGGER.error( "error :" +  e.getMessage() );
	}
	return resultado;



}
	
	
	
}
