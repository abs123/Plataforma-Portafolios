package com.pro.pap.ctrls.movimientos;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.pro.calculadoras.vo.AfiliadosFondoVO;
import com.pro.pap.mercados.entity.ModificacionPortafolio;
import com.pro.pap.mercados.service.ModMovimientosPortafolioService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.vo.AsientoCovafVO;
import com.pro.pap.mercados.vo.AsientosInstitutoReglasVO;
import com.pro.pap.mercados.vo.ModificacionPortafolioVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Jose Luis Campillo Lopez
 *
 */

@Controller
public class ModMovimientosController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ModMovimientosController.class);

	@Autowired
	ModMovimientosPortafolioService modMovimientosPortafolioService;

	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	PortafolioMovimientoService portafolioMovimientoService;			

	@RequestMapping("/modificarPortafolio")
	public String modificarPortafolio() throws Exception {
		return "middleoffice/modificarPortafolio";
	}		
	
	@RequestMapping("/modificarPortafolioNew")
	public String modificarPortafolioNew() throws Exception {
		return "middleoffice/modificarPortafolioNew";
	}

	@RequestMapping(value = "/getPortafolioMovimientos" )	
	public @ResponseBody Map<String, Object> getPortafolioMovimientos(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Integer idUsuarioFirmado = (Integer) session.getAttribute("AttrUserId");			
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("Fetching listLog with itemsPerPage " + portafolioMovimientoVO.getItemsPerPage() + " pagenumber " + portafolioMovimientoVO.getPageNumber());
		LOGGER.info("fecha:" + portafolioMovimientoVO.getFechaOperacion() );

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("itemsPerPage", portafolioMovimientoVO.getItemsPerPage());
		parametros.put("pageNumber", portafolioMovimientoVO.getPageNumber());

		if(portafolioMovimientoVO.getFechaOperacion() != null && !portafolioMovimientoVO.getFechaOperacion().equals("") ){

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(portafolioMovimientoVO.getFechaOperacion());
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
				parametros.put("fechaOperacion", fechas);

		}

		List<PortafolioMovimientoVO> listaPortafolioMovimientoVO = portafolioMovimientoService.findByFiltro(parametros);
		if(listaPortafolioMovimientoVO != null)
			for(PortafolioMovimientoVO movimiento : listaPortafolioMovimientoVO){
				movimiento.setIdUsuarioFirmado(idUsuarioFirmado);
			}
		Long records = portafolioMovimientoService.contar(parametros);

		respuesta.put("data", listaPortafolioMovimientoVO);
		respuesta.put("total_count", records);

		return respuesta;
	}

	@RequestMapping(value = "/confirmarOperacion", method = RequestMethod.POST)
	public ResponseEntity  < PortafolioMovimientoVO > confirmarOperacion(@RequestBody PortafolioMovimientoVO movimiento,  HttpSession session) {
		Integer idUsuario = (Integer) session.getAttribute("AttrUserId");			
		movimiento.setIdUsuarioSolicitante(idUsuario);
		modMovimientosPortafolioService.confirmarOperacion(movimiento);

		return new ResponseEntity < PortafolioMovimientoVO > (movimiento, HttpStatus.OK);
	}	

	@RequestMapping(value = "/actualizarOperacion", method = RequestMethod.POST)
	public ResponseEntity  < PortafolioMovimientoVO > actualizarOperacion(@RequestBody PortafolioMovimientoVO movimiento,  HttpSession session) {
		Integer idUsuario = (Integer) session.getAttribute("AttrUserId");			
		movimiento.setIdUsuarioModifica(idUsuario);
		modMovimientosPortafolioService.actualizarOperacion(movimiento);

		return new ResponseEntity < PortafolioMovimientoVO > (movimiento, HttpStatus.OK);
	}	


}
