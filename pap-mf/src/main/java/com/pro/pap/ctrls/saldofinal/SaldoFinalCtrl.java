package com.pro.pap.ctrls.saldofinal;

import java.io.OutputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.ws.commons.schema.XmlSchemaCollection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.ctrls.custodio.EfectivoCtrl;
import com.pro.pap.ctrls.utils.ExcelExportUtils;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.SaldoFinal;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.SaldoFinalService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.cuentas.ArrayOfCtaEfectivoPOJO;
import com.pro.pap.mercados.service.ws.cuentas.ConsultaCuentasPortType;
import com.pro.pap.mercados.service.ws.cuentas.ConsultaCuentasService;
import com.pro.pap.mercados.service.ws.cuentas.CtaEfectivoPOJO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.AbonosPOJO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.CargosPOJO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.DetallePrecontable;
import com.pro.pap.mercados.service.ws.operaciones.detalle.DetallePrecontablePOJO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.DetallePrecontablePortType;
import com.pro.pap.mercados.service.ws.operaciones.detalle.DetalleSaldoDTO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.EventosAbonosPOJO;
import com.pro.pap.mercados.service.ws.operaciones.detalle.EventosCargosPOJO;
import com.pro.pap.mercados.service.ws.saldos.Saldos;
import com.pro.pap.mercados.service.ws.saldos.SaldosPortType;

@Controller
public class SaldoFinalCtrl {
	
	@Autowired
	UsuarioService usuarioService;

	@Autowired
	SaldoFinalService saldoFinalService;

	@Autowired
	PortafolioService portafolioService;

	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(EfectivoCtrl.class);

	@RequestMapping("/saldofinal")
	public String saldofinal() throws Exception {
		return "saldofinal/saldofinal";
	}
	
