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
import com.pro.calculadoras.services.InsertaMatricesService;
import com.pro.calculadoras.utils.Constantes;

@Scope("prototype")
@Component
public class InsertaMatricesServiceImpl extends Thread implements InsertaMatricesService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(InsertaMatricesServiceImpl.class);
	
	private String [][] datos;
	private ArchivoVO archivoVO;

	@Override
	public void init(String[][] datos, ArchivoVO archivoVO){
		this.datos = datos;	
		this.archivoVO = archivoVO;
	}

	@Override
	public void run() throws BusinessException {
		this.insertaTablaPS(this.datos, this.archivoVO.getClaveArchivo(), this.archivoVO.getStrFechaArchivo(), this.archivoVO.getNombreArchivo());
	}
	
	private boolean insertaTablaPS(String[][] datos,  int cveArch, String fechaArch, String nomArchivo) throws BusinessException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		boolean resultado = false;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");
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
				preparedStatement.setDate(1, new java.sql.Date((formatter2.parse(datos[x][0])).getTime())); //  Fecha_archivo date
				preparedStatement.setString(2, datos[x][1]); // Tv varchar(255),
				preparedStatement.setString(3, datos[x][2]); // Emisora varchar(255),
				preparedStatement.setString(4, datos[x][3]); // Serie varchar(255),
				preparedStatement.setString(5, datos[x][4]); // Isin varchar(255),	
				preparedStatement.setBigDecimal(6,  new BigDecimal(datos[x][5])); // Precio_teorico decimal(38,6),	
				preparedStatement.setBigDecimal(7,  new BigDecimal(datos[x][6])); // Precio_vector decimal(38,6),			
				preparedStatement.setDate(8, new java.sql.Date((formatter2.parse(datos[x][0])).getTime())); // Fecha_escenario date,
				preparedStatement.setInt(9,  Integer.parseInt(datos[x][8])); // Escenario int,
				preparedStatement.setBigDecimal(10, new BigDecimal(datos[x][9])); // Valor decimal(38,6),

				preparedStatement.setString(11, datos[x][10]);// Instrumento varchar(255),
				preparedStatement.setString(12, datos[x][11]);// Clase_activo varchar(255)
				// preparedStatement.setString(11,datos[1] + "_" + datos[2] + "_" + datos[3]); // Instrumento varchar(255)  Tv_Emisora_Serie.
				// preparedStatement.setString(12, claveActivo); // Clase_activo varchar(255)

				preparedStatement.addBatch();

				if (++count % batchSize == 0) {
					++paquete;
					preparedStatement.executeBatch();
					preparedStatement.clearBatch(); 
					LOGGER.info(Thread.currentThread().getName()  + " inserto de manera correcta  " + count+ " registros " + " paquete : " + paquete );
					count = 0;
				}
			}
			if(count > 0){
				preparedStatement.executeBatch();
				preparedStatement.clearBatch(); 
				LOGGER.info(Thread.currentThread().getName()  + " inserto de manera correcta  " + count + " registros " + " paquete : " + paquete );
			}
			resultado = true;

		}catch (ParseException e) {
			LOGGER.warn("Error_insertaTablaPS	: Al convertir datos. line : " , e);
			throw new BusinessException(Constantes.PARSE_EXCEPTION, e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error_insertaTablaPS	: Accediendo a información no cargada del archivo insertaTablaPS. line : ");
			throw new BusinessException(Constantes.ARRAY_INDEX_OUT_BOUNDS_EXCEPTION, e.getMessage());
		}catch (NullPointerException e) {
			LOGGER.warn("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
			throw new BusinessException(this.archivoVO, Constantes.NULL_POINTER_EXCEPTION, e.getMessage());
		}catch (SQLException e) {
			LOGGER.warn("Error_insertaTablaPS	: Error al momento de insertar registro en la base de datos. line : " , e);
			throw new BusinessException(Constantes.SQL_EXCEPTION, e.getMessage());
		}finally {
			baseDatos.cerrarConexion();
		}
		return resultado;
	}

}
