package com.pro.calculadoras.service.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pro.base.LoadProperties;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.service.CustodioService;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.derechos.ArrayOfDerechoAplicadoPOJO;
import com.pro.pap.mercados.service.ws.derechos.ConsultaDerechosAplicados;
import com.pro.pap.mercados.service.ws.derechos.ConsultaDerechosAplicadosPortType;
import com.pro.pap.mercados.service.ws.derechos.DerechoAplicadoPOJO;


@Component
public class CustodioServiceImpl implements CustodioService {

	private final static Logger LOGGER = LoggerFactory.getLogger(CustodioService.class);

	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private HeaderToken headerToken;


	@Override
	public List<DerechosAplicadosVO> getListaDerechos(Date fechaInicial, Date fechaFinal, Portafolio portafolio, String usuarioCustodio){
		List<DerechosAplicadosVO> portafolioCustodio = new ArrayList<DerechosAplicadosVO>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		LOGGER.info ("fechaInicial: " + fechaInicial);
		LOGGER.info ("fechaFinal: " + fechaFinal);
		LOGGER.info("portafolio: " + portafolio.getClienteCustodio() + " usuarioCustodio: " + usuarioCustodio);

		try {

			ConsultaDerechosAplicadosPortType consultaDerechosAplicadosPortType = new 
					ConsultaDerechosAplicados(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.derechos.aplicados")) ).getConsultaDerechosAplicadosHttpPort();

			headerToken.setToken(consultaDerechosAplicadosPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.derechos.aplicados")),
					portafolio.getClienteCustodio(),
					loadProperties.getProperty("custodio_v2", "custodio.token"),
					"",  // estatus L trae solo las liquidadas y vacio trae todas, incluye liquidadas excluye pendientes
					"-1", //tipoDerecho
					"", //emisora 
					"", //serie 
					sdf.format(fechaInicial), //fechaInicial
					sdf.format(fechaFinal),  //fechaFinal
					usuarioCustodio);

			ArrayOfDerechoAplicadoPOJO arrayOfDerechoAplicadoPOJO = consultaDerechosAplicadosPortType.getDerechosAplicados(
					portafolio.getClienteCustodio(), 
					"",  // estatus L trae solo las liquidadas y vacio trae todas, incluye liquidadas excluye pendientes
					-1, //tipoDerecho
					"", //emisora 
					"", //serie 
					sdf.format(fechaInicial), //fechaInicial
					sdf.format(fechaFinal),  //fechaFinal
					usuarioCustodio);

			if(arrayOfDerechoAplicadoPOJO != null){
				List<DerechoAplicadoPOJO> listaDerechoAplicadoPOJO = arrayOfDerechoAplicadoPOJO.getDerechoAplicadoPOJO(); 
				for(DerechoAplicadoPOJO derechoAplicadoPOJO:listaDerechoAplicadoPOJO){
					LOGGER.info(" derechoAplicadoPOJO["+ derechoAplicadoPOJO.getContrato().getValue().toString() + "]");
					LOGGER.info(" portafolio.getCveCustodio()["+ portafolio.getCveCustodio()+ "]");
					if(derechoAplicadoPOJO.getContrato().getValue().toString().equalsIgnoreCase(portafolio.getCveCustodio())) {
						DerechosAplicadosVO pm = new DerechosAplicadosVO();

						pm.setAcciones(derechoAplicadoPOJO.getTitulosAdicionales().getValue().intValue());
						pm.setCuenta(derechoAplicadoPOJO.getContrato().getValue().toString()); // verificar
						pm.setCupon(derechoAplicadoPOJO.getCupon().getValue());
						pm.setDerecho(derechoAplicadoPOJO.getDescTipoDerecho().getValue());
						pm.setNuevoCupon(derechoAplicadoPOJO.getNCupon().getValue());

						pm.setImporteNeto(derechoAplicadoPOJO.getImporteNeto().getValue().doubleValue());
						pm.setImporteBruto(derechoAplicadoPOJO.getImporteBruto().getValue().doubleValue());
						pm.setImpuesto(derechoAplicadoPOJO.getImpuesto().getValue().doubleValue());
						pm.setFechaArchivo(sdf.parse(derechoAplicadoPOJO.getFechaOpera().toString().substring(0, 10)));
						pm.setLiquidacion(sdf.parse(derechoAplicadoPOJO.getFechaLiquidacion().toString().substring(0, 10)));

						pm.setEmisora(derechoAplicadoPOJO.getEmisora().getValue());
						pm.setNuevaEmisora(derechoAplicadoPOJO.getNEmisora().getValue());

						pm.setSerie(derechoAplicadoPOJO.getSerie().getValue());
						pm.setNuevaSerie(derechoAplicadoPOJO.getNSerie().getValue());

						pm.setEmisoraSerie(derechoAplicadoPOJO.getEmisora().getValue().toString().trim() + "-" + derechoAplicadoPOJO.getSerie().getValue().toString().trim());
						pm.setNuevaEmisoraSerie(derechoAplicadoPOJO.getNEmisora().getValue().toString().trim() + "-" + derechoAplicadoPOJO.getNSerie().getValue().toString().trim());

						pm.setPosicion(derechoAplicadoPOJO.getTitulos().getValue().intValue());
						pm.setNuevaPosicion(derechoAplicadoPOJO.getNTitulos().getValue().intValue());

						pm.setPorcientoPosicion(derechoAplicadoPOJO.getPorcentajeAmortizacion().getValue().doubleValue());

						pm.setPrecio(derechoAplicadoPOJO.getPrecio().getValue().doubleValue());
						pm.setRazon(derechoAplicadoPOJO.getRazon().getValue().doubleValue());

						pm.setEstatus(derechoAplicadoPOJO.getEstatus().getValue());
						pm.setPremio(derechoAplicadoPOJO.getPremio().getValue().doubleValue());
						pm.setCliente(derechoAplicadoPOJO.getCliente().getValue());
						portafolioCustodio.add(pm);
					}
				}

			}
		} catch (Exception e){
			e.printStackTrace();
		}
		return portafolioCustodio;
	}

	//	private List<DerechosAplicadosVO> getListaDerechos(ArchivoVO archivoVO, Portafolio pportafolio, String usuarioCustodio){
	//		List<DerechosAplicadosVO> portafolioCustodio = new ArrayList<DerechosAplicadosVO>();
	//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	//
	//		try {
	//
	//			ConsultaDerechosAplicadosPortType consultaDerechosAplicadosPortType = new 
	//					ConsultaDerechosAplicados(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.derechos.aplicados")) ).getConsultaDerechosAplicadosHttpPort();
	//			
	//			
	//			//Object objectPortType, Boolean enviarToken, String usuarioCustodio, String tokenCustodio, Object... parametros)
	//			headerToken.setToken(consultaDerechosAplicadosPortType, 
	//					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.derechos.aplicados")),
	//					pportafolio.getClienteCustodio(), 
	//					(loadProperties.getProperty("custodio_v2", "custodio.token")),  //TOKEN estatus L trae solo las liquidadas y vacio trae todas, incluye liquidadas excluye pendientes
	//					"-1", //tipoDerecho
	//					"", //emisora 
	//					"", //serie 
	//					sdf.format(archivoVO.getDateFechaArchivo()), //fechaInicial
	//					sdf.format(archivoVO.getDateFechaArchivo()),  //fechaFinal
	//					loadProperties.getProperty("custodio_v2", "custodio.usuario"));
	//
	//			ArrayOfDerechoAplicadoPOJO arrayOfDerechoAplicadoPOJO = consultaDerechosAplicadosPortType.getDerechosAplicados(
	//					pportafolio.getClienteCustodio(), 
	//					"",  // estatus L trae solo las liquidadas y vacio trae todas, incluye liquidadas excluye pendientes
	//					-1, //tipoDerecho
	//					"", //emisora 
	//					"", //serie 
	//					sdf.format(archivoVO.getDateFechaArchivo()), //fechaInicial
	//					sdf.format(archivoVO.getDateFechaArchivo()),  //fechaFinal
	//					loadProperties.getProperty("custodio_v2", "custodio.usuario"));
	//
	//			if(arrayOfDerechoAplicadoPOJO != null){
	//				List<DerechoAplicadoPOJO> listaDerechoAplicadoPOJO = arrayOfDerechoAplicadoPOJO.getDerechoAplicadoPOJO(); 
	//				for(DerechoAplicadoPOJO derechoAplicadoPOJO:listaDerechoAplicadoPOJO){
	//					DerechosAplicadosVO pm = new DerechosAplicadosVO();
	//
	//					pm.setAcciones(derechoAplicadoPOJO.getTitulosAdicionales().getValue().intValue());
	//					pm.setCuenta(derechoAplicadoPOJO.getContrato().getValue().toString()); // verificar
	//					pm.setCupon(derechoAplicadoPOJO.getCupon().getValue());
	//					pm.setDerecho(derechoAplicadoPOJO.getDescTipoDerecho().getValue());
	//					pm.setNuevoCupon(derechoAplicadoPOJO.getNCupon().getValue());
	//
	//					pm.setImporteNeto(derechoAplicadoPOJO.getImporteNeto().getValue().doubleValue());
	//					pm.setImporteBruto(derechoAplicadoPOJO.getImporteBruto().getValue().doubleValue());
	//					pm.setImpuesto(derechoAplicadoPOJO.getImpuesto().getValue().doubleValue());
	//					pm.setFechaArchivo(sdf.parse(derechoAplicadoPOJO.getFechaOpera().toString().substring(0, 10)));
	//					pm.setLiquidacion(sdf.parse(derechoAplicadoPOJO.getFechaLiquidacion().toString().substring(0, 10)));
	//
	//					pm.setEmisora(derechoAplicadoPOJO.getEmisora().getValue());
	//					pm.setNuevaEmisora(derechoAplicadoPOJO.getNEmisora().getValue());
	//
	//					pm.setSerie(derechoAplicadoPOJO.getSerie().getValue());
	//					pm.setNuevaSerie(derechoAplicadoPOJO.getNSerie().getValue());
	//
	//					pm.setEmisoraSerie(derechoAplicadoPOJO.getEmisora().getValue().toString().trim() + "-" + derechoAplicadoPOJO.getSerie().getValue().toString().trim());
	//					pm.setNuevaEmisoraSerie(derechoAplicadoPOJO.getNEmisora().getValue().toString().trim() + "-" + derechoAplicadoPOJO.getNSerie().getValue().toString().trim());
	//
	//					pm.setPosicion(derechoAplicadoPOJO.getTitulos().getValue().intValue());
	//					pm.setNuevaPosicion(derechoAplicadoPOJO.getNTitulos().getValue().intValue());
	//
	//					pm.setPorcientoPosicion(derechoAplicadoPOJO.getPorcentajeAmortizacion().getValue().doubleValue());
	//
	//					pm.setPrecio(derechoAplicadoPOJO.getPrecio().getValue().doubleValue());
	//					pm.setRazon(derechoAplicadoPOJO.getRazon().getValue().doubleValue());
	//
	//					pm.setEstatus(derechoAplicadoPOJO.getEstatus().getValue());
	//					pm.setPremio(derechoAplicadoPOJO.getPremio().getValue().doubleValue());
	//
	//					pm.setCliente(derechoAplicadoPOJO.getCliente().getValue());
	//					
	//					portafolioCustodio.add(pm);
	//				}
	//
	//			}
	//		} catch (Exception e){
	//			e.printStackTrace();
	//		}
	//		return portafolioCustodio;
	//	}


	@Override
	public ArchivoVO obteneryCargarReporteCustodio(ArchivoVO archivoVO, ArchivoService archivoService, String usuarioCustodio)throws BusinessException {

		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " inicia procesamiento para generar archivo de custodio");
		List<AlertaVO> listaAlertas = new ArrayList<>();
		int subprocesosOK =0;
		int subprocesosError = 0;

		LOGGER.info("reproceso: " + archivoVO.getReProceso() + " , ExisteArchivoCargadoExitosamente: " +  !cestadoTransfer.existeArchivoCargadoExitosamente(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), null));
		if(archivoVO.getReProceso() || !cestadoTransfer.existeArchivoCargadoExitosamente(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), null)){


			//escribir en bitacoras
			cestadoTransfer.insertarEstadoTransfer(archivoVO, Constantes.EDOTRAN_EN_PROCESO);

			boolean resultadoGeneral  = false;

			for(ArchivoVO proceso: archivoVO.getListaArchivoVO()){

				try{
					AlertaVO alerta = new AlertaVO();
					alerta.setIdArchivoVO(archivoVO.getClaveArchivo());

					//validar el estatus del subptroceso
					if(archivoVO.getReProceso() ||!cestadoTransfer.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null)) {


						//escribir en bitacoras
						cestadoTransfer.insertarEstadoTransfer(proceso, Constantes.EDOTRAN_EN_PROCESO);
						try {
							LOGGER.info("usuarioCustodio: " + 	usuarioCustodio ); 
							//obtener el portafolio por cada subproceso
							Portafolio portafolio = portafolioService.findByCvePortafolio(proceso.getFondo());
							//obtener informacion por fondo del custodio
							List<DerechosAplicadosVO> listaDerechosAplicadosVO = this.getListaDerechos(proceso.getDateFechaArchivo(), proceso.getDateFechaArchivo(), portafolio, usuarioCustodio);
							LOGGER.info("Tamaño de lista de derechos " + listaDerechosAplicadosVO.size());
							if (listaDerechosAplicadosVO != null && !listaDerechosAplicadosVO.isEmpty()) {
								LOGGER.info( "idArchivo " +  archivoVO.getClaveArchivo() + " entra a generar archivo de la consulta de custodio");
								//genera documento con informacion obtenida
								InputStream inputStream = this.generaReporteDerechosAplicados (listaDerechosAplicadosVO,portafolio,proceso.getDateFechaArchivo());
								//Agregar la validacion 
								if (inputStream == null ) {

									throw new Exception("Error al generar el archivo  del fondo " + portafolio.getPortafolio());
								}
								//subir archivo a PAD_MF
								archivoService.subirArchivoCIF(inputStream, proceso.getRutaDescarga()+ proceso.getNombreArchivo(),proceso);
								cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);

								alerta.setType(Constantes.EDOTRAN_CARGAEXITOSA);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ARCHIVO_SUBPROCESO_EXITO.replace("@@@@", proceso.getFondo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
								alerta.setEsSubproceso(true);
								listaAlertas.add(alerta);
								subprocesosOK ++;
							}else {
								LOGGER.warn("No se reciben datos del fondo: "+ proceso.getClaveArchivo() +  " , fondo: " + proceso.getFondo());
								alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
								alerta.setMessage(Constantes.DESCRIPCION_ALERTA_SIN_DATOS.replace("@@@@", proceso.getFondo()).replace("&&&&", archivoVO.getClaveArchivo().toString()));
								alerta.setEsSubproceso(true);
								listaAlertas.add(alerta);
								subprocesosError ++;
							}
							resultadoGeneral = true;
						} catch (Exception ioe) {
							LOGGER.error("Error al consultar Custodio", ioe);
							//escribir en bitacoras
							cestadoTransfer.actualizaTopEstadoTransfer(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), proceso.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);


							alerta.setType(Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);
							alerta.setMessage(Constantes.DESCRIPCION_ALERTA_ERROR_ORIGEN.replace("@@@@", "CUSTODIO").replace("&&&&",archivoVO.getClaveArchivo().toString() ));
							alerta.setEsSubproceso(false);
							listaAlertas.add(alerta);
						}finally {

							File archivoLocal = new File(proceso.getRutaLocal() + proceso.getNombreArchivo() );


							if (archivoLocal.exists()) {
								try{
									LOGGER.info("existe directorio o archivo");
									archivoLocal.delete();

								}catch(SecurityException e){
									LOGGER.error("Error : al borrar el archivo - "+ proceso.getRutaLocal());
									LOGGER.error(e.toString());
									e.getStackTrace();
								} 
							}else {
								LOGGER.error("no se encontro el archivo en la ruta local - "+ proceso.getRutaLocal());
							}

						}
					}
				}catch(Exception e) {
					subprocesosError ++;
				}

			}


			if(resultadoGeneral) {
				archivoVO.setEstatusCarga(Constantes.EDOTRAN_CARGAEXITOSA);
				archivoVO.setExisteOrigen(Constantes.EDOTRAN_CARGAEXITOSA);
				cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(),Constantes.EDOTRAN_CARGAEXITOSA );

			}else {
				archivoVO.setEstatusCarga(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				archivoVO.setExisteOrigen(Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
				//escribir en bitacoras
				cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(),Constantes.EDOTRAN_FINALIZA_INCOMPLETO);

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
		}
		archivoVO.setListAlertaVO(listaAlertas);

		LOGGER.info("1076 Finaliza el proceso con estado de carga "  + archivoVO.getEstatusCarga());
		return archivoVO;	

	}

	private InputStream generaReporteDerechosAplicados (List<DerechosAplicadosVO> derechos, Portafolio portafolio, Date fecha) {

		Workbook wb = new HSSFWorkbook();
		byte[] xlsfile = null;
		try {
			LOGGER.info("Consulta por cve custodio " + portafolio.getCveCustodio());

			xlsfile =  this.transformListOfObject2ExcelFile(wb, 

					new String[]{"Derecho","Cliente","Cuenta","Emisora-Serie","Nueva Emisora-Serie","Cupón","Nuevo Cupón", "Posición", "Nueva Posición",  "Precio",       "Razón",    "Importe Bruto", "Impuesto", "% Posición",        "Acciones Nuevas", "Ex-Cupón", "Liquidación","Importe Inicial/Neto", "Premio"},  
					new String[]{"derecho","cliente","cuenta","emisoraSerie",   "nuevaEmisoraSerie",  "cupon","nuevoCupon","posicion",      "nuevaPosicion", "precio",       "razon",    "importeBruto",  "impuesto", "porcientoPosicion", "acciones",    "fechaArchivo", "liquidacion",   "importeNeto",  "premio"},
					new String[]{"","",       "",      "",               "",                   "",     "",          "#,##0",         "#,##0",         "#,##0.000000", "#,##0.00", "#,##0.00",      "#,##0.00", "#,##0.00",          "",             "yyyy-MM-dd",  "yyyy-MM-dd",     "#,##0.00", "#,##0.00"},
					derechos,
					"ReporteDerechosAplicados",
					fecha
					);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	finally {
			try {
				wb.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}


		if (xlsfile!= null)
			return new ByteArrayInputStream(xlsfile);
		else
			return null;
	}

	private byte[] transformListOfObject2ExcelFile(Workbook wb, String[] headers, String[] propNames, String[] format, List list, String libro, Date fecha) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		Short headerColor = 22;

		try{
			Sheet sheet = wb.createSheet("ReporteDerechosAplicados");

			int rowIndex = 9;
			int colCountHeaders = 0;
			int colCount = propNames.length;

			Row row;

			row = sheet.createRow(4);
			createCell4Object(row, 10, "CUSTODIA INTERNACIONAL (E_GUARD)" , null, "");	
			row = sheet.createRow(5);
			createCell4Object(row, 10, "REPORTE DE DERECHOS APLICADOS" , null, "");	
			row = sheet.createRow(6);
			createCell4Object(row, 10, "Fecha: " + sdf.format(fecha) + " al " + sdf.format(fecha), null, "");	

			if(headers != null && headers.length > 0){
				colCountHeaders = headers.length;
				row = sheet.createRow(rowIndex);
				for(int col = 0; col < colCountHeaders; col++){
					sheet.setColumnWidth(col, 4000);
					Cell cell = row.createCell(col+1);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(headers[col]);

					CellStyle cellStyle = wb.createCellStyle();
					if(headerColor != null){
						cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						cellStyle.setFillForegroundColor(headerColor);
					}

					cell.setCellStyle(cellStyle);
				}
				rowIndex++;
			}

			if(list != null && list.size()>0)
				for(Object obj : list ) {
					row = sheet.createRow(rowIndex);
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						createCell4Object(row, col+1, value, null, format[col]);
					}
					rowIndex++;
				}
			row = sheet.createRow(rowIndex+1);
			createCell4Object(row, 1, "Reporte sin validez Oficial.", null, "");

			if(list != null && !list.isEmpty()) {
				row = sheet.createRow(8);
				createCell4Object(row, 1, "No. de registros encontrados:" + list.size(), null, "");	
			}

			wb.write(baos);

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}

	private Cell createCell4Object(Row row, int col, Object obj, Short fillColor, String format){
		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.createCell(col);
		CellStyle cellStyle = wb.createCellStyle();
		if(obj instanceof String){
			cell.setCellValue((String) obj);
			cell.setCellType(CellType.STRING);
		}else if(obj instanceof BigDecimal){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((BigDecimal) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Integer){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Integer) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Long){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Long) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Float){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Float) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Double){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Double) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof java.sql.Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( new Date(((java.sql.Date) obj).getTime()) );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( (Date)obj );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Boolean){
			cell.setCellValue( ((Boolean) obj).booleanValue() );
			cell.setCellType(CellType.BOOLEAN);
		}else{
			cell.setCellType(CellType.BLANK);
		}

		if(fillColor != null){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cellStyle.setFillForegroundColor(fillColor.shortValue());
		}

		cell.setCellStyle(cellStyle);

		return cell;
	}
}
