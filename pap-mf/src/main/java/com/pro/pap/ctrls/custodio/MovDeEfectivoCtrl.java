package com.pro.pap.ctrls.custodio;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.dao.util.UtilEncode;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;
import com.pro.pap.services.covaf.PortafolioMovimientosService;

@Controller
public class MovDeEfectivoCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;

	@Autowired 
	private PortafolioMovimientosService portafolioMovimientosService; 

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(MovDeEfectivoCtrl.class);

	@RequestMapping("/movdeefectivo")
	public String efectivo() throws Exception {
		return "custodio/movdeefectivo";
	}
	
	@RequestMapping("/movdeefectivoNew")
	public String efectivoNew() throws Exception {
		return "custodio/movdeefectivoNew";
	}


	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtenerMovEfectivo", method = RequestMethod.POST)
	public @ResponseBody Map<String, Object> obtenerMovEfectivo(@RequestBody Portafolio portafolio){

		Date fecha = papParametrosSistemaService.getFechaSistema();
		List<String> status = new ArrayList<String>();
		status.add("CONTRAPARTE");
		status.add("COMPLETAR");
		
		List<String> subtipo = new ArrayList<String>();
		subtipo.add("PAGPROV");
		subtipo.add("INOUTTESO");
		List<PortafolioMovimientoVO> lista =
				portafolioMovimientoService.findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(fecha, "FTC",subtipo,1001, status);

		Map<String, Object> respuesta = new HashMap<String, Object>();
		respuesta.put("data", lista);
		respuesta.put("total_count", lista.size());

		return respuesta;
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtenerMovEfectivoNew", method = RequestMethod.POST)
	public @ResponseBody List <PortafolioMovimientoVO> obtenerMovEfectivo(){
		
		bitacoraActividadesService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento", "findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn");

		Date fecha = papParametrosSistemaService.getFechaSistema();
		List<String> status = new ArrayList<String>();
		status.add("CONTRAPARTE");
		status.add("COMPLETAR");
		
		List<String> subtipo = new ArrayList<String>();
		subtipo.add("PAGPROV");
		subtipo.add("INOUTTESO");
		List<PortafolioMovimientoVO> lista =
				portafolioMovimientoService.findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(fecha, "FTC",subtipo,1001, status);
		LOGGER.info("Lista:" + lista.size());
		Map<String, Object> respuesta = new HashMap<String, Object>();
		respuesta.put("data", lista);
		respuesta.put("total_count", lista.size());

		return lista;
	}

	@RequestMapping(value = "/editarefectivo" )	
	public ModelAndView editarefectivo( @RequestParam("idPortafolio") String idPortafolio, HttpServletResponse response )  {

		Long id = null;
		try{
			id = Long.parseLong(idPortafolio);
		}catch(Exception e){
			LOGGER.debug("no se puede hacer decode");
		}
		if(id == null){
			id = Long.parseLong(UtilEncode.decode(idPortafolio));
		}

		return new ModelAndView("custodio/completarefectivo", "idPortafolio", id);
	}

	@RequestMapping(value = "/obtener/movimiento" )	
	public @ResponseBody PortafolioMovimientoVO obtenerMovimiento(@RequestBody PortafolioMovimiento portafolioMovimiento, HttpSession session){

		PortafolioMovimientoVO porta = portafolioMovimientoService.findVOById(portafolioMovimiento.getId());

		return porta;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/operacion/cambiar/estatus", method = RequestMethod.POST)
	public @ResponseBody PortafolioMovimiento operacionEnviar(@RequestBody PortafolioMovimiento portafolioMovimiento, HttpSession session){
		LOGGER.info("clave de portafolio: " + portafolioMovimiento.getCvePortafolio());
		portafolioMovimiento.setRespuesta("" + portafolioMovimiento.getCvePortafolio());
		try {
			PortafolioMovimientoVO p = portafolioMovimientoService.findVOById(portafolioMovimiento.getId());
			LOGGER.info(p.toString());
			if(p != null){

				Date fechaAnterior = papParametrosSistemaService.getFechaHabilAnterior();
				
				portafolioMovimientosService.downloadPreConFile2Local(fechaAnterior);
				
				
				Map<String, Double> mapaPrecios = portafolioMovimientosService.obtenerPrecioContable(fechaAnterior);
				
			
				if (mapaPrecios.containsKey(portafolioMovimiento.getCvePortafolio())) {
					PortafolioMovimiento porta = new PortafolioMovimiento();
					BeanUtils.copyProperties(p, porta);
					porta.setUsuario((String) session.getAttribute("AttrUserName"));
					porta.setStatus("CUSTODIO");
					portafolioMovimientoService.saveMovimiento(porta);
					
					portafolioMovimientosService.actualizarTitulos(mapaPrecios);
					
					portafolioMovimiento.setRespuesta("OK");
				} else {
					portafolioMovimiento.setRespuesta(""+ portafolioMovimiento.getCvePortafolio());
				}
			}
		} catch (Exception e){
			portafolioMovimiento.setRespuesta(" Error, favor de verificar " + e.getMessage());
			e.printStackTrace();
			LOGGER.info("" + e);
		}

		return portafolioMovimiento;
	}


	@RequestMapping("/enviar/operacion/modificada")
	public @ResponseBody PortafolioMovimiento  operacionCustodio(@RequestBody PortafolioMovimiento portafolioMovimiento,
			HttpServletRequest request, HttpServletResponse response, HttpSession session) throws Exception  {
		
		//actualizacion de titulos con precon 
				Date fechaAnterior = papParametrosSistemaService.getFechaHabilAnterior();
				portafolioMovimientosService.downloadPreConFile2Local(fechaAnterior);
				Map<String, Double> mapaPrecios = portafolioMovimientosService.obtenerPrecioContable(fechaAnterior);
				
			
				if (mapaPrecios.containsKey(portafolioMovimiento.getCvePortafolio())) {
					
					portafolioMovimientosService.actualizarTitulosCompletarEfectivo(mapaPrecios,portafolioMovimiento);
				}	
		
		
		PortafolioMovimiento movimiento = portafolioMovimientoService.findById(portafolioMovimiento.getId());
		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		
		if(movimiento != null){
			movimiento.setRespuesta(" Error al enviar a custodio ");

			portafolioMovimiento.setStatus("CAPTURADA");
			if(movimiento.getUsuario() != null && !movimiento.getUsuario().equals(""))
				portafolioMovimiento.setUsuario((String) session.getAttribute("AttrUserName"));
			portafolioMovimiento.setTitulos(movimiento.getTitulos());
			portafolioMovimiento.setPrecioLimpio(movimiento.getPrecioLimpio());
			portafolioMovimiento.setTasa(movimiento.getTasa());
			portafolioMovimiento.setPrecioSucio(movimiento.getPrecioSucio());
			portafolioMovimiento.setComision(movimiento.getComision());
			portafolioMovimiento.setModulo(movimiento.getModulo());
			portafolioMovimiento.setMonedaOperacion(movimiento.getMonedaOperacion());
			portafolioMovimiento.setMonedaInstrumento(movimiento.getMonedaInstrumento());
			portafolioMovimiento.setSubtipo(movimiento.getSubtipo());
			portafolioMovimiento.setClasificacionInstrumento(movimiento.getClasificacionInstrumento());
			portafolioMovimiento.setTipoCambio(movimiento.getTipoCambio());

			portafolioMovimientoService.creaOperacionEfectivoV2(portafolioMovimiento,usuarioCustodio);
			//TODO: hiv: poner metodo para actualizar tipo movimiento custodio
			movimiento.setRespuesta(portafolioMovimiento.getRespuesta());
		}else{
			movimiento = new PortafolioMovimiento();
			movimiento.setRespuesta(" Error al enviar a custodio ");
		}

		return movimiento;
	}

}
