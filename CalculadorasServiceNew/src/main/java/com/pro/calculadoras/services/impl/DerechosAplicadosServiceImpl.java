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

import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.DerechosAplicadosService;
import com.pro.calculadoras.services.DropboxService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.vo.DerechosAplicadosVO;

@Service
public class DerechosAplicadosServiceImpl implements DerechosAplicadosService {


	private final static Logger LOGGER = LoggerFactory.getLogger(DerechosAplicadosServiceImpl.class);
	
	@Autowired
	private Util util;

	@Autowired
	private DropboxService dropboxService;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Override
	public Integer gestionaInsert(ArchivoVO archivoVO, List<ArchivoVO> subprocesos, Boolean reproceso, ArchivoService archivoService) throws BusinessException  {
		List<AlertaVO> listaAlertas = new ArrayList<>();
		boolean resultadoTotal = false;
		int subprocesosOK =0;
		int subprocesosError = 0;
		
		if(subprocesos != null && !subprocesos.isEmpty()){
			
			for(ArchivoVO proceso: subprocesos){
				AlertaVO alerta = new AlertaVO();
				alerta.setIdArchivoVO(archivoVO.getClaveArchivo());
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
								    
								if(!insertaTablaDerechos(datos ,proceso.getNombreTabla(), proceso.getColumnasNum(), proceso.getClaveArchivo(), proceso.getRutaDescarga(), proceso.getStrFechaArchivo(), proceso.getFondo())){
									subprocesosError ++;
									LOGGER.error("error al insertar el archivo " + proceso.getNombreArchivo());
									alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
									alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_SUBPROCESO.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
									alerta.setEsSubproceso(true);
									listaAlertas.add(alerta);
								}else {
									resultado  = true;
									subprocesosOK ++;
									alerta.setType(Constantes.EDOTRAN_CARGAEXITOSA);
									alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_SUBPROCESO_EXITO.replace("@@@@", proceso.getFondo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
									alerta.setEsSubproceso(true);
									listaAlertas.add(alerta);
								}
							}else {
								LOGGER.error("error al procesar el archivo " + proceso.getNombreArchivo());
								subprocesosError ++;
								alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_SUBPROCESO.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
								alerta.setEsSubproceso(true);
								listaAlertas.add(alerta);
							}	
						}else {
							existeArchivo = false;
							subprocesosError ++;
							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
							alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_NO_EXISTE.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
							alerta.setEsSubproceso(true);
							listaAlertas.add(alerta);
							
							LOGGER.error("error al leer el archivo " + proceso.getNombreArchivo());
						}
					}else {
						LOGGER.info( "El subproceso " + proceso.getClaveArchivo() + " del proceso " +  proceso.getCvePadre() + " ya fue cargado con exito.");	
					}
				} catch (IOException e) {
					subprocesosError ++;
					alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
					alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_NO_EXISTE.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
					alerta.setEsSubproceso(true);
					listaAlertas.add(alerta);
					
					LOGGER.error("error al leer el archivo " + proceso.getNombreArchivo());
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
					cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
				}
			}
			
			if (archivoVO.getListaArchivoVO().size() > 0 && archivoVO.getListaArchivoVO().size()== subprocesosOK) {
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_EXITO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_CARGAEXITOSA);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}else if(archivoVO.getListaArchivoVO().size() > 0 && archivoVO.getListaArchivoVO().size()== subprocesosError){
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}else if(archivoVO.getListaArchivoVO().size() > 0 ){
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_INCOMPLETO.replace("@@@@",  archivoVO.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}
			
			LOGGER.info(listaAlertas.toString());
			archivoVO.setListAlertaVO(listaAlertas);
			
			if(!resultadoTotal) {
				throw new BusinessException (archivoVO, 116,"termino con errores");
			}
		}else {
			AlertaVO alertaGral = new AlertaVO();
			alertaGral.setIdArchivoVO(archivoVO.getClaveArchivo());
			alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_SUBPROCESO_FALTANTES.replace("@@@@", archivoVO.getClaveArchivo().toString()));
			alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
			listaAlertas.add(alertaGral);
			archivoVO.setListAlertaVO(listaAlertas);
			
			throw new BusinessException (archivoVO, 117,"proceso no contiene a sus subprocesos");
		}

		return 1;
	}


	@Override
	public boolean insertaTablaDerechos(String[][] array, String tabla, int columnas, int ct_arch_cve,
			String archnomreal, String fecha, String fondo) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		String arreglo[][];
		arreglo = array;
		int pos = 0;
		boolean resultado = true;

		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy");	
		SimpleDateFormat formatter3 = new SimpleDateFormat("yyyy-MM-dd");	

		Util util = new Util();
		/*
		Fecha_archivo date 
		Fondo varchar(8) 
	 	Derecho varchar(64) 
		Cuenta varchar(12)   
		Emisora_serie varchar(32) 
		Emisora varchar(16) 
		Serie varchar(16) 
		Nueva_emisora_serie varchar(32) 
		Nueva_emisora varchar(16) 
		Nueva_serie varchar(16) 
		Cupon int 
		Nuevo_cupon int 
		Posicion bigint 
		Nueva_posicion bigint 
		Precio numeric(18,6) 
		Razon numeric(18,2) 
		Importe_bruto numeric(18,2) 
		Impuesto numeric(18,2) 
		Porciento_posicion numeric(18,6) 
		Acciones_nuevas bigint 
		Ex_cupon date 
		Liquidacion date 
		 */
		try {
			String insertTableSQL = "INSERT INTO DerechosAplicados (Fecha_archivo, Fondo, Derecho, Cliente, Cuenta, Emisora_serie, Emisora, Serie,"
					+ "Nueva_emisora_serie, Nueva_emisora, Nueva_serie, Cupon, Nuevo_cupon, Posicion, Nueva_posicion, Precio, Razon,"
					+ "Importe_bruto, Impuesto, Porciento_posicion, Acciones_nuevas, Ex_cupon, Liquidacion, Importe_inicial_neto, Premio)  VALUES "
					+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	      
			dbConnection = baseDatos.getConnection();

			if(arreglo.length > 0 ){
				preparedStatement = dbConnection.prepareStatement(insertTableSQL);

				for (int x = pos; x < arreglo.length -1 ; x++) {				
					if(arreglo[x][1] != null && arreglo[x][2] != null){
						preparedStatement.setDate(1, fecha != "" && fecha != null  ? new java.sql.Date(formatter.parse(fecha).getTime()):null); //Fecha_archivo
						preparedStatement.setString(2, fondo); //Fondo									
						preparedStatement.setString(3, (arreglo[x][1]).trim()); //Derecho
						preparedStatement.setString(4, (arreglo[x][2]).trim()); //Cliente
						preparedStatement.setString(5, arreglo[x][3]); //Cuenta					
						List<String> datos= util.obtieneSubcadenas(arreglo[x][4], "-");
						//				preparedStatement.setString(5, (arreglo[x][3]).trim()); 	
						preparedStatement.setString(6, datos.get(0).trim() + "-" + datos.get(1)); //Emisora_serie	
						if(datos != null && !datos.isEmpty()){
							preparedStatement.setString(7, (datos.get(0)).trim()); //Emisora
							preparedStatement.setString(8, datos.get(1)); //Serie
						}
						datos= util.obtieneSubcadenas(arreglo[x][5], "-");
						//				preparedStatement.setString(8, (arreglo[x][4]).trim()); 
						preparedStatement.setString(9, datos.get(0).trim() + "-" + datos.get(1)); //Nueva_emisora_serie
						if(datos != null && !datos.isEmpty()){
							preparedStatement.setString(10, (datos.get(0)).trim()); //Nueva_emisora
							preparedStatement.setString(11, datos.get(1)); //Nueva_serie
						}

						preparedStatement.setLong(12, Integer.parseInt(arreglo[x][6]));	//Cupon
						preparedStatement.setLong(13, Integer.parseInt(arreglo[x][7]));	//Nuevo cupon
						String valor = util.quitarComas(arreglo[x][8]).replace(".", "");
						preparedStatement.setLong(14,new Long(util.quitarComas(arreglo[x][8]).replace(".", "")));	//Posicion
						valor = util.quitarComas(arreglo[x][9]).replace(".", "");
						preparedStatement.setLong(15,new Long(util.quitarComas(arreglo[x][9]).replace(".", "")));  	//Nueva_posicion

						preparedStatement.setBigDecimal(16, util.isNumericDecimal(util.quitarComas(arreglo[x][10])) ? new BigDecimal(arreglo[x][10]):null); //Precio
						preparedStatement.setBigDecimal(17, util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]):null); //Razon

						preparedStatement.setBigDecimal(18, util.isNumericDecimal(util.quitarComas(arreglo[x][12])) ? new BigDecimal(util.quitarComas(arreglo[x][12])):null); //Importe_bruto
						preparedStatement.setBigDecimal(19, util.isNumericDecimal(arreglo[x][13]) ? new BigDecimal(arreglo[x][13]):null); //Impuesto
						preparedStatement.setBigDecimal(20, util.isNumericDecimal(arreglo[x][14]) ? new BigDecimal(arreglo[x][14]):null); //Porciento_posicion
						preparedStatement.setLong(21,new Long(arreglo[x][15].replace(".", "")));  //acciones_nuevas
						
						if (arreglo[x][16] != null && arreglo[x][16] != "") {//Ex_cupon
							try {
					            Integer.parseInt(arreglo[x][16]);
					            preparedStatement.setDate(22,  new java.sql.Date(Long.parseLong(arreglo[x][16].trim()))); 
					        } catch (NumberFormatException excepcion) {
					        	preparedStatement.setDate(22, new java.sql.Date(formatter3.parse(arreglo[x][16]).getTime())); 
					        }
						}else {
							preparedStatement.setDate(22,null);
						}
						if (arreglo[x][17] != null && arreglo[x][17] != "") { //Liquidacion
							try {
					            Integer.parseInt(arreglo[x][17]);
					            preparedStatement.setDate(23,  new java.sql.Date(Long.parseLong(arreglo[x][17].trim()))); 
					        } catch (NumberFormatException excepcion) {
					        	preparedStatement.setDate(23, new java.sql.Date(formatter3.parse(arreglo[x][17]).getTime())); 
					        }
						}else {
							preparedStatement.setDate(23,null);
						}
						preparedStatement.setBigDecimal(24, util.isNumericDecimal(util.quitarComas(arreglo[x][18])) ? new BigDecimal(util.quitarComas(arreglo[x][18])):null); //Importe_inicial_neto
						preparedStatement.setBigDecimal(25, util.isNumericDecimal(util.quitarComas(arreglo[x][19])) ? new BigDecimal(util.quitarComas(arreglo[x][19])):null); //Premio

						preparedStatement.addBatch();
						//						LOGGER.info("El proceso agregar en la base de datos: " + arreglo[x][4] );
						//						preparedStatement.executeBatch();
						//						preparedStatement.clearBatch();
					}				
				}

				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
			}

		}catch (SQLException e) {
			LOGGER.error( "Error : insertaTablaDerechos", e);			
			resultado = false;
		} catch (ParseException e) {
			LOGGER.error("Error : insertaTablaDerechos", e);			
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();			
		}
		if(resultado)
			LOGGER.info("SE cargaron correctamente los datos del archivo " + archnomreal + " en la tabla DerechosAplicados");			
		return resultado;
	}

	private Boolean getDropboxFiles(List<ArchivoVO> archivos, String fecha){
		Boolean resultado = false;
		String nombreruta = null;
		for(int i = 0; i< archivos.size(); i++){
			nombreruta = util.getDROPBOX_HOME() + archivos.get(i).getNombreArchivo().replace(util.getAAAAMMDD(), fecha);
			archivos.get(i).setArchivoDropbox(dropboxService.downloadFile(nombreruta));
			if(archivos.get(i).getArchivoDropbox() != null)
				resultado = true;
			else
				LOGGER.info("No se encntró el archivo en la ruta " + nombreruta + " en dropbox. ");				
		}
		return resultado;
	}

	@Override
	public List<DerechosAplicadosVO> consultaRegistros(Date fechaArchivo, String fondo){
		List<DerechosAplicadosVO>  resultado = null;
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		List<ArchivoVO> procesosCurvas = null;
		Connection dbConnection = dataBase.getConnection();
		Statement msjs = dataBase.getStatement();
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");	
		ResultSet result;

		try {
			sb.append("SELECT *");
			sb.append(" FROM DerechosAplicados d ");
			sb.append("WHERE d.fecha_archivo  = '").append(formatter2.format(fechaArchivo)).append("'");
			sb.append(" AND fondo = '").append(fondo).append("'");
			result = msjs.executeQuery(sb.toString());

			if(result != null){
				resultado = new ArrayList<DerechosAplicadosVO>();

				while (result.next()){
					DerechosAplicadosVO derecho = new DerechosAplicadosVO(); 
					derecho.setFondo(result.getString(2));
					derecho.setDerecho(result.getString(3));
					derecho.setCuenta(result.getString(4));
					derecho.setEmisoraSerie(result.getString(5));
					derecho.setEmisora(result.getString(6));
					derecho.setSerie(result.getString(7));
					derecho.setNuevaEmisoraSerie(result.getString(8));
					derecho.setNuevaEmisora(result.getString(9));
					derecho.setNuevaSerie(result.getString(10));

					derecho.setCupon(result.getInt(11));
					derecho.setNuevoCupon(result.getInt(12));
					derecho.setPosicion(result.getInt(13));
					derecho.setNuevaPosicion(result.getInt(14));					

					derecho.setPrecio((result.getBigDecimal(15).doubleValue()));
					derecho.setRazon((result.getBigDecimal(16).doubleValue()));
					derecho.setImporteBruto((result.getBigDecimal(17).doubleValue()));
					derecho.setImpuesto((result.getBigDecimal(18).doubleValue()));
					derecho.setPorcientoPosicion((result.getBigDecimal(19).doubleValue()));

					derecho.setAcciones(result.getInt(20));

					derecho.setExCupon(result.getDate(21));
					derecho.setLiquidacion(result.getDate(22));					
					derecho.setFechaArchivo(result.getDate(1));

					resultado.add(derecho);
				}
			}			

		} catch (SQLException ex) {
			LOGGER.error("Error al consultar informacion de tabla DerechosAplicados", ex);
		}finally{
			dataBase.cerrarConexion();
		}

		return resultado;
	}

}
