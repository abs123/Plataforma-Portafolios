package com.pro.pad.daoimpl;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;
import javax.transaction.Transactional;

import org.hibernate.SQLQuery;
import org.hibernate.transform.AliasToEntityMapResultTransformer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.dao.BitacoraPADDAO;
import com.pro.pad.entity.BitacoraPAD;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;


@Repository
public class BitacoraPADDAOImpl extends BaseDAOImpl<BitacoraPAD> implements BitacoraPADDAO {
	
	

	public BitacoraPADDAOImpl() {
		super(BitacoraPAD.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;

	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(BitacoraPADDAOImpl.class);

	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	
	
	
	/**
	 * Metodo guardar en bitacora
	 * @param idArchivo
	 * @param idEstatus
	 * @param idUsuario
	 * @param fecha
	 * @param tamanio
	 * @return
	 */
	
	
	@Transactional
	public void guardarBitacora(BigInteger idArchivo,Integer idEstatus,Integer idUsuario,Date fecha,Integer tamanio,Date fechaModificacion) {
		
		logger.info("Guardar en bit�cora: "+idArchivo + " Estatus:" +  idEstatus + " usuario :" + idUsuario + "fecha: " + fecha + "tamanio: "  +tamanio );
		try {
			StringBuilder INSERT_BITACORA = new StringBuilder()
					.append("insert into bitacora (id_archivo,id_estatus,id_usuario,fecha_carga,tamanio,fecha_modificacion_archivo)")
					.append("values (?,?,?,?,?,?)");

			entityManager.createNativeQuery(INSERT_BITACORA.toString())
					.setParameter(1, idArchivo)
					.setParameter(2, idEstatus)
					.setParameter(3, idUsuario)
					.setParameter(4, fecha, TemporalType.DATE)
					.setParameter(5, tamanio)
					.setParameter(6, fechaModificacion)
					.executeUpdate();
		} catch (Exception e) {
			logger.error(e.toString());
			e.printStackTrace();
		}
		//TODO: EIBISA - Implementa Bitacora de actividades 
		 bitacoraActividadesService.insertaBitacoraActividadDespues(10, "bitacora", StrSQLQuery.QUERY_INSERT_BITACORA_SQL); 
	}
	
	
	
	/**
	 * Metodo obtener lista bitacora
	 */
	public List<BitacoraPAD> obtenerBitacora(Date fecha) {

		List<BitacoraPAD> listaBitacora = new ArrayList<BitacoraPAD>();
		try {
			String pattern = "yyyy-MM-dd HH:mm:ss";
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
			String fechaConsulta = simpleDateFormat.format(fecha);
			logger.info("FECHA BITACORA: " + fechaConsulta);
			
			
			

			StringBuilder CONSULTA_OBTENER_BITACORA = new StringBuilder()
					.append("select bi.id_bitacora,ar.nombre_archivo_origen,es.descripcion as estatus,usu.Username,bi.fecha_carga,bi.tamanio,ar.fecha_modificacion ")
					.append("from bitacora bi ")
					.append("inner join archivo ar on ar.id_archivo = bi.id_archivo ")
					.append("inner join cat_estatus es on es.id_estatus = bi.id_estatus ")
					.append("left join SecurityUser usu on usu.Id = bi.id_usuario ")
					.append("where bi.fecha_carga = ? order by bi.id_bitacora ");
			Query query = entityManager.createNativeQuery(CONSULTA_OBTENER_BITACORA.toString())
					.setParameter(1, fecha,TemporalType.DATE);
			logger.info("Query bitacora: " + CONSULTA_OBTENER_BITACORA.toString());
			List<Object[]> temporal = query.getResultList();
			
			if (temporal != null && temporal.size() > 0) {
				for (Object[] objects : temporal) {
					BitacoraPAD obtenerBitacora = new BitacoraPAD();
					obtenerBitacora.setIdBitacora(objects[0] != null ? ((BigInteger) objects[0]) : null);
					obtenerBitacora.setNombreArchivo(objects[1] != null ? (String) objects[1] : null);
					obtenerBitacora.setEstatus(objects[2] != null ? (String) objects[2] : null);
					obtenerBitacora.setUserName(objects[3] != null ? (String) objects[3] : null);
					obtenerBitacora.setFechaCarga(objects[4] != null ? (Date) objects[4] : null);
					obtenerBitacora.setTamanio(objects[5] != null ? (Integer) objects[5] : null);
					obtenerBitacora.setFechaModificacionArchivo(objects[6] != null ? (Date) objects[6] : null);
					listaBitacora.add(obtenerBitacora);
				}
				//TODO: EIBISA - Implementa Bitacora de actividades 
				 bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora", CONSULTA_OBTENER_BITACORA.toString());
			}
			logger.info("LISTA BITACORA: " + listaBitacora.size());
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return listaBitacora;
	}
	
	


	public String obtenerQueryTotalRegistros(BigInteger idBitacora,String tabla) {
		StringBuffer sb = new StringBuffer();
		logger.info("Tabla: " + tabla);
		
		
		sb.append(" SELECT count(*) FROM ").append(tabla).append(" WHERE 1 = 1 ");
		logger.info("query paginado: " + sb.toString());
		 bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora", sb.toString());
		return sb.toString();
	}
	
	
	
	public Integer obtenerTotalDeRegistros(String genericQuery)  {

		Integer results = null;
		Map<String, Object> lista = null;
		try{
			Query query = entityManager.createNativeQuery(genericQuery);
			query.unwrap(SQLQuery.class).setResultTransformer(AliasToEntityMapResultTransformer.INSTANCE);			
			lista =  (Map<String, Object>) query.getSingleResult();

			for (Map.Entry<String, Object> entry : lista.entrySet()) {
				results = (Integer) entry.getValue();
			}

		}catch(Exception e){
			e.printStackTrace();
		}
		return results;
	}
	
	
	public BitacoraPAD obtenerEstatusCarga(BigInteger idArchivo, Date fecha) {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fechaStr = formatter.format(fecha);
		logger.info("idArchivo:" + idArchivo + " fecha: " + fechaStr);

		BitacoraPAD resultado  = null;
		
		try {
			StringBuilder CONSULTA_OBTENER_ESTATUS = new StringBuilder()
					.append("select top 1 * from bitacora where id_archivo = ? and id_estatus = 2 and fecha_carga = ?  ")
					.append("order by fecha_carga desc ");
			Query query = entityManager.createNativeQuery(CONSULTA_OBTENER_ESTATUS.toString())
					.setParameter(1,idArchivo)
					.setParameter(2,fecha,TemporalType.DATE);

			logger.info("Query estatus carga: " + CONSULTA_OBTENER_ESTATUS.toString());

			List<Object[]> temporal = query.getResultList();
			
			if (temporal != null && temporal.size() > 0) {
				for (Object[] objects : temporal) {
					resultado = new BitacoraPAD();
					resultado.setIdBitacora(objects[0] != null ? ((BigInteger) objects[0]) : null);
					resultado.setIdArchivo(objects[1] != null ? (BigInteger) objects[1] : null);
					resultado.setIdEstatus(objects[2] != null ? (Integer) objects[2] : null);
					resultado.setIdUsuario(objects[3] != null ? (Integer) objects[3] : null);
					resultado.setFechaCarga(objects[4] != null ? (Date) objects[4] : null);
					resultado.setTamanio(objects[5] != null ? (Integer) objects[5] : null);
					resultado.setFechaModificacionArchivo(objects[6] != null ? (Date) objects[6] : null);
					break;
				}
				//TODO: EIBISA - Implementa Bitacora de actividades 
				 bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora", CONSULTA_OBTENER_ESTATUS.toString());
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
		return resultado;

	}
	
	/**
	 * consulta la bitacora para revisar el tama�o del ultimo archivo cargado a destino por idArchivo, fecha y estatus
	 * @param idArchivo
	 * @param idEstatus
	 * @param fecha
	 * @return
	 */
	public Integer obtenertamanioArchivoBitacora(BigInteger idArchivo,Integer idEstatus,Date fecha) {

		Integer resultado  = 0;
		try {
			logger.info("FECHA BITACORA: " + fecha.toString() + " idArchivo: " +idArchivo + "  estatus:" + idEstatus );

			StringBuilder CONSULTA_TAMANIO_ARCHIVO = new StringBuilder()
					.append("select top 1 coalesce(tamanio,0)  from bitacora where  feha_carga  = ? and  id_archivo =? and id_estatus  = ?   order by id_bitacora desc ");
			Query query = entityManager.createNativeQuery(CONSULTA_TAMANIO_ARCHIVO.toString())
					.setParameter(1, fecha,TemporalType.DATE)
					.setParameter(2, idArchivo)
					.setParameter(3,idEstatus);
			logger.info("Query bitacora: " + CONSULTA_TAMANIO_ARCHIVO.toString());
			Object object = query.getSingleResult();
			
			
			if (object != null ) {
				resultado  = (Integer) object;
			}
			logger.info("tama�o del ultimo archivo del idARchivo "+ idArchivo +" cargado al destino: " + resultado);
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return resultado;
	}
	
	
}
