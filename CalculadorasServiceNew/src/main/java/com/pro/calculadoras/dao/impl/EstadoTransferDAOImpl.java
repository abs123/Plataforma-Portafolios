/**
 * 
 */
package com.pro.calculadoras.dao.impl;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.impl.BusinessException;
import com.pro.calculadoras.dao.ArchivoJPA;
import com.pro.calculadoras.dao.EstadoTransferDAO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.model.EstadoTransfer;
import com.pro.calculadoras.utils.Constantes;


@Repository
public class EstadoTransferDAOImpl implements EstadoTransferDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(EstadoTransferDAOImpl.class);
	
	
	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;
	
	@Autowired
	ArchivoJPA archivoJPA;
	
	
	
	
	@Override
	public List<EstadoTransfer> obtenerEstadosPorFechaArchivo(Date fechaArchivo) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		Connection dbConnection = null;
		Statement msjs = dataBase.getStatement();
		ResultSet result;
		List<EstadoTransfer> estadosResult = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		try {
			dbConnection = dataBase.getConnection();
			msjs = dataBase.getStatement();
			
			sb.append("SELECT ct.ct_edotran_cve, ct.ct_arch_cve as Proceso");
			sb.append(", ct.ct_arch_nom_real as \"Nombre Proceso\"");
			sb.append(", ct.ct_catedo_cve as Estatus");
			sb.append(", ct.ct_edotran_fecha as \"Fecha Ejecucion\"");
			sb.append(" FROM ct_estado_transfer ct");
			sb.append(" WHERE ct.ct_edotran_cve = ");			
			sb.append(" ( SELECT MAX(edo.ct_edotran_cve) FROM ct_estado_transfer edo ");
			sb.append(" WHERE edo.ct_arch_cve = ct.ct_arch_cve and edo.ct_arch_fecha = '" + sdf.format(fechaArchivo) + "')");
			sb.append(" AND ct.ct_arch_cve in ");
			sb.append(" (SELECT c.ct_arch_cve FROM ct_archivos c  WHERE c.activoWar = 1  AND c.cve_padre = c.ct_arch_cve )");
			sb.append(" ORDER BY ct.ct_arch_cve ASC");	
			
			result = msjs.executeQuery(sb.toString());
			
			if(result != null){	
				estadosResult = new ArrayList<EstadoTransfer>();
				while (result.next()) {
					EstadoTransfer estTemp = new EstadoTransfer();
					
					estTemp.setIdEstadoTransfer(result.getInt(1));					
					estTemp.setNombreArchivo(result.getString(3));
					estTemp.setClaveEstado(result.getInt(4));
					estTemp.setFechaEstado(result.getDate(5));
					estTemp.setFechaArchivo(fechaArchivo);
					estadosResult.add(estTemp);
					estTemp = null;
				}
				
			}
			
		}catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
		}
		
		return estadosResult;
	}
	
	public boolean existeArchivoProcesando(int ct_arch_cve, String fecha) throws  BusinessException{
		int n = 1;
		boolean resultado = false;
		Integer valorRes = 0;
		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		Statement msj;

		ResultSet res;
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT TOP 1 ct_catedo_cve FROM ct_estado_transfer WHERE ct_arch_cve = " + ct_arch_cve );
		sql.append(" AND CONVERT(varchar(10), ct_arch_fecha, 112)  = " + fecha );
		//sql.append(" AND ct_catedo_cve  in ( " + Constantes.EDOTRAN_CARGAEXITOSA + "," + Constantes.EDOTRAN_EN_PROCESO + ")");
		sql.append(" ORDER BY ct_edotran_fecha DESC ");

		try {
			msj = dbConnection.createStatement();
			res = msj.executeQuery(sql.toString());
				while (res.next()) {
					valorRes = res.getInt(n);
				}
			if(valorRes == Constantes.EDOTRAN_CARGAEXITOSA || valorRes == Constantes.EDOTRAN_EN_PROCESO) {
				resultado = true;
				LOGGER.info("El archivo clave  = " + ct_arch_cve + " con fecha " + fecha + " se encuentra en " + (valorRes == Constantes.EDOTRAN_CARGAEXITOSA ? "EDOTRAN_CARGAEXITOSA" : "EDOTRAN_EN_PROCESO") + " = " + valorRes);
			}
		} catch (SQLException ex) {
			LOGGER.error("Error ejecutando existeArchivoProcesando ", ex);
			throw new BusinessException(null,5,"El archivo " + ct_arch_cve + " Error ejecutando existeArchivoProcesando ");
		}finally{
			baseDatos.cerrarConexion();
		}
		return resultado;
	}
	
	
	
	
	
	
	public boolean existeArchivoParcialmente(int ct_arch_cve, String fecha) throws  BusinessException{
		int n = 1;
		boolean resultado = false;
		Integer valorRes = 0;
		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		Statement msj;

		ResultSet res;
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT TOP 1 ct_catedo_cve FROM ct_estado_transfer WHERE ct_arch_cve = " + ct_arch_cve );
		sql.append(" AND CONVERT(varchar(10), ct_arch_fecha, 112)  = " + fecha );
		//sql.append(" AND ct_catedo_cve  in ( " + Constantes.EDOTRAN_CARGAEXITOSA + "," + Constantes.EDOTRAN_EN_PROCESO + ")");
		sql.append(" ORDER BY ct_edotran_fecha DESC ");

		try {
			msj = dbConnection.createStatement();
			res = msj.executeQuery(sql.toString());
				while (res.next()) {
					valorRes = res.getInt(n);
				}
			if(valorRes == Constantes.EDOTRAN_FINALIZA_INCOMPLETO) {
				resultado = true;
				LOGGER.info("El archivo clave  = " + ct_arch_cve + " con fecha " + fecha + "  se encuentra cargado con estatus " + " = " + valorRes);
			}
		} catch (SQLException ex) {
			LOGGER.error("Error ejecutando existeArchivoProcesando ", ex);
			throw new BusinessException(null,5,"El archivo " + ct_arch_cve + " Error ejecutando existeArchivoProcesando ");
		}finally{
			baseDatos.cerrarConexion();
		}
		return resultado;
	}
	
	
	
	
}
