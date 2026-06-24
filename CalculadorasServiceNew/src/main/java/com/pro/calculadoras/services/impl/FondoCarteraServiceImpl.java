package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.FondoCarteraService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.vo.Cartera24HVO;

@Service
public class FondoCarteraServiceImpl implements FondoCarteraService {

	private final static Logger LOGGER = LoggerFactory.getLogger(FondoCarteraServiceImpl.class);

	@Autowired
	private Util util;

	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Autowired
	private LoadProperties loadProperties;
	
	@Override
	public Integer gestionaInsert(List<ArchivoVO> archivos, String archivoPadre, int ct_arch_cve, String fecha, String numeroProcesos, Boolean reproceso, ArchivoService archivoService) {
		Boolean resultado = false;
		boolean resultadoTot = true;
		Integer estatus = null;
		String nombreLocal = null;
		File dirLocal = null;		

		if(archivos != null && !archivos.isEmpty() && (reproceso || !cestadoTransfer.existeArchivoProcesando(ct_arch_cve, fecha))){


			for(ArchivoVO archivo: archivos){
				String fondo = archivo.getNombreArchivo().substring(0,archivo.getNombreArchivo().indexOf("_Cartera"));
				archivo.setStrFechaArchivo(fecha);

				nombreLocal = util.getHOME_LOCAL() + fecha  + File.separator + (archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha));
				dirLocal = new File(nombreLocal);
				if (!dirLocal.exists()) 
					resultadoTot = false;
				else{
					if(reproceso || !cestadoTransfer.existeArchivoCargadoExitosamente(archivo.getClaveArchivo(), fecha, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha))){ 


						resultado = insertaTablaPS(archivoService.lecturaXLS_CeldasFondo(nombreLocal, Integer.parseInt(loadProperties.getProperty("archivos-covaf", "covaf.cartera24h.renglon.inicio")), archivo.getColumnasNum(), 0), archivo.getNombreTabla(), archivo.getColumnasNum()
								, ct_arch_cve, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), fecha);

						if(!resultado){
							resultadoTot = false;
							fondo = archivo.getNombreArchivo().substring(0,archivo.getNombreArchivo().indexOf("_Cartera")) ;
							cestadoTransfer.actualizaTopEstadoTransfer(archivo.getClaveArchivo(), fecha, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
							archivoService.borraInfoActual(archivo.getStrFechaArchivo(), archivo.getNombreTabla(), fondo);
						}else	
							cestadoTransfer.actualizaTopEstadoTransfer(archivo.getClaveArchivo(), fecha, archivo.getNombreArchivo().replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_CARGAEXITOSA);
					}	
				}

			}
		}

		if(resultadoTot){
			cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, null, Constantes.EDOTRAN_CARGAEXITOSA);
			estatus = Constantes.EDOTRAN_CARGAEXITOSA;
		}else{
			cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, null, Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
			estatus = Constantes.EDOTRAN_FINALIZA_INCOMPLETO;
		}

		return estatus;
	}

	public boolean insertaTablaPS(String[][] array, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) {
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
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd/MM/yyyy");	
		String fondo = archnomreal.substring(0,archnomreal.indexOf("_Cartera")) ;
		Util util = new Util();

		try {
			if(arreglo != null ) {
				dateArchivo = formatter.parse(fecha);	
				String insertTableSQL = "INSERT INTO Cartera24H (Tipo_inver, Tv, Emisora, Serie, Titulos, Costo, Interes_acumulado, Precio_sucio,"
						+ " Valor_razonable, Resultado_por_valuacion, Prima,Tasa_Prima,Fecha_operacion,Plazo,Fecha_liquidacion,Contraparte,Consecutivo, "
						+ " Fondo,Fecha_archivo,Costo_promedio_unit,Tasa,Titulos_emision,Dias_por_vencer,Codigo_identificacion,Titulos_liquidados,Plazo_cupon) VALUES"
						+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	      
				dbConnection = baseDatos.getConnection();

				preparedStatement = dbConnection.prepareStatement(insertTableSQL);

				for ( x = pos; x < arreglo.length; x++) {
					LOGGER.debug("fechas: col13-  " + arreglo[x][13]  + " col15- " +  arreglo[x][15] + " archivo: " + dateArchivo.getTime()) ;
					LOGGER.debug("fechas: col13-  " + arreglo[x][13] +  " validaFecha: " + util.isDateValid(arreglo[x][13],"dd/MM/yyyy") + " col15- " +  arreglo[x][15] +  " validaFecha: " + util.isDateValid(arreglo[x][15],"dd/MM/yyyy") +  " archivo: " + dateArchivo.getTime()) ;
					if (arreglo[x][0] == null || arreglo[x][0].equals("")) {
						break;
					}
					
					//[D, IS, BPA182, 191010, 2997500.0, 3.0067009162E8, 2266110.0, 101.067281, 3.029491748E8, 12973.18, 0.0, 0.0, , 0.0, , , 
					preparedStatement.setString(1, arreglo[x][0]); //	Tipo_inver varchar(50),
					preparedStatement.setString(2, arreglo[x][1]); //   Tv varchar(50),
					preparedStatement.setString(3, arreglo[x][2]); //   Emisora varchar(50),
					preparedStatement.setString(4, arreglo[x][3]); //   Serie varchar(50),
					preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal(arreglo[x][4]):null); // Titulos numeric(18,2),
					preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5])? new BigDecimal(arreglo[x][5]):null); // Costo numeric(18,2),

					preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):null); // Interes_acumulado numeric(18,2),
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):null); // Precio_sucio numeric(18,6),
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):null); // Valor_razonable numeric(18,2),
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][10])? new BigDecimal(arreglo[x][10]):null); // Resultado_por_valuacion numeric(18,2),
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]):null); //Prima numeric(18,2),
					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][12]) ? new BigDecimal(arreglo[x][12]):null); //Tasa_Prima decimal(7,4),
					preparedStatement.setDate(13,util.isDateValid(arreglo[x][13],"dd/MM/yyyy") ? new java.sql.Date(formatter2.parse(arreglo[x][13]).getTime()):null); //Fecha_operacion date,
					preparedStatement.setInt(14,util.isNumericDecimal(arreglo[x][14]) ? (int)Float.parseFloat(arreglo[x][14]):0); //Plazo numeric(18),
					preparedStatement.setDate(15,util.isDateValid(arreglo[x][15],"dd/MM/yyyy") ? new java.sql.Date(formatter2.parse(arreglo[x][15]).getTime()):null); //Fecha_liquidacion date,
					preparedStatement.setString(16, arreglo[x][16]); //Contraparte varchar(200),
					preparedStatement.setString(17, arreglo[x][17]); //Consecutivo varchar(50),
					preparedStatement.setString(18,fondo); //Fondo varchar(50),
					preparedStatement.setDate(19,new java.sql.Date(dateArchivo.getTime())); //Fecha_archivo, varchar(100),>)

					//				nuevas columnas
					preparedStatement.setBigDecimal(20,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):null);	  // Costo_promedio_unit numeric(18,6)	
					preparedStatement.setBigDecimal(21,util.isNumericDecimal(arreglo[x][18]) ? new BigDecimal(arreglo[x][18]):null);  // Tasa numeric(18,6)
					preparedStatement.setBigDecimal(22,util.isNumericDecimal(arreglo[x][19]) ? new BigDecimal(arreglo[x][19]):null);  // Titulos_emision numeric(18,0)
					preparedStatement.setBigDecimal(23,util.isNumericDecimal(arreglo[x][20]) ? new BigDecimal(arreglo[x][20]):null);  // Dias_por_vencer numeric(18,0)
					preparedStatement.setString(24, arreglo[x][21]);  																  // Codigo_identificacion varchar(14)
					preparedStatement.setBigDecimal(25,util.isNumericDecimal(arreglo[x][22]) ? new BigDecimal(arreglo[x][22]):null);  // Titulos_liquidados numeric(18, 0)
					preparedStatement.setBigDecimal(26,util.isNumericDecimal(arreglo[x][23]) ? new BigDecimal(arreglo[x][23]):null);  // Titulos_liquidados numeric(18, 0)	
					preparedStatement.addBatch();
				}
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
			}
		} catch (ParseException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}

	@Override
	public List<Cartera24HVO> consultaRegistros(Date fechaArchivo, String fondo){
		List<Cartera24HVO> registros = null;
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		Connection dbConnection = dataBase.getConnection();
		Statement msjs = dataBase.getStatement();
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");	
		ResultSet result;

		try {
			sb.append("SELECT *");
			sb.append(" FROM Cartera24H c ");
			sb.append("WHERE c.fecha_archivo  = '").append(formatter2.format(fechaArchivo)).append("'");
			sb.append(" AND fondo = '").append(fondo).append("'");

			result = msjs.executeQuery(sb.toString());

			if(result != null){
				registros = new ArrayList<Cartera24HVO>();

				while (result.next()){
					Cartera24HVO registroCartera = new Cartera24HVO();

					registroCartera.setTipoInver(result.getString(1));
					registroCartera.setTv(result.getString(2));
					registroCartera.setEmisora(result.getString(3));
					registroCartera.setSerie(result.getString(4));

					registroCartera.setTitulos(result.getBigDecimal(5).doubleValue());
					registroCartera.setCosto(result.getBigDecimal(6).doubleValue());
					registroCartera.setInteresAcomulado(result.getBigDecimal(7).doubleValue());
					registroCartera.setPrecioSucio(result.getBigDecimal(8).doubleValue());
					registroCartera.setValorRazonable(result.getBigDecimal(9).doubleValue());
					registroCartera.setResultadoPorValuacion(result.getBigDecimal(10).doubleValue());
					registroCartera.setPrima(result.getBigDecimal(11).doubleValue());
					registroCartera.setTasaPrima(result.getBigDecimal(12).doubleValue());

					registroCartera.setFechaOperacion(result.getDate(13));
					registroCartera.setPlazo(result.getLong(14));
					registroCartera.setFechaLiquidacion(result.getDate(15));

					registroCartera.setContraparte(result.getString(16));
					registroCartera.setConcecutivo(result.getString(17));
					registroCartera.setFondo(result.getString(18));

					registroCartera.setCostoPromedioUnit(result.getBigDecimal(20).doubleValue());
					registroCartera.setTasa(result.getBigDecimal(21).doubleValue());					

					registroCartera.setTitulosEmision(result.getLong(22));
					registroCartera.setDiasPorVencer(result.getLong(23));
					registroCartera.setCodigoIdentificacion(result.getString(24));
					registroCartera.setTitulosLiquidados(result.getLong(25));
					registroCartera.setPlazoCupon(result.getLong(26));

					registroCartera.setFechaArchivo(result.getDate(19));

					registroCartera.setInstrumento(registroCartera.getTv()+"_"+registroCartera.getEmisora()+"_"+registroCartera.getSerie());

					registros.add(registroCartera);
				}

			}		

		}catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla archivo_tipo_curvas", ex);
		}finally{
			dataBase.cerrarConexion();
		}

		return registros;
	}

	@Override
	public Double obtenerTotalCartera(Date dia) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		Statement msjs = baseDatos.getStatement();
		Connection dbConnection = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		StringBuilder sb = new StringBuilder();
		ResultSet result = null;
		BigDecimal resultado = null;
		
		sb.append("SELECT sum(valor_razonable) as total ");
		sb.append("FROM cartera24H ");
		sb.append("WHERE fecha_archivo = '" + formatter.format(dia) + "' ");
		
		
		try {
			dbConnection = baseDatos.getConnection();
			result = msjs.executeQuery(sb.toString());
			
			if(result != null){	
				while (result.next()) {
					resultado = new BigDecimal(result.getBigDecimal(1).doubleValue());
				}				
			}
		} catch (SQLException sqlEx) {
			LOGGER.error("Error al obtener informacion de Cartera24H", sqlEx);
		}finally{
			baseDatos.cerrarConexion();
		}		
		
		return resultado.doubleValue();
	}

	@Override
	public Integer gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService) {

		String errores ="";
		boolean resultadoTotal = false;
		
		
		if(archivoVO.getListaArchivoVO() != null && !archivoVO.getListaArchivoVO().isEmpty()){
			
			for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){
				File archivoLocal  =  null;
				InputStream inputStream = null;
				boolean resultado  = false;
				boolean existeArchivo = true;
				try { 
					if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {
						
						cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
						archivoLocal  =  new File(proceso.getRutaLocal()+ proceso.getNombreArchivo());
						if(archivoLocal != null && archivoLocal.exists() ) {
							inputStream = FileUtils.openInputStream(archivoLocal);
							String[][] datos = archivoService.lecturaXLS_CeldasDerechos(proceso.getRutaLocal() + proceso.getNombreArchivo(), inputStream, 0, proceso.getColumnasNum(), 0);
							if(datos != null){
								    
								if(!this.insertaTablaPS(datos, proceso.getNombreTabla(), proceso.getColumnasNum(), proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getStrFechaArchivo())) {
									LOGGER.error("error al insertar el archivo " + proceso.getNombreArchivo());
									errores +=", error al insertar el archivo " + proceso.getNombreArchivo() + " ";
								}else {
									resultado  = true;
								}
							}else {
								LOGGER.error("error al procesar el archivo " + proceso.getNombreArchivo());
								errores +=", error al procesar el archivo " + proceso.getNombreArchivo() + " ";
							}	
						}else {
							existeArchivo = false;
						}
					}else {
						LOGGER.info( "El subproceso " + proceso.getClaveArchivo() + " del proceso " +  proceso.getCvePadre() + " ya fue cargado con exito.");	
					}
				} catch (IOException e) {
					LOGGER.error("error al leer el archivo " + proceso.getNombreArchivo());
					errores +=", error al leer el archivo  " + proceso.getNombreArchivo() + " ";
					e.printStackTrace();
					
				}finally {
					if(inputStream != null)
						try {
							inputStream.close();
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
				}
				if (archivoVO.getReProceso()) {
					if(!resultado) {
						if(existeArchivo)// no existe un archivo
							resultadoTotal = true;
						cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
					} else {
							resultadoTotal = resultado;
						cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
					}
				}else {
					LOGGER.debug("no es reproceso: " + resultado);
					if(!resultado) {
						resultadoTotal = resultado;
						LOGGER.debug("actualiza incompleto: " );
						cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
					} else {
						cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
						LOGGER.debug("actualiza carga exitosa: " );
					}
				}
			}
			
			if(!resultadoTotal)
				throw new BusinessException (archivoVO, 116,errores);
		}else {
			throw new BusinessException (archivoVO, 117,"proceso no contiene a sus subprocesos");
		}

		return 1;
	}
	
	@Override
	public Integer gestionaInsert_fondo_cartera(ArchivoVO archivoVO, ArchivoService archivoService) {
		LOGGER.debug("ArchivoVO 1006 :  "  + archivoVO.toString());
		String errores ="";
		boolean resultadoTotal = true;
		
		
		List <AlertaVO> listaAlertas = new ArrayList <>() ;
		
		if(archivoVO.getListaArchivoVO() != null && !archivoVO.getListaArchivoVO().isEmpty()){
			
			for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){
				File archivoLocal  =  null;
				InputStream inputStream = null;
				boolean resultado  = false;
				boolean existeArchivo = true;
				try { 
					if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {
						
						cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
						archivoLocal  =  new File(proceso.getRutaLocal()+ proceso.getNombreArchivo());
						if(archivoLocal != null && archivoLocal.exists() ) {
						
							inputStream = FileUtils.openInputStream(archivoLocal);
							String[][] datos = archivoService.lecturaXLS_Celdas_fondo_cartera(proceso.getRutaLocal() + proceso.getNombreArchivo(), inputStream, 0, proceso.getColumnasNum(), 0);
							if(datos != null){
								    
								if(!this.insertaTablaPS(datos, proceso.getNombreTabla(), proceso.getColumnasNum(), proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getStrFechaArchivo())) {
									LOGGER.error("error al insertar el archivo " + proceso.getNombreArchivo());
									errores +=", error al insertar el archivo " + proceso.getNombreArchivo() + " ";
									
									AlertaVO alerta = new AlertaVO();
									alerta.setType(Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
									alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_CARTERA)));
									alerta.setIdArchivoVO(proceso.getClaveArchivo());
									listaAlertas.add(alerta);
									
								}else {
									resultado  = true;
								}
							}else {
								LOGGER.error("error al procesar el archivo " + proceso.getNombreArchivo());
								errores +=", error al procesar el archivo " + proceso.getNombreArchivo() + " ";
								AlertaVO alerta = new AlertaVO();
								alerta.setType(Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_CARTERA)));
								alerta.setIdArchivoVO(Constantes.FONDO_CARTERA);
								listaAlertas.add(alerta);
							}	
						}else {
							existeArchivo = false;
							AlertaVO alerta = new AlertaVO();
							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
							alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_CARTERA)));
							alerta.setIdArchivoVO(proceso.getClaveArchivo());
							listaAlertas.add(alerta);
						}
					}else {
						LOGGER.debug( "El subproceso " + proceso.getClaveArchivo() + " del proceso " +  proceso.getCvePadre() + " ya fue cargado con exito.");	
					}
				} catch (IOException e) {
					LOGGER.error("error al leer el archivo " + proceso.getNombreArchivo());
					errores +=", error al leer el archivo  " + proceso.getNombreArchivo() + " ";
					AlertaVO alerta = new AlertaVO();
					alerta.setType(Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
					alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_CARTERA)));
					alerta.setIdArchivoVO(proceso.getClaveArchivo());
					listaAlertas.add(alerta);
					e.printStackTrace();
					
				}finally {
					if(inputStream != null)
						try {
							inputStream.close();
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
				}

			
				
					
				if(!resultado) {
					resultadoTotal = resultado;
					cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				} else {
					LOGGER.info( proceso.getClaveArchivo() + " actualiza en exito resultado total :  " + resultadoTotal );
					cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);

				}
				
			}
			
			LOGGER.info("el resultado total " + resultadoTotal);
			if(!resultadoTotal) {
				archivoVO.setListAlertaVO(listaAlertas);
				LOGGER.info("** lista de alertas " + archivoVO.getListAlertaVO() );
				throw new BusinessException (archivoVO, 116,errores);
			}
		}else {
			throw new BusinessException (archivoVO, 117,"proceso no contiene a sus subprocesos");
		}
		return 1;
	}
}
