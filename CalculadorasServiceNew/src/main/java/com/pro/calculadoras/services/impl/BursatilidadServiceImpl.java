package com.pro.calculadoras.services.impl;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.BursatilidadService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;


@Service 
public class BursatilidadServiceImpl implements BursatilidadService {

	private final static Logger LOGGER = LoggerFactory.getLogger(BursatilidadServiceImpl.class);

	@Autowired
	private EstadoTransferService cestadoTransfer;	
	
	@Autowired
	private Util util;
	
	
	@Override
	public void gestionaInsert(ArchivoVO proceso, ArchivoService archivoService) {
		Boolean resultado = false;
		String nombreLocal = null;
		File dirLocal = null;
		String[][] arreglo = null;
		
		if(proceso != null && proceso.getActivoDef()){
			nombreLocal = util.getHOME_LOCAL() + proceso.getStrFechaArchivo()  + File.separator + (proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()));
			LOGGER.info("idArchivo "+ proceso.getClaveArchivo()+ " valida que exista la ruta local "+ nombreLocal);
			dirLocal = new File(nombreLocal);
			if (!dirLocal.exists()){
				resultado = false;	
				LOGGER.info("No se pudo encontrar el archivo en ruta local: " + nombreLocal);
			}	
			else{

				resultado = insertaTablaBursatilidad(archivoService.lecturaCSV(nombreLocal, proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getColumnasNum()), proceso.getNombreTabla(), proceso.getColumnasNum(), 1
						, proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getStrFechaArchivo());				
			}
			if(resultado) {
				cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()), Constantes.EDOTRAN_CARGAEXITOSA);	
			}
			else {
				cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()), Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
			}
			if(!resultado) {
				throw new BusinessException (proceso, 160,"No se pudo encontrar el archivo en ruta local");
			}
		}	
		
	}
	
	private boolean insertaTablaBursatilidad(String[][] array, String tabla, int columnas, int rowInicio, int ct_arch_cve, String archnomreal,
			String fecha) {
		
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		
		boolean resultado = false;
		String tipo = "";
		String arreglo[][];
		arreglo = array;
		int pos = 0;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd/MM/yyyy");	
		
		try {
		
			dateArchivo = formatter.parse(fecha);	
			String insertTableSQL = "INSERT INTO Bursatilidad (Numero, Emisora, Serie, Importe, Numero_operaciones,"
					+ " Importe_representativo, Mes_1, Mes_2, Mes_3, Tipo, Fecha_archivo) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();
			
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = rowInicio; x < arreglo.length; x++) {
				if(arreglo[x][0] != null && !util.isNumericDecimal(arreglo[x][0])){
					tipo = arreglo[x][0];
					//tipo = arreglo[x][0].substring(arreglo[x][0].indexOf("BURSATILIDAD ") + 13,arreglo[x][0].length());	
					preparedStatement.setString(1, arreglo[x][0]) ;//Numero
					preparedStatement.setString(2, arreglo[x][1]); //   Emisora 
					preparedStatement.setString(3, arreglo[x][2]); //   Serie 
					
					preparedStatement.setString(4, arreglo[x][3]); // importe
					preparedStatement.setInt(5,util.isNumericDecimal(arreglo[x][4]) ? (int)Float.parseFloat(arreglo[x][4]):null);  //Numero_operaciones
					preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal(arreglo[x][5]):null);  //Importe_representativo
					
					preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):null); 	//Mes_1
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); 	//Mes_2
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); 	//Mes_3
					
					preparedStatement.setString(10, tipo); //tipo	
					preparedStatement.setDate(11,new java.sql.Date(formatter.parse(fecha).getTime())); //Fecha_archivo

					preparedStatement.addBatch();
					
					preparedStatement.executeBatch();
					preparedStatement.clearBatch();
					
				}else{
					
					if(arreglo[x][0] != null && util.isNumericDecimal(arreglo[x][0])){
						preparedStatement.setInt(1,util.isNumericDecimal(arreglo[x][0]) ? (int)Float.parseFloat(arreglo[x][0]):null); //Numero
						preparedStatement.setString(2, arreglo[x][1]); //   Emisora 
						preparedStatement.setString(3, arreglo[x][2]); //   Serie 
						
						preparedStatement.setString(4, arreglo[x][3]); // importe
						preparedStatement.setInt(5,util.isNumericDecimal(arreglo[x][4]) ? (int)Float.parseFloat(arreglo[x][4]):null);  //Numero_operaciones
						preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal(arreglo[x][5]):null);  //Importe_representativo
						
						preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):null); 	//Mes_1
						preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); 	//Mes_2
						preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); 	//Mes_3
						
						preparedStatement.setString(10, tipo); //tipo	
						preparedStatement.setDate(11,new java.sql.Date(formatter.parse(fecha).getTime())); //Fecha_archivo

						preparedStatement.addBatch();
						
						preparedStatement.executeBatch();
						preparedStatement.clearBatch();
					}	
				}								
			}		
			resultado = true;
			
		} catch (ParseException e) {
			LOGGER.error("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.error("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.error("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}	
}
