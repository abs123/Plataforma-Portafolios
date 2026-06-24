package com.pro.calculadoras.services.impl;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
import com.pro.calculadoras.services.CargaCarteraLiquidadaService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class CargaCarteraLiquidadaServiceImpl implements CargaCarteraLiquidadaService {

	private final static Logger LOGGER = LoggerFactory.getLogger(CargaCarteraLiquidadaServiceImpl.class);

	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Autowired
	private Util util;

	@Override
	public Integer gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService)throws BusinessException {
		
		boolean resultadoTot = true;
		
		File dirLocal = null;
		Integer estatus = null;
		try {
			if(archivoVO.getListaArchivoVO() != null && archivoVO.getListaArchivoVO().size()>0 ){
				for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){
					
					if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {
						boolean resultado  = false;
						cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
						LOGGER.info("Archivo carga hijo: " + proceso.getClaveArchivo() + " bandera_reproceso: " +  proceso.getReProceso());
						
						String[][] datos= null;
						if(archivoVO.getClaveArchivo() == Constantes.CARTERA_LIQUIDADA_COVAF){
							dirLocal = new File(proceso.getRutaLocal()+ proceso.getNombreArchivo());
							if (dirLocal.exists()){
	
								datos = archivoService.lecturaXLS_CeldasFondo(proceso.getRutaLocal()+ proceso.getNombreArchivo(), 5, proceso.getColumnasNum(), 0);
								if(datos != null) {
									if(insertaTablaCarteraLiquidadaCovaf(datos, proceso.getNombreTabla(), proceso.getColumnasNum()
											, proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getStrFechaArchivo())) {
										resultado = true;
									}
								}
								
							}
						}else{
	
							datos = archivoService.lecturaXLS_CeldasIndeval(proceso.getRutaLocal()+proceso.getNombreArchivo(), 4, proceso.getColumnasNum(), 0);
							if(datos != null){
								if(insertaTablaCarteraLiquidadaCustodio(datos, proceso.getNombreTabla(), proceso.getColumnasNum()
										, proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getStrFechaArchivo())) {
									resultado = true;
								}
									
							}
						}
						
						if(!resultado) {
							resultadoTot = resultado;
							cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
						} else {
							cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
						}
					
					}else {
						LOGGER.info( "El subproceso " + proceso.getClaveArchivo() + " del proceso " +  proceso.getCvePadre() + " ya fue cargado con exito.");
					}
						
						
				}	
				if(!resultadoTot){
					estatus = Constantes.EDOTRAN_FINALIZA_INCOMPLETO;
					throw new BusinessException (archivoVO , 1001,"El proceso "  + archivoVO.getClaveArchivo() +  " tiene al menos un subproceso terminado con error" );
				}else {
					estatus = Constantes.EDOTRAN_CARGAEXITOSA;
				}
			}else {
				LOGGER.info("No se encontraron los archivos hijos par el proceso " + archivoVO.getNombreArchivo() );
			}
		}catch(BusinessException e) {
			throw new BusinessException (archivoVO , e.getCodigo(),e.getDescripcion() );
		}
		
		return estatus;
	}


	private boolean insertaTablaCarteraLiquidadaCovaf(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		String fondo = archnomreal.substring(0,archnomreal.indexOf("PosicionLiquidada")) ;
		boolean resultado = true;
		String arreglo[][];
		arreglo = array;
		int pos = 0;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		


		try {

			dateArchivo = formatter.parse(fecha);	
			String insertTableSQL = "INSERT INTO CarteraLiquidadaCOVAF (Fecha_archivo, Fondo, TipoInversion, Emisora, Serie, Tv,"
					+ " TitulosFechaConcertacion, Ventas, Compras, TitulosFechaLiquidacion, PrecioMD, Posicion) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();

			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {

				if(arreglo[x][0] != null && arreglo[x][0].length() == 1){
					preparedStatement.setDate(1,new java.sql.Date(dateArchivo.getTime())); // Fecha_archivo date
					preparedStatement.setString(2, fondo); 			//  Fondo varchar(63)
					preparedStatement.setString(3, arreglo[x][0]);	//  TipoInversion char
					preparedStatement.setString(4, arreglo[x][1]);	//  Emisora varchar(127)
					preparedStatement.setString(5, arreglo[x][2]); 	//  Serie varchar(63)
					preparedStatement.setString(6, arreglo[x][3]); 	//  Tv varchar(63)

					preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal(arreglo[x][4]):null); 	//	TitulosFechaConcertacion decimal(38,8)
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal(arreglo[x][5]):null); 	//	Ventas decimal(38,8)
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):null); 	//	Compras decimal(38,8)
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); 	//	TitulosFechaLiquidacion decimal(38,8)
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); 	//	PrecioMD decimal(38,8)
					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):null); 	//	Posicion decimal(38,8)					

					preparedStatement.addBatch();
					//					preparedStatement.executeBatch();
					//					preparedStatement.clearBatch();
				}else
					break;
			}
			if(arreglo.length > 0){
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
			}

		} catch (ParseException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}

	private boolean insertaTablaCarteraLiquidadaCustodio(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		String fondo = archnomreal.split("_")[1];
		boolean resultado = true;
		String arreglo[][];
		arreglo = array;
		int pos = 0;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		

		try {

			dateArchivo = formatter.parse(fecha);	
			String insertTableSQL = "INSERT INTO CarteraLiquidadaCustodio (Fecha_archivo, Fondo, Cuenta, Tv ,Emisora, Serie,"
					+ " Cupon, ISIN, Boveda, Posicion, Disponible, NoDisponible, ValorNominal, Valuacion) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();

			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {

				if(arreglo[x][0] != null && util.isNumericDecimal(arreglo[x][0]) && arreglo[x][1] != null){	
					preparedStatement.setDate(1,new java.sql.Date(dateArchivo.getTime())); // Fecha_archivo date
					preparedStatement.setString(2, fondo); 			//  Fondo varchar(63)
					preparedStatement.setString(3, arreglo[x][0]);	//  Cuenta varchar(10)
					preparedStatement.setString(4, arreglo[x][1]); 	//  Tv varchar(63)
					preparedStatement.setString(5, arreglo[x][2]);	//  Emisora varchar(127)
					preparedStatement.setString(6, arreglo[x][3]); 	//  Serie varchar(63)
					preparedStatement.setString(7, arreglo[x][4]); 	//  Cupon varchar(5)
					preparedStatement.setString(8, arreglo[x][5]); 	//  ISIN varchar(16)
					preparedStatement.setString(9, arreglo[x][6]); 	//  Boveda varchar(64)

					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); 	//	Posicion decimal(38,8)
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); 	//	Disponible decimal(38,8)
					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):null); 	//	NoDisponible decimal(38,8)
					preparedStatement.setBigDecimal(13,util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][10]):null); 	//	ValorNominal decimal(38,8)
					preparedStatement.setBigDecimal(14,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]):null); 	//	Valuacion decimal(38,8)

					preparedStatement.addBatch();					
				}
			}
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();

		} catch (ParseException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}
}
