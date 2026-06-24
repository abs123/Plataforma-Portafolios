package com.pro.calculadoras.services.impl;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.InsertarService;

@Service
public class InsertarServiceImpl implements InsertarService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(InsertarServiceImpl.class);
	private boolean resultado = true;
	

	public boolean addBatch(String cadena) {
		BaseDeDatos baseDatos= new BaseDeDatos(); 
		Connection dbConnection = baseDatos.getConnection();
		Statement msj = baseDatos.getStatement();
		if(msj==null)
			msj= baseDatos.getStatement();
		
		try {
			resultado = true;
			msj.addBatch(cadena);
		} catch (SQLException e) {
			resultado = false;
			LOGGER.warn("ErrorBatch: " + cadena, e);
		}
		return resultado;
	}

	public synchronized boolean insertarBatch(String tabla, int clave, String archnom) {
		BaseDeDatos baseDatos= new BaseDeDatos(); 
		Connection dbConnection = baseDatos.getConnection();
		Statement msj = baseDatos.getStatement();
		try {
			resultado=true;
			msj.executeBatch();//(cadena);
			msj.clearBatch();//Limpiar batch
			 if (!msj.getConnection().getAutoCommit()) {
			    msj.getConnection().commit();
			 }
		} catch (BatchUpdateException e) {
			resultado = false;
			LOGGER.warn("Error de datos : inserta tabla y archivo : " + tabla + " " + archnom, e);
	    }catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error de datos : inserta tabla y archivo : " + tabla + " " + archnom, e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn( "Error de datos : inserta tabla y archivo : " + tabla + " " + archnom, e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn( "Error de datos : inserta tabla y archivo : " + tabla + " " + archnom, e);					
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn("Error de datos : inserta tabla y archivo : " + tabla + " " + archnom, e);
			resultado = false;
		}finally{
			baseDatos.cerrarConexion();
		}
		return resultado;
	}
	

}
