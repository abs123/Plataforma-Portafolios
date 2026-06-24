package com.pro.calculadoras.dao.impl;


import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.dao.PortafolioMovimientoCalculadorasDAO;
import com.pro.calculadoras.model.BaseDeDatos;


@Repository
public class PortafolioMovimientoCalculadoraDAOImpl implements PortafolioMovimientoCalculadorasDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoCalculadoraDAOImpl.class);

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;
	
	@Override
	public void eliminarPortafolioMovimiento(Date fecha) {
		LOGGER.info("entra a eliminar con fecha: " + fecha);
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String fechaStr = sdf.format(fecha);
		String sql="";
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();

		sql = " DELETE  from PortafolioMovimiento where FechaOperacion = '" + fechaStr +"'  ";	

		LOGGER.info(sql);
		try {
			msj.executeUpdate(sql);
		} catch (SQLException e) {
			LOGGER.warn( "Error : borraInfoAnterior", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	
}
