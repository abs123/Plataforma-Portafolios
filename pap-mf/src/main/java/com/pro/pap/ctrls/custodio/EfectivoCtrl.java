package com.pro.pap.ctrls.custodio;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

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
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.cuentas.ArrayOfCtaEfectivoPOJO;
import com.pro.pap.mercados.service.ws.cuentas.ConsultaCuentasPortType;
import com.pro.pap.mercados.service.ws.cuentas.ConsultaCuentasService;
import com.pro.pap.mercados.service.ws.cuentas.CtaChequeraPOJO;
import com.pro.pap.mercados.service.ws.cuentas.CtaEfectivoPOJO;

@Controller
public class EfectivoCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;
	
	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;

	private static final Logger LOGGER = LoggerFactory.getLogger(EfectivoCtrl.class);

	@RequestMapping("/efectivo")
	public String efectivo() throws Exception {
		return "custodio/efectivo";
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/cuentas", method = RequestMethod.POST)
	public @ResponseBody List<Portafolio> cuentas(@RequestBody Portafolio portafolio,HttpSession session){

		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());

		List<Portafolio> listaCtaChequeraPOJO = null;
		try {
			String username = (String) session.getAttribute("AttrUserName");
			String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

			ConsultaCuentasPortType consultaCuentasPortType = new ConsultaCuentasService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.cuentas")) )
					.getConsultaCuentasServiceHttpPort();

			headerToken.setToken(consultaCuentasPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.cuentas")),
					usuarioCustodio,
					portafolio.getClienteCustodio(),// cliente custodio
					usuarioCustodio); // usuario custodio

			ArrayOfCtaEfectivoPOJO arrayOfCtaEfectivoPOJO 	= consultaCuentasPortType.getCtasEfectivo(portafolio.getClienteCustodio(), usuarioCustodio);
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
			}

		}  catch (Exception e){
			e.printStackTrace();
		}

		return listaCtaChequeraPOJO;

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/chequeras", method = RequestMethod.POST)
	public @ResponseBody List<Portafolio> chequeras(@RequestBody Portafolio portafolio,HttpSession session){

		LOGGER.debug(XmlSchemaCollection.class.getResource("XmlSchemaCollection.class").toString());

		List<Portafolio> listaCtaChequeraPOJO = null;
		try {
			String username = (String) session.getAttribute("AttrUserName");
			String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

			ConsultaCuentasPortType consultaCuentasPortType = new ConsultaCuentasService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.consulta.cuentas")) )
					.getConsultaCuentasServiceHttpPort();

			headerToken.setToken(consultaCuentasPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.cuentas")),
					usuarioCustodio,
					portafolio.getClienteCustodio(),
					usuarioCustodio);

			ArrayOfCtaEfectivoPOJO arrayOfCtaEfectivoPOJO = consultaCuentasPortType.getCtasEfectivo(portafolio.getClienteCustodio(), usuarioCustodio);
			if(arrayOfCtaEfectivoPOJO != null){
				List<CtaEfectivoPOJO> listaCtaEfectivoPOJO = arrayOfCtaEfectivoPOJO.getCtaEfectivoPOJO();
				for(CtaEfectivoPOJO ctaEfectivoPOJO:listaCtaEfectivoPOJO){
					if(ctaEfectivoPOJO.getNumCuentaEfectivo().toString().trim().equals(portafolio.getCuenta())){
						if(ctaEfectivoPOJO.getLstChequeras() != null && ctaEfectivoPOJO.getLstChequeras().getValue() != null){
							listaCtaChequeraPOJO = new ArrayList<Portafolio>();
							for(CtaChequeraPOJO ctaChequeraPOJO:ctaEfectivoPOJO.getLstChequeras().getValue().getCtaChequeraPOJO()){
								Portafolio portafolios = new Portafolio();
								portafolios.setId(Integer.parseInt(ctaChequeraPOJO.getNumCuentaChequera().getValue()));
								portafolios.setBeneficiario(ctaChequeraPOJO.getBeneficiario().getValue());
								portafolios.setChequera(ctaChequeraPOJO.getNumCuentaChequera().getValue().trim());
								listaCtaChequeraPOJO.add(portafolios);
								LOGGER.info(ctaChequeraPOJO.getNumCuentaChequera().getValue());
								LOGGER.info(ctaChequeraPOJO.getBeneficiario().getValue());
							}
						}
					}
				}
			}

		}  catch (Exception e){
			e.printStackTrace();
		}

		return listaCtaChequeraPOJO;

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/crea/operacion/efectivo", method = RequestMethod.POST)
	public @ResponseBody PortafolioMovimiento efectivo(@RequestBody PortafolioMovimiento portafolioMovimiento, HttpSession session){
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
				
		portafolioMovimiento.setUsuario((String) session.getAttribute("AttrUserName"));
		portafolioMovimientoService.creaOperacionEfectivoV2(portafolioMovimiento,usuarioCustodio);

		return portafolioMovimiento;
	}




}
