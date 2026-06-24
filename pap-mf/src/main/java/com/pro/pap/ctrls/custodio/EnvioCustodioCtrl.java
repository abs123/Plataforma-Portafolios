package com.pro.pap.ctrls.custodio;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.mortbay.util.ajax.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.dao.util.UtilEncode;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;
import com.pro.pap.services.custodio.EnvioCustodioService;

@Controller
public class EnvioCustodioCtrl {
	
	@Autowired
	UsuarioService usuarioService;


	@Autowired
	private EnvioCustodioService envioCustodioService;

	private static final Logger LOGGER = LoggerFactory.getLogger(EnvioCustodioCtrl.class);

	@RequestMapping("/envioCustodio")
	public String reporteOperacioneEfectivo() throws Exception {
		return "envioCustodioNew";
	}	

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMovimientoCustodio", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimiento(@RequestBody String  idPortafolio,HttpSession session){
		LOGGER.info("entraa controller #####");
		return	envioCustodioService.obtenerMovimiento(idPortafolio);

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMovimientoCustodioFV", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientoFV(@RequestBody String  idPortafolio,@RequestParam  Date fechaVencimiento ,HttpSession session){
		LOGGER.info("entraa controller #####"+fechaVencimiento);
		
	return	envioCustodioService.obtenerMovimientoFV(idPortafolio,fechaVencimiento);

	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMovimientoCustodioFO", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientoFO(@RequestBody String  idPortafolio,@RequestParam  Date fechaOperacion,HttpSession session){
		LOGGER.info("entraa controller #####"+fechaOperacion);
		
	return	envioCustodioService.obtenerMovimientoFO(idPortafolio,fechaOperacion);

	}

	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMovimientoCustodioFL", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientoFL(@RequestBody String  idPortafolio,@RequestParam  Date fechaLiq,HttpSession session){
		LOGGER.info("entraa controller #####"+fechaLiq);
		
	return	envioCustodioService.obtenerMovimientoFL(idPortafolio,fechaLiq);

	}

	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/saveCustodio", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO>  saveCustodio(@RequestBody List<PortafolioMovimientoVO>  datos,  HttpSession session){
	
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		List<PortafolioMovimientoVO> respuesta=null;
		
		
		  
		LOGGER.info("entraa  70#####");
		LOGGER.info("entraa save custodio #####");
	
			
		try {
			respuesta = 	envioCustodioService.confirmaCustodio(datos,usuarioCustodio);
			
		} catch (IOException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		LOGGER.info("entraa  70#####");
		    
		 
		return respuesta;
			
	}
}
