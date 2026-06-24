package com.pro.pap.services.custodio;

import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.LoadProperties;
import com.pro.pap.CartasConfirmacion;
import com.pro.pap.mercados.dao.EnvioCustodioDAO;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.ActualizaEstatusService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

import servicios.OperacionesStub;
import servicios.OperacionesStub.CargaOperacion;
import servicios.OperacionesStub.CargaOperacionResponse;

@Service
@Transactional
public class EnvioCustodioServiceImpl implements EnvioCustodioService {

	@Autowired EnvioCustodioDAO envioCustodioDAO;

	@Autowired
	PortafolioMovimientoService portafolioMovimientoService;

	@Autowired
	private ActualizaEstatusService actualizaEstatusService;

	@Autowired
	private LoadProperties loadProperties;
	
	final static Logger LOGGER = LoggerFactory.getLogger(EnvioCustodioServiceImpl.class);

	public List<PortafolioMovimientoVO >obtenerMovimiento(String idPortafolio) {
		LOGGER.info("####entra a carga datos");

		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		ArrayList<PortafolioMovimientoVO> listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();
		if (idPortafolio.equals("0")) {
			listaCustodio = envioCustodioDAO.getEnvioCustodioTodos();

		}else {
			listaCustodio = envioCustodioDAO.getEnvioCustodio(idPortafolio);}

		if (listaCustodio != null) {

			for (PortafolioMovimiento portafolioMovimiento : listaCustodio) {
				portafolioMovimiento.setCheked(false);
				LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
				PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
				listaMovimientosVO.add(portafolioMovimientoVO);
			}
		}

		return listaMovimientosVO;
	}


	public List<PortafolioMovimientoVO >obtenerMovimientoFV(String idPortafolio,Date FechaVencimineto) {
		LOGGER.info("####entra a carga datos");

		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		ArrayList<PortafolioMovimientoVO> listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();
		if (idPortafolio.equals("0")) {
			listaCustodio = envioCustodioDAO.getEnvioCustodioTodosFV(FechaVencimineto);

		}else {
			listaCustodio = envioCustodioDAO.getEnvioCustodioFV(idPortafolio,FechaVencimineto);}

		if (listaCustodio != null) {

			for (PortafolioMovimiento portafolioMovimiento : listaCustodio) {
				portafolioMovimiento.setCheked(false);
				LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
				PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
				listaMovimientosVO.add(portafolioMovimientoVO);
			}
		}

		return listaMovimientosVO;
	}



	public List<PortafolioMovimientoVO >obtenerMovimientoFO(String idPortafolio,Date fechaOperacion) {
		LOGGER.info("####entra a carga datos");

		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		ArrayList<PortafolioMovimientoVO> listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();
		if (idPortafolio.equals("0")) {
			listaCustodio = envioCustodioDAO.getEnvioCustodioTodosFO(fechaOperacion);

		}else {
			listaCustodio = envioCustodioDAO.getEnvioCustodioFO(idPortafolio,fechaOperacion);}

		if (listaCustodio != null) {

			for (PortafolioMovimiento portafolioMovimiento : listaCustodio) {
				portafolioMovimiento.setCheked(false);
				LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
				PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
				listaMovimientosVO.add(portafolioMovimientoVO);
			}
		}

		return listaMovimientosVO;
	}



	public List<PortafolioMovimientoVO >obtenerMovimientoFL(String idPortafolio,Date fechaLiq) {
		LOGGER.info("####entra a carga datos");

		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		ArrayList<PortafolioMovimientoVO> listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();
		if (idPortafolio.equals("0")) {
			listaCustodio = envioCustodioDAO.getEnvioCustodioTodosFL(fechaLiq);

		}else {
			listaCustodio = envioCustodioDAO.getEnvioCustodioFO(idPortafolio,fechaLiq);}

		if (listaCustodio != null) {

			for (PortafolioMovimiento portafolioMovimiento : listaCustodio) {
				portafolioMovimiento.setCheked(false);
				LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
				PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
				listaMovimientosVO.add(portafolioMovimientoVO);
			}
		}

		return listaMovimientosVO;
	}

