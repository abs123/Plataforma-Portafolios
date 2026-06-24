package com.pro.calculadoras.services.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.dao.EstadoTransferDAO;
import com.pro.calculadoras.dao.EstadoTransferJPA;
import com.pro.calculadoras.model.Archivo;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.model.EstadoTransfer;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.vo.EstadoTransferVO;

@Service
public class EstadoTransferServiceImpl implements EstadoTransferService{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(EstadoTransferServiceImpl.class);

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;

	@Autowired
	private EstadoTransferJPA estadoTransferJPA;

	@Autowired
	private EstadoTransferDAO estadoTransferDAO;
	
	@Override
	@Transactional
	public void insertarEstadoTransfer(ArchivoVO archivoVO, Integer claveEstado) {
		LOGGER.info("idArchivo " + archivoVO.getClaveArchivo() + " entra a insertar en ct_estado_transfer con cveEstado " + claveEstado + " fechaArchivo " + archivoVO.getDateFechaArchivo() + " nombreArchcivo " +  archivoVO.getNombreArchivo());
		EstadoTransferVO estadoTransferVO = new EstadoTransferVO();

		estadoTransferVO.setClaveArchivo(archivoVO.getClaveArchivo());
		estadoTransferVO.setClaveEstado(claveEstado);
		estadoTransferVO.setFechaArchivo(archivoVO.getDateFechaArchivo());
		estadoTransferVO.setFechaEstado(new Date());
		estadoTransferVO.setNombreArchivo(archivoVO.getNombreArchivo());

		this.insertarEstadoTransfer(estadoTransferVO);

		return;
	}

	@Override
	@Transactional
	public Integer insertarEstadoTransfer(EstadoTransferVO estadoTransferVO) {
		LOGGER.info("---> Insertando ct_estado_transfer final cveAarchivo:[ " +  estadoTransferVO.getClaveArchivo()+ "] cveEstado[" +  estadoTransferVO.getClaveEstado() + "] fechaArchivo[ " +  estadoTransferVO.getFechaArchivo() + "]nomArchivo[ " +  estadoTransferVO.getNombreArchivo());
		EstadoTransfer estadoTransfer = new EstadoTransfer();

		Archivo archivo = new Archivo(estadoTransferVO.getClaveArchivo());

		estadoTransfer.setProcesoArchivo(archivo);
		estadoTransfer.setClaveEstado(estadoTransferVO.getClaveEstado());
		estadoTransfer.setFechaArchivo(estadoTransferVO.getFechaArchivo());
		estadoTransfer.setFechaEstado(new Date());
		estadoTransfer.setNombreArchivo(estadoTransferVO.getNombreArchivo());

		estadoTransferJPA.save(estadoTransfer);

		return estadoTransfer.getIdEstadoTransfer()!= null? estadoTransfer.getIdEstadoTransfer().intValue() : 0;
	}

	@Override
	@Transactional
	public void actualizarEstadoTransfer(EstadoTransfer estadoTransfer, Integer claveEstado) {

		estadoTransfer.setClaveEstado(claveEstado);
		LOGGER.info(estadoTransfer.getClaveEstado().toString());
		LOGGER.info(estadoTransfer.getNombreArchivo());
		LOGGER.info("==============================>");
		entityManager.persist(estadoTransfer);

		return;
	}


	@Override
	public boolean actualizaTopEstadoTransfer(int ct_arch_cve, String fechaArchivo, String nombreArchivo, int estado) {
		LOGGER.info("idArchivo " + ct_arch_cve + " entra actualizar estado en tabla de ct_estado_transfer" );
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement stmt = null;
		Connection con = null;
		boolean resultado = false;
		int total=0;
		String validaNulo = "";

		if(nombreArchivo != null)
			validaNulo = " and ct_arch_nom_real = '" +  nombreArchivo + "' ";				

		String query = "update ct_estado_transfer set ct_catedo_cve = " + estado 
				+ " from ct_estado_transfer et, "
				+ " (select top 1 * from ct_estado_transfer where ct_arch_cve = " + ct_arch_cve
				+ " and CONVERT(varchar(10), ct_arch_fecha, 112)  = '" + fechaArchivo + "'"
				+ validaNulo
				+ " order by ct_edotran_fecha desc) tablaAux"
				+ " where et.ct_edotran_cve = tablaAux.ct_edotran_cve" ;				
		LOGGER.info("---"+query);
		
		try {
			con = baseDatos.getConnection();
			stmt = con.createStatement();
			total = stmt.executeUpdate(query);
			if(total > 0){
				resultado = true;
			}
		} catch (SQLException e ) {
			LOGGER.warn("Error en actualizaTopEstadoTransfer", e);
		}finally{
			baseDatos.cerrarConexion();
		}
		return resultado;	
	}

