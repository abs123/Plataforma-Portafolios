package com.pro.calculadoras.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/*
 * Clase de  conexion a una bd
 * version 1.0
 * author MSF
 */

@Component
public class BaseDeDatos {
	private final static Logger LOGGER = LoggerFactory.getLogger(BaseDeDatos.class);

	private  Connection connection;

	public  BaseDeDatos() {
		this.conectar();
	}

	
	public void  conectar() {
		String conexionURL = null;
		try {
			LOGGER.debug(" se obtiene conexion ");
			Context initContext = new InitialContext();
			org.apache.tomcat.jdbc.pool.DataSource envContext = (org.apache.tomcat.jdbc.pool.DataSource)initContext.lookup("java:comp/env/jdbc/PAPCalculadoras");
			conexionURL = envContext.getPoolProperties().getUrl() + ";user="+envContext.getPoolProperties().getUsername()+";password="+envContext.getPoolProperties().getPassword();
			
			try {
				Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
				connection = DriverManager.getConnection(conexionURL);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (SQLException | NamingException e) {
			LOGGER.error("Error de desconexion : CloseConn", e);
			e.printStackTrace();
		}
	}




	public boolean cerrarConexion() {
		try {
			connection.close();
			return true;
		} catch (SQLException e) {
			LOGGER.error("Error de desconexion : CloseConn", e);
			return false;
		}
	}

	public Connection getConnection(){
		try {
			if(connection == null || connection.isClosed()){
				this.conectar();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return connection;
	}



	public  Statement getStatement() {
		try {
			return connection.createStatement();
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

}
