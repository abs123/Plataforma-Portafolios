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
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.DuracionSobretasasService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class DuracionSobretasasServiceImpl implements DuracionSobretasasService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DuracionSobretasasServiceImpl.class);
	
	@Autowired
	Util util;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;
	

	@Override
	public void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) {
		String nombrelocal = "";
		boolean resultado = true;
		try {
			nombrelocal = util.getHOME_LOCAL() + archivoVO.getStrFechaArchivo() + File.separator	+ archivoVO.getNombreArchivo();
			resultado = insertaTablaPS(nombrelocal, archivoVO.getClaveArchivo(),archivoVO.getNombreArchivo(),archivoVO.getStrFechaArchivo());
		} catch (Exception e) {
			LOGGER.warn( "Error : gestionaInsert", e);		
			resultado = false;
		}finally{
			
		}
		if(resultado == true){
			cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
		}else{
			archivoService.borraInfoActual(archivoVO.getStrFechaArchivo(), archivoVO.getNombreTabla(), null);
			cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(), Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
		}

	}

	public boolean insertaTablaPS(String nombrearchLoc,  int ct_arch_cve, String archnomreal,
			String fecha) throws FileNotFoundException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		int pos = 1;
		boolean resultado = true;
		Date date=null;
		int x = 0;
		BigDecimal duracionRef = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		Util util = new Util();
		int linea=0;
		try {
			 date = formatter.parse(fecha);	
		String insertTableSQL = "INSERT INTO CaracteristicasFijos (Instrumento, Rendimiento, Sobretasa, Duracion,Referencia,Duracion_ref,Fecha_archivo) VALUES"
				+ "(?,?,?,?,?,?,?)";	      
		dbConnection = baseDatos.getConnection();
		preparedStatement = dbConnection.prepareStatement(insertTableSQL);
		inputStream = new FileInputStream(nombrearchLoc);
	    sc = new Scanner(inputStream, "UTF-8");
	    line = sc.nextLine();//pos = 1
	     do {
	    	line = sc.nextLine();
	    	tmp = line.split(",");
			//for ( x = pos; x < arreglo.length; x++) {
				preparedStatement.setString(1, tmp[0]); //Instrumento, varchar(100)
				preparedStatement.setBigDecimal(2,  util.isNumericDecimal(tmp[1]) ? new BigDecimal(tmp[1]) :  null ); //Rendimiento, decimal
				preparedStatement.setBigDecimal(3,  util.isNumericDecimal(tmp[2]) ? new BigDecimal(tmp[2]) :  null); //Sobretasa, decimal
				preparedStatement.setBigDecimal(4,util.isNumericDecimal(tmp[3]) ? new BigDecimal(tmp[3]) :  null); //Duracion, decimal(12,6)
				preparedStatement.setString(5,  tmp[4]); //Referencia, varchar(100),>				
				//preparedStatement.setBigDecimal(6, util.isNumericDecimal(tmp[5]) ? new BigDecimal(tmp[5]) :  null); //Duracion_ref, decimal(18,6),>
				if(tmp.length == 6){
					  duracionRef = util.isNumericDecimal(tmp[5])  ? new BigDecimal( tmp[5]): null;
				}else{
					duracionRef = null;
				}
					
				preparedStatement.setBigDecimal(6, duracionRef); //Duracion_ref, decimal(18,6),>

				preparedStatement.setDate(7,new java.sql.Date(date.getTime())); //Fecha_archivo, varchar(100),>)
				preparedStatement.addBatch();
				++linea;
		}while (sc.hasNextLine());

		preparedStatement.executeBatch();
		preparedStatement.clearBatch();
		} catch (ParseException e) {
			LOGGER.warn("Error : insertaTablaPS linea : " + linea, e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn( "Error : insertaTablaPS linea : " + linea, e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaPS linea : " + linea, e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.error( "Error : insertaTablaPS linea : " + linea, e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.error( "Error : insertaTablaPS linea : " + linea, e);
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
