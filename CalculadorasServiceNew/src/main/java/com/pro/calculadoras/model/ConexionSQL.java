package com.pro.calculadoras.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConexionSQL {

	private static final Logger logger = LoggerFactory.getLogger(ConexionSQL.class);

	public static Connection getConnection() throws ClassNotFoundException {
		Connection con = null;
		String conexionURL = null;

		try {
			logger.debug(" se obtiene conexion ");
			Context initContext = new InitialContext();
			org.apache.tomcat.jdbc.pool.DataSource envContext  = (org.apache.tomcat.jdbc.pool.DataSource)initContext.lookup("java:comp/env/jdbc/PAPCalculadoras");
			conexionURL = envContext.getPoolProperties().getUrl() + ";user="+envContext.getPoolProperties().getUsername()+";password="+envContext.getPoolProperties().getPassword();

			con = DriverManager.getConnection(conexionURL);
		} catch (SQLException | NamingException e) {
			logger.error("" + e);
			e.printStackTrace();
		}	

		return con;
	}

}