	public List<PortafolioMovimientoVO> confirmaCustodio(List<PortafolioMovimientoVO> listaEnvio,String usuarioCustodio  ) throws  IOException {
		List<PortafolioMovimientoVO> mensajes = new ArrayList<PortafolioMovimientoVO>();
		LOGGER.info("llega hasta confirmaCustodio");

		String MensajeError = "";
		String updater = null;

		try {
			String tipoError = "";
			//se define el formato del numero para las siguiente variables 
			NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			//formato de fecha
			SimpleDateFormat dateFormatterY = new SimpleDateFormat("yyyyMMdd");
			SimpleDateFormat dateFormatterY2 = new SimpleDateFormat("yyyy-MM-dd");
			LOGGER.info(loadProperties.getProperty("rutas","rutaCustodio"));	

			LOGGER.info("Empiezo");
			String mensaje = "";

			for(PortafolioMovimientoVO obj:listaEnvio){
			
				 

				//imprime el nombre y obtiene su valor para mostrarlo en pantalla
				//se obtiene una arreglo a partir de la separacion de guion bajo _
				updater = obj.getIdPortafolio().toString();
				String status = "CONFIRMADA";

				//si el nombre del parametro es igual con 1 devuelve true
				if (obj.getCheked()){
					MensajeError = "";
					PortafolioMovimientoVO portafolioMensajes = new PortafolioMovimientoVO();
					portafolioMensajes.setRespuesta("");
					
					if(!envioCustodioDAO.esChequeraEnDolares(updater)){
						//se prepara la consula Anterior antes de 1ISP
						PortafolioMovimiento rsSelect = new PortafolioMovimiento ();
						rsSelect =  envioCustodioDAO.getEnvioCustodio1(updater);//mandas id
						
						
						if (rsSelect!=null  ){
						
							String referencia = rsSelect.getIdCRIMS().toString();//getString("idCRIMS");
							if(referencia != null){
								referencia = dateFormatterY.format(new Date()) + referencia.substring(referencia.length() - 5);  
							}else{
								referencia = dateFormatterY.format(new Date()) + updater;  
							}
							mensaje += "Se envio al Custodio la orden con Folio: " +  updater+ "(  Contraparte NombreContraparte : "+rsSelect.getNombreContraparte()+" Instrumento: TipoValor "+ rsSelect.getTipoValor() +" Emisora" +rsSelect.getEmisora()+" Serie " +rsSelect.getSerie()+" | Monto: $"+ rsSelect.getMonto()+" | Titulos:"+ rsSelect.getTitulos()+" )<br>\n";

							//Genera Carta para este movimiento y asignarsela
							LOGGER.info("Empiezo Cartas");
							CartasConfirmacion cc = new CartasConfirmacion ( );

							String carta = "";
							carta =	cc.creaCustodio(loadProperties.getProperty("rutas","rutaCartas"), loadProperties.getProperty("rutas","rutaTemplateCartas") + "TemplateCartasConfirmacion.pdf"  , rsSelect.getTipoMovimiento(),//.getString("TipoMovimiento"),
									rsSelect.getTipoValor()/* .getString("TipoValor")*/ + "_" + rsSelect.getEmisora()/*.getString("Emisora")*/ + "_" + rsSelect.getSerie()/*.getString("Serie")*/ ,rsSelect.getFechaVencimiento(),//.getDate("FechaVencimiento"), 
									"MXN", rsSelect.getTitulos()/*.getDouble("titulos")*/, rsSelect.getMonto()/*.getDouble("monto")*/, rsSelect.getFechaOperacion()/*.getDate("FechaOperacion")*/,rsSelect.getFechaLiquidacion(),//.getDate("FechaLiquidacion"), 
									rsSelect.getPrecioLimpio()/*.getDouble("precioLimpio")*/, rsSelect.getPrecioSucio()/*.getDouble("precioSucio")*/, rsSelect.getContraparte()/*.getString("Contraparte")*/,  rsSelect.getTasa()/*.getDouble("tasa")*/,rsSelect.getMontoSucio(),//.getDouble("MontoSucio"),
									 rsSelect.getComision()/*.getDouble("Comision")*/, rsSelect.getImpuesto()/*.getDouble("Impuesto")*/,rsSelect.getMontoSucio()/*.getDouble("MontoSucio")*/, rsSelect.getNombreContraparte()/*.getString("Nombrecontraparte")*/, rsSelect.getNumeroContrato(),//.getString("NumeroContrato"), 
									referencia, rsSelect.getIdCustodio()/*.getString("IDCustodio")*/, rsSelect.getCveCustodio()/*.getString("cveCustodio")*/,rsSelect.getDifDias());//.getInt("difdias"));
							
									LOGGER.info("Termino Cartas");
							
							try {
							
								// Se revisa si existe la contraparte.
								if (rsSelect.getNombreContraparte()==null || rsSelect.getNombreContraparte().equals("") ){
									throw new Exception("La contraparte " + rsSelect.getContraparte() + " no esta registrada en el portafolio cvePortafolio  " + rsSelect.getCvePortafolio());
								}

								String flagCustodio = loadProperties.getProperty("custodio_v2","custodio.send");
								LOGGER.info("bandera de envio custodio valor: " + flagCustodio);
								if(flagCustodio!=null && flagCustodio.equals("true")){
									LOGGER.info("entro envio custodio" );
									if(loadProperties.getProperty("custodio_v2", "custodio.crea.operacion.valores.version").equals("1")){
										OperacionesStub operacionesStub = new OperacionesStub(loadProperties.getProperty("custodio_v2", "custodio.wsdl.captura.valores.v2") );
										CargaOperacion co = new CargaOperacion();
										LOGGER.info(carta);
										co.setIn0(carta);
										co.setIn1(usuarioCustodio);
										CargaOperacionResponse cor = null; 
										cor = operacionesStub.cargaOperacion(co);
										LOGGER.info(cor.getOut());
										envioCustodioDAO.insertar(carta, cor.getOut());
										status = "CAPTURADA";
										
									}else if(loadProperties.getProperty("custodio_v2", "custodio.crea.operacion.valores.version").equals("2")){
										PortafolioMovimiento portafolioMovimiento = portafolioMovimientoService.findById(Long.parseLong((updater)));
										if(portafolioMovimiento != null){
											carta = carta.replace("\r", "").replace("\n", "");
											portafolioMovimientoService.creaOperacionValoresV2(portafolioMovimiento, carta,usuarioCustodio);
											if(portafolioMovimiento.getRespuesta().equals("OK")){
												portafolioMovimiento.setStatus("CAPTURADA");
												status = "CAPTURADA";
												actualizaEstatusService.actualizarByFolioCustodio(portafolioMovimiento,usuarioCustodio);
												//TODO: hiv: poner metodo para actualizar tipo movimiento custodio
											}else{
												tipoError = " Folio = " + updater + ", Error Eguard ExcepcionException: " + portafolioMovimiento.getRespuestaCustodio() + ".::";
												throw new Exception(portafolioMovimiento.getRespuestaCustodio());
											}

										}
										envioCustodioDAO.insertar(carta, portafolioMovimiento.getRespuestaCustodio());
									}
								} else {
									LOGGER.info(" la bandera esta apagada ");
									status  = "CAPTURADA";
								}

								envioCustodioDAO.updateCustodio(status, referencia, updater);

							} catch (Exception e) {

								LOGGER.error("", e);
								
								envioCustodioDAO.insertar(carta,e.toString());
								
								tipoError = " Folio = " + updater + " :tipo valor: " + rsSelect.getTipoValor() + "_Emisora" + rsSelect.getEmisora() + "_Serie" + rsSelect.getSerie() + "_Contraparte" + rsSelect.getContraparte() + " : " + e.getMessage() + ". Excepcion.::";
								tipoError = " Folio = " + updater + ", Error : " + e.getMessage() + ", con el tipo valo_emosora_serie: "+obj.getTipoValor()+"_"+obj.getEmisora()+"_"+obj.getSerie()+" \n";

								MensajeError += tipoError;
							}

						}else{
							MensajeError += "ERROR 5 : Previo Envio : No se envio el registro con id: " + updater + ", posiblemente ya se procesó.::";
							LOGGER.info("No se envio el registro con id: " + updater + ", posiblemente ya se procesó.");
						}
					}else{
						LOGGER.info("Es chequera en dolares ");
						envioCustodioDAO.confirmaCustodio(updater);//mandas id

					}
					portafolioMensajes.setRespuesta(MensajeError);
					mensajes.add(portafolioMensajes);
				}       
				
			}

			LOGGER.info(mensaje);
			LOGGER.info("MensaajeError = " + MensajeError);
			
		}catch(Exception e){
			MensajeError += "ERROR 5 : Previo Envio : No se envio el registro con id: " + updater+ ", posiblemente ya se procesó.::";
			LOGGER.info("ERRPI-CSS: No se envio el registro con id: " + updater + ", posiblemente ya se procesó.");

			LOGGER.error("", e);
			LOGGER.info(e.getMessage());
		}
		return mensajes;

	}


}
