package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.sql.DataSource;
import javax.transaction.Transactional;

import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadDetalleService;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoJPA;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.service.util.SpringContextUtil;

@Repository
public class PortafolioMovimientoDAOImpl implements PortafolioMovimientoDAO{

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoDAOImpl.class);


	@Autowired
	private PortafolioMovimientoJPA portafolioMovimientoJPA;
	@Autowired
	private BitacoraActividadService bitacoraActividadService;

	 

	@Override
	public PortafolioMovimiento findByFechaOperacionAndReferencia(Date fechaOperacion, String referencia){
		PortafolioMovimiento portafolioMovimiento =
				portafolioMovimientoJPA.findByFechaOperacionAndReferencia(fechaOperacion, referencia);

		return portafolioMovimiento;
	}

	@Override
	public PortafolioMovimiento findByFechaOperacionAndIdCRIMS(Date fechaOperacion, Long idCRIMS){
		PortafolioMovimiento portafolioMovimiento =
				portafolioMovimientoJPA.findByFechaOperacionAndIdCRIMS(fechaOperacion, idCRIMS);

		return portafolioMovimiento;
	}

	@Override
	public PortafolioMovimiento findByFolioCustodio(String folioCustodio){
		PortafolioMovimiento portafolioMovimiento =
				portafolioMovimientoJPA.findByFolioCustodio(folioCustodio);

		return portafolioMovimiento;
	}

	@SuppressWarnings("unchecked")
	@Override
	public PortafolioMovimiento findByIdCRIMS(Long idCRIMS){
		PortafolioMovimiento portafolioMovimiento = portafolioMovimientoJPA.findByIdCRIMS(idCRIMS);
		return portafolioMovimiento;
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getMovimientosByFechaOperacion(Date fechaOperacion){
		List<PortafolioMovimiento> listaMovimientosCovaf = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT \n");
		sql.append("pm.cvePortafolio, \n");
		sql.append("CASE WHEN pm.tipomovimiento = 'CD'   THEN 'D' WHEN pm.tipomovimiento = 'VD'   THEN 'D' WHEN pm.tipomovimiento = 'CR' THEN 'R' WHEN pm.tipomovimiento = 'VR'   THEN 'R' ELSE pm.tipomovimiento END AS tipomovimiento, \n");
		sql.append("pm.tipovalor as tipoValor, pm.emisora, pm.serie,  \n");
		sql.append("sum(pm.titulos) as titulos, pm.fechaOperacion,  \n");
		sql.append("CASE WHEN pm.tipomovimiento = 'CD'   THEN 'Compra' WHEN pm.tipomovimiento = 'VD'   THEN 'Venta' WHEN pm.tipomovimiento = 'CR'   THEN 'Compra' WHEN pm.tipomovimiento = 'VR'   THEN 'Venta' ELSE pm.tipomovimiento END AS operacion \n");
		sql.append("from PortafolioMovimiento AS pm where pm.fechaOperacion = :fechaOperacion and status != 'RECHAZADA' and status != 'CANCELADA' \n"); 
		sql.append("group by pm.cvePortafolio, pm.tipomovimiento, pm.tipovalor, pm.emisora, pm.serie,  pm.fechaOperacion, pm.tipoMovimiento \n");
		sql.append("order by pm.cvePortafolio, pm.tipomovimiento, pm.tipovalor, pm.emisora, pm.serie desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaOperacion", fechaOperacion);

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setCvePortafolio(obj[0] != null ? (String)obj[0] : null);
				portafolioMovimiento.setTipoMovimiento(obj[1] != null ? (String)obj[1] : null);
				portafolioMovimiento.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setEmisora(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setSerie(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				portafolioMovimiento.setFechaOperacion(obj[6] != null ? (Date)obj[6] : null);
				portafolioMovimiento.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaMovimientosCovaf.add(portafolioMovimiento);
			
			}
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			//bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
		}

		return listaMovimientosCovaf;
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getMovimientosByFechaOperacionAndFondo(Date fechaOperacion,String fondo){
		List<PortafolioMovimiento> listaMovimientosCovaf = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT * \n");
		sql.append("from PortafolioMovimiento AS pm where pm.fechaOperacion = :fechaOperacion and pm.cvePortafolio = :fondo \n"); 

		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaOperacion", fechaOperacion);
		query.setParameter("fondo", fondo);

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setCvePortafolio(obj[1] != null ? (String)obj[1] : null);
				portafolioMovimiento.setTipoMovimiento(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoValor(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setEmisora(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setSerie(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setTitulos(obj[12] != null ? ((Number)obj[12]).doubleValue() : null);
				portafolioMovimiento.setFechaOperacion(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setMontoSucio(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				//portafolioMovimiento.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaMovimientosCovaf.add(portafolioMovimiento);
			
			}
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
		}

		return listaMovimientosCovaf;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getMovimientosByFiltro(Map<String, Object> parametros){
		List<PortafolioMovimiento> listaMovimientosCovaf = new ArrayList<PortafolioMovimiento>();

		Long firstResult = 0L;
		Long itemsPerPage = 0L;
		Long pageNumber = 0L;

		if(parametros != null){
			if(parametros.containsKey("itemsPerPage")){
				itemsPerPage = (Long)parametros.get("itemsPerPage");
			}
			if(parametros.containsKey("pageNumber")){
				pageNumber = (Long)parametros.get("pageNumber");
			}
			firstResult = (pageNumber-1)*itemsPerPage;
		}

		String sql = this.getSqlQuery(parametros);
		Query query = entityManager.createNativeQuery(sql);

		if(firstResult > 0l)
			query.setFirstResult(firstResult.intValue());
		if(itemsPerPage > 0l)
			query.setMaxResults(itemsPerPage.intValue());

		listaMovimientosCovaf = query.unwrap(SQLQuery.class)
				//.addEntity(PortafolioMovimiento.class)
				.addScalar("id", StandardBasicTypes.LONG)
				.addScalar("cvePortafolio", StandardBasicTypes.STRING)
				.addScalar("status", StandardBasicTypes.STRING)
				.addScalar("tipoMovimiento", StandardBasicTypes.STRING)
				.addScalar("tipoValor", StandardBasicTypes.STRING)
				.addScalar("emisora", StandardBasicTypes.STRING)
				.addScalar("serie", StandardBasicTypes.STRING)
				.addScalar("tasaCupon", StandardBasicTypes.DOUBLE)

				.addScalar("fechaVencimiento", StandardBasicTypes.DATE)
				.addScalar("fechaOperacion", StandardBasicTypes.DATE)
				.addScalar("fechaLiquidacion", StandardBasicTypes.DATE)

				.addScalar("contraparte", StandardBasicTypes.STRING)

				.addScalar("titulos", StandardBasicTypes.DOUBLE)
				.addScalar("precioLimpio", StandardBasicTypes.DOUBLE)
				.addScalar("monto", StandardBasicTypes.DOUBLE)
				.addScalar("tasa", StandardBasicTypes.DOUBLE)
				.addScalar("precioSucio", StandardBasicTypes.DOUBLE)
				.addScalar("comision", StandardBasicTypes.DOUBLE)
				.addScalar("impuesto", StandardBasicTypes.DOUBLE)
				.addScalar("montoSucio", StandardBasicTypes.DOUBLE)

				.addScalar("usuario", StandardBasicTypes.STRING)
				.addScalar("idCRIMS", StandardBasicTypes.LONG)

				.addScalar("urlCartaConfirmacion", StandardBasicTypes.STRING)
				.addScalar("matutinoVespertino", StandardBasicTypes.STRING)
				.addScalar("modulo", StandardBasicTypes.INTEGER)
				.addScalar("monedaOperacion", StandardBasicTypes.STRING)
				.addScalar("monedaInstrumento", StandardBasicTypes.STRING)

				.addScalar("tipoCambio", StandardBasicTypes.DOUBLE)
				.addScalar("tipoLiquidacion", StandardBasicTypes.STRING)

				.addScalar("subtipo", StandardBasicTypes.STRING)
				.addScalar("clasificacionInstrumento", StandardBasicTypes.STRING)

				//				.addScalar("consecutivo", StandardBasicTypes.LONG)
				.addScalar("referencia", StandardBasicTypes.STRING)
				.addScalar("folioCustodio", StandardBasicTypes.STRING)
				.addScalar("cajonOrigen", StandardBasicTypes.STRING)
				.addScalar("cajonDestino", StandardBasicTypes.STRING)

				.addScalar("tipoOperacionCustodio", StandardBasicTypes.STRING)
				.addScalar("idUsuarioSolicitante", StandardBasicTypes.INTEGER)
				.addScalar("idUsuarioModificacion", StandardBasicTypes.INTEGER)
				.addScalar("nombreUsuarioSolicitante", StandardBasicTypes.STRING)
				.addScalar("nombreUsuarioModificacion", StandardBasicTypes.STRING)
				.addScalar("idModificacion", StandardBasicTypes.LONG)
				.addScalar("estatusSolicitado", StandardBasicTypes.STRING)
				.addScalar("plazo", StandardBasicTypes.INTEGER)
				.addScalar("chequeraOrigen", StandardBasicTypes.STRING)
				.addScalar("chequeraDestino", StandardBasicTypes.STRING)

				.setResultTransformer( Transformers.aliasToBean( PortafolioMovimiento.class )).list();
		
		 
		return listaMovimientosCovaf;
	}

	@Override
	public Long contar(Map<String, Object> parametros){

		Query query = entityManager.createNativeQuery(this.getSqlCountQuery(parametros));

		Long temp = ((Number)query.getSingleResult()).longValue();

		return temp;
	}

	private String getSqlQuery(Map<String, Object> parametros){
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT \n");
		sql.append("pm.id, pm.cvePortafolio, \n");
		sql.append("pm.tipomovimiento as tipoMovimiento, \n");
		sql.append("pm.tipovalor as tipoValor, pm.emisora, pm.serie,  \n");
		sql.append("pm.titulos as titulos, pm.fechaOperacion, \n");
		sql.append("pm.contraparte, pm.precioLimpio, pm.monto, pm.fechaVencimiento, pm.fechaLiquidacion as fechaLiquidacion, pm.status, \n");
		sql.append("mp.id_usuario_solicitante as idUsuarioSolicitante, mp.id_usuario_modificacion as idUsuarioModificacion, mp.id_modificacion as idModificacion, mp.estatus as estatusSolicitado, sus.nombre as nombreUsuarioSolicitante, sum.nombre as nombreUsuarioModificacion, \n");
		sql.append("pm.precioSucio as precioSucio, pm.tasa as tasa, pm.tasaCupon as tasaCupon, pm.usuario as usuario, \n");
		sql.append("pm.urlCartaConfirmacion as urlCartaConfirmacion, pm.montoSucio as montoSucio, pm.impuesto as impuesto, pm.comision as comision, \n");
		sql.append("pm.monedaOperacion as monedaOperacion, pm.modulo as modulo, pm.matutinoVespertino as matutinoVespertino, \n");
		sql.append("pm.subtipo as subtipo, pm.clasificacionInstrumento as clasificacionInstrumento, pm.monedaInstrumento as  monedaInstrumento, pm.tipoCambio  as tipoCambio,\n");
		sql.append("pm.referencia, datediff(d, pm.fechaliquidacion, pm.fechavencimiento) plazo, pm.chequera_origen as chequeraOrigen, pm.chequera_destino as chequeraDestino, \n");
		sql.append("pm.IdCRIMS, pm.tipoLiquidacion as tipoLiquidacion, pm.tipo_operacion_custodio as tipoOperacionCustodio, isnull(pm.folio_custodio,'') as folioCustodio, isnull(pm.cajon_origen,'') as cajonOrigen, isnull(pm.cajon_destino,'') as cajonDestino \n");


		sql.append("FROM PortafolioMovimiento AS pm \n"); 
		sql.append("LEFT JOIN  modificacion_portafolio mp on (pm.id = mp.id_portafolio_movimiento and  (mp.estatus = 'MODIFICAR' OR mp.estatus = 'ELIMINAR') ) \n"); 	
		sql.append("LEFT JOIN  SecurityUser sus on (mp.id_usuario_solicitante = sus.id ) \n"); 	
		sql.append("LEFT JOIN  SecurityUser sum on (mp.id_usuario_modificacion = sum.id ) \n"); 
		sql.append(this.getWhereSqlQuery(parametros));

		sql.append("UNION \n");

		sql.append("SELECT \n");
		sql.append("mpm.id_portafolio_movimiento as id, mpm.cvePortafolio, \n");
		sql.append("mpm.tipomovimiento as tipoMovimiento, \n");
		sql.append("mpm.tipovalor as tipoValor, mpm.emisora, mpm.serie,  \n");
		sql.append("mpm.titulos as titulos, mpm.fechaOperacion, \n");
		sql.append("mpm.contraparte, mpm.precioLimpio, mpm.monto, mpm.fechaVencimiento, mpm.fechaLiquidacion as fechaLiquidacion, mpm.estatus, \n");
		sql.append("mpm.id_usuario_solicitante as idUsuarioSolicitante, mpm.id_usuario_modificacion as idUsuarioModificacion, mpm.id_modificacion as idModificacion, mpm.estatus as estatusSolicitado, sus.nombre as nombreUsuarioSolicitante, sum.nombre as nombreUsuarioModificacion,  \n");
		sql.append("mpm.precioSucio as precioSucio, mpm.tasa as tasa, mpm.tasaCupon as tasaCupon, mpm.usuario as usuario, \n");
		sql.append("mpm.urlCartaConfirmacion as urlCartaConfirmacion, mpm.montoSucio as montoSucio, mpm.impuesto as impuesto, mpm.comision as comision, \n");
		sql.append("mpm.monedaOperacion as monedaOperacion, mpm.modulo as modulo, mpm.matutinoVespertino as matutinoVespertino, \n");
		sql.append("mpm.subtipo as subtipo, mpm.clasificacionInstrumento as clasificacionInstrumento, mpm.monedaInstrumento as  monedaInstrumento, mpm.tipoCambio  as tipoCambio, \n");
		sql.append("'' as referencia, datediff(d, mpm.fechaliquidacion, mpm.fechavencimiento) plazo, '' as chequeraDestino, '' as chequeraOrigen, \n");
		sql.append("mpm.IdCRIMS, mpm.tipoLiquidacion as tipoLiquidacion, '' as tipoOperacionCustodio, '' as folioCustodio, '' as cajonOrigen, '' as cajonDestino \n");
		sql.append("FROM modificacion_portafolio AS mpm \n"); 	
		sql.append("LEFT JOIN  SecurityUser sus on (mpm.id_usuario_solicitante = sus.id ) \n"); 	
		sql.append("LEFT JOIN  SecurityUser sum on (mpm.id_usuario_modificacion = sum.id ) \n"); 
		sql.append(this.getWhereSqlQuery2(parametros)); 

		//sql.append("order by pm.cvePortafolio, pm.tipomovimiento, pm.tipovalor, pm.emisora, pm.serie desc \n");
		LOGGER.info(sql.toString());
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
		bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
		return sql.toString();
	}

	private String getSqlCountQuery(Map<String, Object> parametros){
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT count(*)  ");
		sql.append("from PortafolioMovimiento AS pm "); 
		sql.append(this.getWhereSqlQuery(parametros)); 

		return sql.toString();
	}

	private String getWhereSqlQuery(Map<String, Object> parametros){
		StringBuffer sql = new StringBuffer();
		sql.append("where 1 = 1  and ((pm.TipoValor  =  '51' and pm.subtipo is not null ) or (pm.tipoValor != '51'))  "); 
		if(parametros.containsKey("fechaOperacion")){
			sql.append("AND pm.fechaOperacion =  '").append(parametros.get("fechaOperacion")).append("' \n"); 
		}
		if(parametros.containsKey("status")){
			sql.append("AND pm.status =  '").append(parametros.get("status")).append("' \n"); 
		}
		if(parametros.containsKey("fechaInicial") && parametros.containsKey("fechaFinal")){
			sql.append("AND pm.fechaLiquidacion BETWEEN  '").append(parametros.get("fechaInicial")).append("' AND '").append(parametros.get("fechaFinal")).append("' \n"); 
		} 
		if(parametros.containsKey("cvePortafolio")&& !parametros.get("cvePortafolio").toString().equalsIgnoreCase("TODOS")){
			LOGGER.info("trae fondo distinto de todos sql1:  -->" + parametros.get("cvePortafolio").toString() );
			sql.append("AND pm.cvePortafolio =  '").append(parametros.get("cvePortafolio")).append("' \n"); 
		}
		return sql.toString();
	}

	private String getWhereSqlQuery2(Map<String, Object> parametros){
		StringBuffer sql = new StringBuffer();
		sql.append("where 1 = 1 "); 
		if(parametros.containsKey("fechaOperacion")){
			sql.append("AND mpm.fechaOperacion =  '").append(parametros.get("fechaOperacion")).append("' \n"); 
		}
		if(parametros.containsKey("fechaInicial") && parametros.containsKey("fechaFinal")){
			sql.append("AND mpm.fechaLiquidacion BETWEEN  '").append(parametros.get("fechaInicial")).append("' AND '").append(parametros.get("fechaFinal")).append("' \n"); 
		}
		if(parametros.containsKey("cvePortafolio")&& !parametros.get("cvePortafolio").toString().equalsIgnoreCase("TODOS")){
			LOGGER.info("trae fondo distinto de todos sql2:  -->" + parametros.get("cvePortafolio").toString() );
			sql.append("AND mpm.cvePortafolio =  '").append(parametros.get("cvePortafolio")).append("' \n"); 
		}
		sql.append("AND mpm.estatus ='ELIMINADA' \n"); 

		return sql.toString();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getMovimientosDesAgrupadosByFechaOperacion(Date fechaOperacion){
		List<PortafolioMovimiento> listaMovimientosCovaf = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT \n");
		sql.append("pm.cvePortafolio, \n");
		sql.append("CASE WHEN pm.tipomovimiento = 'CD'   THEN 'D' WHEN pm.tipomovimiento = 'VD'   THEN 'D' WHEN pm.tipomovimiento = 'CR' THEN 'R' WHEN pm.tipomovimiento = 'VR'   THEN 'R' ELSE pm.tipomovimiento END AS tipomovimiento, \n");
		sql.append("pm.tipovalor as tipoValor, pm.emisora, pm.serie,  \n");
		sql.append("pm.titulos as titulos, pm.fechaOperacion,  \n");
		sql.append("CASE WHEN pm.tipomovimiento = 'CD'   THEN 'Compra' WHEN pm.tipomovimiento = 'VD'   THEN 'Venta' WHEN pm.tipomovimiento = 'CR'   THEN 'Compra' WHEN pm.tipomovimiento = 'VR'   THEN 'Venta' ELSE pm.tipomovimiento END AS operacion \n");
		sql.append("from PortafolioMovimiento AS pm where pm.fechaOperacion = :fechaOperacion \n"); 
		sql.append("order by pm.cvePortafolio, pm.tipomovimiento, pm.tipovalor, pm.emisora, pm.serie, pm.titulos desc \n");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter("fechaOperacion", fechaOperacion);

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setCvePortafolio(obj[0] != null ? (String)obj[0] : null);
				portafolioMovimiento.setTipoMovimiento(obj[1] != null ? (String)obj[1] : null);
				portafolioMovimiento.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setEmisora(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setSerie(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTitulos(obj[5] != null ? ((Number)obj[5]).doubleValue() : null);
				portafolioMovimiento.setFechaOperacion(obj[6] != null ? (Date)obj[6] : null);
				portafolioMovimiento.setOperacion(obj[7] != null ? (String)obj[7] : null);
				listaMovimientosCovaf.add(portafolioMovimiento);
			}
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			//bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
		}

		return listaMovimientosCovaf;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getMovimientosByFechaOperacionAndStatus(Date fechaOperacion, String status, String usuario){
		List<PortafolioMovimiento> listaMovimientosCovaf = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		StringBuffer sql = new StringBuffer();
		sql.append("SELECT \n");
		sql.append("pm.id, pm.cvePortafolio, ");
		sql.append("pm.status, pm.tipomovimiento, ");
		sql.append("pm.tipovalor, pm.emisora, pm.serie, ");
		sql.append("pm.fechaOperacion,  pm.fechaLiquidacion, ");
		sql.append("pm.contraparte, pm.titulos, ");
		sql.append("pm.precioLimpio, pm.precioSucio, pm.monto, ");
		sql.append("pm.tasa, pm.usuario ");
		sql.append("from PortafolioMovimiento AS pm where pm.fechaOperacion = '" + sdf.format(fechaOperacion) + "' ");
		sql.append("and pm.Status = '" + status + "' ");
		sql.append("and pm.usuario != '" + usuario + "' ");


		Query query = entityManager.createNativeQuery(sql.toString());

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			listaMovimientosCovaf = new ArrayList<PortafolioMovimiento>();
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();

				portafolioMovimiento.setId(obj[0] != null ? ((BigInteger)obj[0]).longValue() : null);
				portafolioMovimiento.setCvePortafolio(obj[1] != null ? (String)obj[1] : null);
				portafolioMovimiento.setStatus(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setTipoMovimiento(obj[3] != null ? (String)obj[3] : null);

				portafolioMovimiento.setTipoValor(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setEmisora(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setSerie(obj[6] != null ? (String)obj[6] : null);

				portafolioMovimiento.setFechaOperacion(obj[7] != null ? (Date)obj[7] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[8] != null ? (Date)obj[8] : null);

				portafolioMovimiento.setContraparte(obj[9] != null ? (String)obj[9] : null);
				portafolioMovimiento.setTitulos(obj[10] != null ? ((Number)obj[10]).doubleValue() : null);

				portafolioMovimiento.setPrecioLimpio(obj[11] != null ? ((Number)obj[11]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[12] != null ? ((Number)obj[12]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[15] != null ? (String)obj[15] : null);

				listaMovimientosCovaf.add(portafolioMovimiento);
			}
			
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
		}
		return listaMovimientosCovaf;
	}

	@Override
	public PortafolioMovimiento getMovimientosById(Long id) {
		bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento","SELECT");
		return portafolioMovimientoJPA.findOne(id);
	}	

	@Override
	public List<PortafolioMovimiento> findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(Date fechaOperacion, String tipoMovimiento, List<String> subtipo, Integer modulo, List<String> status) {
		LOGGER.info("fecha:"+ fechaOperacion + " ,tipoMovimiento:" +  tipoMovimiento + "  ,subtipo:" + subtipo.toString() +  " ,modulo:" + modulo + "  ,status:" +  status.toString());
		List<PortafolioMovimiento> listaPortafolioMovimiento =
				portafolioMovimientoJPA.findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(fechaOperacion, tipoMovimiento, subtipo, modulo, status);
	//	bitacoraActividadesService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",null);
		return listaPortafolioMovimiento;
	}	



	@Transactional
	@Override
	public Boolean actualizaMonto(Long id, Double monto, Double precioLimpio, String status) {

		String updateSql = "UPDATE PortafolioMovimiento SET Monto = " + monto + " , PrecioLimpio = " + precioLimpio + " , Status = '" + status + "' "
				+ "WHERE Id = " + id ;

		Query query = entityManager.createNativeQuery(updateSql);

		query.executeUpdate();
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
		bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento",updateSql);
		return true;
	}

	@Transactional
	@Override
	public Boolean actualizaEstatus(Long id, String status, String folioCustodio, String cajonOrigen, 
			String cajonDestino, String contraparte, String tipoOperacionCustodio) {

		String updateSql = "UPDATE PortafolioMovimiento SET status = '" + status + "', folio_custodio = '" + folioCustodio 
				+ "', cajon_origen = '" + cajonOrigen + "', cajon_destino = '" + cajonDestino +  "', contraparte = '" + contraparte 
				+  "', tipo_operacion_custodio = '" + tipoOperacionCustodio + "' WHERE Id = " + id ;

		Query query = entityManager.createNativeQuery(updateSql);

		query.executeUpdate();
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
		bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento",updateSql);
		return true;
	}	


	@Transactional
	@Override
	public void guardarMovimiento(PortafolioMovimiento portafolioMovimiento) {

		portafolioMovimientoJPA.save(portafolioMovimiento);
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
		
		if (portafolioMovimiento.getId() != null) {
			bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento","UPDATE");
		}else {
			bitacoraActividadService.insertaBitacoraActividadDespues(10, "PortafolioMovimiento","INSERT");
		}
		
		
	}

	@Override
	public void borrarMovimiento(PortafolioMovimiento portafolioMovimiento) {
		bitacoraActividadService.insertaBitacoraActividadDespues(9, "PortafolioMovimiento","DELETE");
		portafolioMovimientoJPA.delete(portafolioMovimiento);
	}

	@Transactional
	@Override
	public Boolean actualizaURLXId(Long id, String urlcartaconfirmacion) {

		String updateSql = " UPDATE portafoliomovimiento set urlcartaconfirmacion = '"
				+ urlcartaconfirmacion + "' where id = " + id; 

		Query query = entityManager.createNativeQuery(updateSql);

		query.executeUpdate();
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
		bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento","UPDATE");

		return true;
	}

	@Transactional
	@Override
	public Boolean actualizaEstatusXId(Long id, String estatus) {
		LOGGER.info("status: " + estatus +  " ,id:" + id);
		Boolean resultado  =  false;
		try {
			String updateSql = " update portafoliomovimiento set status = '" + estatus +"'  where id = " + id; 

			Query query = entityManager.createNativeQuery(updateSql);

			query.executeUpdate();
			
			LOGGER.info("status: " + estatus +  " ,id:" + id);
			resultado  = true; 
		}catch(Exception e) {
			LOGGER.error("Error: " + e.getMessage());
			e.printStackTrace();
			resultado =  false;
		}
		
		return resultado;
	}

	@SuppressWarnings("unchecked")
	@Override
	public PortafolioMovimiento obtenerPortafolioMovimientoXId(Long id){
		PortafolioMovimiento resultado = null;

		StringBuffer sql = new StringBuffer();

		sql.append( "select p.id,NombreContraparte,  TipoValor, Emisora, Serie, monto, titulos, TipoMovimiento, ");
		sql.append( "FechaVencimiento, FechaOperacion, FechaLiquidacion, precioLimpio, ");
		sql.append( "precioSucio, Contraparte, tasa, MontoSucio, Comision, Impuesto, NumeroContrato, p.idCRIMS ");
		sql.append( "from PortafolioMovimiento p left outer join PortafolioContrapartes c on p.contraparte = c.idcrims ");
		sql.append( "where p.cvePortafolio = c.cvePortafolio and p.id = ?");

		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, id);

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				resultado = new PortafolioMovimiento();
				resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue(): 0L);
				resultado.setNombreContraparte(obj[1] != null ? (String)obj[1] : null);
				resultado.setTipoValor(obj[2] != null ? (String)obj[2] : null);
				resultado.setEmisora(obj[3] != null ? (String)obj[3] : null);
				resultado.setSerie(obj[4] != null ? (String)obj[4] : null);
				resultado.setMonto(obj[5] != null ? ((Number)obj[5]).doubleValue() : 0D);
				resultado.setTitulos(obj[6] != null ? ((Number)obj[6]).doubleValue() : 0D);
				resultado.setTipoMovimiento(obj[7] != null ? (String)obj[7] : null);
				resultado.setFechaVencimiento(obj[8] != null ? (Date)obj[8] : null);
				resultado.setFechaOperacion(obj[9] != null ? (Date)obj[9] : null);
				resultado.setFechaLiquidacion(obj[10] != null ? (Date)obj[10] : null);
				resultado.setPrecioLimpio(obj[11] != null ? ((Number)obj[11]).doubleValue() : 0D);
				resultado.setPrecioSucio(obj[12] != null ? ((Number)obj[12]).doubleValue() : 0D);
				resultado.setContraparte(obj[13] != null ? (String)obj[13] : null);
				resultado.setTasa(obj[14] != null ? ((Number)obj[14]).doubleValue() : 0D);
				resultado.setMontoSucio(obj[15] != null ? ((Number)obj[15]).doubleValue() : 0D);
				resultado.setComision(obj[16] != null ? ((Number)obj[16]).doubleValue() : 0D);
				resultado.setImpuesto(obj[17] != null ? ((Number)obj[17]).doubleValue() : 0D);
				resultado.setNumeroContrato(obj[18] != null ? (String)obj[18] : null);
				resultado.setIdCRIMS(obj[19] != null ? ((BigInteger) obj[19]).longValue(): 0L);

			}
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",sql.toString());
			
		}

		return resultado;
	}


	@Override
	public Boolean existePortafolioMovimientoIdCrims(Long idCRIMS) {

		String updateSql = "select coalesce(sum(registros),0) from ( " + 
				" select count(*)registros  from  PortafolioMovimiento WHERE IdCrims = " + idCRIMS + 
				" union select count(*)registros from modificacion_portafolio where estatus = 'ELIMINADA' and  IdCrims ="+ idCRIMS +" ) as a ";

		Query query = entityManager.createNativeQuery(updateSql);

		Integer resultado  = (Integer)query.getSingleResult();
		Boolean existe= false; 
		if (resultado >0) {
			existe =  true;
		}
		bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento,modificacion_portafolio",updateSql);
		return existe;
	}


	public List<PortafolioMovimiento> obtenerListaMovimientos(String cvePortafolio) {
		LOGGER.info("Llego dao: " + cvePortafolio );
		List<PortafolioMovimiento> listaMovimientos = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.cvePortafolio  = ?  ");
			sq.append(" and pf.activo = 1  ");
			sq.append(" and pm.fechaOperacion in (select fechaSistema from PAPParametrosSistema ) ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, cvePortafolio);

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(12, "portafolio movimiento,PAPParametrosSistema",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}

	public List<PortafolioMovimiento> obtenerListaTodosMovimientos() {
		LOGGER.info("Llego dao: "  );
		List<PortafolioMovimiento> listaMovimientos = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.activo = 1  ");
			sq.append(" and pm.fechaOperacion in (select fechaSistema from PAPParametrosSistema ) ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(12, "portafolio movimiento,PAPParametrosSistema",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}


	public List<PortafolioMovimiento> obtenerListaBlotter(String cvePortafolio) {
		LOGGER.info("Llego dao: " + cvePortafolio );
		List<PortafolioMovimiento> listaBlotter = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id, pm.cvePortafolio, pm.Status,   ");
			sq.append(" pm.TipoMovimiento, pm.TipoValor, pm.Emisora, pm.Serie, pm.TasaCupon,pm. FechaVencimiento,  ");
			sq.append(" pm.FechaOperacion, pm.FechaLiquidacion,pm.Contraparte, pm.Titulos, pm.PrecioLimpio,  ");
			sq.append(" pm.Monto, pm.Tasa, pm.PrecioSucio, pm.Comision, pm.Impuesto,pm. MontoSucio,pm. Usuario   ");
			sq.append(" from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio  ");
			sq.append(" where 1 = 1  ");

			if (! cvePortafolio.equalsIgnoreCase("Todos")) {
				sq.append(" and pf.cveportafolio = '"+cvePortafolio+"' ");		
			}

			sq.append(" and pf.activo = 1 ");
			sq.append(" and fechaoperacion = (select fechaSistema from PAPParametrosSistema ) ");		

			LOGGER.info("query obtener datos blotter:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());

			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaBlotter = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setEmisora(obj[5] != null ? (String) obj[5] : null);
					resultado.setSerie(obj[6] != null ? (String) obj[6] : null);
					resultado.setTasaCupon(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[8] != null ? (Date) obj[8] : null);
					resultado.setFechaOperacion(obj[9] != null ? (Date) obj[9] : null);
					resultado.setFechaLiquidacion(obj[10] != null ? (Date) obj[10] : null);
					resultado.setContraparte(obj[11] != null ? (String) obj[11] : null);
					resultado.setTitulos(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setPrecioLimpio(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
					resultado.setMonto(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
					resultado.setTasa(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setPrecioSucio(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
					resultado.setComision(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setImpuesto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setUsuario(obj[20] != null ? (String) obj[20] : null);

					listaBlotter.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(12,"PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaBlotter;

	}


	public List<PortafolioMovimiento> obtenerListaBlotterFV(String cvePortafolio,Date fechaVencimiento) {
		LOGGER.info("Llego dao: " + cvePortafolio + "fechaVencimiento:" + fechaVencimiento  );
		List<PortafolioMovimiento> listaBlotter = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id, pm.cvePortafolio, pm.Status,   ");
			sq.append(" pm.TipoMovimiento, pm.TipoValor, pm.Emisora, pm.Serie, pm.TasaCupon,pm. FechaVencimiento,  ");
			sq.append(" pm.FechaOperacion, pm.FechaLiquidacion,pm.Contraparte, pm.Titulos, pm.PrecioLimpio,  ");
			sq.append(" pm.Monto, pm.Tasa, pm.PrecioSucio, pm.Comision, pm.Impuesto,pm. MontoSucio,pm. Usuario   ");
			sq.append(" from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio  ");
			sq.append(" where 1 = 1  ");

			if (cvePortafolio.trim().equals("TODOS")) {
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaVencimiento = ? ");	
			}
			else {

				sq.append(" and pf.cveportafolio = '"+cvePortafolio.trim()+"'");
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaVencimiento = ? ");
			}


			LOGGER.info("query obtener datos blotter:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaVencimiento);


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaBlotter = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setEmisora(obj[5] != null ? (String) obj[5] : null);
					resultado.setSerie(obj[6] != null ? (String) obj[6] : null);
					resultado.setTasaCupon(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[8] != null ? (Date) obj[8] : null);
					resultado.setFechaOperacion(obj[9] != null ? (Date) obj[9] : null);
					resultado.setFechaLiquidacion(obj[10] != null ? (Date) obj[10] : null);
					resultado.setContraparte(obj[11] != null ? (String) obj[11] : null);
					resultado.setTitulos(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setPrecioLimpio(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
					resultado.setMonto(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
					resultado.setTasa(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setPrecioSucio(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
					resultado.setComision(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setImpuesto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setUsuario(obj[20] != null ? (String) obj[20] : null);

					listaBlotter.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(12,"PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaBlotter;

	}


	public List<PortafolioMovimiento> obtenerListaBlotterFL(String cvePortafolio,Date fechaLiquidacion) {
		LOGGER.info("Llego dao: " + cvePortafolio + "fechaLiquidacion:" + fechaLiquidacion  );
		List<PortafolioMovimiento> listaBlotter = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id, pm.cvePortafolio, pm.Status,   ");
			sq.append(" pm.TipoMovimiento, pm.TipoValor, pm.Emisora, pm.Serie, pm.TasaCupon,pm. FechaVencimiento,  ");
			sq.append(" pm.FechaOperacion, pm.FechaLiquidacion,pm.Contraparte, pm.Titulos, pm.PrecioLimpio,  ");
			sq.append(" pm.Monto, pm.Tasa, pm.PrecioSucio, pm.Comision, pm.Impuesto,pm. MontoSucio,pm. Usuario   ");
			sq.append(" from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio  ");
			sq.append(" where 1 = 1  ");

			if (cvePortafolio.trim().equals("TODOS")) {
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaLiquidacion = ? ");	
			}
			else {

				sq.append(" and pf.cveportafolio = '"+cvePortafolio.trim()+"'");
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaLiquidacion = ? ");
			}	

			LOGGER.info("query obtener datos blotter:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaLiquidacion);


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaBlotter = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setEmisora(obj[5] != null ? (String) obj[5] : null);
					resultado.setSerie(obj[6] != null ? (String) obj[6] : null);
					resultado.setTasaCupon(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[8] != null ? (Date) obj[8] : null);
					resultado.setFechaOperacion(obj[9] != null ? (Date) obj[9] : null);
					resultado.setFechaLiquidacion(obj[10] != null ? (Date) obj[10] : null);
					resultado.setContraparte(obj[11] != null ? (String) obj[11] : null);
					resultado.setTitulos(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setPrecioLimpio(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
					resultado.setMonto(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
					resultado.setTasa(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setPrecioSucio(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
					resultado.setComision(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setImpuesto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setUsuario(obj[20] != null ? (String) obj[20] : null);

					listaBlotter.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}
		} catch (Exception e) {

		}

		return listaBlotter;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaTodosMovimientosFO(Date fechaOperacion ) {
		LOGGER.info("Llego dao: "  );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.activo = 1  ");
			sq.append(" and pm.fechaOperacion = ?  ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1,formatter.format(fechaOperacion));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}



	public List<PortafolioMovimiento> obtenerListaBlotterFO(String cvePortafolio,Date fechaOperacion) {
		LOGGER.info("Llego dao: " + cvePortafolio + "fechaOperacion:" + fechaOperacion  );
		List<PortafolioMovimiento> listaBlotter = null;

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id, pm.cvePortafolio, pm.Status,   ");
			sq.append(" pm.TipoMovimiento, pm.TipoValor, pm.Emisora, pm.Serie, pm.TasaCupon,pm. FechaVencimiento,  ");
			sq.append(" pm.FechaOperacion, pm.FechaLiquidacion,pm.Contraparte, pm.Titulos, pm.PrecioLimpio,  ");
			sq.append(" pm.Monto, pm.Tasa, pm.PrecioSucio, pm.Comision, pm.Impuesto,pm. MontoSucio,pm. Usuario   ");
			sq.append(" from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio  ");
			sq.append(" where 1 = 1  ");

			if (cvePortafolio.trim().equals("TODOS")) {
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaOperacion = ? ");	
			}
			else {

				sq.append(" and pf.cveportafolio = '"+cvePortafolio.trim()+"'");
				sq.append(" and pf.activo = 1 ");
				sq.append(" and fechaOperacion = ? ");
			}	

			LOGGER.info("query obtener datos blotter:  " + sq.toString());

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaOperacion);


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaBlotter = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setTipoMovimiento(obj[3] != null ? (String) obj[3] : null);
					resultado.setTipoValor(obj[4] != null ? (String) obj[4] : null);
					resultado.setEmisora(obj[5] != null ? (String) obj[5] : null);
					resultado.setSerie(obj[6] != null ? (String) obj[6] : null);
					resultado.setTasaCupon(obj[7] != null ? ((Number) obj[7]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[8] != null ? (Date) obj[8] : null);
					resultado.setFechaOperacion(obj[9] != null ? (Date) obj[9] : null);
					resultado.setFechaLiquidacion(obj[10] != null ? (Date) obj[10] : null);
					resultado.setContraparte(obj[11] != null ? (String) obj[11] : null);
					resultado.setTitulos(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setPrecioLimpio(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
					resultado.setMonto(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
					resultado.setTasa(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setPrecioSucio(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
					resultado.setComision(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setImpuesto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setUsuario(obj[20] != null ? (String) obj[20] : null);

					listaBlotter.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaBlotter;

	}





	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaMovimientosFO(String cvePortafolio,Date fechaOperacion) {
		LOGGER.info("Llego dao: " + cvePortafolio );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.cvePortafolio  = ?  ");
			sq.append(" and pf.activo = 1  ");
			sq.append(" and pm.fechaOperacion =? ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, cvePortafolio);
			query.setParameter(2, formatter.format(fechaOperacion));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}


	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaTodosMovimientosFL(Date fechaLiq ) {
		LOGGER.info("Llego dao: "  );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.activo = 1  ");
			sq.append(" and pm.FechaLiquidacion = ?  ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1,formatter.format(fechaLiq));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}



	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaMovimientosFL(String cvePortafolio,Date fechaLiq) {
		LOGGER.info("Llego dao: " + cvePortafolio );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.cvePortafolio  = ?  ");
			sq.append(" and pf.activo = 1  ");
			sq.append(" and pm.FechaLiquidacion =? ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, cvePortafolio);
			query.setParameter(2, formatter.format(fechaLiq));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}



	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaTodosMovimientosFV(Date fechaVencimiento ) {
		LOGGER.info("Llego dao: "  );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.activo = 1  ");
			sq.append(" and pm.FechaVencimiento = ?  ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1,formatter.format(fechaVencimiento));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}



	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> obtenerListaMovimientosFV(String cvePortafolio,Date fechaVencimiento) {
		LOGGER.info("Llego dao: " + cvePortafolio );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select pm.Id,pm.cvePortafolio,pm.Status,pm.FechaOperacion,pm.FechaLiquidacion,pm.TipoMovimiento,pm.TipoValor,pm.Emisora,pm.Serie,pm.PrecioSucio, ");
			sq.append(" pm.Titulos,pm.MontoSucio,pm.Tasa,pm.Contraparte,pm.Usuario,pm.TasaCupon,pm.FechaVencimiento,pm.PrecioLimpio,pm.Monto,pm.Comision,pm.Impuesto from PortafolioMovimiento pm  ");
			sq.append(" inner join portafolio pf on pm.cvePortafolio = pf.cvePortafolio   ");
			sq.append(" where pf.cvePortafolio  = ?  ");
			sq.append(" and pf.activo = 1  ");
			sq.append(" and pm.FechaVencimiento =? ");
			sq.append(" and pm.status = 'CONTRAPARTE' and modulo in (1,3) ");

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, cvePortafolio);
			query.setParameter(2, formatter.format(fechaVencimiento));

			LOGGER.info("query obtener lista de movimientos:  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();

					resultado.setId(obj[0] != null ? ((BigInteger) obj[0]).longValue() : 0L);
					resultado.setCvePortafolio(obj[1] != null ? ((String) obj[1]) : null);
					resultado.setStatus(obj[2] != null ? (String) obj[2] : null);
					resultado.setFechaOperacion(obj[3] != null ? (Date) obj[3] : null);
					resultado.setFechaLiquidacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setTipoMovimiento(obj[5] != null ? (String) obj[5] : null);
					resultado.setTipoValor(obj[6] != null ? (String) obj[6] : null);
					resultado.setEmisora(obj[7] != null ? (String) obj[7] : null);
					resultado.setSerie(obj[8] != null ? (String) obj[8] : null);
					resultado.setPrecioSucio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setTitulos(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					resultado.setMontoSucio(obj[11] != null ? ((Number) obj[11]).doubleValue() : 0D);
					resultado.setTasa(obj[12] != null ? ((Number) obj[12]).doubleValue() : 0D);
					resultado.setContraparte(obj[13] != null ? (String) obj[13] : null);
					resultado.setUsuario(obj[14] != null ? (String) obj[14] : null);
					resultado.setTasaCupon(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
					resultado.setFechaVencimiento(obj[16] != null ? (Date) obj[16] : null);
					resultado.setPrecioLimpio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
					resultado.setMonto(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
					resultado.setComision(obj[19] != null ? ((Number) obj[19]).doubleValue() : 0D);
					resultado.setImpuesto(obj[20] != null ? ((Number) obj[20]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
				bitacoraActividadService.insertaBitacoraActividadDespues(1, "PortafolioMovimiento,portafolio",sq.toString());
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}


	@Override
	public List<PortafolioMovimiento> findAll(){
		List<PortafolioMovimiento> portafolioMovimiento = portafolioMovimientoJPA.findAll();
		bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento","SELECT");
		return portafolioMovimiento;

		

	}


	@Override
	@Transactional
	public void updateCustodio(String status,String folioCustodio,Long id) {

		StringBuffer sql = new StringBuffer();
		sql.append("update portafoliomovimiento set status = ?  where folio_custodio = ? and id = ? ");

		Integer resp = (Integer)entityManager.createNativeQuery(sql.toString())
				.setParameter(1, status)
				.setParameter(2, folioCustodio)
				.setParameter (3,id)
				.executeUpdate();
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
	//	bitacoraActividadesService.insertaBitacoraActividadDespues(11, "portafoliomovimiento",StrSQLQuery.QUERY_UPDATE_CUSTODIO);
		LOGGER.info("Se actualizo: " + resp + " "+ "registro " +  "para el folio custodio:" + folioCustodio + " "+  "status:" + status);
  
	}



	public List<PortafolioMovimiento> getAllPortafolioMovimientosMod1() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
					+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, c.numerocontrato, m.ClasificacionInstrumento "
					+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
					+ " where fechaOperacion=(select fechasistema from PAPParametrosSistema) and modulo=1 and status != 'CONTRAPARTE'  and status != 'CANCELADA' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			list = getPortafolioMovimientosRecordMod1(rs, null);

			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento,PortafolioContrapartes,PAPParametrosSistema",sql);

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	public List<PortafolioMovimiento> getAllPortafolioMovimientosMod3() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
					+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, "
					+ " c.numerocontrato, m.monedaoperacion, m.monedainstrumento, m.tipocambio, m.tipoliquidacion "
					+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
					+ " where m.fechaOperacion=(select fechasistema from PAPParametrosSistema) and m.modulo=3 and status != 'CONTRAPARTE' and status != 'CANCELADA' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			list = getPortafolioMovimientosRecordMod3(rs);

			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento,PortafolioContrapartes,PAPParametrosSistema",sql);

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	//Currency Forward (OTC)
	public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod4() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
					+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where status in ('CUSTODIO','LIQUIDADA') and fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('CFWD')";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			list = 	getPortafolioMovimientosDerivadosRecordMod4(rs);


			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "portafolio,PAPParametrosSistema,cat_contrato,PortafolioMovimientoDerivados",sql);

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod7() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
					+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('FC','FD') and status != 'CONTRAPARTE' and status != 'CANCELADA' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			list = 	getPortafolioMovimientosDerivadosRecordMod7(rs);		


			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "portafolio,PAPParametrosSistema,cat_contrato",sql);
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}


	public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod8() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "SELECT * FROM PortafolioMovimientoDerivadosAIM where IdentificadorModulo=8  and fechaOperacion=(select fechasistema from PAPParametrosSistema)  and status != 'CONTRAPARTE' and status != 'CANCELADA' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			String cad;

			while(rs.next()){
				cad = "";
				cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del módulo
				cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"),  3, " "); //2 Tipo de Sociedad
				cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"),  10, " "); //3 Clave de Pizarra del Fondo
				cad += FormatUtil.formatString(rs.getString("TipoValor"),  4, " "); //4 Tipo Valor
				cad += FormatUtil.formatString(rs.getString("Emisora"),  10, " "); //5 Emisora
				cad += FormatUtil.formatString(rs.getString("Serie"),  10, " "); //6 Serie
				cad += FormatUtil.formatString(rs.getString("Operacion"),  3, " "); //7 Operacion
				cad += FormatUtil.formatString(rs.getString("CveSocioCamaraCompensacion"),  10, " "); //8 Clave Del Socio / Clave de Compensacion
				cad += FormatUtil.formatNumber(rs.getDouble("Titulos"), 15, 0); //9 Titulos
				cad += FormatUtil.formatNumber(rs.getDouble("MontoMovimiento"), 14, 6); //10 Monto Movimiento
				cad += FormatUtil.formatString(rs.getString("Moneda"),  3, " "); //11 Moneda 
				cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"),  1, " "); //12 Modalidad TipoCambio
				cad += FormatUtil.formatNumber(rs.getDouble("TipoCambio"), 11, 6); //13 Tipo Cambio
				cad += FormatUtil.formatString(rs.getString("TipoLiquidacion"),  1, " "); //14 Tipo Liquidacion
				cad += FormatUtil.formatString(rs.getString("Pais"),  3, " "); //15 Pais
				cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //16 Fecha Liquidacion
				cad += FormatUtil.formatString(rs.getString("NumeroDeContrato"),  12, " "); //17 Numero de Contrato
				cad += FormatUtil.formatString(rs.getString("TipoMovimientosCtasMargen"),  4, " "); //18 Tipo Movimiento Cuentas Margen

				PortafolioMovimiento record = new PortafolioMovimiento();
				record.setId(rs.getLong("id"));
				record.setTable("PortafolioMovimientoDerivadosAIM");
				record.setRecord(cad);
				list.add(record);
			}

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados aim modulo 8.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod20() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "SELECT * FROM PortafolioMovimientoDerivadosAIM where IdentificadorModulo=20  and fechaOperacion=(select fechasistema from PAPParametrosSistema) and status != 'CONTRAPARTE' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			String cad;

			while(rs.next()){
				cad = "";
				cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1
				cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"),  3, " "); //2
				cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"),  10, " "); //3
				cad += FormatUtil.formatString(rs.getString("TipoValor"),  4, " "); //4
				cad += FormatUtil.formatString(rs.getString("Emisora"),  10, " "); //5
				cad += FormatUtil.formatString(rs.getString("Serie"),  10, " "); //6
				cad += FormatUtil.formatString(rs.getString("CveSocioCamaraCompensacion"),  10, " "); //7
				cad += FormatUtil.formatNumber(rs.getDouble("CapitalBase"), 14, 6); //8
				cad += FormatUtil.formatNumber(rs.getDouble("Tasa"), 3, 6); //9
				cad += FormatUtil.formatNumber(rs.getDouble("DiasBase"), 3, 0); //10
				cad += FormatUtil.formatNumber(rs.getDouble("MontoMovimiento"), 14, 6); //11
				cad += FormatUtil.formatString(rs.getString("NumeroDeContrato"),  12, " "); //12
				cad += FormatUtil.formatString(rs.getString("TipoLiquidacion"),  1, " "); //13
				cad += FormatUtil.formatString(rs.getString("Moneda"),  3, " "); //14
				cad += FormatUtil.formatNumber(rs.getString("TipoCambio"), 17, 0); //15

				PortafolioMovimiento record = new PortafolioMovimiento();
				record.setId(rs.getLong("id"));
				record.setTable("PortafolioMovimientoDerivadosAIM");
				record.setRecord(cad);
				list.add(record);
			}

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados aim modulo 20.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod21() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
					+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where status = 'LIQUIDADA' and fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('FB','FD')";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			list = 	getPortafolioMovimientosDerivadosRecordMod21(rs);

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}


	public void updatePortafolioMovimientos(List<PortafolioMovimiento> list) throws Exception{
		Connection conn = null;
		try{


			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();
			String sql;

			for(PortafolioMovimiento record : list){
				sql = "update " + record.getTable() + " set status = 'LIQUIDADA' where id = " + record.getId().longValue();
				PreparedStatement ps = conn.prepareStatement(sql);    			
				ps.execute();
				ps.close();
			}
			//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
            bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento","UPDATE");
		}catch(Exception e){
			LOGGER.info("Error al actualizar los registros de los movimientos.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

	}



	//    public Date getFechaSistema() throws Exception{
	//    	Date fechaSistema = null;
	//    	Connection conn = null;
	//    	try{
	//    		
	//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	//            conn = ds.getConnection();
	//    		
	//			PreparedStatement ps = conn.prepareStatement("select fechasistema from PAPParametrosSistema where id=1");
	//			ResultSet rs = ps.executeQuery();
	//			if (rs.next()){
	//				fechaSistema = rs.getDate("fechasistema");
	//			}else{
	//				fechaSistema = new Date();
	//			}
	//			
	//			rs.close();
	//			ps.close();
	//			
	//		}catch(Exception e){
	//			LOGGER.info("Error al obtener fecha del sistema.");
	//			throw e;
	//		}finally{
	//			try{
	//				if(conn!=null){
	//					conn.close();
	//				}
	//			}catch(Exception e){
	//				LOGGER.error("", e);
	//			}
	//			
	//		}
	//    	return fechaSistema;
	//    }
	//    
	//	public Date getFechaHabilAnterior() throws Exception{
	//    	Date fechaSistema = null;
	//    	Connection conn = null;
	//    	try{
	//    		
	//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	//            conn = ds.getConnection();
	//    		
	//			PreparedStatement ps = conn.prepareStatement("select top 1 fecha from fechas where fecha < (select fechasistema from PAPParametrosSistema) and fecha not in (select fecha from catalogodiasInhabiles) and not datepart(dw,fecha) in (1,7) order by fecha desc");
	//			ResultSet rs = ps.executeQuery();
	//			if (rs.next()){
	//				fechaSistema = rs.getDate("fecha");
	//			}else{
	//				fechaSistema = new Date();
	//			}
	//			
	//			rs.close();
	//			ps.close();
	//			
	//		}catch(Exception e){
	//			LOGGER.info("Error al obtener fecha del sistema.");
	//			throw e;
	//		}finally{
	//			try{
	//				if(conn!=null){
	//					conn.close();
	//				}
	//			}catch(Exception e){
	//				LOGGER.error("", e);
	//			}
	//			
	//		}
	//    	return fechaSistema;
	//    }
	//     
	//	public Date getFechaFinDeMesHabil() throws Exception{
	//    	Date fechaSistemaAtras = null;
	//    	Date fechaSistemaActual =null;
	//    	Date fechaSistema  =null;
	//    	Connection conn = null;
	//    	try{
	//    		
	//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	//            conn = ds.getConnection();
	//    		
	//			PreparedStatement ps = conn.prepareStatement("select top 1 fecha from fechas where fecha < (select fechasistema from PAPParametrosSistema) and fecha not in (select fecha from catalogodiasInhabiles) and not datepart(dw,fecha) in (1,7) order by fecha desc");
	//			ResultSet rs = ps.executeQuery();
	//			if (rs.next()){
	//				fechaSistemaAtras = rs.getDate("fecha");
	//			} 
	//			rs.close();
	//			ps.close();
	//			
	//			fechaSistemaActual = getFechaSistema();
	//			
	//			if(fechaSistemaAtras.getMonth() != fechaSistemaActual.getMonth() ){
	//				Calendar cal = Calendar.getInstance();
	//				cal.setTime(fechaSistemaActual);
	//				int primerDiaMes = cal.getActualMinimum(cal.DAY_OF_MONTH);
	//				fechaSistemaActual.setDate(primerDiaMes);
	//				cal.setTime(fechaSistemaActual);
	//				cal.add(cal.DAY_OF_MONTH, -1);
	//				fechaSistema = cal.getTime();
	//			}else{
	//				fechaSistema = fechaSistemaAtras;
	//			}
	//			
	//		}catch(Exception e){
	//			LOGGER.info("Error al obtener fecha del sistema.");
	//			throw e;
	//		}finally{
	//			try{
	//				if(conn!=null){
	//					conn.close();
	//				}
	//			}catch(Exception e){
	//				LOGGER.error("", e);
	//			}
	//			
	//		}
	//    	return fechaSistema;
	//    }


	private List<PortafolioMovimiento> getPortafolioMovimientosRecordMod1(ResultSet rs, String newCvePortafolio) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			String fechaVencimiento = "";
			if(rs.getString("TipoMovimiento").contains("R")){
				fechaVencimiento = FormatUtil.formatDate(rs.getDate("FechaVencimiento"), "yyyyMMdd");
			}else{
				fechaVencimiento = FormatUtil.formatString(null, 8, " ");
			}

			cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			if (newCvePortafolio != null){
				cad += FormatUtil.formatString(newCvePortafolio, 10, " "); //3 Clave de Pizarra Fondo
			}else{
				cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			}
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin

			if (rs.getString("TipoMovimiento").equals("CD")){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			}else if (rs.getString("TipoMovimiento").equals("VD")){
				cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			}else if (rs.getString("TipoMovimiento").equals("CR")){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("R", 1, " "); //10 Tipo Inversion
			}else {
				cad += FormatUtil.formatString(null, 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString(null, 1, " "); //10 Tipo Inversion
			}
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(rs.getLong("Titulos"), 15, 0); //12 Cantidad en Titulos
			//Monto limpio
			if (rs.getString("TipoMovimiento").equals("CD")|| rs.getString("TipoMovimiento").equals("VD") ){
				cad += FormatUtil.formatNumber(rs.getDouble("monto"), 18, 2); //14 Monto Limpio 
			}else if (rs.getString("TipoMovimiento").equals("CR")|| rs.getString("TipoMovimiento").equals("VR") ) {
				cad += FormatUtil.formatNumber(rs.getDouble("montoSucio"), 18, 2); //13 Para reportos el Monto Limpio es el mismo que el monto sucio
			}
			cad += FormatUtil.formatNumber(rs.getDouble("montoSucio"), 18, 2); //14 Monto Sucio
		
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += fechaVencimiento; //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(null, 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(0d, 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato

			//Agregar para CUOEF
			cad += FormatUtil.formatString(rs.getString("ClasificacionInstrumento"), 3, " ");//30 Clasificacion Instrumento 

			//Esto es para CUFI
			//			cad += FormatUtil.formatNumber(0, 5, 0); //30 Volumen Recompra Acciones
			//			cad += FormatUtil.formatNumber(0, 5, 0); //31 Volumen Suscripcion Acciones
			//			cad += FormatUtil.formatNumber(102, 4, 0); //32 Compra Mercado Primario
			//			cad += FormatUtil.formatNumber(103, 4, 0); //33 Medio Concentracion Operacion
			//			cad += FormatUtil.formatNumber(101, 10, 0); //34 Calificacion de Contraparte
			//			cad += FormatUtil.formatNumber(25003, 6, 0); //35 Clave Calificadora

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	private List<PortafolioMovimiento> getPortafolioMovimientosRecordMod3(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			String tipoMovimiento = rs.getString("TipoMovimiento");
			//    		Double monto = rs.getDouble("monto");
			Double titulos = rs.getDouble("Titulos");
			//    		String monedaOperacion = rs.getString("MonedaOperacion");
			//    		if(monedaOperacion.contains("MX")){
			//    			monedaOperacion = "MXP";
			//    		}

			String monedaInstrumento = rs.getString("monedaInstrumento");
			if(monedaInstrumento.contains("MX")){
				monedaInstrumento = "MXP";
			}

			//    		String tipoLiquidacion = rs.getString("TipoLiquidacion");
			String tipoLiquidacion = "P";
			Double tipoCambio = rs.getDouble("TipoCambio");
			//    		if(tipoLiquidacion.equalsIgnoreCase("R")){
			//    			tipoCambio = 0d;
			//    		}

			cad = "";
			cad += FormatUtil.formatString("03", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			cad += FormatUtil.formatString(null, 9, " "); //9 CUSIP
			cad += FormatUtil.formatString(tipoMovimiento.substring(0, 1), 1, " "); //10 Tipo Transaccion
			cad += FormatUtil.formatString(tipoMovimiento.substring(1, 2), 1, " "); //11 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //12 Numero Consecutivo
			cad += FormatUtil.formatNumber(titulos, 15, 8); //13 Cantidad en Titulos
			cad += FormatUtil.formatNumber(1d, 15, 6); //14 Costo Unitario en moneda extranjera
			cad += FormatUtil.formatNumber(titulos, 18, 6); //15 Monto Limpio
			cad += FormatUtil.formatNumber(titulos, 18, 6); //16 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 6); //17 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //18 Tasa
			cad += FormatUtil.formatNumber(0d, 4, 0); //19 Plazo
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //20 Moneda Operacion
			cad += FormatUtil.formatString(tipoLiquidacion, 1, " "); //21 Tipo Liquidacion
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //22 Fecha Liquidacion
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //23 Tipo Cambio
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //24 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //25 Impuesto Comision
			cad += FormatUtil.formatString(tipoLiquidacion, 1, " "); //26 Tipo Liquidacion Comision
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //27 Moneda Comision
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //28 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //29 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //30 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //31 Hora
			cad += FormatUtil.formatNumber(0d, 7, 2); //32 Monto Premio
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //33 Tipo Cambio Premio
			cad += FormatUtil.formatString("MX", 3, " "); //34 Pais
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //35 Moneda Pago

			//ESTO ERA PARA CUOEF
			cad += FormatUtil.formatString("N", 3, " "); //37 Pais

			//ESTO ERA PARA CUFI
			//			cad += FormatUtil.formatNumber(107, 4, 0); //36 Compra Mercado Primario	
			//			cad += FormatUtil.formatNumber(103, 4, 0); //37 Medio Concentracion Operacion
			//			cad += FormatUtil.formatNumber(101, 10, 0); //38 Calificacion de Contraparte
			//			cad += FormatUtil.formatNumber(25003, 6, 0); //39 Clave Calificadora

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	//Currency Forward (OTC)
	private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod4(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); //7 Tipo Posicion
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //8 Tipo Transaccion
			cad += FormatUtil.formatString("G", 1, " "); //9 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); //10 Consecutivo de la emisora
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //11 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nocional"), 14, 6); //12 Nocional
			cad += FormatUtil.formatString(rs.getString("MonedaNocional"), 3, " "); //13 Moneda Nocional
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //14 Nominal
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //15 Moneda Nominal
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //16 Modalidad Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //17 Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("PrecioPactado"), 6, 6); //18 Precio Pactado
			cad += FormatUtil.formatNumber(rs.getDouble("TasaPactado"), 3, 3); //19 Tasa Pactada
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //20 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //21 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //22 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //23 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); //24 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //25 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //26 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //27 Pais Donde se Adquirio el Instrumento
			cad += FormatUtil.formatNumber(rs.getDouble("GananciaOperdidaCierre"), 18, 2); //28 Resultado del Cierre
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //29 Fecha de Liquidacion Cierre
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //30 Hora

			String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}
			cad += FormatUtil.formatString(objetivo, 3, " "); //31 Objetivo Realizar Derivado
			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //32 Tendencia del Mercado
			cad += FormatUtil.formatString("114", 10, " "); //33 Subyacente
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioContrato"), "yyyyMMdd");//34 Falta fecha de inicio contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaVencimientoContrato"), "yyyyMMdd");//35 Falta fecha de vencimiento de contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(null, 15, " "); //36 ISIN
			cad += FormatUtil.formatNumber(null, 13, 0); //37 Indice Pactado
			cad += FormatUtil.formatString("102", 4, " "); //38 Tipo Entrega
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //39 Moneda Resultado Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //40 Modalidad Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //41 Tipo Cambio Resultado Cierre

			//ZONA DEFULTEADA
			cad += FormatUtil.formatNumber(107, 4, 0); //42 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //43 Medio Concertacion Operacion
			cad += FormatUtil.formatNumber(105, 4, 0); //44 Mercado Concertacion
			cad += FormatUtil.formatNumber(101, 10, 0); //45 Calificacion de Contraparte


			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod7(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave Pizarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); //7 Tipo Posicion
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //8 Tipo Transaccion
			cad += FormatUtil.formatString("F", 1, " "); //9 Tipo de Inversion
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //10 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nocional"), 14, 6); //11 Nocional
			cad += FormatUtil.formatString(rs.getString("MonedaNocional"), 3, " "); //12 Moneda Nocional
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //13 Nominal 
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //14 Moneda Nomial
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //15 Modalidad Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //16 Tipo Cmabio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("PrecioPactado"), 6, 6); //17 Precio Pactado
			cad += FormatUtil.formatNumber(rs.getDouble("TasaPactada"), 3, 6); //18 Tasa Pactada
			cad += FormatUtil.formatNumber(rs.getDouble("GananciaOperdidaCierre"), 14, 6); //19 Ganancia o Perdida por Cierre
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //20 Fecha Liquidacion Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision 
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //23 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //24 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"),11, 6); //25 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //26 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //27 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //28 Pais donde se Adquirio el Instrumento

			String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}
			cad += FormatUtil.formatString(objetivo, 3, " "); //29 Objetivo al Realizar Derivado

			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //30 Tendencia del Mercado
			cad += FormatUtil.formatString("102", 4, " "); //31 Tipo de Entrega
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //32 Hora 
			cad += FormatUtil.formatString(null, 105, " "); //33 al 45 Vacios
			cad += FormatUtil.formatString(rs.getString("numcontrato"), 12, " "); //46 Numero de Contrato
			cad += FormatUtil.formatString("107", 10, " "); //47 Subyacente
			cad += FormatUtil.formatString("F", 1, " "); //48 Identificador Fin de Cadena
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //49 Moneda Resultado por Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //50 Modalidad Tipo Cambio Resultado por Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //51 Tipo Cambio Resultado por Cierre

			//ZONA DEFULTEADA
			cad += FormatUtil.formatNumber(107, 4, 0); //52 Compra en Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //53 Medio de Concertacion de la Operacion
			cad += FormatUtil.formatNumber(102, 4, 0); //54 Mercado de Concertacion
			cad += FormatUtil.formatNumber(0, 13, 0); //55 Indice Pactado
			cad += FormatUtil.formatNumber(101, 10, 0); //56 Calificacion de la Contraparte
			cad += FormatUtil.formatNumber(rs.getDouble("consecutivo"), 10, 0); //57 Consecutivo

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}
		//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
          bitacoraActividadService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",null);
		return list;
	}

	//SWAPS (OTC)
	private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod19(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}

			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //7 Tipo Transaccion
			cad += FormatUtil.formatString("S", 1, " "); //8 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); //9 Consecutivo de la emisora
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //10 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //11 Nominal Posision Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //12 Moneda Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //13 Modalidad Tipo Cambio Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //14 Tipo Cambio Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("NominalPasivo"), 14, 6); //15 Nominal Posision Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaNominalPasivo"), 3, " "); //16 Moneda Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominalPasivo"), 1, " "); //17 Modalidad Tipo Cambio Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominalPasivo"), 11, 6); //18 Tipo Cambio Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //19 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //20 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //21 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //22 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); //23 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //24 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //25 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //26 Pais Donde se Adquirio el Instrumento
			cad += FormatUtil.formatNumber(rs.getDouble("ImporteCierreActiva"), 18, 2); //27 Importe Limpio Resultado de Cierre Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("ImporteCierrePasiva"), 18, 2); //28 Importe Limpio Resultado de Cierre Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //29 Fecha de Liquidacion Cierre
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //30 Hora
			cad += FormatUtil.formatString(objetivo, 3, " "); //31 Objetivo Realizar Derivado
			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //32 Tendencia del Mercado
			cad += FormatUtil.formatString(rs.getString("ModalidadDelDerivado"), 12, " "); //33 Modalidad del Derivado ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioContrato"), "yyyyMMdd"); //34 Falta fecha de inicio contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaVencimientoContrato"), "yyyyMMdd"); //35 Falta fecha de vencimiento de contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(null, 15, " "); //36 ISIN
			cad += FormatUtil.formatString("102", 4, " "); //37 Tipo Entrega
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //38 Moneda Resultado Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //39 Modalidad Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //40 Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TamanoContrato"), 18, 0); //41 Tamaño Contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString("114", 10, " "); //42 Subyacente
			cad += FormatUtil.formatString("105", 6, " "); //43 Mercado de Concertacion
			cad += FormatUtil.formatNumber(107, 4, 0); //44 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //45 Medio Concertacion Operacion
			cad += FormatUtil.formatNumber(null, 13, 0); //46 Indice Pactado
			cad += FormatUtil.formatNumber(101, 10, 0); //47 Calificacion de Contraparte

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	//Modulo 21
	private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod21(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); 	//1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); 	//2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); 	//3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); 			//4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); 			//5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); 			//6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 1, " "); 	//7 Tipo Transaccion
			cad += FormatUtil.formatNumber(rs.getDouble("CantidadTitulos"), 15, 8);		//8 Cantidad de Titulos ******************PREGUNTAR********************** 
			cad += FormatUtil.formatNumber(rs.getDouble("MontoLimpioOperacion"), 18, 6);//9 Monto Limpo de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("MontoSucioOperacion"), 18, 6); //10 Monto Sucio de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("InteresesOperacion"), 16, 6); 	//11 Intereses de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("Tasa"), 3, 6); 				//12 Tasa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaOperacion"), 5, " ");	//13 Moneda de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioOperacion"), 1, " ");	//14 Modalidad Tipo de Cambio Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioOperacion"), 11, 6);				//15 Tipo de Cambio de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionOperacion")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionOperacion"), "yyyyMMdd"); //16 Fecha Liquidacion Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); 			//17 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); 	//18 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 5, " "); 	//19 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //20 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); 			 //21 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //22 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); 	//23 Intermediario
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " ");	//25 Pais
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioOperacionGarantia")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaInicioOperacionGarantia"), "yyyyMMdd"); //26 Fecha de inicio de la operaci�n que recibe garant�a

			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " ");		//27 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); 		//28 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); 		//29 Serie
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); 	//30 Tipo de Posicion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); 			//31 Consecutivo de la emisora
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //32 Intermediario			
			cad += FormatUtil.formatString(rs.getString("TipoInversion"), 1, " ");  //33 Tipo Inversion

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	public List<PortafolioMovimiento> getAllPortafolioMovimientosModEfect() throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
					+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, c.numerocontrato "
					+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
					+ " where m.fechaOperacion=(select fechasistema from PAPParametrosSistema) and m.modulo=1001 and m.subtipo IN ('INOUTFIN','INOUTTESO') and m.TipoMovimiento='FTC' and status != 'CONTRAPARTE' and status != 'CANCELADA' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();


			list = getPortafolioMovimientosRecordModEfect(rs, null);

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos efectivo.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	@Override
	@Transactional
	public List<PortafolioMovimiento> actualizarTitulos(Map<String, Double> mapaPrecios) throws Exception{
		LOGGER.info("entro dao actualizar ");
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
					+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, c.numerocontrato "
					+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
					+ " where m.fechaOperacion=(select fechasistema from PAPParametrosSistema) and m.modulo=1001 and m.subtipo IN ('INOUTFIN','INOUTTESO') and m.TipoMovimiento='FTC' and status != 'CONTRAPARTE' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();


			while(rs.next()){

				String portafolio = rs.getString("cvePortafolio");
				double monto = rs.getDouble("monto");


				double precon =0;
				if (mapaPrecios.get(portafolio) == null || mapaPrecios.get(portafolio)==0 ) {
					precon = 0;  
				}else {
					precon = mapaPrecios.get(portafolio);
				}
				long titulos = new Long(Math.abs(Math.round( monto / precon )));

				LOGGER.info("portafolio:" + portafolio + "PRECON : " + precon + " ,TITULOS: "+ titulos + " ,monto:"+ monto +" portafolioMovimientos.id: " + rs.getLong("id") +  " monto de archivo precon: "+  mapaPrecios.get(portafolio)+ " ;");

				String sql2 = "update PortafolioMovimiento set preciolimpio=?, preciosucio=?, titulos=? where id = ? ";
				LOGGER.info("query:" + sql2);
				LOGGER.info("actualziacion  portafolioMovimiento por precon: (" + precon + ","+ precon+ ","+ titulos + ","+ rs.getLong("id")+") -->>" + sql.toString());
				PreparedStatement ps2 = conn.prepareStatement(sql2);
				ps2.setDouble(1, precon);
				ps2.setDouble(2, precon);
				ps2.setLong(3, titulos);
				ps2.setLong(4, rs.getLong("id"));
				ps2.execute();
				ps2.close();
			}

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos efectivo.");
			throw e;

		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}



	public List<PortafolioMovimiento> getAllPrestamoValores( Date fechaOperacion) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select pv.id, pv.clave_portafolio, pv.status, pv.tipo_movimiento, pv.tipo_valor, pv.emisora, pv.serie, pv.fecha_operacion, pv.fecha_liquidacion, " + 
					" pv.fecha_vencimiento, c.cveCovaf, pv.contraparte, pv.titulos, pv.monto_premio, pv.id_crims, pv.comision, pv.impuesto, c.numerocontrato " +
					" from prestamos_valores pv left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
					" where  pv.fecha_operacion = '" + sdf.format(fechaOperacion) + "' ";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			rs = ps.executeQuery();
			list = getPortafolioMovimientosRecordModPrestamoValores(rs);

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	public List<PortafolioMovimiento> getAllGarantiaPrestamoValores( Date fechaOperacion) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "select g.id, g.id_crims_prestamo_valores, g.tipo_valor, g.emisora, g.serie, g.titulos, g.contraparte, " +
					" pv.clave_portafolio, pv.fecha_operacion, pv.monto_premio, c.cveCovaf, c.numerocontrato, " +
					" pv.tipo_valor pv_tipo_valor, pv.emisora pv_emisora, pv.serie pv_serie, 'C' tipo_transaccion " +
					" from garantias_prestamo_valores g  " +
					" inner join prestamos_valores pv on g.id_crims_prestamo_valores = pv.id_crims  " +
					" left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
					" where g.vigente=1 and g.status='CONFIRMADA' and g.fecha_alta between '" + sdf.format(fechaOperacion) + " 00:00:00.000' and '" + sdf.format(fechaOperacion) + " 23:59:59.999' union " +
					" select g.id, g.id_crims_prestamo_valores, g.tipo_valor, g.emisora, g.serie, g.titulos, g.contraparte, " +
					" pv.clave_portafolio, pv.fecha_operacion, pv.monto_premio, c.cveCovaf, c.numerocontrato, " +
					" pv.tipo_valor pv_tipo_valor, pv.emisora pv_emisora, pv.serie pv_serie, 'V' tipo_transaccion " +
					" from garantias_prestamo_valores g  " +
					" inner join prestamos_valores pv on g.id_crims_prestamo_valores = pv.id_crims  " +
					" left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
					" where g.vigente=0 and g.fecha_baja between '" + sdf.format(fechaOperacion) + " 00:00:00.000' and '" + sdf.format(fechaOperacion) + " 23:59:59.999'";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			rs = ps.executeQuery();
			list = getPortafolioMovimientosRecordModGarantiaPrestamoValores(rs);

			rs.close();
			ps.close();

		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return list;
	}

	private List<PortafolioMovimiento> getPortafolioMovimientosRecordModEfect(ResultSet rs, String newCvePortafolio) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			double monto = rs.getDouble("monto");

			cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			if (newCvePortafolio != null){
				cad += FormatUtil.formatString(newCvePortafolio, 10, " "); //3 Clave de Pizarra Fondo
			}else{
				cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			}
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin

			if(monto < 0){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
			}else{
				cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
			}

			cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(Math.abs(rs.getLong("Titulos")), 15, 0); //12 Cantidad en Titulos
			cad += FormatUtil.formatNumber(Math.abs(monto), 18, 2); //13 Monto Limpio
			cad += FormatUtil.formatNumber(Math.abs(rs.getDouble("montoSucio")), 18, 2); //14 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += FormatUtil.formatString(null, 8, " "); //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(null, 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(0d, 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato


			//ZONA DEFAULTEADA
			cad += FormatUtil.formatNumber(0, 5, 0); //30 Volumen Recompra Acciones
			cad += FormatUtil.formatNumber(0, 5, 0); //31 Volumen Suscripcion Acciones
			cad += FormatUtil.formatNumber(102, 4, 0); //32 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //33 Medio Concentracion Operacion
			cad += FormatUtil.formatNumber(101, 10, 0); //34 Calificacion de Contraparte
			cad += FormatUtil.formatNumber(25003, 6, 0); //35 Clave Calificadora

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	private List<PortafolioMovimiento> getPortafolioMovimientosRecordModPrestamoValores(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("clave_portafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatString(rs.getString("emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("tipo_valor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
			cad += FormatUtil.formatString("T", 1, " "); //10 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("id_crims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(Math.abs(rs.getLong("titulos")), 15, 0); //12 Cantidad en Titulos
			cad += FormatUtil.formatNumber(0d, 18, 2); //13 Monto Limpio
			cad += FormatUtil.formatNumber(0d, 18, 2); //14 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(0d, 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += FormatUtil.formatDate(rs.getDate("fecha_vencimiento"), "yyyyMMdd"); //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("fecha_liquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString("F", 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(rs.getDouble("monto_premio"), 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato
			cad += FormatUtil.formatString("N", 3, " ");//30 Clasificacion Instrumento

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("prestamos_valores");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}

	private List<PortafolioMovimiento> getPortafolioMovimientosRecordModGarantiaPrestamoValores(ResultSet rs) throws Exception{
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		String cad;
		while(rs.next()){

			cad = "";
			cad += FormatUtil.formatString("02", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("clave_portafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatDate(rs.getDate("fecha_operacion"), "yyyyMMdd"); //4 Fecha de inicio de la operacion que recibe garantias
			cad += FormatUtil.formatNumber(rs.getLong("id_crims_prestamo_valores"), 14, 0);//5 Número consecutivo original de la operación que recibe garantias (a)
			cad += FormatUtil.formatString(rs.getString("emisora"), 10, " "); //6 Emisora
			cad += FormatUtil.formatString(rs.getString("serie"), 10, " "); //7 Serie
			cad += FormatUtil.formatString(rs.getString("tipo_valor"), 4, " "); //8 TipoValor
			cad += FormatUtil.formatString(rs.getString("tipo_transaccion"), 3, " "); //9 Tipo Transaccion
			cad += FormatUtil.formatNumber(rs.getLong("titulos"), 15, 2); //10 Cantidad en Titulos
			cad += FormatUtil.formatNumber(rs.getDouble("monto_premio"), 18, 2); //11 Monto Premio
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //12 Intermediario
			cad += FormatUtil.formatNumber(1, 1, 0);//13 Negociabilidad
			cad += FormatUtil.formatNumber(0, 1, 5); //14 Porcentaje de Aforo
			cad += FormatUtil.formatString(rs.getString("pv_tipo_valor"), 4, " "); //15 TipoValor
			cad += FormatUtil.formatString(rs.getString("pv_emisora"), 10, " "); //16 Emisora
			cad += FormatUtil.formatString(rs.getString("pv_serie"), 10, " "); //17 Serie
			cad += FormatUtil.formatString(null, 10, " ");//18 Consecutivo (solo aplica a derivados)
			cad += FormatUtil.formatString(null, 1, " "); //19 Tipo de Posicion
			cad += FormatUtil.formatString("T", 1, " "); //20 Tipo Inversion

			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("garantias_prestamo_valores");
			record.setRecord(cad);
			list.add(record);
		}

		return list;
	}


	@Override
	public List<PortafolioMovimiento> buscarStatus(Date fechaOperacion,Integer modulo,String status) {
		LOGGER.info("Llego dao: " );
		List<PortafolioMovimiento> listaMovimientos = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		try {
			StringBuilder sq = new StringBuilder();


			sq.append(" select cvePortafolio, tipoValor,emisora,serie ,fechaOperacion,fechaLiquidacion,fechaVencimiento,contraparte,titulos,precioLimpio,monto ");
			sq.append(" from portafolioMovimiento where fechaOperacion = ? and modulo = ? and status not in ('CONTRAPARTE') ");


			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, fechaOperacion);
			query.setParameter(2, modulo);
			//query.setParameter(3, status);
			//			
			LOGGER.info("query obtener lista de movimientos modulo 1 :  " + sq.toString());


			List<Object[]> temp = query.getResultList();

			if (temp != null && temp.size() > 0) {
				listaMovimientos = new ArrayList<PortafolioMovimiento>();
				for (Object[] obj : temp) {

					PortafolioMovimiento resultado = new PortafolioMovimiento();


					resultado.setCvePortafolio(obj[0] != null ? ((String) obj[0]) : null);
					resultado.setTipoValor(obj[1] != null ? (String) obj[1] : null);
					resultado.setEmisora(obj[2] != null ? (String) obj[2] : null);
					resultado.setSerie(obj[3] != null ? (String) obj[3] : null);
					resultado.setFechaOperacion(obj[4] != null ? (Date) obj[4] : null);
					resultado.setFechaLiquidacion(obj[5] != null ? (Date) obj[5] : null);
					resultado.setFechaVencimiento(obj[6] != null ? (Date) obj[6] : null);
					resultado.setContraparte(obj[7] != null ? (String) obj[7] : null);
					resultado.setTitulos(obj[8] != null ? ((Number) obj[8]).doubleValue() : 0D);
					resultado.setPrecioLimpio(obj[9] != null ? ((Number) obj[9]).doubleValue() : 0D);
					resultado.setMonto(obj[10] != null ? ((Number) obj[10]).doubleValue() : 0D);
					listaMovimientos.add(resultado);
				}
			}

		} catch (Exception e) {

		}

		return listaMovimientos;

	}

	
	@Override
	@Transactional
	public void actualizarTitulosCompletarEfectivo(Map<String, Double> mapaPrecios, PortafolioMovimiento portafolioMovimiento) throws Exception{
		LOGGER.info("entro dao actualizar ");
		List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
		Connection conn = null;
		try{
			String portafolio = portafolioMovimiento.getCvePortafolio();
			double monto = portafolioMovimiento.getMonto();

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();



				double precon =0;
				if (mapaPrecios.get(portafolio) == null || mapaPrecios.get(portafolio)==0 ) {
					precon = 0;  
				}else {
					precon = mapaPrecios.get(portafolio);
				}
				long titulos = new Long(Math.abs(Math.round( monto / precon )));

				LOGGER.info("portafolio:" + portafolio + "PRECON : " + precon + " ,TITULOS: "+ titulos + " ,monto:"+ monto +" portafolioMovimientos.id: " + portafolioMovimiento.getId() +  " monto de archivo precon: "+  mapaPrecios.get(portafolio)+ " ;");

				String sql2 = "update PortafolioMovimiento set preciolimpio=?, preciosucio=?, titulos=? where id = ? ";
				LOGGER.info("query:" + sql2);
				LOGGER.info("actualziacion  portafolioMovimiento por precon: (" + precon + ","+ precon+ ","+ titulos + ","+ portafolioMovimiento.getId()+") -->>" + sql2.toString());
				PreparedStatement ps2 = conn.prepareStatement(sql2);
				ps2.setDouble(1, precon);
				ps2.setDouble(2, precon);
				ps2.setLong(3, titulos);
				ps2.setLong(4, portafolioMovimiento.getId());
				ps2.execute();
				ps2.close();

		}catch(Exception e){
			LOGGER.info("Error al calcular titulos, precio limpio y sucio del portafolioMovimiento.");
			throw e;

		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
		}
	}
	
	
	
	

	
	@Override
	public PortafolioMovimiento obtenerPortafolioMovimientoAgrupado(Long idOperacionCrims) throws Exception {
		LOGGER.info("llego al dao idOperacionCrims: " +  idOperacionCrims);
		PortafolioMovimiento resultado =  null;
		StringBuilder sq = new StringBuilder();
		
		sq.append(" select top 1 usuario  Usuario_crims,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion, ");
		sq.append(" hora_concertacion,medio_concertacion,extension_confirmacion,MonedaInstrumento,cvePortafolio,TipoValor, ");
		sq.append(" AVG(ALL PrecioSucio)PrecioSucio,AVG(ALL tasa)tasa,AVG(ALL titulos)titulos,AVG(ALL Monto) Monto,AVG(ALL montoSucio)montoSucio,AVG(ALL PrecioLimpio)PrecioLimpio ");
		sq.append(" from portafoliomovimiento where id_orden_crims = ? ");
		sq.append(" group by usuario ,TipoMovimiento,Contraparte,tipo_mercado,tipo_postura,tipo_ejecucion,FechaOperacion,hora_concertacion,medio_concertacion, ");
		sq.append(" extension_confirmacion,MonedaInstrumento,cvePortafolio,TipoValor; ");

		Query query = this.entityManager.createNativeQuery(sq.toString());
		query.setParameter(1,idOperacionCrims);
		LOGGER.info("query obtener lista operaciones por fechaConcertacion:  " + sq.toString());
		List<Object[]> temp = query.getResultList();
		
		if (temp != null && temp.size() > 0) {
			Object[] obj = temp.get(0);
			resultado = new PortafolioMovimiento();
			
			resultado.setUsuario(obj[0] != null ? (String) obj[0] : null);
			resultado.setTipoMovimiento(obj[1] != null ? (String) obj[1] : null);
			resultado.setContraparte(obj[2] != null ? (String) obj[2] : null);
			resultado.setTipoMercado(obj[3] != null ? (String) obj[3] : null);
			resultado.setTipoPostura(obj[4] != null ? (String) obj[4] : null);
			resultado.setTipoEjecucion(obj[5] != null ? (String) obj[5] : null);
			resultado.setFechaOperacion(obj[6] != null ? (Date) obj[6] : null);
			resultado.setHoraConcertacion(obj[7] != null ? (String) obj[7] : null);
			resultado.setMedioConcertacion(obj[8] != null ? (String) obj[8] : null);
			resultado.setExtensionConfirmacion(obj[9] != null ? (String) obj[9] : null);
			resultado.setMonedaInstrumento(obj[10] != null ? (String) obj[10] : null);
			resultado.setCvePortafolio(obj[11] != null ? ((String) obj[11]) : null);
			resultado.setTipoValor(obj[12] != null ? (String) obj[12] : null);
			resultado.setPrecioSucio(obj[13] != null ? ((Number) obj[13]).doubleValue() : 0D);
			resultado.setTasa(obj[14] != null ? ((Number) obj[14]).doubleValue() : 0D);
			resultado.setTitulos(obj[15] != null ? ((Number) obj[15]).doubleValue() : 0D);
			resultado.setMonto(obj[16] != null ? ((Number) obj[16]).doubleValue() : 0D);
			resultado.setMontoSucio(obj[17] != null ? ((Number) obj[17]).doubleValue() : 0D);
			resultado.setPrecioLimpio(obj[18] != null ? ((Number) obj[18]).doubleValue() : 0D);
			resultado.setFechaLiquidacion(obj[19] != null ? (Date) obj[19] : null);
			
		}

		return resultado;
	}



}