	@RequestMapping("/saldofinalNew")
	public String saldofinalNew() throws Exception {
		return "saldofinal/saldofinalNew";
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/saldofinal", method = RequestMethod.POST)
	public @ResponseBody Map<String,Object> obtenerSaldosFinales(@RequestBody Date fecha){

		Map<String,Object> map = saldoFinalService.findByFecha(fecha);

		return map;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/portafolios", method = RequestMethod.POST)
	public @ResponseBody List<Portafolio> getPortafolios(HttpSession session){
		List<Portafolio> portafolios = portafolioService.findByActivo(true);

		return portafolios;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/enviar/saldosfinales", method = RequestMethod.POST)
	public @ResponseBody Map<String,Object> enviarSaldoFinales(@RequestBody List<SaldoFinal> saldos, HttpSession session){
		try {
			String username = (String) session.getAttribute("AttrUserName");
			if(saldos.size()>0){
				Date fecha = saldos.get(0).getFecha();
				saldoFinalService.deleteByFecha(fecha);
				saldoFinalService.saveSaldosFinales(saldos, username);
			}
		} catch (Exception e) {
			LOGGER.error("Exception:", e);
		}

		Map<String,Object> map = new HashMap<String,Object>();
		map.put("saldos", saldos);
		return map;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/saldofinalCustodio", method = RequestMethod.POST)
	public @ResponseBody Map<String,Object> saldofinalCustodio(@RequestBody Portafolio portafolio, HttpSession session){
		
		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		String respuestaConsultarSaldos = "";
		List<Double> respuestaConsultarSaldosFecha = null;
		try {
			String username = (String) session.getAttribute("AttrUserName");
			String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
			
			if (usuarioCustodio != null && !usuarioCustodio.isEmpty()) {
				LOGGER.info("-->" + loadProperties);
				SaldosPortType saldosPortType = new Saldos(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.saldo.final")) )
						.getSaldosHttpPort(); 

				headerToken.setToken(saldosPortType, 
						Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.final")),
						usuarioCustodio,
						portafolio.getClienteCustodio(), // cliente custodio
						portafolio.getCveCustodio(), // clave de custodio
						usuarioCustodio); // usuario de custodio

				respuestaConsultarSaldos =	saldosPortType.consultarSaldos(
						portafolio.getClienteCustodio(),
						Integer.parseInt(portafolio.getCveCustodio()), 
						usuarioCustodio
						);
				LOGGER.info(respuestaConsultarSaldos);
				saldosPortType = new Saldos(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.saldo.final")) )
						.getSaldosHttpPort();

				headerToken.setToken(saldosPortType, 
						Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.final")),
						portafolio.getCveCustodio(), 
						sdf.format(portafolio.getFecha()),
						usuarioCustodio);

				respuestaConsultarSaldosFecha = saldosPortType.consultarSaldosFecha(
						Integer.parseInt(portafolio.getCveCustodio()), 
						sdf.format(portafolio.getFecha()),	
						usuarioCustodio
						).getDouble();
				LOGGER.info(respuestaConsultarSaldosFecha.toString());
				 
			}else {
				LOGGER.error("El usuario no tiene una relacion con usuarioCustodio ");
			}
			
		}catch (Exception e){
			LOGGER.error("Exception:", e);
		}

		String[] resultado = respuestaConsultarSaldos.split("\\\n")[0].split("\\|");

		Map<String,Object> map = new HashMap<String, Object>();
		if(resultado.length > 2 && resultado[3] != null)
			map.put("montoCustodio", resultado[3]);
		map.put("respuestaConsultarSaldos", respuestaConsultarSaldos);
		map.put("respuestaConsultarSaldosFecha", respuestaConsultarSaldosFecha);

		LOGGER.info(map.toString());
		return map;
	}


	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/detalleSaldo", method = RequestMethod.POST)
	public @ResponseBody Map<String,Object> detalleSaldo(@RequestBody Portafolio portafolio,HttpSession session){

		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Date fechaSistema  =portafolio.getFecha();	

		List<DetalleSaldoDTO>  abonos = new ArrayList<DetalleSaldoDTO>();
		List<DetalleSaldoDTO>  abonosevento = new ArrayList<DetalleSaldoDTO>();
		List<DetalleSaldoDTO>  cargos = new ArrayList<DetalleSaldoDTO>();
		List<DetalleSaldoDTO>  cargosevento = new ArrayList<DetalleSaldoDTO>();

		DetallePrecontablePOJO detallePrecontablePOJO = null;
		try {

			String username = (String) session.getAttribute("AttrUserName");
			String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

			List<Portafolio> cuentas = this.cuentas(portafolio, usuarioCustodio  );
			if(cuentas != null && cuentas.size() > 0){
				for(Portafolio cuenta: cuentas){
					DetallePrecontablePortType detallePrecontablePortType = new DetallePrecontable(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.detalle.saldo")) )
							.getDetallePrecontableHttpPort();

					headerToken.setToken(detallePrecontablePortType, 
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.detalle.saldo")),
							usuarioCustodio,
							sdf.format(fechaSistema), // fecha sistema
							cuenta.getCuenta(), //
							usuarioCustodio, 
							String.valueOf(portafolio.getTipoSaldo()));
					LOGGER.info(fechaSistema.toString());
					LOGGER.info((cuenta.getCuenta()));
					LOGGER.info(usuarioCustodio);
					LOGGER.info(portafolio.getTipoSaldo().toString());
					detallePrecontablePOJO = detallePrecontablePortType
							.getDetallesPrecontable(sdf.format(fechaSistema), Integer.parseInt(cuenta.getCuenta()), 
									usuarioCustodio, portafolio.getTipoSaldo());
					if(detallePrecontablePOJO != null ){
						if(detallePrecontablePOJO.getABONOS().getValue() != null)
							for(AbonosPOJO abonosPOJO :detallePrecontablePOJO.getABONOS().getValue().getAbonosPOJO()){
								DetalleSaldoDTO detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setContraparte(abonosPOJO.getCONTRAPARTE().getValue());
								detalleSaldoDTO.setEmisora(abonosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setOperacion(abonosPOJO.getOPERACION().getValue());
								detalleSaldoDTO.setSerie(abonosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setImporte(abonosPOJO.getIMPORTE());

								abonos.add(detalleSaldoDTO);
							}

						if(detallePrecontablePOJO.getABONOSEVENTO().getValue() != null)
							for(EventosAbonosPOJO eventosAbonosPOJO :detallePrecontablePOJO.getABONOSEVENTO().getValue().getEventosAbonosPOJO()){
								DetalleSaldoDTO detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setTipoValor(eventosAbonosPOJO.getTIPOVALOR().getValue());
								detalleSaldoDTO.setEmisora(eventosAbonosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setSerie(eventosAbonosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setContrato(eventosAbonosPOJO.getCONTRATO().getValue());
								detalleSaldoDTO.setRazon(eventosAbonosPOJO.getRAZON());
								detalleSaldoDTO.setImporte(eventosAbonosPOJO.getIMPORTE());
								detalleSaldoDTO.setDescripcion(eventosAbonosPOJO.getDESCRIPCION().getValue());
								abonosevento.add(detalleSaldoDTO);
							}

						if(detallePrecontablePOJO.getCARGOS().getValue() != null)
							for(CargosPOJO cargosPOJO :detallePrecontablePOJO.getCARGOS().getValue().getCargosPOJO()){
								DetalleSaldoDTO detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setContraparte(cargosPOJO.getCONTRAPARTE().getValue());
								detalleSaldoDTO.setEmisora(cargosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setOperacion(cargosPOJO.getOPERACION().getValue());
								detalleSaldoDTO.setSerie(cargosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setImporte(cargosPOJO.getIMPORTE());

								cargos.add(detalleSaldoDTO);
							}

						if(detallePrecontablePOJO.getCARGOSEVENTO().getValue() != null)
							for(EventosCargosPOJO eventosCargosPOJO :detallePrecontablePOJO.getCARGOSEVENTO().getValue().getEventosCargosPOJO()){
								DetalleSaldoDTO detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setTipoValor(eventosCargosPOJO.getTIPOVALOR().getValue());
								detalleSaldoDTO.setEmisora(eventosCargosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setSerie(eventosCargosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setContrato(eventosCargosPOJO.getCONTRATO().getValue());
								detalleSaldoDTO.setRazon(eventosCargosPOJO.getRAZON());
								detalleSaldoDTO.setImporte(eventosCargosPOJO.getIMPORTE());
								detalleSaldoDTO.setDescripcion(eventosCargosPOJO.getDESCRIPCION().getValue());
								cargosevento.add(detalleSaldoDTO);
							}
					}
					//bitacoraActividadesService.insertaBitacoraActividad(35, usuarioCustodio);
				}
			}
		}catch(Exception e){
			LOGGER.error("Exception:", e);
		}

		Map<String,Object> map = new HashMap<String, Object>();
		map.put("abonos", abonos);
		map.put("abonosevento", abonosevento);
		map.put("cargos", cargos);
		map.put("cargosevento", cargosevento);

		return map;
	}

	private List<Portafolio> cuentas(Portafolio portafolio,String usuarioCustodio  ){

		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());

		List<Portafolio> listaCtaChequeraPOJO = null;
		try {
			ConsultaCuentasPortType consultaCuentasPortType = new ConsultaCuentasService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.cuentas")) )
					.getConsultaCuentasServiceHttpPort();

			headerToken.setToken(consultaCuentasPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.cuentas")),
					usuarioCustodio,
					portafolio.getClienteCustodio(),
					usuarioCustodio  );

			ArrayOfCtaEfectivoPOJO arrayOfCtaEfectivoPOJO 	= consultaCuentasPortType.getCtasEfectivo(portafolio.getClienteCustodio(), usuarioCustodio
					);
			if(arrayOfCtaEfectivoPOJO != null){
				List<CtaEfectivoPOJO> listaCtaEfectivoPOJO = arrayOfCtaEfectivoPOJO.getCtaEfectivoPOJO();
				listaCtaChequeraPOJO = new ArrayList<Portafolio>();
				for(CtaEfectivoPOJO ctaEfectivoPOJO:listaCtaEfectivoPOJO){
					Portafolio portafolios = new Portafolio();
					portafolios.setId(ctaEfectivoPOJO.getNumCuentaEfectivo());
					portafolios.setCuenta(ctaEfectivoPOJO.getNumCuentaEfectivo().toString());
					portafolios.setClienteCustodio(portafolio.getClienteCustodio());
					portafolios.setCvePortafolio(portafolio.getCvePortafolio());
					listaCtaChequeraPOJO.add(portafolios);
				}
				bitacoraActividadesService.insertaBitacoraActividadDespues(12, null,null);
			}

		}  catch (Exception e){
			LOGGER.error("Exception:", e);
		}

		return listaCtaChequeraPOJO;
	}

	@RequestMapping(value="/obtener/archivoDetalleSaldo", method = RequestMethod.POST)
	public void archivoDetallePremios(@RequestBody Portafolio portafolio, HttpServletResponse response,HttpSession session) throws Exception {
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\"archivoDetalleSaldo.xlsx\"");

		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Date fechaSistema  = portafolio.getFecha();

		List<DetalleSaldoDTO>  abonos = new ArrayList<DetalleSaldoDTO>();
		DetalleSaldoDTO detalleSaldoDTO;
		DetallePrecontablePOJO detallePrecontablePOJO = null;
		try {
			String username = (String) session.getAttribute("AttrUserName");
			String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

			List<Portafolio> cuentas = this.cuentas(portafolio,usuarioCustodio);
			if(cuentas != null && cuentas.size() > 0){
				for(Portafolio cuenta: cuentas){
					DetallePrecontablePortType detallePrecontablePortType = new DetallePrecontable(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.detalle.saldo")) )
							.getDetallePrecontableHttpPort();

					headerToken.setToken(detallePrecontablePortType, 
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.detalle.saldo")),
							usuarioCustodio,
							sdf.format(fechaSistema), 
							cuenta.getCuenta(),
							usuarioCustodio, 
							String.valueOf(portafolio.getTipoSaldo()));

					detallePrecontablePOJO = detallePrecontablePortType
							.getDetallesPrecontable(sdf.format(fechaSistema), Integer.parseInt(cuenta.getCuenta()), 
									usuarioCustodio, portafolio.getTipoSaldo());
					if(detallePrecontablePOJO != null ){
						if(detallePrecontablePOJO.getABONOS().getValue() != null){
							for(AbonosPOJO abonosPOJO :detallePrecontablePOJO.getABONOS().getValue().getAbonosPOJO()){
								detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setCargoAbono("Detalle abonos (otros) ");
								detalleSaldoDTO.setContraparte(abonosPOJO.getCONTRAPARTE().getValue());
								detalleSaldoDTO.setEmisora(abonosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setOperacion(abonosPOJO.getOPERACION().getValue());
								detalleSaldoDTO.setSerie(abonosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setImporte(abonosPOJO.getIMPORTE());

								abonos.add(detalleSaldoDTO);
							}
							detalleSaldoDTO = new DetalleSaldoDTO();
							abonos.add(detalleSaldoDTO);
						}

						if(detallePrecontablePOJO.getABONOSEVENTO().getValue() != null){
							for(EventosAbonosPOJO eventosAbonosPOJO :detallePrecontablePOJO.getABONOSEVENTO().getValue().getEventosAbonosPOJO()){
								detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setCargoAbono("Detalle abonos evento ");
								detalleSaldoDTO.setTipoValor(eventosAbonosPOJO.getTIPOVALOR().getValue());
								detalleSaldoDTO.setEmisora(eventosAbonosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setSerie(eventosAbonosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setContrato(eventosAbonosPOJO.getCONTRATO().getValue());
								detalleSaldoDTO.setRazon(eventosAbonosPOJO.getRAZON());
								detalleSaldoDTO.setImporte(eventosAbonosPOJO.getIMPORTE());
								detalleSaldoDTO.setDescripcion(eventosAbonosPOJO.getDESCRIPCION().getValue());
								abonos.add(detalleSaldoDTO);
							}
							detalleSaldoDTO = new DetalleSaldoDTO();
							abonos.add(detalleSaldoDTO);
						}

						if(detallePrecontablePOJO.getCARGOS().getValue() != null){
							for(CargosPOJO cargosPOJO :detallePrecontablePOJO.getCARGOS().getValue().getCargosPOJO()){
								detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setCargoAbono("Detalle cargos (otros) ");
								detalleSaldoDTO.setContraparte(cargosPOJO.getCONTRAPARTE().getValue());
								detalleSaldoDTO.setEmisora(cargosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setOperacion(cargosPOJO.getOPERACION().getValue());
								detalleSaldoDTO.setSerie(cargosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setImporte(cargosPOJO.getIMPORTE());

								abonos.add(detalleSaldoDTO);
							}
							detalleSaldoDTO = new DetalleSaldoDTO();
							abonos.add(detalleSaldoDTO);
						}

						if(detallePrecontablePOJO.getCARGOSEVENTO().getValue() != null){
							for(EventosCargosPOJO eventosCargosPOJO :detallePrecontablePOJO.getCARGOSEVENTO().getValue().getEventosCargosPOJO()){
								detalleSaldoDTO = new DetalleSaldoDTO();
								detalleSaldoDTO.setCargoAbono("Detalle Cargo  evento");
								detalleSaldoDTO.setTipoValor(eventosCargosPOJO.getTIPOVALOR().getValue());
								detalleSaldoDTO.setEmisora(eventosCargosPOJO.getEMISORA().getValue());
								detalleSaldoDTO.setSerie(eventosCargosPOJO.getSERIE().getValue());
								detalleSaldoDTO.setContrato(eventosCargosPOJO.getCONTRATO().getValue());
								detalleSaldoDTO.setRazon(eventosCargosPOJO.getRAZON());
								detalleSaldoDTO.setImporte(eventosCargosPOJO.getIMPORTE());
								detalleSaldoDTO.setDescripcion(eventosCargosPOJO.getDESCRIPCION().getValue());
								abonos.add(detalleSaldoDTO);
							}
							detalleSaldoDTO = new DetalleSaldoDTO();
							abonos.add(detalleSaldoDTO);
						}
					}
				}
				
				bitacoraActividadesService.insertaBitacoraActividadDespues(35, null, null);
			}
		}catch (Exception e){
			LOGGER.error("Exception:", e);
		}

		ExcelExportUtils exporter = new ExcelExportUtils();
		//exporter.setHeaderColor((short)22);
		byte[] xlsfile = exporter.saldoOperadoFormatter(new String[]{"Contraparte","TipoValor","Emisora","Operacion","Serie","Razon","Importe","Tipo","Cargo/Abono"}, abonos,fechaSistema);
		// 	byte[] xlsfile =  exporter.transformListOfObject2ExcelFile(titles, 
		//				new String[]{"Contraparte","TipoValor","Emisora","Operacion","Serie","Contrato","Razon","Importe"},  
		//				new String[]{"contraparte","tipoValor","emisora","operacion","serie","contrato","razon","importe"},
		//				abonos,
		//				new String[]{"",           "",         "",       "",         "",     "",        "",     "#,##0.00;\\-#,##0.00"}
		//				);

		os.write(xlsfile);
		os.close();
	}
}
