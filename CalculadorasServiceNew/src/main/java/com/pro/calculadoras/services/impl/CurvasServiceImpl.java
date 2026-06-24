package com.pro.calculadoras.services.impl;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.model.CreacionCadenaInsert;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.CurvasService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.vo.TipoCurvasVO;


@Component
@Scope("prototype")
public class CurvasServiceImpl implements CurvasService {

	private final static Logger LOGGER = LoggerFactory.getLogger(CurvasServiceImpl.class);
	
	@Autowired
	private EstadoTransferService cestadoTransfer;
	
	@Autowired 
	Util util;

	@Override
	public void procesar(ArchivoVO procesoPadre, ArchivoService archivoService) throws BusinessException {
		Boolean resultado = false;
		boolean resultadoTot = true;
		String arreglo[][] = null;
		List<Integer> plazos = null;
		List<AlertaVO> listaAlertas = new ArrayList<>();
		

		LOGGER.info ("------------------------> Lista de subprocesos del archivoVO generico tamaño: " + procesoPadre.getListaArchivoVO().size() );

		if(procesoPadre.getListaArchivoVO() != null && !procesoPadre.getListaArchivoVO().isEmpty()){ 
			plazos = obtenerPlazos();

			for(ArchivoVO curva: procesoPadre.getListaArchivoVO()){			
				LOGGER.info("Entro al subproceso: " + curva.getClaveArchivo());
				if(procesoPadre.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(curva.getClaveArchivo(), curva.getStrFechaArchivo(), null)) {
					LOGGER.info("entro a procesar---->>>" + curva.toString());
					AlertaVO alerta = new AlertaVO();
					alerta.setIdArchivoVO(curva.getClaveArchivo());
					
					cestadoTransfer.insertarEstadoTransfer(curva, Constantes.EDOTRAN_EN_PROCESO);
					if(curva.getClaveArchivo() == 200) {
						plazos = getPlazos360();
					}
					
					List<TipoCurvasVO> tipoCurva=  getTipoCurvas(curva.getClaveArchivo());	
					
					arreglo = archivoService.lecturaCSV_Curva(curva.getRutaLocal() + Constantes.Curvas + File.separator  + curva.getNombreArchivo(), curva, tipoCurva, plazos);
					
					
					if(arreglo != null && arreglo.length >0){
						

						resultado = insertaTablaCurvas(arreglo, curva);

						if(!resultado){
							resultadoTot = false;
							cestadoTransfer.actualizaTopEstadoTransfer(curva.getClaveArchivo(), curva.getStrFechaArchivo(), curva.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
							archivoService.borrarTipoCurvaActual(curva.getClaveArchivo(), curva.getDateFechaArchivo());
						
							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
							alerta.setMessage("error al insertar la informacion del archivo " + curva.getNombreArchivo() +  " del proceso "+ procesoPadre.getClaveArchivo());
							alerta.setEsSubproceso(true);
							listaAlertas.add(alerta);
						}else	
							cestadoTransfer.actualizaTopEstadoTransfer(curva.getClaveArchivo(), curva.getStrFechaArchivo(), curva.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
					}else{ 	
						cestadoTransfer.actualizaTopEstadoTransfer(curva.getClaveArchivo(), curva.getStrFechaArchivo(), curva.getNombreArchivo(), Constantes.EDOTRAN_ARCHIVO_NO_EXISTE_EN_RUTA_LOCAL);
						
						alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
						alerta.setMessage("error al leer el archivo " + curva.getNombreArchivo() +  " del proceso "+ procesoPadre.getClaveArchivo());
						alerta.setEsSubproceso(true);
						listaAlertas.add(alerta);
						
						resultadoTot = false;
					}
				}
			}	
			procesoPadre.setListAlertaVO(listaAlertas);
			if(!resultadoTot){
				
				
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
				if (procesoPadre.getListAlertaVO()== null) {
					alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@",  procesoPadre.getClaveArchivo().toString()));
					alertaGral.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
				}else {
					alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_INCOMPLETO.replace("@@@@",  procesoPadre.getClaveArchivo().toString()));
					alertaGral.setType(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				}
				
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(0,alertaGral);
				procesoPadre.setListAlertaVO(listaAlertas);
				
				throw new BusinessException (procesoPadre, 116,"El proceso "+ procesoPadre.getClaveArchivo() +" termina incompleto");
				
			}else {
				AlertaVO alertaGral = new AlertaVO();
				alertaGral.setIdArchivoVO(procesoPadre.getClaveArchivo());
				alertaGral.setType(Constantes.EDOTRAN_CARGAEXITOSA);
				alertaGral.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_EXITO.replace("@@@@", String.valueOf(procesoPadre.getClaveArchivo())));
				alertaGral.setEsSubproceso(false);
				listaAlertas.add(alertaGral);
				procesoPadre.setListAlertaVO(listaAlertas);
			}
		}else{ 
			LOGGER.info("Proceso cargado con anterioridad o en ejecucion");

			AlertaVO alerta = new AlertaVO();
			alerta.setIdArchivoVO(procesoPadre.getClaveArchivo());
			alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
			alerta.setMessage("Proceso "+ procesoPadre.getClaveArchivo() +" en ejecucion");
			alerta.setEsSubproceso(false);
			listaAlertas.add(alerta);
			procesoPadre.setListAlertaVO(listaAlertas);
		}	
	}


	public boolean insertaTablaCurvas(String datos[][], ArchivoVO curva){
		boolean resultado = true;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		int pos = 0;
		LOGGER.info("Proceso de insersion de curvas");

		try {
			String insertTableSQL = "INSERT INTO Curvas (Curva_cve, Tipo_curva, plazo, valor, Fecha_archivo)"
					+ " VALUES (?,?,?,?,?)";	        
			dbConnection = baseDatos.getConnection();

			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			for ( pos = 0; pos < datos.length; pos++) {

				if(datos[pos][0] != null ){
					preparedStatement.setInt(1, Util.isNumericDecimal(datos[pos][0]) ? (int)Float.parseFloat(datos[pos][0]):null); 
					preparedStatement.setString(2, datos[pos][1]); 
					preparedStatement.setInt(3, Util.isNumericDecimal(datos[pos][2]) ? (int)Float.parseFloat(datos[pos][2]):null);
					preparedStatement.setBigDecimal(4, Util.isNumericDecimal(datos[pos][3]) ? new BigDecimal(datos[pos][3]):null);
					preparedStatement.setDate(5, new java.sql.Date(curva.getDateFechaArchivo().getTime())); 	

					preparedStatement.addBatch();
				}				
			}
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();			
		}	
		catch (Exception e) {
			LOGGER.error("Error : insertaTablaCurvas", e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}		

		return resultado;

	}

	public List<Integer> obtenerPlazos(){
		List<Integer> resultadoPlazos = null;

		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		Statement msjs = dataBase.getStatement();
		ResultSet result;

		try {
			sb.append("select p.Plazo");
			sb.append(" from cat_plazos p  ");

			result = msjs.executeQuery(sb.toString());

			if(result != null){
				resultadoPlazos = new ArrayList<Integer>();

				while (result.next()) {
					resultadoPlazos.add(result.getInt(1));
				}
			}			

		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
		}
		return resultadoPlazos;		
	}

	public List<Integer> getPlazos360(){
		List<Integer> resplazos = new ArrayList<Integer>();
		for(int i = 1; i <= 360; i ++) {
			resplazos.add(i);
		}
		return resplazos;

	}
	private List<TipoCurvasVO> getTipoCurvas(Integer claveArchivo) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		Statement msjs = dataBase.getStatement();
		ResultSet result;
		List<TipoCurvasVO> resultado = null;

		try {
			sb.append("SELECT t.id_arch_cve, t.Tipo_curva, t.Total_renglones, t.Columna_plazo, t.Columna_valor, t.cargar_todo, t.Encabezado");
			sb.append(" FROM archivo_tipo_curvas t ");
			sb.append("WHERE t.id_arch_cve = ").append(claveArchivo);

			result = msjs.executeQuery(sb.toString());

			if(result != null){
				resultado = new ArrayList<TipoCurvasVO>();

				while (result.next()){
					TipoCurvasVO tCurva = new TipoCurvasVO(); 
					tCurva.setIdArchCve(result.getInt(1));
					tCurva.setTipoCurva(result.getString(2));
					tCurva.setTotalRenglones(result.getDouble(3));
					tCurva.setColumnaPlazo(result.getString(4));
					tCurva.setColumnasValor(result.getString(5));
					tCurva.setCargaTodo(result.getBoolean(6));
					tCurva.setEncabezado(result.getBoolean(7));

					resultado.add(tCurva);
				}
			}			

		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla archivo_tipo_curvas", ex);
		}finally{
			dataBase.cerrarConexion();
		}

		return resultado;
	}



}
