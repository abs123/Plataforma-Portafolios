package com.pro.pad.daoimpl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.pad.dao.ArchivoPADDAO;
import com.pro.pad.dao.ArchivoPADJPA;
import com.pro.pad.entity.ArchivoPAD;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;


@Repository
public class ArchivoPADDAOImpl extends BaseDAOImpl<ArchivoPAD> implements ArchivoPADDAO {
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(ArchivoPADDAOImpl.class);
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	public ArchivoPADDAOImpl  () {
		super (ArchivoPAD.class);
	}
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	@Autowired
	private ArchivoPADJPA archivoJPA;
	

	
	public void guardar(ArchivoPAD registro) {
		if(registro != null) {
			archivoJPA.save(registro);
		}
	}
	
	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	public List<ArchivoPAD> buscarDuplicidadArchivoDAP(ArchivoPAD archivoPAD) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<ArchivoPAD> obtenerArchivosPAD() {
		List<ArchivoPAD> obtenerArchivos = null;

		try {
			StringBuilder QUERY_OBTENER_ARCHIVOS = new StringBuilder()

					.append("Select ar.acronimo,ar.nombre_archivo_origen,ar.extension,ar.nombre_archivo_destino, ")
					.append("ar.descripcion,fdo.proveedor as proveedorOrigen, ar.ruta_origen,ar.borrar_del_origen, ")
					.append("fdd.proveedor as proveedorDestino ,ar.ruta_destino,per.periodicidad, ")
					.append("ar.hora_inicial,ar.hora_final,su.userName,ar.fecha_modificacion,ar.activo, ar.id_Archivo,  ")
					.append("ar.id_fuente_datos_origen , ar.id_fuente_datos_destino,ar.id_periodicidad,su.id, ar.diasdiferencia,  ")
					.append(" fdo.id_fuente_datos fdo_id_fuente_datos, fdo.proveedor fdo_proveedor, fdo.host fdo_host, fdo.password fdo_password,fdo.puerto fdo_puerto, fdo.usuario fdo_usuario,fdo.activo fdo_activo, ")
					.append(" fdd.id_fuente_datos fdd_id_fuente_datos, fdd.proveedor fdd_proveedor, fdd.host fdd_host, fdd.password fdd_password,fdd.puerto fdd_puerto, fdd.usuario fdd_usuario,fdd.activo fdd_activo ")
					.append("from archivo ar ")
					.append("join fuente_datos fdo on fdo.id_fuente_datos = ar.id_fuente_datos_origen ")
					.append("join fuente_datos fdd on fdd.id_fuente_datos = ar.id_fuente_datos_destino ")
					.append("join cat_periodicidad per on per.id_periodicidad = ar.id_periodicidad ")
					.append("join securityUser su on su.id = ar.id_usuario_modificacion ")
					.append("where ar.activo = 1 order by ar.id_fuente_datos_origen ");

			Query query = entityManager.createNativeQuery(QUERY_OBTENER_ARCHIVOS.toString());

			logger.info("query obtener archivos:  " + QUERY_OBTENER_ARCHIVOS.toString());

			List<Object[]> temporal = query.getResultList();
			if (temporal != null && temporal.size() > 0) {
				logger.info("obtuvo resultado");
				obtenerArchivos = new ArrayList<ArchivoPAD>();
				for (Object[] objects : temporal) {
					logger.info("llego" + objects[0]);
					ArchivoPAD archivosPAD = new ArchivoPAD();
					FuenteDatosVO fuenteDatosOrigen = new FuenteDatosVO();
					FuenteDatosVO fuenteDatosDestino = new FuenteDatosVO();
					
					archivosPAD.setAcronimo(objects[0] != null ? (String) objects[0] : null);
					archivosPAD.setNombreArchivoOrigen(objects[1] != null ? (String) objects[1] : null);
					archivosPAD.setExtension(objects[2] != null ? (String) objects[2] : null);
					archivosPAD.setNombreArchivoDestino(objects[3] != null ? (String) objects[3] : null);
					archivosPAD.setDescripcion(objects[4] != null ? (String) objects[4] : null);
					archivosPAD.setProveedorOrigen(objects[5] != null ? (String) objects[5] : null);
					archivosPAD.setRutaOrigen(objects[6] != null ? (String) objects[6] : null);
					archivosPAD.setBorrarDelOrigen(objects[7] != null ? (Integer) objects[7] > 0 ? true : false : false);
					archivosPAD.setProveedorDestino(objects[8] != null ? (String) objects[8] : null);
					archivosPAD.setRutaDestino(objects[9] != null ? (String) objects[9] : null);
					archivosPAD.setPeriodicidad(objects[10] != null ? (String) objects[10] : null);
					archivosPAD.setHoraInicial(objects[11] != null ? (java.util.Date) objects[11] : null);
					archivosPAD.setHoraFinal(objects[12] != null ? (java.util.Date) objects[12] : null);
					archivosPAD.setUsuarioModificacion(objects[13] != null ? (String) objects[13] : null);
					archivosPAD.setFechaModificacion(objects[14] != null ? (java.util.Date) objects[14] : null);
					archivosPAD.setActivo(objects[15] != null ? (Integer)objects[15]: null);
					archivosPAD.setIdArchivo(objects[16] != null ? (BigInteger) objects[16]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosOrigen(objects[17] != null ? (BigInteger) objects[17]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosDestino(objects[18] != null ? (BigInteger) objects[18]  : BigInteger.ZERO);
					archivosPAD.setIdPeriodicidad(objects[19] != null ? (Integer) objects[19]  : 0);
					archivosPAD.setIdUsuarioModificacion(objects[20] != null ? (Integer) objects[20]  : 0);
					archivosPAD.setDiasDiferencia(objects[21] != null ? (Integer) objects[21]  : 0);
					archivosPAD.setReproceso(false);
					
					fuenteDatosOrigen.setIdFuenteDatos(objects[22] != null ? (BigInteger) objects[22]  : BigInteger.ZERO);
					fuenteDatosOrigen.setProveedor(objects[23] != null ? (String) objects[23] : null);
					fuenteDatosOrigen.setHost(objects[24] != null ? (String) objects[24] : null);
					fuenteDatosOrigen.setPassword(objects[25] != null ? (String) objects[25] : null);
					fuenteDatosOrigen.setPuerto(objects[26] != null ? (Integer) objects[26]  : 0);
					fuenteDatosOrigen.setUsuario(objects[27] != null ? (String) objects[27] : null);
					fuenteDatosOrigen.setActivo(objects[28] != null ? (Integer) objects[28]  : 0);
					
					fuenteDatosDestino.setIdFuenteDatos(objects[29] != null ? (BigInteger) objects[29]  : BigInteger.ZERO);
					fuenteDatosDestino.setProveedor(objects[30] != null ? (String) objects[30] : null);
					fuenteDatosDestino.setHost(objects[31] != null ? (String) objects[31] : null);
					fuenteDatosDestino.setPassword(objects[32] != null ? (String) objects[32] : null);
					fuenteDatosDestino.setPuerto(objects[33] != null ? (Integer) objects[33]  : 0);
					fuenteDatosDestino.setUsuario(objects[34] != null ? (String) objects[34] : null);
					fuenteDatosDestino.setActivo(objects[35] != null ? (Integer) objects[35]  : 0);

					archivosPAD.setFuenteDatosOrigen(fuenteDatosOrigen);
					archivosPAD.setFuenteDatosDestino(fuenteDatosDestino);
					
					logger.info(archivosPAD.toString());
					obtenerArchivos.add(archivosPAD);
				}
			 
				 
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerArchivos;

	}
	
	public List<ArchivoPAD> obtenerArchivosPADScheduller(Integer estatusArchivo,Date fecha) {
		List<ArchivoPAD> obtenerArchivos = null;
		
		logger.info ("--> fecha: " + fecha);
		
		try {
			StringBuilder QUERY_OBTENER_ARCHIVOS = new StringBuilder()
					.append("Select ar.acronimo,ar.nombre_archivo_origen,ar.extension,ar.nombre_archivo_destino, ")
					.append("ar.descripcion,fdo.proveedor as proveedorOrigen, ar.ruta_origen,ar.borrar_del_origen, ")
					.append("fdd.proveedor as proveedorDestino ,ar.ruta_destino,per.periodicidad, ")
					.append("ar.hora_inicial,ar.hora_final,su.userName,ar.fecha_modificacion,ar.activo, ar.id_Archivo,  ")
					.append("ar.id_fuente_datos_origen , ar.id_fuente_datos_destino,ar.id_periodicidad,su.id, ar.diasdiferencia  ")
					.append("from archivo ar ")
					.append("join fuente_datos fdo on fdo.id_fuente_datos = ar.id_fuente_datos_origen ")
					.append("join fuente_datos fdd on fdd.id_fuente_datos = ar.id_fuente_datos_destino ")
					.append("join cat_periodicidad per on per.id_periodicidad = ar.id_periodicidad ")
					.append("join securityUser su on su.id = ar.id_usuario_modificacion ")
					.append("where ar.activo = ? ")
					.append("and charindex(CONVERT(varchar(10), DATEPART (weekday , ? )),per.valor )>0 ")
					.append("and CONVERT (time,CAST(CAST(GETUTCDATE() AS DATETIMEOFFSET) AT TIME ZONE 'CENTRAL STANDARD TIME (MEXICO)' AS DATETIME))  ")
					.append("between hora_inicial and hora_final ; ");

			Query query = entityManager.createNativeQuery(QUERY_OBTENER_ARCHIVOS.toString())
					.setParameter(1, estatusArchivo)
					.setParameter(2, fecha, TemporalType.DATE);

			logger.info("query obtener archivos:  " + QUERY_OBTENER_ARCHIVOS.toString());

			List<Object[]> temporal = query.getResultList();
			if (temporal != null && temporal.size() > 0) {
				logger.info("obtuvo resultado");
				obtenerArchivos = new ArrayList<ArchivoPAD>();
				for (Object[] objects : temporal) {
					logger.debug("llego" + objects[1]);
					ArchivoPAD archivosPAD = new ArchivoPAD();
					archivosPAD.setAcronimo(objects[0] != null ? (String) objects[0] : null);
					archivosPAD.setNombreArchivoOrigen(objects[1] != null ? (String) objects[1] : null);
					archivosPAD.setExtension(objects[2] != null ? (String) objects[2] : null);
					archivosPAD.setNombreArchivoDestino(objects[3] != null ? (String) objects[3] : null);
					archivosPAD.setDescripcion(objects[4] != null ? (String) objects[4] : null);
					archivosPAD.setProveedorOrigen(objects[5] != null ? (String) objects[5] : null);
					archivosPAD.setRutaOrigen(objects[6] != null ? (String) objects[6] : null);
					archivosPAD.setBorrarDelOrigen(objects[7] != null ? (Integer) objects[7] > 0 ? true : false : false);
					archivosPAD.setProveedorDestino(objects[8] != null ? (String) objects[8] : null);
					archivosPAD.setRutaDestino(objects[9] != null ? (String) objects[9] : null);
					archivosPAD.setPeriodicidad(objects[10] != null ? (String) objects[10] : null);
					archivosPAD.setHoraInicial(objects[11] != null ? (java.util.Date) objects[11] : null);
					archivosPAD.setHoraFinal(objects[12] != null ? (java.util.Date) objects[12] : null);
					archivosPAD.setUsuarioModificacion(objects[13] != null ? (String) objects[13] : null);
					archivosPAD.setFechaModificacion(objects[14] != null ? (java.util.Date) objects[14] : null);
					archivosPAD.setActivo(objects[15] != null ? (Integer)objects[15]: null);
					archivosPAD.setIdArchivo(objects[16] != null ? (BigInteger) objects[16]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosOrigen(objects[17] != null ? (BigInteger) objects[17]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosDestino(objects[18] != null ? (BigInteger) objects[18]  : BigInteger.ZERO);
					archivosPAD.setIdPeriodicidad(objects[19] != null ? (Integer) objects[19]  : 0);
					archivosPAD.setIdUsuarioModificacion(objects[20] != null ? (Integer) objects[20]  : 0);
					archivosPAD.setDiasDiferencia(objects[21] != null ? (Integer) objects[21]  : 0);
					archivosPAD.setReproceso(false);
					logger.debug(archivosPAD.toString());
					obtenerArchivos.add(archivosPAD);
				}
				//TODO IEBISA BitacoraActividades
				bitacoraActividadesService.insertaBitacoraActividadDespues(12, "archivo",QUERY_OBTENER_ARCHIVOS.toString());
			 
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerArchivos;
	}

	
	/**
	 * Baja logica de archivos
	 */
	@Transactional
	public Boolean eliminarXId(Integer activo, BigInteger idArchivo) {

		String updateSql = "  update archivo set activo = " + activo +" where id_archivo = " + idArchivo; 
		Query query = entityManager.createNativeQuery(updateSql);
		query.executeUpdate();
		bitacoraActividadesService.insertaBitacoraActividadDespues(11, "archivo",updateSql);
		return true;
	}

	public ArchivoPAD obtenerArchivoPADActivoPorAcronimo(String acronimo) {
		return archivoJPA.findByAcronimoAndActivo(acronimo, 1);
	}

	@Override
	public List<ArchivoPAD> obtenerArchivosPADXFuenteDatos(BigInteger  id_fuente_datos) {
		List<ArchivoPAD> obtenerArchivos = null;

		try {
			StringBuilder QUERY_OBTENER_ARCHIVOS = new StringBuilder()

					.append("Select ar.acronimo,ar.nombre_archivo_origen,ar.extension,ar.nombre_archivo_destino, ")
					.append("ar.descripcion,fdo.proveedor as proveedorOrigen, ar.ruta_origen,ar.borrar_del_origen, ")
					.append("fdd.proveedor as proveedorDestino ,ar.ruta_destino,per.periodicidad, ")
					.append("ar.hora_inicial,ar.hora_final,su.userName,ar.fecha_modificacion,ar.activo, ar.id_Archivo,  ")
					.append("ar.id_fuente_datos_origen , ar.id_fuente_datos_destino,ar.id_periodicidad,su.id, ar.diasdiferencia,  ")
					.append(" fdo.id_fuente_datos fdo_id_fuente_datos, fdo.proveedor fdo_proveedor, fdo.host fdo_host, fdo.password fdo_password,fdo.puerto fdo_puerto, fdo.usuario fdo_usuario,fdo.activo fdo_activo, ")
					.append(" fdd.id_fuente_datos fdd_id_fuente_datos, fdd.proveedor fdd_proveedor, fdd.host fdd_host, fdd.password fdd_password,fdd.puerto fdd_puerto, fdd.usuario fdd_usuario,fdd.activo fdd_activo ")
					.append("from archivo ar ")
					.append("join fuente_datos fdo on fdo.id_fuente_datos = ar.id_fuente_datos_origen ")
					.append("join fuente_datos fdd on fdd.id_fuente_datos = ar.id_fuente_datos_destino ")
					.append("join cat_periodicidad per on per.id_periodicidad = ar.id_periodicidad ")
					.append("join securityUser su on su.id = ar.id_usuario_modificacion ")
					.append("where ar.activo = 1 and ar.id_fuente_datos_origen = ? order by ar.id_fuente_datos_origen ");

			Query query = entityManager.createNativeQuery(QUERY_OBTENER_ARCHIVOS.toString()).setParameter(1, id_fuente_datos);

			logger.debug("query obtener archivos:  " + QUERY_OBTENER_ARCHIVOS.toString());

			List<Object[]> temporal = query.getResultList();
			if (temporal != null && temporal.size() > 0) {
				logger.info("obtuvo resultado");
				obtenerArchivos = new ArrayList<ArchivoPAD>();
				for (Object[] objects : temporal) {
					logger.info("llego" + objects[0]);
					ArchivoPAD archivosPAD = new ArchivoPAD();
					FuenteDatosVO fuenteDatosOrigen = new FuenteDatosVO();
					FuenteDatosVO fuenteDatosDestino = new FuenteDatosVO();
					
					archivosPAD.setAcronimo(objects[0] != null ? (String) objects[0] : null);
					archivosPAD.setNombreArchivoOrigen(objects[1] != null ? (String) objects[1] : null);
					archivosPAD.setExtension(objects[2] != null ? (String) objects[2] : null);
					archivosPAD.setNombreArchivoDestino(objects[3] != null ? (String) objects[3] : null);
					archivosPAD.setDescripcion(objects[4] != null ? (String) objects[4] : null);
					archivosPAD.setProveedorOrigen(objects[5] != null ? (String) objects[5] : null);
					archivosPAD.setRutaOrigen(objects[6] != null ? (String) objects[6] : null);
					archivosPAD.setBorrarDelOrigen(objects[7] != null ? (Integer) objects[7] > 0 ? true : false : false);
					archivosPAD.setProveedorDestino(objects[8] != null ? (String) objects[8] : null);
					archivosPAD.setRutaDestino(objects[9] != null ? (String) objects[9] : null);
					archivosPAD.setPeriodicidad(objects[10] != null ? (String) objects[10] : null);
					archivosPAD.setHoraInicial(objects[11] != null ? (java.util.Date) objects[11] : null);
					archivosPAD.setHoraFinal(objects[12] != null ? (java.util.Date) objects[12] : null);
					archivosPAD.setUsuarioModificacion(objects[13] != null ? (String) objects[13] : null);
					archivosPAD.setFechaModificacion(objects[14] != null ? (java.util.Date) objects[14] : null);
					archivosPAD.setActivo(objects[15] != null ? (Integer)objects[15]: null);
					archivosPAD.setIdArchivo(objects[16] != null ? (BigInteger) objects[16]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosOrigen(objects[17] != null ? (BigInteger) objects[17]  : BigInteger.ZERO);
					archivosPAD.setIdFuenteDatosDestino(objects[18] != null ? (BigInteger) objects[18]  : BigInteger.ZERO);
					archivosPAD.setIdPeriodicidad(objects[19] != null ? (Integer) objects[19]  : 0);
					archivosPAD.setIdUsuarioModificacion(objects[20] != null ? (Integer) objects[20]  : 0);
					archivosPAD.setDiasDiferencia(objects[21] != null ? (Integer) objects[21]  : 0);
					archivosPAD.setReproceso(false);
					
					fuenteDatosOrigen.setIdFuenteDatos(objects[22] != null ? (BigInteger) objects[22]  : BigInteger.ZERO);
					fuenteDatosOrigen.setProveedor(objects[23] != null ? (String) objects[23] : null);
					fuenteDatosOrigen.setHost(objects[24] != null ? (String) objects[24] : null);
					fuenteDatosOrigen.setPassword(objects[25] != null ? (String) objects[25] : null);
					fuenteDatosOrigen.setPuerto(objects[26] != null ? (Integer) objects[26]  : 0);
					fuenteDatosOrigen.setUsuario(objects[27] != null ? (String) objects[27] : null);
					fuenteDatosOrigen.setActivo(objects[28] != null ? (Integer) objects[28]  : 0);
					
					fuenteDatosDestino.setIdFuenteDatos(objects[29] != null ? (BigInteger) objects[29]  : BigInteger.ZERO);
					fuenteDatosDestino.setProveedor(objects[30] != null ? (String) objects[30] : null);
					fuenteDatosDestino.setHost(objects[31] != null ? (String) objects[31] : null);
					fuenteDatosDestino.setPassword(objects[32] != null ? (String) objects[32] : null);
					fuenteDatosDestino.setPuerto(objects[33] != null ? (Integer) objects[33]  : 0);
					fuenteDatosDestino.setUsuario(objects[34] != null ? (String) objects[34] : null);
					fuenteDatosDestino.setActivo(objects[35] != null ? (Integer) objects[35]  : 0);

					archivosPAD.setFuenteDatosOrigen(fuenteDatosOrigen);
					archivosPAD.setFuenteDatosDestino(fuenteDatosDestino);
					
					logger.debug(archivosPAD.toString());
					obtenerArchivos.add(archivosPAD);
				}
				//TODO IEBISA BitacoraActividades
			//	bitacoraActividadesService.insertaBitacoraActividadDespues(12, "archivo", QUERY_OBTENER_ARCHIVOS.toString());
				 
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerArchivos;

	}

}
	
