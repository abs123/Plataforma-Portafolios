/**
 * 
 */
package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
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
import com.pro.calculadoras.services.DetalleBalanzaService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class DetalleBalanzaServiceImpl implements DetalleBalanzaService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DetalleBalanzaServiceImpl.class);
	
	@Autowired
	private Util util;
	
	@Override
	public void gestionaInsert(ArchivoVO procesoPadre, List<ArchivoVO> subprocesos, String numProcesos, Boolean reproceso, ArchivoService archivoService) throws BusinessException  {
		boolean resultadoTotal = false;
		List<AlertaVO> listaAlertas = new ArrayList<>();
		int subprocesosOK =0;
		int subprocesosError = 0;
		
		
		if(subprocesos != null && !subprocesos.isEmpty()){
			for(ArchivoVO proceso: subprocesos){
				AlertaVO alerta = new AlertaVO();
				alerta.setIdArchivoVO(procesoPadre.getClaveArchivo());
				
				File archivoLocal  =  null;
				InputStream inputStream = null;
				
				try { 
					archivoLocal  =  new File(proceso.getRutaLocal()+ proceso.getNombreArchivo());
					if(archivoLocal != null ) {
						inputStream = FileUtils.openInputStream(archivoLocal);
						String[][] datos = archivoService.lecturaXLS_Dropbox(proceso.getRutaLocal() + proceso.getNombreArchivo(), inputStream, 6, proceso.getColumnasNum(), 0);
						if(datos != null){
							if(!insertaTablaDetalleBalanza(datos, proceso.getNombreTabla(), proceso.getColumnasNum(), proceso.getClaveArchivo(), proceso.getNombreArchivo(), proceso.getDateFechaArchivo(), proceso.getFondo())){    
								alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_SUBPROCESO.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&",  procesoPadre.getClaveArchivo().toString()));
								alerta.setEsSubproceso(true);
								listaAlertas.add(alerta);
								subprocesosError ++;
								
								LOGGER.error("error al insertar el archivo " + proceso.getNombreArchivo());
							
							}else {
								resultadoTotal = true;
								subprocesosOK ++;
								alerta.setType(Constantes.EDOTRAN_CARGAEXITOSA);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_SUBPROCESO_EXITO.replace("@@@@", proceso.getFondo().toString()).replace("&&&&",  procesoPadre.getClaveArchivo().toString()));
								alerta.setEsSubproceso(true);
								listaAlertas.add(alerta);
								
							
							}
						}else {
							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);							
							alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_SUBPROCESO.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&",  procesoPadre.getClaveArchivo().toString()));
							alerta.setEsSubproceso(true);
							listaAlertas.add(alerta);
							subprocesosError ++;
						
							LOGGER.error("error al procesar el archivo " + proceso.getNombreArchivo());
						}	
					}
				} catch (IOException e) {
					alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
					alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_SUBPROCESO.replace("@@@@", proceso.getNombreArchivo()).replace("&&&&",  procesoPadre.getClaveArchivo().toString()));
					alerta.setEsSubproceso(true);
					listaAlertas.add(alerta);
					subprocesosError ++;
					resultadoTotal = false;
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

			}
			
			if (procesoPadre.getListaArchivoVO().size() > 0 && procesoPadre.getListaArchivoVO().size()== subprocesosOK) {
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_EXITO.replace("@@@@",  procesoPadre.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_CARGAEXITOSA);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}else if(procesoPadre.getListaArchivoVO().size() > 0 && procesoPadre.getListaArchivoVO().size()== subprocesosError){
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@",  procesoPadre.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}else if(procesoPadre.getListaArchivoVO().size() > 0 ){
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_INCOMPLETO.replace("@@@@",  procesoPadre.getClaveArchivo().toString()));
				alertaGral.setType(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
			}
			LOGGER.info(listaAlertas.toString());
			procesoPadre.setListAlertaVO(listaAlertas);
			LOGGER.info("el resultado total es " + resultadoTotal);
			if(!resultadoTotal) {
				throw new BusinessException (procesoPadre, 160,"Se encontraron errores");
			}else {
				LOGGER.info("Se proceso de manera exitosa " + procesoPadre.getNombreArchivo());
			}
		}else {
			AlertaVO alertaGral = new AlertaVO();
			alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
			alertaGral.setMessage("Proceso "+ procesoPadre.getClaveArchivo() + " no contiene a sus subprocesos");
			alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
			listaAlertas.add(alertaGral);
			procesoPadre.setListAlertaVO(listaAlertas);
			
			throw new BusinessException (procesoPadre, 161,"proceso no contiene a sus subprocesos");
		}
	}
	
	private boolean insertaTablaDetalleBalanza (String[][] arreglo, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			Date fecha, String fondo){
		boolean resultado = true;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		
		int pos = 0;
		int x = 0;
		String serie = null;
		
		try{
			String insertTableSQL = "INSERT INTO DetalleBalanza (Fecha_archivo, Mayor, Niv_2, Niv_3, Niv_4, Niv_5, Niv_6,"
					+ " Saldo_anterior, Cargos, Abonos, Saldo_actual, Descripcion, Tipo_valor, Emisora, Serie, Clase," 
					+ " Intermediario, Consecutivo, Tipo_posicion, Regimen, Tipo, Fondo) VALUES"
					+ " (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( x = pos; x < arreglo.length; x++) {
				if(arreglo[x][0] != null){
					preparedStatement.setDate(1,  new java.sql.Date(fecha.getTime()));
					
					preparedStatement.setInt(2, util.isNumericInt(arreglo[x][0]) ? Integer.parseInt(arreglo[x][0].substring(0, arreglo[x][0].indexOf("."))) : 0);
					preparedStatement.setInt(3, util.isNumericInt(arreglo[x][1]) ? Integer.parseInt(arreglo[x][1].substring(0, arreglo[x][1].indexOf("."))) : 0);
					preparedStatement.setInt(4, util.isNumericInt(arreglo[x][2]) ? Integer.parseInt(arreglo[x][2].substring(0, arreglo[x][2].indexOf("."))) : 0);
					preparedStatement.setInt(5, util.isNumericInt(arreglo[x][3]) ? Integer.parseInt(arreglo[x][3].substring(0, arreglo[x][3].indexOf("."))) : 0);
					preparedStatement.setInt(6, util.isNumericInt(arreglo[x][4]) ? Integer.parseInt(arreglo[x][4].substring(0, arreglo[x][4].indexOf("."))) : 0);
					preparedStatement.setInt(7, util.isNumericInt(arreglo[x][5]) ? Integer.parseInt(arreglo[x][5].substring(0, arreglo[x][5].indexOf("."))) : 0);
					
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][6]):new BigDecimal(0));
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][7]):new BigDecimal(0));
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][8]):new BigDecimal(0));
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]):new BigDecimal(0));
					
					preparedStatement.setString(12, arreglo[x][10] != null && !arreglo[x][10].isEmpty() && arreglo[x][10].trim() != "" ? arreglo[x][10].trim():null);
					preparedStatement.setString(13, arreglo[x][11] != null && !arreglo[x][11].isEmpty() && arreglo[x][11].trim() != "" ? util.isNumericDecimal(arreglo[x][11])? arreglo[x][11].trim().replace(".0", ""): arreglo[x][11].trim():null);
					preparedStatement.setString(14, arreglo[x][12] != null && !arreglo[x][12].isEmpty() && arreglo[x][12].trim() != "" ? arreglo[x][12].trim():null);
					
					if (arreglo[x][13] != null && !arreglo[x][13].isEmpty()){
						if(arreglo[x][13].contains("."))
							serie = arreglo[x][13].trim().substring(0, arreglo[x][13].indexOf("."));
						else
							serie = arreglo[x][13].trim();	
					}
					preparedStatement.setString(15, arreglo[x][13] != null && !arreglo[x][13].isEmpty() ? serie :null);
					preparedStatement.setString(16, arreglo[x][14] != null && !arreglo[x][14].isEmpty() && arreglo[x][14].trim() != "" ? arreglo[x][14].trim():null);
					preparedStatement.setString(17, arreglo[x][15] != null && !arreglo[x][15].isEmpty() && arreglo[x][15].trim() != "" ? arreglo[x][15].trim():null);
					preparedStatement.setString(18, arreglo[x][16] != null && !arreglo[x][16].isEmpty() && arreglo[x][16].trim() != "" ? arreglo[x][16].trim():null);
					preparedStatement.setString(19, arreglo[x][17] != null && !arreglo[x][17].isEmpty() && arreglo[x][17].trim() != "" ? arreglo[x][17].trim():null);
					preparedStatement.setString(20, arreglo[x][18] != null && !arreglo[x][18].isEmpty() && arreglo[x][18].trim() != "" ? arreglo[x][18].trim():null);
					preparedStatement.setString(21, arreglo[x][19] != null && !arreglo[x][19].isEmpty() && arreglo[x][19].trim() != "" ? arreglo[x][19].trim():null);
					preparedStatement.setString(22, fondo);
					
					preparedStatement.addBatch();	
//					if (arreglo[x][10] != null)
//					LOGGER.info("Elemento a insertar: Descripcion = " + arreglo[x][10].trim() + "--"
//							+ arreglo[x][11] +  "--"
//							+ arreglo[x][12] +  "--"
//							+ arreglo[x][13] +  "--"
//							+ arreglo[x][14] +  "--"
//							+ arreglo[x][15] +  "--"
//							+ arreglo[x][16] +  "--"
//							+ arreglo[x][17] +  "--"
//							+ arreglo[x][18] +  "--"
//							+ arreglo[x][19] 
//							);
//					preparedStatement.executeBatch();
//					preparedStatement.clearBatch();		
//					
				}
				
			}
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();			
			
		}catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn( "Error : insertaTablaDetalleBalanza", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn("Error : insertaTablaDetalleBalanza", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.error("Error : insertaTablaDetalleBalanza", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.error("Error : insertaTablaDetalleBalanza", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		
		return resultado;
	}

}
