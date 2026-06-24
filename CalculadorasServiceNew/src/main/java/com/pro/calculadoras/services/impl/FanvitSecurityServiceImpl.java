package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.FanvitSecurityService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.SpringContextUtilSecure;


@Service
public class FanvitSecurityServiceImpl implements FanvitSecurityService {

	private static final Logger LOGGER = LoggerFactory.getLogger("FanvitSecurityServiceImpl");
	
	@Autowired
	Util util;
	 
	@Override
	public void procesarFANVIT_SECURITY(ArchivoVO archivoVO, String nombreArchivo, String fecha, Integer claveArchivo, ArchivoService archivoService) throws SQLException, FileNotFoundException {

		String tabla = "", extension;
		int columnas = 0;
		String[][] arreglo = null;
		String[] cadena = null;

		LOGGER.info("**** Procesando " + nombreArchivo + " ****");

			tabla = archivoVO.getNombreTabla();
			columnas = archivoVO.getColumnasNum();

			extension = archivoVO.getExtension();
			String nombre = util.getHOME_LOCAL_SECURITY() + archivoVO.getStrFechaArchivo() + File.separator + (nombreArchivo);
			
			LOGGER.info("nombre: " + nombre + "|" + extension);
			LOGGER.info(nombre + " : " + extension);
			LOGGER.info("**** Finalizo : Descarga ****");
			LOGGER.info("**** Iniciando lectura de archivo " + nombre + " ****");
		 
			arreglo = archivoService.lecturaSecurityTXT(nombre, claveArchivo, "~", 0, columnas);
			
			cadena = crearInsertFANVIT_SECURITY(arreglo, tabla, columnas, nombreArchivo, claveArchivo, fecha);
			 
			insert(cadena, tabla, claveArchivo, nombreArchivo);
			
		
	}



	public String[] crearInsertFANVIT_SECURITY(String arreglo[][], String tabla, int columnas, String archivo,
			int claveArchivo, String fecha) throws FileNotFoundException {
		String aux = null;

		String cadenaInsertar = null;
		int col = columnas;

		String temporal[] = null;
		int y = 0;
		int x = 0;
		int renglones = 0;

		// LOGGER.info("areflo++>>"+arreglo.length);
		temporal = new String[arreglo.length];
		renglones = arreglo.length;
		// LOGGER.info("line-->"+lineaDeInicio);
		try {
			for (x = 0; x < renglones; x++) {
				cadenaInsertar = util.getINSERT() + tabla + " " + util.getVALUES() + "";

				for (y = 0; y < col; y++) {
					aux = arreglo[x][y];
					// LOGGER.info("arreglo-->"+x+","+y+"-->"+aux);

					if (aux == null || aux.equals("-") || aux.equals(" ") || aux.equals("''") || aux.equals("")) {
						aux = "''";
					} else {
						// aux = aux.trim();
						aux = "'" + aux + "'";
					}

					if (y < col - 1) {
						aux += ",";
					}
					cadenaInsertar = cadenaInsertar + " " + aux;
				}

				SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");

				SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
				Date fecha1 = null;

				try {
					fecha1 = sdf.parse(fecha);
				} catch (ParseException e) {
					e.printStackTrace();
				}

				cadenaInsertar += ",'" + sdf1.format(fecha1) + "', 3 );";

				temporal[x] = cadenaInsertar;
				LOGGER.trace(cadenaInsertar);
			}
		} catch (Exception e) {
			LOGGER.info( "Error en crearInsert ", e);
		}
		LOGGER.info("tam" + temporal.length);
		return temporal;
	}

	private Boolean insert(String[] cadena, String tabla, int cve_arch, String nombreArchivo) throws SQLException {
		
		Connection conn=null; 
		
		Boolean complete = null;
		Boolean resultado = true;

		Statement stmt;
		  DataSource ds = (DataSource) SpringContextUtilSecure.getApplicationContext().getBean("dataSourceCalc");
          conn = ds.getConnection();
			
		
		
		// LOGGER.info("Se procesaran " + cadena.length + " registros y
		// almacenaran en la tabla " + tabla);
		int i = 0;
		try {
			stmt = conn.createStatement(); 

			for (i = 1; i < cadena.length - 1; i++) {
				//LOGGER.info(cadena[i]);
				stmt.addBatch(cadena[i]);

				if (i % Constantes.tamciclos == 0 || i == cadena.length - 2) {
					
					stmt.executeBatch();
					LOGGER.info("Se procesaron " + i + " paquetes de registros del archivo " + nombreArchivo);
					stmt.clearBatch();
					resultado = true;
				}
				
				stmt.executeBatch();
			}

		} catch (SQLException e) {
			resultado = false;
			LOGGER.info("ErrorBatch: " + nombreArchivo + " en la tabla  " + tabla + " con la instruccion " + cadena[i], e);
		} finally {
			 try{
				 if(conn!=null){
			    	  conn.close();
			      } 
			 }
			 catch(Exception e){
				 LOGGER.error("", e);
			 } 
		}
		if (!resultado)
			complete = false;
		else
			complete = true;

		return complete;
	}

}
