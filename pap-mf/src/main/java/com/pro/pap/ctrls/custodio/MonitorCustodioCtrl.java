package com.pro.pap.ctrls.custodio;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.service.ActualizaEstatusService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class MonitorCustodioCtrl {

	private static final Logger LOGGER = LoggerFactory.getLogger(MonitorCustodioCtrl.class);

	@Autowired
	UsuarioService usuarioService;

	@Autowired
	private ActualizaEstatusService actualizaEstatusService;

	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;	




	@RequestMapping("/monitorCustodioNew")
	public String modificarPortafolioNew() throws Exception {
		return "custodio/autorizarLiquidacionNew";
	}




	@RequestMapping(value = "/getPortafolioMovimientosAutorizarLiquidacion" )	
	public @ResponseBody Map<String, Object> getPortafolioMovimientos(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {


		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);


		Integer idUsuarioFirmado = (Integer) session.getAttribute("AttrUserId");			
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("Fetching listLog with itemsPerPage " + portafolioMovimientoVO.getItemsPerPage() + " pagenumber " + portafolioMovimientoVO.getPageNumber());
		

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("itemsPerPage", portafolioMovimientoVO.getItemsPerPage());
		parametros.put("pageNumber", portafolioMovimientoVO.getPageNumber());
		LOGGER.info("fechasInicio " + portafolioMovimientoVO.getFechaInicial() );
		LOGGER.info("fechasFin " + portafolioMovimientoVO.getFechaFinal() );
		
		if(portafolioMovimientoVO.getFechaInicial() != null  ){
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(portafolioMovimientoVO.getFechaInicial());
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
				parametros.put("fechaInicial", fechas);

		}
		if(portafolioMovimientoVO.getFechaFinal() != null ){
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(portafolioMovimientoVO.getFechaFinal());
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
				parametros.put("fechaFinal", fechas);

		}
		if(portafolioMovimientoVO.getCvePortafolio() != null && !portafolioMovimientoVO.getCvePortafolio().equals("") ){
			parametros.put("cvePortafolio", portafolioMovimientoVO.getCvePortafolio());
		}

		// Se agrega el metodo para consultar las operaciones de efecivo y valores de
		// custodio.
		LOGGER.info("usuario custodio: " + usuarioCustodio);
		actualizaEstatusService.actualizarOperacionesMonitorCustudio(usuarioCustodio,portafolioMovimientoVO.getFechaInicial(),portafolioMovimientoVO.getFechaFinal());

		//Obtener la lista de movimientos de monitor custodio
		List<PortafolioMovimientoVO> listaPortafolioMovimientoVO = portafolioMovimientoService.findByFiltro(parametros);
		if (listaPortafolioMovimientoVO != null)
			for (PortafolioMovimientoVO movimiento : listaPortafolioMovimientoVO) {
				movimiento.setIdUsuarioFirmado(idUsuarioFirmado);
			}


		Long records = portafolioMovimientoService.contar(parametros);

		respuesta.put("data", listaPortafolioMovimientoVO);
		respuesta.put("total_count", records);

		return respuesta;
	}

	@RequestMapping(value = "/autorizarCancelarOperacionLiquidacion", method = RequestMethod.POST)
	public ResponseEntity  < PortafolioMovimientoVO > autorizarCancelarOperacion(@RequestBody PortafolioMovimientoVO movimiento,  HttpSession session) {

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		portafolioMovimientoService.autorizarCancelarOperacion(movimiento,usuarioCustodio);

		return new ResponseEntity < PortafolioMovimientoVO > (movimiento, HttpStatus.OK);
	}	





}
