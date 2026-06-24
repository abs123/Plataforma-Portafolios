package com.pro.calculadoras.services.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.GestionaInsertMatricesService;
import com.pro.calculadoras.utils.Constantes;


@Component
@Scope("prototype")
public class GestionaInsertMatricesServiceImpl implements GestionaInsertMatricesService {

	private final static Logger LOGGER = LoggerFactory.getLogger(GestionaInsertMatricesServiceImpl.class);
	
	private String [][] datos;
	private ArchivoVO archivoVO;
	
	@Override
	public void init(String[][] datos, ArchivoVO archivoVO) {
		this.datos = datos;	
		this.archivoVO = archivoVO;
	}
	
	@Override
	public Boolean call(){
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		boolean resultado = false;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		final int batchSize = 2000;
		int count = 0;
		int paquete = 0;

		try {			
			StringBuilder insertTableSQL = new StringBuilder();
			insertTableSQL.append("INSERT INTO Matrices (Fecha_archivo, Tv, Emisora , Serie, Isin, ");
			insertTableSQL.append("Precio_teorico, Precio_vector, Fecha_escenario, Escenario , Valor ,  Instrumento, Clase_activo )  VALUES ");
			insertTableSQL.append("(?,?,?,?,?,?,?,?,?,?,?,?)");	      
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL.toString());
			for(int x=0; x<datos.length; x++ ){
				if(datos[x] != null && datos[x].length > 0){
					preparedStatement.setDate(1, new java.sql.Date((formatter.parse(datos[x][1])).getTime())); //  Fecha_archivo date
					preparedStatement.setString(2, datos[x][2]); // Tv varchar(255),
					preparedStatement.setString(3, datos[x][3]); // Emisora varchar(255),
					preparedStatement.setString(4, datos[x][4]); // Serie varchar(255),
					preparedStatement.setString(5, datos[x][5]); // Isin varchar(255),	
					preparedStatement.setBigDecimal(6,  new BigDecimal(datos[x][6])); // Precio_teorico decimal(38,6),	
					preparedStatement.setBigDecimal(7,  new BigDecimal(datos[x][7])); // Precio_vector decimal(38,6),	
					
					preparedStatement.setDate(8, new java.sql.Date((formatter.parse(datos[x][8])).getTime())); // Fecha_escenario date,
					preparedStatement.setInt(9,  Integer.parseInt(datos[x][9])); // Escenario int,
					preparedStatement.setBigDecimal(10, new BigDecimal(datos[x][10])); // Valor decimal(38,6),

//					preparedStatement.setString(11, datos[x][11]);// Instrumento varchar(255),
//					preparedStatement.setString(12, datos[x][12]);// Clase_activo varchar(255)
					 preparedStatement.setString(11,datos[x][2] + "_" + datos[x][3] + "_" + datos[x][4]); // Instrumento varchar(255)  Tv_Emisora_Serie.
					 preparedStatement.setString(12, archivoVO.getClaseActivo()); // Clase_activo varchar(255)

					preparedStatement.addBatch();

					if (++count % batchSize == 0) {
						++paquete;
						preparedStatement.executeBatch();
						preparedStatement.clearBatch(); 
//						LOGGER.info(Thread.currentThread().getName()  + " inserto de manera correcta  " + count+ " registros " + " paquete : " + paquete );
						LOGGER.info(Thread.currentThread().getName()  + " inserto de manera correcta  " + count+ " registros ");
						count = 0;
					}
				}
				
			}
			if(count > 0){
				preparedStatement.executeBatch();
				preparedStatement.clearBatch(); 
				LOGGER.info(Thread.currentThread().getName()  + " inserto de manera correcta  " + count + " registros ");
			}
			resultado = true;

		}catch (ParseException e) {
			LOGGER.warn("Error_insertaTablaPS	: Al convertir datos. line : " , e);
			resultado = false;
			throw new BusinessException(Constantes.PARSE_EXCEPTION, e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error_insertaTablaPS	: Accediendo a información no cargada del archivo insertaTablaPS. line : ");
			resultado = false;
			throw new BusinessException(Constantes.ARRAY_INDEX_OUT_BOUNDS_EXCEPTION, e.getMessage());
		}catch (NullPointerException e) {
			LOGGER.warn("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
			resultado = false;
			throw new BusinessException(this.archivoVO, Constantes.NULL_POINTER_EXCEPTION, e.getMessage());
		}catch (SQLException e) {
			LOGGER.warn("Error_insertaTablaPS	: Error al momento de insertar registro en la base de datos. line : " , e);
			resultado = false;
			throw new BusinessException(Constantes.SQL_EXCEPTION, e.getMessage());
		}finally {
			baseDatos.cerrarConexion();
		}
		return resultado;
	}
}
