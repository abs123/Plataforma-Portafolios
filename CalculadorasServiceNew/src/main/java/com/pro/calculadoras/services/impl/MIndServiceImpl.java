package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.MIndService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class MIndServiceImpl implements MIndService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(MIndServiceImpl.class);

	@Autowired
	ArchivoService archivoService;	
	
	@Autowired
	Util util;
	
	@Autowired
	ArchivoService controlservice;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;

	public void gestionaInsert(String nombre, String tabla, int columnas, String fecha, int ct_arch_cve,
			String extension) {
		// TODO Auto-generated method stub
		String nombrelocal = "";
		boolean resultado = true;
		String nombreCorto =nombre.replace(util.getAAAAMMDD(), fecha);
		try {
			nombrelocal = util.getHOME_LOCAL() + fecha + File.separator	+ nombreCorto + File.separator+ nombreCorto +"." + extension;
			resultado = insertaTablaPS(nombrelocal,tabla, columnas, ct_arch_cve,nombreCorto,fecha);
		} catch (Exception e) {
			LOGGER.warn( "Error : insertarDividendos", e);
			resultado = false;
		}
		if(resultado == true){cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, nombreCorto, Constantes.EDOTRAN_CARGAEXITOSA);
			
		}else{cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, nombreCorto, Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
		}
//		controlservice.getClose();
	}

	public boolean insertaTablaPS(String nombrearchLoc, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) throws FileNotFoundException {
		// TODO Auto-generated method stub
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		boolean resultado = true;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyyMMdd");	
		final int batchSize = Constantes.tamciclos;
		int count = 0;

		try {			
		String insertTableSQL = "INSERT INTO Matrices (Fecha_archivo, Tv, Emisora , Serie, Isin, "
				+ "Precio_teorico, Precio_vector, Fecha_escenario, Escenario , Valor ,  Instrumento, Clase_activo )  VALUES "
				+ "(?,?,?,?,?,?,?,?,?,?,?,?)";	      
		dbConnection = baseDatos.getConnection();
		preparedStatement = dbConnection.prepareStatement(insertTableSQL);
		inputStream = new FileInputStream(nombrearchLoc);
	    sc = new Scanner(inputStream, "UTF-8");
	     do {
	    	line = sc.nextLine();
	    	tmp = line.split("\t");
	    	if(count==0){
	    		LOGGER.trace("Primer registro : " + line );
	    	}
			dateArchivo = formatter2.parse(tmp[1]);	
			preparedStatement.setDate(1,new java.sql.Date(dateArchivo.getTime())); //  Fecha_archivo date
			preparedStatement.setString(2,tmp[2]); // Tv varchar(255),
			preparedStatement.setString(3,tmp[3]); // Emisora varchar(255),
			preparedStatement.setString(4, tmp[4]); // Serie varchar(255),
			preparedStatement.setString(5,tmp[5]); // Isin varchar(255),	
			preparedStatement.setBigDecimal(6,tmp[6] != "" ? new BigDecimal(tmp[6]):null); // Precio_teorico decimal(38,6),				
			preparedStatement.setBigDecimal(7,tmp[7] != "" ? new BigDecimal(tmp[7]):null); // Precio_vector decimal(38,6),
			dateArchivo = formatter2.parse(tmp[8]);	
			preparedStatement.setDate(8,new java.sql.Date(dateArchivo.getTime())); // Fecha_escenario date,
			preparedStatement.setInt(9,tmp[9] != "" ? Integer.parseInt(tmp[9]):null); // Escenario int,
			preparedStatement.setBigDecimal(10,tmp[10] != "" ? new BigDecimal(tmp[10]):null); // Valor decimal(38,6),
			//preparedStatement.setString(11,tmp[11]); // Instrumento varchar(255),
			preparedStatement.setString(11,tmp[2] + "_" + tmp[3] + "_" + tmp[4]);
			preparedStatement.setString(12,Constantes.CLAE_ACTIVO_M_IND); // Clase_activo varchar(255)
			preparedStatement.addBatch();
			if (++count % batchSize == 0) {
				 preparedStatement.executeBatch();
				 preparedStatement.clearBatch();
//				 LOGGER.info("MIndService executeBatch  " + new Date() );
				 count = 0;
			 }
		}while (sc.hasNextLine());
	    if(count==0){
	    	LOGGER.info("Ultimo registro : " + line );
    	}
		preparedStatement.executeBatch();
		preparedStatement.clearBatch();
		} catch (ParseException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn( "Error : insertaTablaPS", e);
			resultado = false;
		}finally {
		    if (inputStream != null) {
		        try {
					inputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    }
		    if (sc != null) {
		        sc.close();
		    }
		    baseDatos.cerrarConexion();
		}
		return resultado;
	}
}
