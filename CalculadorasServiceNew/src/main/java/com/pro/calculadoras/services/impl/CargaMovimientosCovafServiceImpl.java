/**
 * 
 */
package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileNotFoundException;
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
import com.pro.calculadoras.services.CargaMovimientosCovafService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.FormatUtil;

@Service
public class CargaMovimientosCovafServiceImpl implements CargaMovimientosCovafService {

	private final static Logger LOGGER = LoggerFactory.getLogger(CargaMovimientosCovafServiceImpl.class);

	@Autowired
	Util util;

	@Autowired
	private EstadoTransferService cestadoTransfer;
	
	@Override
	public Integer procesaMovimientosCovaf(ArchivoVO archivoVO, ArchivoService archivoService) throws FileNotFoundException, BusinessException{
		Double inicia = new Double (new Date().getTime());
		Integer resultado = null;
		Integer resultadoGral = Constantes.EDOTRAN_CARGAEXITOSA;
		LOGGER.info( "**** Inicio proceso : " + FormatUtil.preProcessDateProperty(archivoVO.getNombreArchivo(), archivoVO.getDateFechaArchivo())  + "  ****  " + new Date(inicia.longValue()));	
		for (ArchivoVO archivoHijo : archivoVO.getListaArchivoVO()) {
			//valida al hijo en ctestado transfer si existe procesa e inserta en esatdo_transfer en proceso
			if(archivoVO.getReProceso()||!cestadoTransfer.existeArchivoCargadoExitosamente(archivoHijo.getClaveArchivo(), archivoHijo.getStrFechaArchivo(), null) ) {
				cestadoTransfer.insertarEstadoTransfer(archivoHijo, Constantes.EDOTRAN_EN_PROCESO);
				LOGGER.info("Archivo carga hijo: " + archivoHijo.getClaveArchivo());
				resultado = this.gestionaInsert(archivoHijo, archivoService);
				if( resultado!=Constantes.EDOTRAN_CARGAEXITOSA) {
					cestadoTransfer.actualizaTopEstadoTransfer(archivoHijo.getClaveArchivo(), archivoHijo.getStrFechaArchivo(), archivoHijo.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
					resultadoGral = resultado;
				} else {
					cestadoTransfer.actualizaTopEstadoTransfer(archivoHijo.getClaveArchivo(), archivoHijo.getStrFechaArchivo(), archivoHijo.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
				}
			}else {
				LOGGER.info( "El subproceso " + archivoHijo.getClaveArchivo() + " del proceso " +  archivoVO.getClaveArchivo() + " ya fue cargado con exito.");
			}
		}	
		if (resultadoGral!=Constantes.EDOTRAN_CARGAEXITOSA) {
			throw new BusinessException (archivoVO ,251,"Al menos un subproceso  del archivo "+ archivoVO.getClaveArchivo() + " no termino satisfactoriamente." );
		}
		

		Double termina = new Double (new Date().getTime());
		Double total = (termina - inicia)/1000;
		return resultado;		
	}

	@Override
	public Integer gestionaInsert(ArchivoVO procesoPadre, ArchivoService archivoService){
		Boolean resultado = false;
		String nombreLocal = null;
		Integer estatus = null;
		File dirLocal = null;
		String[][] datos= null;

		nombreLocal =  procesoPadre.getRutaLocal() + procesoPadre.getNombreArchivo();
		dirLocal = new File(nombreLocal);
		if (!dirLocal.exists()){
			resultado = false;	
		}else{

			datos =	archivoService.lecturaXLS_CeldasFondo(nombreLocal, 1, procesoPadre.getColumnasNum(), 0);
			resultado = insertaTablaMovimientosCovaf(datos, procesoPadre.getNombreTabla(), procesoPadre.getColumnasNum()
					, procesoPadre.getClaveArchivo(), procesoPadre.getNombreArchivo().replace(util.getAAAAMMDD(), procesoPadre.getStrFechaArchivo()), procesoPadre.getStrFechaArchivo());

		}

		if(!resultado){
			estatus = Constantes.EDOTRAN_FINALIZA_INCOMPLETO;
		}else{
			estatus = Constantes.EDOTRAN_CARGAEXITOSA;
		}				
		return estatus;
	}	


	private boolean insertaTablaMovimientosCovaf(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		boolean resultado = true;
		String arreglo[][];
		arreglo = array;
		int pos = 0;
		Date dateArchivo=null;
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd/MM/yyyy");	

		try {

			dateArchivo = formatter.parse(fecha);	
			String insertTableSQL = "INSERT INTO MovimientosCovaf (Consecutivo, Fondo, Tv, Emisora, Serie, TipoInversion, TipoMovimiento, Titulos, Monto,"
					+ " MontoLimpio, Tasa, PrecioUnitario,MontoVenta,CobroPremio,FechaOperacion,Liquidacion,Plazo,FechaLiquidacion,"
					+ " Comision,IVAComision,TotalComision,Premio,Fecha_archivo) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();

			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {

				if(arreglo[x][0] != null && util.isNumericDecimal(arreglo[x][0])){
					preparedStatement.setInt(1,util.isNumericDecimal(arreglo[x][0]) ? (int)Float.parseFloat(arreglo[x][0]):null); //Consecutivo tinyint 
					preparedStatement.setString(2, arreglo[x][1]); //	Fondo varchar(63)
					preparedStatement.setString(3, arreglo[x][2]); //   Tv varchar(63)
					preparedStatement.setString(4, arreglo[x][3]); //   Emisora varchar(127) En el archihvo lo encontramos como instrumento
					preparedStatement.setString(5, arreglo[x][4]); //   Serie varchar(63)
					preparedStatement.setString(6, arreglo[x][5]); //	TipoInversion varchar(255)
					preparedStatement.setString(7, arreglo[x][6]); //	TipoMovimiento varchar(255)
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); 	//	Titulos numeric(38,6)
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); 	//	Monto numeric(38,6)
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):null); 	//	MontoLimpio decimal(38,6)				
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][10]):null); 	//	Tasa decimal(38,6)

					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]):null);//	PrecioUnitario decimal(38,6)
					preparedStatement.setBigDecimal(13,util.isNumericDecimal(arreglo[x][12]) ? new BigDecimal(arreglo[x][12]):null);//	MontoVenta decimal(38,6)
					preparedStatement.setBigDecimal(14,util.isNumericDecimal(arreglo[x][13]) ? new BigDecimal(arreglo[x][13]):null);//	CobroPremio decimal(38,6)				
					preparedStatement.setDate(15,util.isDateValid(arreglo[x][14],"dd/MM/yyyy") ? new java.sql.Date(formatter2.parse(arreglo[x][14]).getTime()):null);	//	FechaOperacion date
					preparedStatement.setString(16, arreglo[x][15]); 																									//	Liquidacion varchar(63)
					preparedStatement.setInt(17,util.isNumericDecimal(arreglo[x][16]) ? (int)Float.parseFloat(arreglo[x][16]):null); //Plazo numeric(18),
					preparedStatement.setDate(18,util.isDateValid(arreglo[x][17],"dd/MM/yyyy") ? new java.sql.Date(formatter2.parse(arreglo[x][17]).getTime()):null);	//	FechaLiquidacion date
					preparedStatement.setBigDecimal(19,util.isNumericDecimal(arreglo[x][18]) ? new BigDecimal(arreglo[x][18]):null);//	Comision decimal(38,6)
					preparedStatement.setBigDecimal(20,util.isNumericDecimal(arreglo[x][19]) ? new BigDecimal(arreglo[x][19]):null);//	IVAComision decimal(38,6)
					preparedStatement.setBigDecimal(21,util.isNumericDecimal(arreglo[x][20]) ? new BigDecimal(arreglo[x][20]):null);//	TotalComision decimal(38,6)
					preparedStatement.setBigDecimal(22,util.isNumericDecimal(arreglo[x][21]) ? new BigDecimal(arreglo[x][21]):null);//	Premio decimal(38,6)

					preparedStatement.setDate(23,new java.sql.Date(dateArchivo.getTime())); 	
					//					LOGGER.info("concecutivo : " + arreglo[x][0] + "Emisora" + arreglo[x][3]);
					preparedStatement.addBatch();

					//					preparedStatement.executeBatch();
					//					preparedStatement.clearBatch();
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
			LOGGER.warn( "Error : insertaTablaMovimientosCovaf", e);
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

	@Override
	public Integer gestionaPosition(ArchivoVO archivoVO, Boolean reproceso, ArchivoService archivoService){
		File dirLocal = null;
		Integer estatus = null;
		try {
			if(archivoVO != null){
				LOGGER.info( archivoVO.getRutaLocal() + archivoVO.getNombreArchivo());
				dirLocal = new File(archivoVO.getRutaLocal() + archivoVO.getNombreArchivo());
				if (!dirLocal.exists()){
					LOGGER.warn( "No se pudo encontrar el archivo " + archivoVO.getNombreArchivo() +
							" en la ruta local " + archivoVO.getRutaLocal());
					throw new BusinessException (archivoVO , 1003, "No se pudo encontrar el archivo " + archivoVO.getNombreArchivo() +
							" en la ruta local " + archivoVO.getRutaLocal() );
				}else{
					String [][] informacionArchivo  = archivoService.lecturaTXT(archivoVO.getRutaLocal() + archivoVO.getNombreArchivo(), archivoVO.getClaveArchivo(), "~",0);
					insertaTablaPositionCovaf(informacionArchivo, archivoVO);
					estatus = Constantes.EDOTRAN_CARGAEXITOSA;	
					}
				}	
		}catch(BusinessException e ) {
			throw new BusinessException (archivoVO , e.getCodigo(),e.getDescripcion() );
		}

		return estatus;
	}

	private boolean insertaTablaPositionCovaf(String[][] array, ArchivoVO archivoVO ) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		String codigoCuenta = null;
		String[] subcadenas = null;
		boolean resultado = true;
		String arreglo[][];
		arreglo = array;
		int pos = 1;
		int x = 0;

		try {

			String insertTableSQL = "INSERT INTO PositionCovaf (Fecha_archivo, Fondo, AcctCd, Tv, Emisora, Serie, LongShtCd, OriginCost, AmrtzdCost,"
					+ " AvgUnitCost, MktValSod, MktValChange, QtySod, QtyChange, OriginalFace, CrrncyCd, UdfChar1) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	  
			dbConnection = baseDatos.getConnection();

			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {
				if(arreglo[x][1] != null && !arreglo[x][1].equals("MXN") && !arreglo[x][2].equals("EOF")){
					preparedStatement.setDate(1,  new java.sql.Date(archivoVO.getDateFechaArchivo().getTime())); 	//	Fecha_archivo date					
					preparedStatement.setString(2, arreglo[x][0]); //	Fondo varchar(64)
					preparedStatement.setString(3, arreglo[x][1]); //	AcctCd varchar(128)
					codigoCuenta = arreglo[x][1];
					subcadenas = codigoCuenta.split("_");
					//						LOGGER.info("tv_emisora_serie " + arreglo[x][1]);
					preparedStatement.setString(4, subcadenas[0]); // Tv  varchar(32)
					preparedStatement.setString(5, subcadenas[1]); // Emisora  varchar(32)
					preparedStatement.setString(6, subcadenas[2]); // Serie  varchar(32)

					preparedStatement.setString(7, arreglo[x][2]); //	LongShtCd char
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal(arreglo[x][3]):null); 	//	OriginCost numeric(38,6)
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal(arreglo[x][4]):null); 	//	AmrtzdCost numeric(38,6)
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal(arreglo[x][5]):null); 	//	AvgUnitCost decimal(38,6)				
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):null); 	//	MktValSod decimal(38,6)

					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null);//	MktValChange decimal(38,6)
					preparedStatement.setBigDecimal(13,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null);//	QtySod decimal(38,6)
					preparedStatement.setBigDecimal(14,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):null);//	QtyChange decimal(38,6)	

					preparedStatement.setBigDecimal(15,util.isNumericDecimal(arreglo[x][18]) ? new BigDecimal(arreglo[x][18]):null);//	OriginalFace decimal(38,6)
					preparedStatement.setString(16, arreglo[x][19]); // CrrncyCd varchar(16)
					preparedStatement.setString(17, arreglo[x][55]); // UdfChar1  char

					preparedStatement.addBatch();

				}					
			}			
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();

		} catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			throw new BusinessException (archivoVO , 1002,"Error : insertaTablaMovimientosCovaf" );
		} catch (NullPointerException e) {
			LOGGER.warn( "Error : insertaTablaMovimientosCovaf", e);
			throw new BusinessException (archivoVO , 1002,"Error : insertaTablaMovimientosCovaf" );
		}catch (SQLException e) {
			LOGGER.warn("Error : insertaTablaMovimientosCovaf", e);
			throw new BusinessException (archivoVO ,1002,"Error : insertaTablaMovimientosCovaf" );
		} 
		catch (Exception e) {
			LOGGER.warn( "Error : insertaTablaMovimientosCovaf", e);
			throw new BusinessException (archivoVO , 1002,"Error : insertaTablaMovimientosCovaf" );
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}
}
