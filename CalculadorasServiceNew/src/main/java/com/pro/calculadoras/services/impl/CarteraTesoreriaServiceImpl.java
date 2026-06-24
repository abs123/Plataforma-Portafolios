/**
 * 
 */
package com.pro.calculadoras.services.impl;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.CarteraTesoreriaService;


@Service
public class CarteraTesoreriaServiceImpl implements CarteraTesoreriaService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(CarteraTesoreriaServiceImpl.class);

	
	@Autowired
	Util util;

	@Override
	public void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) throws BusinessException{
		try {
			File dirLocal = new File(archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo());
			if (dirLocal.exists()){
				String [][] arreglo  = archivoService.lecturaXLS_CeldasFondo(archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo(), 1, archivoVO.getColumnasNum(), 0);
				insertaTablaCarteraTesoreria(arreglo,archivoVO.getDateFechaArchivo());
			}	
		}catch(BusinessException e) {
			throw new BusinessException (archivoVO, e.getCodigo(),e.getDescripcion());
		}
	}
	
	private boolean insertaTablaCarteraTesoreria(String[][] arreglo,Date fecha) {

		boolean resultado = true;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		int pos = 0;
		int x = 0;

		try{
			String insertTableSQL = "INSERT INTO CarteraTesoreria(I, Fondo, Tv, Emisora, Serie, Cupon, Folio, Tasa_vigente,"
					+ " Titulos, Costo_total, Costo_promedio, Acumulado_intereses, Provision_diaria, Precio, Valor_mercado," 
					+ " Valor_libros, Costo_promedio_sucio, Precio_sucio, Valor_razonable, Resultado_x_valuacion, Prima,"
					+ " Provicion_isr, Dias_x_vencer, Valida_intereses, Valida_precios, Nominal_int, Fecha_archivo) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			
			if(arreglo == null)
				resultado = false;
			
			for ( x = pos; x < arreglo.length; x++) {
				if(arreglo[x][0] != null && !arreglo[x][0].trim().isEmpty() && (!arreglo[x][3].trim().equals("TOTALES") ||!arreglo[x][3].trim().equals("TOTALES SUB")) && !arreglo[x][1].trim().equals("Fondo")){
					
					preparedStatement.setString(1, arreglo[x][0]); 
					preparedStatement.setString(2, arreglo[x][1] != null && !arreglo[x][1].isEmpty() && arreglo[x][1].trim() != "" ? arreglo[x][1].trim():null);
					preparedStatement.setString(3, arreglo[x][2] != null && !arreglo[x][2].isEmpty() && arreglo[x][2].trim() != "" ? arreglo[x][2].trim():null);
					preparedStatement.setString(4, arreglo[x][3] != null && !arreglo[x][3].isEmpty() && arreglo[x][3].trim() != "" ? arreglo[x][3].trim():null);	
					if(arreglo[x][4] != null && arreglo[x][4].contains("."))
						arreglo[x][4] = arreglo[x][4].trim().substring(0, arreglo[x][4].indexOf("."));
					preparedStatement.setString(5, arreglo[x][4] != null && !arreglo[x][4].isEmpty() && arreglo[x][4].trim() != "" ? arreglo[x][4]:null);
					
					preparedStatement.setInt(6, util.obtenerEntero(arreglo[x][5]));
					
					preparedStatement.setLong(7, util.isNumericInt(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]).longValue() : null);
					
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):new BigDecimal(0));
					preparedStatement.setInt(9, util.obtenerEntero(arreglo[x][8]));
					
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):new BigDecimal(0));
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][10]):new BigDecimal(0));
					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]):new BigDecimal(0));
					preparedStatement.setBigDecimal(13,util.isNumericDecimal(arreglo[x][12]) ? new BigDecimal(arreglo[x][12]):new BigDecimal(0));
					preparedStatement.setBigDecimal(14,util.isNumericDecimal(arreglo[x][13]) ? new BigDecimal(arreglo[x][13]):new BigDecimal(0));
					preparedStatement.setBigDecimal(15,util.isNumericDecimal(arreglo[x][14]) ? new BigDecimal(arreglo[x][14]):new BigDecimal(0));
					preparedStatement.setBigDecimal(16,util.isNumericDecimal(arreglo[x][15]) ? new BigDecimal(arreglo[x][15]):new BigDecimal(0));
					preparedStatement.setBigDecimal(17,util.isNumericDecimal(arreglo[x][16]) ? new BigDecimal(arreglo[x][16]):new BigDecimal(0));
					preparedStatement.setBigDecimal(18,util.isNumericDecimal(arreglo[x][17]) ? new BigDecimal(arreglo[x][17]):new BigDecimal(0));
					preparedStatement.setBigDecimal(19,util.isNumericDecimal(arreglo[x][18]) ? new BigDecimal(arreglo[x][18]):new BigDecimal(0));
					preparedStatement.setBigDecimal(20,util.isNumericDecimal(arreglo[x][19]) ? new BigDecimal(arreglo[x][19]):new BigDecimal(0));
					preparedStatement.setBigDecimal(21,util.isNumericDecimal(arreglo[x][20]) ? new BigDecimal(arreglo[x][20]):new BigDecimal(0));
					preparedStatement.setBigDecimal(22,util.isNumericDecimal(arreglo[x][21]) ? new BigDecimal(arreglo[x][21]):new BigDecimal(0));
					
					preparedStatement.setInt(23, util.obtenerEntero(arreglo[x][22]));
					preparedStatement.setBoolean(24, arreglo[x][23] != null && util.obtenerEntero(arreglo[x][23]) == 0 ? false : true);
					preparedStatement.setBoolean(25, arreglo[x][24] != null && util.obtenerEntero(arreglo[x][24]) == 0 ? false : true);
					preparedStatement.setInt(26, util.obtenerEntero(arreglo[x][25]));
					preparedStatement.setDate(27,  new java.sql.Date(fecha.getTime()));
					
					preparedStatement.addBatch();	
				}
			}
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();			
			return resultado;
		}catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error( "Error : insertaTablaCarteraTesoreria", e);
			throw new BusinessException (null,80,"Error : insertaTablaCarteraTesoreria");
		} catch (NullPointerException e) {
			LOGGER.error("Error : insertaTablaCarteraTesoreria", e);
			throw new BusinessException (null,80,"Error : insertaTablaCarteraTesoreria");
		}catch (SQLException e) {
			LOGGER.error("Error : insertaTablaCarteraTesoreria", e);
			throw new BusinessException (null,80,"Error : insertaTablaCarteraTesoreria");
		} 
		catch (Exception e) {
			LOGGER.error( "Error : insertaTablaCarteraTesoreria", e);
			throw new BusinessException (null,80,"Error : insertaTablaCarteraTesoreria");
		}finally {
			baseDatos.cerrarConexion();
		}			
		
	}
}
