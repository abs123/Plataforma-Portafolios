package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.CellType;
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
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.FondoPrecioCargaService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class FondoPrecioCargaServiceImpl implements FondoPrecioCargaService {

	private final static Logger LOGGER = LoggerFactory.getLogger(FondoPrecioCargaServiceImpl.class);

	@Autowired
	private Util util;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Override
	public Integer procesaFondoPrecioCarga(ArchivoVO archivoVO){
		Integer resultado = null;
		
		for (ArchivoVO archivoHijo : archivoVO.getListaArchivoVO()) {
			LOGGER.info("Archivo carga hijo: " + archivoHijo.toString());

			this.gestionaInsert(archivoHijo, archivoVO.getReProceso());

		}

		LOGGER.info( "****Finalizo : PrecioCarga COVAF *** " );
		return resultado;
	}

	private Integer gestionaInsert(ArchivoVO archivoVO,  Boolean reproceso) throws BusinessException {

		String nombreLocal = null;
		Integer estatus = null;
		File dirLocal = null;
		String[][] datos= null;

		nombreLocal = archivoVO.getRutaLocal()+archivoVO.getNombreArchivo();
		dirLocal = new File(nombreLocal);

		LOGGER.info("##########################################Archivo: "+ nombreLocal);

		if (dirLocal.exists()){
			LOGGER.info("entra si existe: " + dirLocal);
			datos = lecturaXLS_CeldasFondo(archivoVO, nombreLocal, archivoVO.getNumeroFilas().intValue(), archivoVO.getColumnasNum(), 0);
			insertaTablaPS(archivoVO, datos);

		}			

		return estatus;
	}	
	
	
	/*Nuevo metodo de inserccion*/
	@Override
	public Integer gestionaInsert_fondo_precio(ArchivoVO archivoVO, ArchivoService archivoService) {
		LOGGER.debug("ArchivoVO 1015 :  "  + archivoVO.toString());
		String errores ="";
		boolean resultadoTotal = true;
		String[][] datos= null;
		String nombreLocal = null;
		
		
		
		
		List <AlertaVO> listaAlertas = new ArrayList <>() ;
		
		if(archivoVO.getListaArchivoVO() != null && !archivoVO.getListaArchivoVO().isEmpty()){
			
			for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){
				File dirLocal = null;
				InputStream inputStream = null;
				boolean resultado  = false;
				boolean existeArchivo = true;
				try { 
					if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {
						
						cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
						nombreLocal = proceso.getRutaLocal()+proceso.getNombreArchivo();
						dirLocal = new File(nombreLocal);
						if(dirLocal != null && dirLocal.exists() ) {
						
							inputStream = FileUtils.openInputStream(dirLocal);
							datos = lecturaXLS_CeldasFondo(archivoVO, nombreLocal, proceso.getNumeroFilas().intValue(), proceso.getColumnasNum(), 0);
							if(datos != null){
								insertaTablaPS(archivoVO, datos);	    
								resultado = true;
							}else {
								resultado = false;
								LOGGER.error("error al procesar el archivo " + proceso.getNombreArchivo());
								errores +=", error al procesar el archivo " + proceso.getNombreArchivo() + " ";
								AlertaVO alerta = new AlertaVO();
								alerta.setType(Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_PRECIO_CARGA)));
								alerta.setIdArchivoVO(Constantes.FONDO_PRECIO_CARGA);
								listaAlertas.add(alerta);
							}	
						}else {
							existeArchivo = false;
							existeArchivo = false;
							AlertaVO alerta = new AlertaVO();
							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
							alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_PRECIO_CARGA)));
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
					alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_ERRONEO.replace("@@@@", String.valueOf(Constantes.FONDO_PRECIO_CARGA)));
					alerta.setIdArchivoVO(Constantes.FONDO_PRECIO_CARGA);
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
				LOGGER.info("Precio carga lista de alertas " + archivoVO.getListAlertaVO() );
				throw new BusinessException (archivoVO, 116,errores);
			}
		}else {
			throw new BusinessException (archivoVO, 117,"proceso no contiene a sus subprocesos");
		}
		return 1;
	}
	
	
	
	
	

	private String[][] lecturaXLS_CeldasFondo(ArchivoVO archivoVO, String nombre, int RowInicio, int totalColumnas, int ColumnaInicio)  throws BusinessException {

		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("##########################################Archivo: "+nombre);

			FileInputStream archivo = new FileInputStream(nombre); 
			if(archivo.available()>0) {
				POIFSFileSystem fs = new POIFSFileSystem(archivo);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				RowTotal= sheet.getPhysicalNumberOfRows();
				LOGGER.info("##########################################RowTotal="+RowTotal +"  RowInicio="+RowInicio+"   totalColumnas="+totalColumnas+ "     ColumnaInicio="+ColumnaInicio + "   totalColumnas="+totalColumnas);
				if((RowTotal - RowInicio )>0) {
					arreglo = new String[RowTotal - RowInicio][totalColumnas];
					Double valor = null;
					DecimalFormat numSinDec = new DecimalFormat("####");
					for(i = RowInicio;i<RowTotal;i++){
						inicio =sheet.getRow(i);	
						if(inicio != null){
							for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
								if(inicio.getCell(clm) != null && inicio.getCell(clm).getCellType() == CellType.NUMERIC && clm == ColumnaInicio ){
									valor = new Double(inicio.getCell(clm).getNumericCellValue());
									arreglo[x][y] = numSinDec.format(valor);
								}else{	
									arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
								}
								y++;
							}
							y=0;
							x++;}
					}
				}
			}
		}catch(Exception e){
			LOGGER.error( "Error en capa DAO ", e);
			e.printStackTrace();
			throw new BusinessException(archivoVO, Constantes.SQL_EXCEPTION ,"Error en capa DAO " + e.getMessage());
		}
		return arreglo;
	}

	public void insertaTablaPS(ArchivoVO archivoVO, String[][] arreglo) throws BusinessException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		int x = 0;
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd/MM/yyyy");	
		
		LOGGER.info("tamanio arreglo" + arreglo.length);

		try {
			if(arreglo != null ) {
				LOGGER.info("####entra a insertar");
				String insertTableSQL = "INSERT INTO PrecioCarga (Fondo, Fecha_archivo, Cartera_valores,Disponible_cuentas_cobrar,Cargos_diferidos, Otros_activos, "
						+ "Total_activos, Saldo_acreedor, Cuentas_por_pagar, Otros_pasivos , Total_pasivos ,  Activos_netos, Acciones_en_circulacion , Precio_contable, "
						+ "Sobre_subvaluacion, Acum_gastos_no_equiparables, Activos_brutos , Precio_mercado)  VALUES "
						+ "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";	 
				dbConnection = baseDatos.getConnection();

				preparedStatement = dbConnection.prepareStatement(insertTableSQL);

				for ( x = 0; x < arreglo.length; x++) {
					//[D, IS, BPA182, 191010, 2997500.0, 3.0067009162E8, 2266110.0, 101.067281, 3.029491748E8, 12973.18, 0.0, 0.0, , 0.0, , , 
					preparedStatement.setString(1, arreglo[x][0]); //	Fondo varchar(255),	
					preparedStatement.setDate(2, arreglo[x][1] != null && arreglo[x][1] != "" ? new java.sql.Date(formatter2.parse(arreglo[x][1]).getTime()):null); //  Fecha_archivo date,
					preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal(arreglo[x][2]):null); //  Cartera_valores numeric(18),
					preparedStatement.setBigDecimal(4, util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal(arreglo[x][3]):null); //   Disponible_cuentas_cobrar numeric(18),
					preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][4])  ? new BigDecimal(arreglo[x][4]):null); //Cargos diferidos
					preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][4])  ? new BigDecimal(arreglo[x][5]):null); // Otros_activos numeric(18),				
					preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal(arreglo[x][6]):null); //Total_activos numeric(18),
					preparedStatement.setBigDecimal(8,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal(arreglo[x][7]):null); //Saldo_acreedor numeric(18),
					preparedStatement.setBigDecimal(9,util.isNumericDecimal(arreglo[x][7]) ? new BigDecimal(arreglo[x][8]):null); //Cuentas_por_pagar numeric(18),
					preparedStatement.setBigDecimal(10,util.isNumericDecimal(arreglo[x][8]) ? new BigDecimal(arreglo[x][9]):null); //Otros_pasivos numeric(18),
					preparedStatement.setBigDecimal(11,util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][10]):null); //Total_pasivos numeric(18),
					preparedStatement.setBigDecimal(12,util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][11]):null); //Activos_netos numeric(18),
					preparedStatement.setBigDecimal(13,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][12]):null); //Acciones_en_circulacion numeric(18),
					preparedStatement.setBigDecimal(14,util.isNumericDecimal(arreglo[x][12]) ? new BigDecimal(arreglo[x][13]):null); //Precio_contable numeric(18),
					preparedStatement.setBigDecimal(15,util.isNumericDecimal(arreglo[x][13]) ? new BigDecimal(arreglo[x][14]):null); //Sobre_subvaluacion numeric(18),
					preparedStatement.setBigDecimal(16,util.isNumericDecimal(arreglo[x][14]) ? new BigDecimal(arreglo[x][15]):null); //Acum_gastos_no_equiparables numeric(18),
					preparedStatement.setBigDecimal(17,util.isNumericDecimal(arreglo[x][15]) ? new BigDecimal(arreglo[x][16]):null); //Activos_brutos numeric(18),
					preparedStatement.setBigDecimal(18,util.isNumericDecimal(arreglo[x][16]) ? new BigDecimal(arreglo[x][17]):null);//Precio_mercado numeric(18)
					preparedStatement.addBatch();
				}
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
			}
		} catch (ParseException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
		}catch (SQLException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
		} 
		catch (Exception e) {
			LOGGER.error( "Error : insertaTablaPS", e);
		}finally {
			baseDatos.cerrarConexion();
		}		
	}

}
