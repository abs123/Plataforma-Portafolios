	package com.pro.calculadoras.services.impl;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.VectorAnaliticoPIPService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class VectorAnaliticoPIPServiceImpl implements VectorAnaliticoPIPService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(VectorAnaliticoPIPServiceImpl.class);
	
	@Autowired
	ArchivoService archivoService;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;
	
	Util util;

	@Override
	public void gestionaInsert(ArchivoVO archivo, String fecha) {
		Boolean resultado = null;
		String[][] datosXLS = null;
		String 	nombre = util.getHOME_LOCAL() + fecha + File.separator + archivo.getArchivoPadre().replace(util.getAAAAMMDD(), fecha) + File.separator +  (archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha));
		
		datosXLS = archivoService.lecturaXLS_CeldasFondo(nombre, 3, archivo.getColumnasNum(), 0);
		if(datosXLS != null)
			resultado = insertaTabla(datosXLS, archivo.getNombreTabla(), archivo.getColumnasNum(), archivo.getClaveArchivo(), archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), fecha);
		
		if(resultado)
			cestadoTransfer.actualizaTopEstadoTransfer(archivo.getClaveArchivo(), fecha, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_CARGAEXITOSA);
		else{
			archivoService.borraInfoActual(fecha, archivo.getNombreTabla(), null);
			cestadoTransfer.actualizaTopEstadoTransfer(archivo.getClaveArchivo(), fecha, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
		}	
	}

	@Override
	public boolean insertaTabla(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha){
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		String arreglo[][];
		arreglo = array;
		int pos = 0;
		boolean resultado = false;
				
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");	
		
		/*
		Fecha_archivo date 
		Tv varchar(4)
	 	Emisora varchar(32)
	 	Serie varchar(32)
	 	Precio_limpio numeric(18,6)
	 	Precio_sucio numeric(18,6)
	 	Intereses_acumulados numeric(18,6)
	 	Cupon_actual numeric(18,6)
	 	Sobretasa numeric(18,6)	
		*/
		try {
			String insertTableSQL = "INSERT INTO "+ tabla + " (Fecha_archivo, Tv, Emisora, Serie, Precio_limpio, "
				+ "Precio_sucio, Intereses_acumulados, Cupon_actual, Sobretasa)"
				+ " VALUES "
				+ "(?,?,?,?,?,?,?,?,?)";	      
			dbConnection = baseDatos.getConnection();
		
			if(arreglo.length > 0 ){
				preparedStatement = dbConnection.prepareStatement(insertTableSQL);
				
				for (int x = pos; x < arreglo.length -1 ; x++) {				
					if(arreglo[x][0] != null && !arreglo[x][0].isEmpty()){
						preparedStatement.setDate(1, arreglo[x][0] != "" && arreglo[x][0] != null  ? new java.sql.Date(formatter.parse(arreglo[x][0]).getTime()):null); //Fecha_archivo
						preparedStatement.setString(2, (arreglo[x][1]).trim()); //Tv						
						preparedStatement.setString(3, (arreglo[x][2]).trim()); //Emisora
						preparedStatement.setString(4, (arreglo[x][3]).trim()); //Serie
						preparedStatement.setDouble(5, arreglo[x][4] != "" && arreglo[x][4] != null  ? Double.parseDouble(util.quitarComas(arreglo[x][4])):null);	//Precio_limpio
						preparedStatement.setDouble(6, arreglo[x][4] != "" && arreglo[x][5] != null  ? Double.parseDouble(util.quitarComas(arreglo[x][5])):null);	//Precio_sucio
						preparedStatement.setDouble(7, arreglo[x][4] != "" && arreglo[x][6] != null  ? Double.parseDouble(util.quitarComas(arreglo[x][6])):null);	//Intereses_acumulados
						preparedStatement.setDouble(8, arreglo[x][4] != "" && arreglo[x][7] != null  ? Double.parseDouble(util.quitarComas(arreglo[x][7])):null);	//Cupon_actual
						preparedStatement.setDouble(9, arreglo[x][4] != "" && arreglo[x][8] != null  ? Double.parseDouble(util.quitarComas(arreglo[x][8])):null);	//Sobretasa
						
						preparedStatement.addBatch();
					}				
				}
	
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
				resultado = true;
			}
			
		}catch (SQLException e) {
			LOGGER.warn( "Error : insertaTablaVectorAnalitico_PIP", e);			
			resultado = false;
		}catch (ParseException e) {
			LOGGER.warn( "Error : insertaTablaVectorAnalitico_PIP", e);			
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();			
		}
		if(resultado)
			LOGGER.info("SE cargaron correctamente los datos del archivo " + archnomreal + " en la tabla " + tabla);			
		return resultado;
	}

}
