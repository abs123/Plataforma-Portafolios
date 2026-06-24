package com.pro.pap.mercados.service.impl;

import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioContrapartes;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.ActualizaEstatusService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioContrapartesService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.ws.operaciones.consulta.ConsultaOperacionesService;
import com.pro.pap.mercados.service.ws.operaciones.consulta.ConsultaOperacionesServicePortType;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpEfectivoPOJO;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpValoresPOJO;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.OpEfectivoPOJO;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.OpValoresPOJO;


@Component
public class ActualizaEstatusServiceImpl implements ActualizaEstatusService{

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	private PortafolioContrapartesService portafolioContrapartesService;

	@Autowired
	private PortafolioMovimientoDAO portafolioMovimientoDAO;
	
	@Autowired 
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;


	private static final Logger LOGGER = LoggerFactory.getLogger(ActualizaEstatusServiceImpl.class);

	@Override
	public void actualizarOperaciones(){

		List<PortafolioMovimiento> portafolioCustodio = new ArrayList<PortafolioMovimiento>();
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);

		Date fechaSistema  = papParametrosSistemaService.getFechaSistema();
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaSistema);
		cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(loadProperties.getProperty("custodio_v2", "custodio.obtener.dias.sumar.fecha.liquidacion")));
		Date fechaMaxLiquidacion  =  cal.getTime();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			Boolean ejecutar = false;
			ejecutar = Boolean.valueOf(loadProperties.getProperty("custodio_v2", "custodio.ejecutar.actualiza.estatus"));
			if(ejecutar)
				for(Portafolio portafolio:portafolios){
					// CONSULTA OPERACIONES DE EFECTIVO
					ConsultaOperacionesServicePortType consultaOperacionesServicePortType = new ConsultaOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.operacion.efectivo")) )
							.getConsultaOperacionesServiceHttpPort();

					headerToken.setToken(consultaOperacionesServicePortType, 
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.efectivo")),
							portafolio.getClienteCustodio(),
							loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
							"-1", 
							"", 
							"", 
							"", 
							sdf.format(fechaSistema), 
							sdf.format(fechaMaxLiquidacion)
							);

					ArrayOfOpEfectivoPOJO arrayOfOpEfectivoPOJO =	consultaOperacionesServicePortType.getOperacionesEfectivo(
							portafolio.getClienteCustodio(),
							loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
							-1, // consulta por todas las claves de custodio
							"", 
							"", 
							"", 
							sdf.format(fechaSistema), 
							sdf.format(fechaMaxLiquidacion)
							);
					if(arrayOfOpEfectivoPOJO != null){
						this.agregarOperacionesEfectivo(arrayOfOpEfectivoPOJO, fechaSistema, portafolio, portafolioCustodio);
					}
					consultaOperacionesServicePortType = null;
					arrayOfOpEfectivoPOJO = null;

					// CONSULTA OPERACIONES DE VALORES
					// PREGUNTAR SI SE MENTEN POR UN BOTON SOLO VALORES O AMBAS
					consultaOperacionesServicePortType = new ConsultaOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.operacion.valores")) )
							.getConsultaOperacionesServiceHttpPort();

					headerToken.setToken(consultaOperacionesServicePortType, 
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.valores")),
							portafolio.getClienteCustodio(),
							loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
							"-1", 
							"", 
							"", 
							"", 
							sdf.format(fechaSistema), 
							sdf.format(fechaMaxLiquidacion)
							);

					ArrayOfOpValoresPOJO arrayOfOpValoresPOJO = consultaOperacionesServicePortType
							.getOperacionesValores(
									portafolio.getClienteCustodio(),
									loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
									-1, // consulta por todas las claves de custodio
									"", 
									"", 
									"", 
									sdf.format(fechaSistema), 
									sdf.format(fechaMaxLiquidacion)
									);
					if(arrayOfOpValoresPOJO != null){
						this.agregarOperacionesValores(arrayOfOpValoresPOJO, fechaSistema, portafolio, portafolioCustodio);
					}

					consultaOperacionesServicePortType = null;
					arrayOfOpValoresPOJO = null;
					if(portafolioCustodio != null && portafolioCustodio.size() > 0)
						this.guardarMovimiento(portafolioCustodio);
				}
			portafolioCustodio = null;

		} catch (Exception e){
			e.printStackTrace();
		}

		return ;

	}

	@Override
	public void agregarOperacionesValores(ArrayOfOpValoresPOJO arrayOfOpValoresPOJO, Date fechaSistema, 
			Portafolio portafolio, List<PortafolioMovimiento> portafolioCustodio) throws ParseException{

		List<OpValoresPOJO> listaOpValoresPOJO = arrayOfOpValoresPOJO.getOpValoresPOJO();
		LOGGER.info( "Se obtubieron " + listaOpValoresPOJO.size() + " operaciones de valores con la calve " + portafolio.getCveCustodio());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		for(OpValoresPOJO opValoresPOJO:listaOpValoresPOJO){

			LOGGER.info( "Fecha recepcion = " + opValoresPOJO.getFECHADERECEPCION() + "----------------------------------------------");
			LOGGER.info( "Fecha concertacion = " + opValoresPOJO.getFECHACONCERTACION() + "----------------------------------------------");
			LOGGER.debug( "Fecha recepcion = Fecha operacion " + opValoresPOJO.getFECHADERECEPCION().toString().substring(0, 10).equals(sdf.format(fechaSistema)) + "----------------------------------------------");
			LOGGER.debug( "Contrato = " + -1 + " Clienete = " + portafolio.getClienteCustodio());
			LOGGER.debug("Folio Bancomer " + opValoresPOJO.getFOLIOCONTROL().getValue() + " Referencia = " + opValoresPOJO.getREFERENCIACLIENTE().getValue() + ",  Estatus = " + opValoresPOJO.getESTATUS().getValue());

			if(opValoresPOJO.getFECHADERECEPCION().toString().substring(0, 10).equals(sdf.format(fechaSistema))){
				PortafolioMovimiento pm = new PortafolioMovimiento();

				pm.setReferencia(opValoresPOJO.getREFERENCIACLIENTE().getValue());
				pm.setStatus(opValoresPOJO.getESTATUS().getValue());
				pm.setFolioCustodio(opValoresPOJO.getFOLIOCONTROL().getValue());			

				pm.setTipoOperacionCustodio(opValoresPOJO.getTIPOOPERACION().getValue());
				pm.setTipoMovimiento(loadProperties.getProperty("tipomovimiento", pm.getTipoOperacionCustodio()));

				//verificar para buscar el tipo de valor
				pm.setTipoValor("");
				pm.setEmisora(opValoresPOJO.getEMISORA().getValue());
				pm.setSerie(opValoresPOJO.getSERIE().getValue());
				pm.setCajonOrigen(opValoresPOJO.getCAJONORIGEN().getValue());
				pm.setCajonDestino(opValoresPOJO.getCAJONDESTINO().getValue());

				String strPortafolio = null;
				Portafolio pPortafolio = null;
				try{
					strPortafolio = opValoresPOJO.getCONTRATO().getValue();
					Integer.parseInt(strPortafolio);
					pPortafolio = portafolioService.findByCveCustodio(strPortafolio);
					if(pPortafolio != null)
						pm.setCvePortafolio(pPortafolio.getCvePortafolio());
				}catch(Exception e){
					pm.setCvePortafolio(opValoresPOJO.getCONTRATO().getValue());
				}

				if(pPortafolio != null){
					if(opValoresPOJO.getCLAVECONTRAPARTE() != null){
						PortafolioContrapartes portafolioContrapartes = 
								portafolioContrapartesService.findByIdCustodioAndCvePortafolio(
										opValoresPOJO.getCLAVECONTRAPARTE().getValue().toString(), pPortafolio.getCvePortafolio());
						if(portafolioContrapartes != null)
							pm.setContraparte(portafolioContrapartes.getIdCrims());
						else
							pm.setContraparte(opValoresPOJO.getCLAVECONTRAPARTE().getValue().toString());
					}else{
						pm.setContraparte(opValoresPOJO.getNOMBREDECONTRAPARTE().getValue());
					}
				}else{
					pm.setContraparte(opValoresPOJO.getNOMBREDECONTRAPARTE().getValue());
				}

				pm.setTasaCupon(0d);
				pm.setTasa(0d);

				pm.setMonto(opValoresPOJO.getIMPORTE().getValue().doubleValue());
				pm.setTasa(opValoresPOJO.getTASA().getValue().doubleValue());
				pm.setMoneda("MXP");
				pm.setMonedaInstrumento("MXP");
				pm.setTipoCambio(0d);
				pm.setFechaOperacion(sdf.parse(opValoresPOJO.getFECHADERECEPCION().toString().substring(0, 10)));
				pm.setFechaLiquidacion(sdf.parse(opValoresPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setClasificacionInstrumento("N");
				pm.setPrecioLimpio(opValoresPOJO.getIMPORTE().getValue().doubleValue()/opValoresPOJO.getTITULOS().getValue().doubleValue());
				pm.setTitulos(opValoresPOJO.getTITULOS().getValue().doubleValue());

				//faltan estos campos
				pm.setPrecioSucio(0d);
				pm.setMontoSucio(0d);

				pm.setComision(0d);
				pm.setImpuesto(0d);

				portafolioCustodio.add(pm);
			}
		}

	}

	@Override
	public void agregarOperacionesEfectivo(ArrayOfOpEfectivoPOJO arrayOfOpEfectivoPOJO, Date fechaSistema, 
			Portafolio portafolio, List<PortafolioMovimiento> portafolioCustodio) throws ParseException{

		List<OpEfectivoPOJO> listaCtaEfectivoPOJO = arrayOfOpEfectivoPOJO.getOpEfectivoPOJO(); 
		LOGGER.info( "Se obtubieron " + listaCtaEfectivoPOJO.size() + " operaciones de efectivo con la calve " + portafolio.getCveCustodio());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		for(OpEfectivoPOJO opEfectivoPOJO:listaCtaEfectivoPOJO){
			LOGGER.info( "Fecha recepcion = " + opEfectivoPOJO.getFECHARECEPCION() + "----------------------------------------------");
			LOGGER.info( "Fecha concertacion = " + opEfectivoPOJO.getFECHACONCERTACION() + "----------------------------------------------");
			LOGGER.debug( "Fecha recepcion = Fecha operacion " + opEfectivoPOJO.getFECHARECEPCION().toString().substring(0, 10).equals(sdf.format(fechaSistema)) + "----------------------------------------------");
			LOGGER.debug( "Contrato = " + -1 + " Clienete = " + portafolio.getClienteCustodio());
			LOGGER.debug("Folio Bancomer " + opEfectivoPOJO.getFOLIOCONTROL().getValue() + " Referencia = " + opEfectivoPOJO.getREFERENCIACLIENTE().getValue() + ",  Estatus = " + opEfectivoPOJO.getESTADO().getValue());
			if(opEfectivoPOJO.getFECHARECEPCION().toString().substring(0, 10).equals(sdf.format(fechaSistema))){

				PortafolioMovimiento pm = new PortafolioMovimiento();

				pm.setReferencia(opEfectivoPOJO.getREFERENCIACLIENTE().getValue());
				pm.setStatus(opEfectivoPOJO.getESTADO().getValue());
				pm.setFolioCustodio(opEfectivoPOJO.getFOLIOCONTROL().getValue());
				pm.setTipoOperacionCustodio(opEfectivoPOJO.getTIPOOPERACION().getValue());
				pm.setTipoMovimiento(loadProperties.getProperty("tipomovimiento", pm.getTipoOperacionCustodio()));
				pm.setTipoValor("51");
				pm.setSerie("A");
				pm.setCajonOrigen("");
				pm.setCajonDestino("");
				pm.setModulo(1001);

				String strPortafolio = null;
				Portafolio pPortafolio = null;
				try{
					strPortafolio = opEfectivoPOJO.getCUENTA().getValue();
					Integer.parseInt(strPortafolio);
					pPortafolio = portafolioService.findByCveCustodio(strPortafolio);
					if(pPortafolio != null)
						pm.setCvePortafolio(pPortafolio.getCvePortafolio());
					pm.setEmisora(pPortafolio.getCvePortafolio());
				}catch(Exception e){
					pm.setCvePortafolio(opEfectivoPOJO.getCUENTA().getValue());
					pm.setEmisora(opEfectivoPOJO.getCUENTA().getValue());
				}

				if(pPortafolio != null){
					if(opEfectivoPOJO.getCLAVECONTRAPARTE() != null){
						PortafolioContrapartes portafolioContrapartes = 
								portafolioContrapartesService.findByIdCustodioAndCvePortafolio(
										opEfectivoPOJO.getCLAVECONTRAPARTE().getValue().toString(), pPortafolio.getCvePortafolio());
						if(portafolioContrapartes != null)
							pm.setContraparte(portafolioContrapartes.getIdCrims());
						else
							pm.setContraparte(opEfectivoPOJO.getCLAVECONTRAPARTE().getValue().toString());
					}else{
						pm.setContraparte(opEfectivoPOJO.getCONTRAPARTE().getValue());
					}
				}else{
					pm.setContraparte(opEfectivoPOJO.getCONTRAPARTE().getValue());
				}

				pm.setTasaCupon(0d);
				pm.setTasa(0d);
				pm.setMonto(opEfectivoPOJO.getIMPORTE().getValue().doubleValue());
				pm.setTasa(0d);
				pm.setMoneda("MXP");
				pm.setMonedaInstrumento("MXP");
				pm.setTipoCambio(0d);

				pm.setFechaOperacion(sdf.parse(opEfectivoPOJO.getFECHARECEPCION().toString().substring(0, 10)));
				pm.setFechaLiquidacion(sdf.parse(opEfectivoPOJO.getFECHALIQUIDACION().toString().substring(0, 10)));
				pm.setFechaVencimiento(sdf.parse(opEfectivoPOJO.getFECHARECEPCION().toString().substring(0, 10)));

				pm.setComision(0d);
				pm.setImpuesto(0d);
				pm.setMontoSucio(pm.getMonto());
				pm.setUsuario("CUSTODIO");
				pm.setMonedaOperacion("MXP");
				pm.setSubtipo("INOUTFIN");
				pm.setClasificacionInstrumento("N");

				//faltan estos campos
				pm.setPrecioLimpio(0d);
				pm.setPrecioSucio(0d);
				pm.setTitulos(0d);

				portafolioCustodio.add(pm);
			}
		}

	}

	@Override
	public void guardarMovimiento(List<PortafolioMovimiento> listaPortCustodio){
		LOGGER.info(" total de operaciones recibidas de custodio = " + listaPortCustodio.size());
		for(PortafolioMovimiento movCustodio:listaPortCustodio){
			PortafolioMovimiento movPlataforma = portafolioMovimientoService.findByFolioCustodio(movCustodio.getFolioCustodio());

			LOGGER.debug( "folio = " + movCustodio.getFolioCustodio() + " Fecha operacion = " + movCustodio.getFechaOperacion() + " Fecha operacion = " + movCustodio.getFechaLiquidacion());
			if(movPlataforma == null){
				LOGGER.debug( "folio no encontrado en plataform = " +  movCustodio.getFolioCustodio() + "***************************************************");

				if(movCustodio.getReferencia() != null && !movCustodio.getReferencia().equals("")){
					movPlataforma = portafolioMovimientoService.findByFechaOperacionAndReferencia(movCustodio.getFechaOperacion(), movCustodio.getReferencia());
				}
			}
			if (movPlataforma != null){
				if(!movPlataforma.getStatus().equals("COMPLETAR")  && 
						!movPlataforma.getStatus().equals("LIQUIDADA") 
						&& !movPlataforma.getStatus().equals("COVAF") ){
					portafolioMovimientoService.actualizaEstatus(movPlataforma.getId(), movCustodio.getStatus(), movCustodio.getFolioCustodio(),
							movCustodio.getCajonOrigen(), movCustodio.getCajonDestino(), movCustodio.getContraparte(), movCustodio.getTipoOperacionCustodio());
				}
			}else{
				if(movCustodio.getTipoMovimiento().equals("FTC")){
					movCustodio.setStatus("CONTRAPARTE");
				}else{
					movCustodio.setStatus("COMPLETAR");
				}
				if(Boolean.valueOf(loadProperties.getProperty("custodio_v2", "custodio.insertar.operacion"))){
					portafolioMovimientoService.saveMovimiento(movCustodio);
				}
			}
		}
	}


	@Override
	public void actualizarByFolioCustodio(PortafolioMovimiento portafolioMovimiento, String usuarioCustodio){
		Portafolio portafolio = portafolioService.findByCvePortafolio(portafolioMovimiento.getCvePortafolio());

		Date fechaSistema  = papParametrosSistemaService.getFechaSistema();
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaSistema);
		cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(loadProperties.getProperty("custodio_v2", "custodio.obtener.dias.sumar.fecha.liquidacion")));
		Date fechaMaxLiquidacion  =  cal.getTime();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			if(portafolioMovimiento.getTipoMovimiento() != null && portafolioMovimiento.getTipoMovimiento().equalsIgnoreCase("FTC")){
				// CONSULTA OPERACIONES DE EFECTIVO
				this.consultaOperacionEfectivo(portafolioMovimiento, portafolio, sdf.format(fechaSistema), sdf.format(fechaMaxLiquidacion),usuarioCustodio);
			}else{
				// CONSULTA OPERACIONES DE VALORES
				this.consultaOperacioneValores(portafolioMovimiento, portafolio, sdf.format(fechaSistema), sdf.format(fechaMaxLiquidacion),usuarioCustodio);
			}
		} catch (Exception e){
			e.printStackTrace();
		}
		return ;
	}

	public void consultaOperacioneValores(PortafolioMovimiento pm, Portafolio portafolio, String fechaSistema, String fechaMaxLiquidacion, String usuarioCustodio){
		try {
			ConsultaOperacionesServicePortType consultaOperacionesServicePortType = null;
			// CONSULTA OPERACIONES DE VALORES
			consultaOperacionesServicePortType = new ConsultaOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.operacion.valores")) )
					.getConsultaOperacionesServiceHttpPort();

			headerToken.setToken(consultaOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.valores")),
					usuarioCustodio,
					portafolio.getClienteCustodio(),
					usuarioCustodio, 
					"-1", 
					"", 
					"fol_control",
					pm.getFolioCustodio(), 
					fechaSistema, 
					fechaMaxLiquidacion
					);

			ArrayOfOpValoresPOJO arrayOfOpValoresPOJO = consultaOperacionesServicePortType
					.getOperacionesValores(
							portafolio.getClienteCustodio(),
							loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
							-1, // consulta por todas las claves de custodio
							"", 
							"fol_control",
							pm.getFolioCustodio(), 
							fechaSistema, 
							fechaMaxLiquidacion
							);

			if(arrayOfOpValoresPOJO != null){
				List<OpValoresPOJO> listaOpValoresPOJO = arrayOfOpValoresPOJO.getOpValoresPOJO();
				LOGGER.info( "Se obtubieron " + listaOpValoresPOJO.size() + " operaciones de valores" );
				if(listaOpValoresPOJO.size() == 1)
					for(OpValoresPOJO opValoresPOJO:listaOpValoresPOJO){
						this.actualizarTipoOperacionValor(pm, opValoresPOJO);
					}
			}

			consultaOperacionesServicePortType = null;
			arrayOfOpValoresPOJO = null;

		} catch (Exception e){
			e.printStackTrace();
		}

		return ;

	}


	public void consultaOperacionEfectivo(PortafolioMovimiento pm, Portafolio portafolio, String fechaSistema, String fechaMaxLiquidacion,String usuarioCustodio){

		try {
			// CONSULTA OPERACIONES DE EFECTIVO
			ConsultaOperacionesServicePortType consultaOperacionesServicePortType = new ConsultaOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.operacion.efectivo")) )
					.getConsultaOperacionesServiceHttpPort();

			headerToken.setToken(consultaOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.efectivo")),
					usuarioCustodio,
					portafolio.getClienteCustodio(),
					usuarioCustodio, 
					"-1", 
					"", 
					"fol_control",
					pm.getFolioCustodio(), 
					fechaSistema, 
					fechaMaxLiquidacion
					);

			ArrayOfOpEfectivoPOJO arrayOfOpEfectivoPOJO =	consultaOperacionesServicePortType
					.getOperacionesEfectivo(
							portafolio.getClienteCustodio(),
							loadProperties.getProperty("custodio_v2", "custodio.usuario"), 
							-1, // consulta por todas las claves de custodio
							"", 
							"fol_control",
							pm.getFolioCustodio(), 
							fechaSistema, 
							fechaMaxLiquidacion
							);
			if(arrayOfOpEfectivoPOJO != null){
				List<OpEfectivoPOJO> listaCtaEfectivoPOJO = arrayOfOpEfectivoPOJO.getOpEfectivoPOJO(); 
				LOGGER.info( "Se obtubieron " + listaCtaEfectivoPOJO.size() + " operaciones de efectivo" );
				if(listaCtaEfectivoPOJO.size() == 1)
					for(OpEfectivoPOJO opEfectivoPOJO:listaCtaEfectivoPOJO){

						this.actualizarTipoOperacionEfectivo(pm, opEfectivoPOJO);
					}
			}
			consultaOperacionesServicePortType = null;
			arrayOfOpEfectivoPOJO = null;

		} catch (Exception e){
			e.printStackTrace();
		}

		return ;

	}

	private void actualizarTipoOperacionEfectivo(PortafolioMovimiento pm, OpEfectivoPOJO opEfectivoPOJO){
		LOGGER.info(" Operacion " + opEfectivoPOJO);
		PortafolioMovimiento movPlataforma = portafolioMovimientoService.findByFolioCustodio(pm.getFolioCustodio());
		movPlataforma.setCajonOrigen("");
		movPlataforma.setCajonDestino("");
		movPlataforma.setTipoOperacionCustodio(opEfectivoPOJO.getTIPOOPERACION().getValue());
		portafolioMovimientoService.saveMovimiento(movPlataforma);
	}

	private void actualizarTipoOperacionValor(PortafolioMovimiento pm, OpValoresPOJO opValoresPOJO){
		LOGGER.info(" Operacion " + opValoresPOJO);
		PortafolioMovimiento movPlataforma = portafolioMovimientoService.findByFolioCustodio(pm.getFolioCustodio());
		movPlataforma.setCajonOrigen(opValoresPOJO.getCAJONORIGEN().getValue());
		movPlataforma.setCajonDestino(opValoresPOJO.getCAJONDESTINO().getValue());
		movPlataforma.setTipoOperacionCustodio(opValoresPOJO.getTIPOOPERACION().getValue());
		portafolioMovimientoService.saveMovimiento(movPlataforma);
	}


	/***
	 * Metodo para consultar los estatus de monitor custudio 
	 */
	@Override
	public void actualizarOperacionesMonitorCustudio(String usuarioCustodio,Date fechaInicial,Date fechaFinal) {
		LOGGER.info("Entro service consultar estatus custodio");
		LOGGER.info("fechaInicial[" + fechaInicial+"]Fecha final["+fechaFinal+"]");

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);

		Date fechaSistema = papParametrosSistemaService.getFechaSistema();
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaSistema);
		cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(loadProperties.getProperty("custodio_v2", "custodio.obtener.dias.sumar.fecha.liquidacion")));
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			Boolean ejecutar = false;
			ejecutar = Boolean
					.valueOf(loadProperties.getProperty("custodio_v2", "custodio.ejecutar.actualiza.estatus"));
			if (ejecutar) {
				for (Portafolio portafolio : portafolios) {
					// CONSULTA OPERACIONES DE EFECTIVO
					ConsultaOperacionesServicePortType consultaOperacionesServicePortType = new ConsultaOperacionesService(
							new URL(loadProperties.getProperty("custodio_v2","custodio.wsdl.consulta.operacion.efectivo"))).getConsultaOperacionesServiceHttpPort();

					//(Object objectPortType, Boolean enviarToken, String usuarioCustodio, Object... parametros)
					headerToken.setToken(consultaOperacionesServicePortType,
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.efectivo")),
							usuarioCustodio,portafolio.getClienteCustodio() ,portafolio.getCvePortafolio(), 
							sdf.format(fechaInicial), sdf.format(fechaFinal));

					LOGGER.info("fecha inicial liquidación: " + fechaInicial);
					LOGGER.info("fecha final liquidación: " + fechaFinal);

					//Consulta operaciones de efectivo


					ArrayOfOpEfectivoPOJO arrayOfOpEfectivoPOJO = consultaOperacionesServicePortType.getOperacionesEfectivo(
							portafolio.getClienteCustodio(),
							usuarioCustodio, 
							-1,
							"",
							"",
							"",
							sdf.format(fechaInicial), 
							sdf.format(fechaFinal));

					// Consultar operaciones de efectivo en custudio 
					if (arrayOfOpEfectivoPOJO != null) {
						List<OpEfectivoPOJO> listaCtaEfectivoPOJO = arrayOfOpEfectivoPOJO.getOpEfectivoPOJO();
						LOGGER.info("Se obtubieron " + listaCtaEfectivoPOJO.size()
						+ " operaciones de efectivo con la clave " + portafolio.getCveCustodio());


						for (OpEfectivoPOJO opEfectivoPOJO : listaCtaEfectivoPOJO) {
							LOGGER.info("Operacion efectivo: origen["+opEfectivoPOJO.getCUENTA().getValue()+"]destino["+opEfectivoPOJO.getCUENTADEPOSITO().getValue()
									+"] ["+opEfectivoPOJO.getCLAVECONTRAPARTE().getValue()+"]_["+opEfectivoPOJO.getCONTRAPARTE().getValue()+"] [" 
									+ opEfectivoPOJO.getESTADO().getValue()+"] Referencia:["+ opEfectivoPOJO.getREFERENCIACLIENTE().getValue()
									+"]Folio control[" + opEfectivoPOJO.getFOLIOCONTROL().getValue()+"]" );

							PortafolioMovimiento pm = 
									portafolioMovimientoService.obtenerMovimientos(opEfectivoPOJO.getREFERENCIACLIENTE().getValue());


							if (pm != null) {
								// Update status
								LOGGER.info("Objeto portafolio movimiento: " + pm.getId());
								portafolioMovimientoDAO.updateCustodio(opEfectivoPOJO.getESTADO().getValue(),opEfectivoPOJO.getFOLIOCONTROL().getValue(),pm.getId());
							}



						}

					}

					//Consulta operaciones de valores en custodio. 
					ArrayOfOpValoresPOJO arrayOfOpValoresPOJO = consultaOperacionesServicePortType
							.getOperacionesValores(
									portafolio.getClienteCustodio(),
									usuarioCustodio,  
									-1, // consulta por todas las claves de custodio
									"", 
									"", 
									"", 
									sdf.format(fechaInicial), 
									sdf.format(fechaFinal)
									);


					// Consultar operaciones de valores en custudio 
					if (arrayOfOpValoresPOJO != null) {
						List<OpValoresPOJO> listaCtaValoresPOJO = arrayOfOpValoresPOJO.getOpValoresPOJO();
						LOGGER.info("Se obtubieron " + listaCtaValoresPOJO.size()
						+ " operaciones de valores con la clave " + portafolio.getCveCustodio());


						for (OpValoresPOJO opValoresPOJO : listaCtaValoresPOJO) {

							//Tipo valor, emisora, serie ,
							LOGGER.info("Operaciones valor: Tipo valor["+opValoresPOJO.getTIPOVALOR().getValue()+"]emisora["+opValoresPOJO.getEMISORA().getValue()+"]serie["+opValoresPOJO.getSERIE().getValue()+"]Referencia["+
									opValoresPOJO.getREFERENCIACLIENTE().getValue()+"]"+ "folio control:["+opValoresPOJO.getFOLIOCONTROL().getValue()+"]" );

							PortafolioMovimiento pm = 
									portafolioMovimientoService.obtenerMovimientos(opValoresPOJO.getREFERENCIACLIENTE().getValue());


							if (pm != null) {
								// Update status
								LOGGER.info("Objeto portafolio movimiento:["+pm.getId()+"]idCRIMIS:["+ pm.getIdCRIMS()+"]" + "Referencia["+ pm.getReferencia()+"]");
								portafolioMovimientoDAO.updateCustodio(opValoresPOJO.getESTATUS().getValue(),opValoresPOJO.getFOLIOCONTROL().getValue(),pm.getId());

							}else {
								LOGGER.info("referencia custodio no encontrado en portafolioMovimiento: " + opValoresPOJO.getREFERENCIACLIENTE().getValue()); 
							}
						}

					}	


				}
			}


		} catch (Exception e) {
			e.printStackTrace();
		}

		return;

	}


}
