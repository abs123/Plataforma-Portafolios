package com.pro.calculadoras.services.impl;

import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.ConcentradoBrokersService;

@Service
public class ConcentradoBrokersServiceImpl implements ConcentradoBrokersService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(ConcentradoBrokersServiceImpl.class);

	@Override
	public void gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService)throws BusinessException {

		try {       
			String[][] arreglo = null; 
			if (archivoVO.getExtension() != null && archivoVO.getExtension().equalsIgnoreCase("xls")) {
					arreglo =  archivoService.lecturaXLS(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo(), 20, archivoVO.getColumnasNum(),0);
				}else if (archivoVO.getExtension() != null && archivoVO.getExtension().equalsIgnoreCase("xlsx")) {
					arreglo =  archivoService.lecturaXLSX(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo() ,20,archivoVO.getColumnasNum(),0);
			}
			if (arreglo != null)
				insertaTablaPS(arreglo,archivoVO.getNombreTabla(), archivoVO.getColumnasNum(),archivoVO.getClaveArchivo(),archivoVO.getNombreArchivo(),archivoVO.getStrFechaArchivo());
			else
				throw new BusinessException (archivoVO, 51,"Error en el proceso : " + archivoVO.getClaveArchivo() + ", en lectura ");
		} catch (Exception e) {
			LOGGER.warn( "Error : gestionaInsert", e);
			throw new BusinessException (archivoVO, 50,"Error en el proceso : " + archivoVO.getClaveArchivo() + ", en lectura-Insert ");
		}

	}


	public boolean insertaTablaPS(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) throws FileNotFoundException,BusinessException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		String arreglo[][];
		arreglo = array;
		int pos = 0;
		boolean resultado = true;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		SimpleDateFormat hora = new SimpleDateFormat("HH:mm:ss");
		Util util = new Util();
		try {
			dateArchivo = formatter.parse(fecha);	
		String insertTableSQL = "INSERT INTO ConcentradoBrokers (Instrumento ,Fv ,Plazo , Operaciones , Monto_operado ,	Porcentaje_operacion ,Hecho_pond,"
	              + " Hecho_min , Monto_min ,	Hora_min , Hecho_max , 	Monto_max ,	Hora_max , Hecho_aper , Monto_aper , Hora_aper , Hecho_cierre , " 
				 + "  Monto_cierre , Hora_cierre , Fecha_archivo ) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	      
		dbConnection = baseDatos.getConnection();

		preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {
				if(arreglo[x][0] == null || arreglo[x][0].trim().length() == 0){ 
					break;
				}
				LOGGER.debug(arreglo[x][0]  + "#" + arreglo[x][7]+ "-" + arreglo[x][8]  + "-" + arreglo[x][9] + "-");
				preparedStatement.setString(1,arreglo[x][0]!= null &&  arreglo[x][0].length() > 0   ? arreglo[x][0] : ""); //	Instrumento varchar(255),
				preparedStatement.setString(2,arreglo[x][1]!= null &&  arreglo[x][1].length() > 0  ? arreglo[x][1] : ""); //   Fv varchar(5),
				preparedStatement.setBigDecimal(3,arreglo[x][2]!= null &&  arreglo[x][2].length() > 0 && util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal(arreglo[x][2]) :  BigDecimal.ZERO); //   plzo
				if(arreglo[x][3]!= null && arreglo[x][3].length() > 0) {
				     preparedStatement.setInt(4,(int)Float.parseFloat(arreglo[x][3])); //   Operaciones int
				}else{
					 preparedStatement.setNull(4,java.sql.Types.NUMERIC); //   //   Operaciones int
				}
				preparedStatement.setBigDecimal(5,arreglo[x][4]!= null && arreglo[x][4].length() > 0  ? new BigDecimal(arreglo[x][4]):BigDecimal.ZERO); // Monto_operado decimal(18,6),
				preparedStatement.setBigDecimal(6,arreglo[x][5]!= null && arreglo[x][5].length() > 0  ? new BigDecimal(arreglo[x][5]):BigDecimal.ZERO); // Porcentaje_operacion decimal(10,4),
				preparedStatement.setBigDecimal(7,arreglo[x][6]!= null && arreglo[x][6].length() > 0  ? new BigDecimal(arreglo[x][6]):BigDecimal.ZERO); // Hecho_pond decimal(18,6),
				preparedStatement.setBigDecimal(8,arreglo[x][7]!= null && arreglo[x][7].length() > 0  ? new BigDecimal(arreglo[x][7]):BigDecimal.ZERO); // Hecho_min decimal(18,6),
				preparedStatement.setBigDecimal(9,arreglo[x][8]!= null && arreglo[x][8].length() > 0  ? new BigDecimal(arreglo[x][8]):BigDecimal.ZERO); // Monto_min decimal(18,6),
				preparedStatement.setTime(10,arreglo[x][9]!= null && arreglo[x][9].length() > 0  ? new Time(hora.parse(arreglo[x][9]).getTime()):null); //Hora_min time,
				preparedStatement.setBigDecimal(11,arreglo[x][10]!= null && arreglo[x][10].length() > 0  ? new BigDecimal(arreglo[x][10]):BigDecimal.ZERO); //Hecho_max decimal(18,6),
				preparedStatement.setBigDecimal(12,arreglo[x][11]!= null && arreglo[x][11].length() > 0  ? new BigDecimal(arreglo[x][11]):BigDecimal.ZERO); //Monto_max decimal(18,6),
				preparedStatement.setTime(13,arreglo[x][12]!= null && arreglo[x][12].length() > 0  ? new Time(hora.parse(arreglo[x][12]).getTime()):null); // Hora_max time,
				preparedStatement.setBigDecimal(14,arreglo[x][13]!= null && arreglo[x][13].length() > 0  ? new BigDecimal(arreglo[x][13]):BigDecimal.ZERO); // Hecho_aper decimal(18,6),
				preparedStatement.setBigDecimal(15,arreglo[x][14]!= null && arreglo[x][14].length() > 0  ? new BigDecimal(arreglo[x][14]):BigDecimal.ZERO); // Monto_aper decimal(18,6)
				preparedStatement.setTime(16,arreglo[x][15]!= null && arreglo[x][15].length() > 0  ? new Time(hora.parse(arreglo[x][15]).getTime()):null); // Hora_aper time,
				preparedStatement.setBigDecimal(17,arreglo[x][16]!= null && arreglo[x][16].length() > 0  ? new BigDecimal(arreglo[x][16]):BigDecimal.ZERO); // Hecho_cierre decimal(18,6),
				preparedStatement.setBigDecimal(18,arreglo[x][17]!= null && arreglo[x][17].length() > 0  ? new BigDecimal(arreglo[x][17]):BigDecimal.ZERO); // Monto_cierre decimal(18,6),
				preparedStatement.setTime(19,arreglo[x][18]!= null && arreglo[x][18].length() > 0  ? new Time(hora.parse(arreglo[x][18]).getTime()):null); // Hora_cierre time,
				preparedStatement.setDate(20,new java.sql.Date(dateArchivo.getTime())); // Fecha
				preparedStatement.addBatch();

		}
			
		preparedStatement.executeBatch();
		preparedStatement.clearBatch();
		LOGGER.info( "SE inserto la informacion del archivo de manera exitosa : insertaTablaPS");
		} catch (ParseException e) {
			LOGGER.warn( "Error : insertaTablaPS", e);
			resultado = false;
			throw new BusinessException (null, 69,"Error de escritura en BD en archivo" + ct_arch_cve);
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
			throw new BusinessException (null, 70,"Error de escritura en BD en archivo" + ct_arch_cve);
		} catch (NullPointerException e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
			throw new BusinessException (null, 71,"Error de escritura en BD en archivo" + ct_arch_cve);
		}catch (SQLException e) {
			LOGGER.warn( "Error : insertaTablaPS", e);			
			resultado = false;
			throw new BusinessException (null, 72,"Error de escritura en BD en archivo" + ct_arch_cve);
		} 
		catch (Exception e) {
			LOGGER.warn( "Error : insertaTablaPS", e);
			resultado = false;
			throw new BusinessException (null, 73,"Error de escritura en BD en archivo" + ct_arch_cve);
		}finally {
			baseDatos.cerrarConexion();
		}

		return resultado;
	}
}