	@Override
	public synchronized boolean existeArchivoCargadoExitosamente(int ct_arch_cve, String fecha, String txtBursatilidad) throws  BusinessException {
		LOGGER.info("idArchivo " + ct_arch_cve + " entra a consultar si existe cargado exitosamente");
		boolean resultado =  false; 

		try {
			resultado= estadoTransferDAO.existeArchivoProcesando(ct_arch_cve, fecha);
			
		} catch (BusinessException e) {
			LOGGER.error("Error al consultar archivo cargado exitosamente clave; " + ct_arch_cve + "", e);
			throw new BusinessException(null, 5, "Error al consultar archivo cargado exitosamente clave; " + ct_arch_cve);
		}
		return resultado;
	}

	@Override
	public boolean existeArchivoProcesando(int ct_arch_cve, String fecha) throws  BusinessException{
		boolean resultado = false;
		Integer valorRes = 0;
		String nombrettabla = null;
		Date fechaRespuesta = null;
		Date fechaSalida = null;
		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		Statement msj;

		ResultSet res;
		StringBuffer sql = new StringBuffer();
		
		sql.append(" SELECT  c.ct_catedo_cve,c.ct_edotran_fecha , a.nombrettabla ");
		sql.append(" FROM ct_estado_transfer c, ct_archivos a WHERE c.ct_arch_cve =  a.ct_arch_cve ");
		sql.append(" AND c.ct_arch_cve = " + ct_arch_cve );
		sql.append(" AND CONVERT(varchar(10), c.ct_arch_fecha, 112)  = " + fecha );
		sql.append(" AND c.ct_catedo_cve  in ( " + Constantes.EDOTRAN_CARGAEXITOSA + "," + Constantes.EDOTRAN_EN_PROCESO + ")");
		sql.append(" ORDER BY c.ct_edotran_fecha DESC ");


		
		try {
			msj = dbConnection.createStatement();
			res = msj.executeQuery(sql.toString());
			if (res != null )
				while (res.next()) {
					valorRes = res.getInt(1);
					fechaRespuesta =  res.getTimestamp(2);
					nombrettabla =  res.getString(3);
					Calendar calendar = Calendar.getInstance();
					calendar.setTime(fechaRespuesta); 
					calendar.add(Calendar.MINUTE, nombrettabla != null && nombrettabla.contentEquals(Constantes.TABLA_MATRICES)? 30:5  ); 
					fechaSalida = calendar.getTime(); 

				}
			if( valorRes != null && valorRes.equals(Constantes.EDOTRAN_EN_PROCESO) && fechaSalida.after(new Date())) {
				
				resultado = true;

				throw new BusinessException(null, 16,"El archivo " + ct_arch_cve + " ya esta en proceso ");
			}

		} catch (SQLException ex) {
			LOGGER.error("Error ejecutando existeArchivoProcesando ", ex);
			throw new BusinessException(null,5,"El archivo " + ct_arch_cve + " Error ejecutando existeArchivoProcesando ");
		} catch (BusinessException e) {
			throw new BusinessException(null, e.getCodigo(),e.getDescripcion());
		}finally{
			baseDatos.cerrarConexion();
		}
		if(valorRes == Constantes.EDOTRAN_CARGAEXITOSA )
			LOGGER.info("El archivo clave  = " + ct_arch_cve + " con fecha " + fecha + " se encuentra en EDOTRAN_CARGAEXITOSA = " + valorRes);
		else if (valorRes == Constantes.EDOTRAN_EN_PROCESO )
			LOGGER.info("El archivo clave  = " + ct_arch_cve + " con fecha " + fecha + " se encuentra en EDOTRAN_EN_PROCESO = " + valorRes);

		return resultado;
	}
	
	
	@Override
	public synchronized boolean existeArchivoCargadoParcialmente(int ct_arch_cve, String fecha) throws  BusinessException {
		LOGGER.info("idArchivo " + ct_arch_cve + " entra a consultar si existe cargado parcialmente con fecha " + fecha );
		boolean resultado =  false; 

		try {
			resultado= estadoTransferDAO.existeArchivoParcialmente(ct_arch_cve, fecha);
			
		} catch (BusinessException e) {
			LOGGER.error("Error al consultar archivo parcialmente  " + ct_arch_cve + "", e);
			throw new BusinessException(null, 5, "Error al consultar archivo cargado parcialmente clave; " + ct_arch_cve);
		}
		return resultado;
	}
	
	
	
}
