package com.pro.pap.ctrls.conta;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.ctrls.movimientos.PortafolioMovimientosCtrl;
import com.pro.pap.mercados.service.ConciliacionAprobadoService;
import com.pro.pap.mercados.vo.BitacoraConciliacionVO;
import com.pro.pap.mercados.vo.Conciliacion;

@Controller
public class ConciliacionAprobadoCtrl {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientosCtrl.class);

	@Autowired
	ConciliacionAprobadoService conciliacionAprobadoService;
	
	@RequestMapping("/concilaprobado")
	public String conciliacion() {
		return "conciliacion/concilaprobado";
	}
	
	@RequestMapping("/concilaprobadoNew")
	public String garantiasPrestamoValoresNew() throws Exception {
		return "conciliacion/concilaprobadoNew";
	}
	
	@RequestMapping("/conciliaciondetalle")
	public ModelAndView conciliacionDetalle(@RequestParam("id") Long id) {
		return new ModelAndView("conciliacion/conciliaciondetalle", "id", id);
	}
	
	
	@RequestMapping("/conciliaciondetalleNew")
	public ModelAndView conciliacionDetalleNew(@RequestParam("id") Long id) {
		return new ModelAndView("conciliacion/conciliaciondetalleNew", "id", id);
	}
	
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/obtener/list/conciliacion/aprobados", method = RequestMethod.GET)
    public @ResponseBody String obtenerListConciliacionAprobados() throws Exception {
		List<BitacoraConciliacionVO> listBitacora = conciliacionAprobadoService.getAllBitacoraConciliacion();
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(listBitacora);
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/obtener/conciliacion/aprobado", method = RequestMethod.GET)
    public @ResponseBody String obtenerConciliacionAprobado(@RequestParam("id") Long id) throws Exception {
		BitacoraConciliacionVO conciliacion = conciliacionAprobadoService.getBitacoraConciliacion(id);
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(conciliacion);
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/obtener/list/conciliacion/detalle", method = RequestMethod.GET)
    public @ResponseBody String obtenerListConciliacionDetalle(@RequestParam("id") Long id) throws Exception {
		List<Conciliacion> listConciliacion = conciliacionAprobadoService.getConciliacionDetalle(id);
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(listConciliacion);
	}
		
	@RequestMapping(value="/obtener/archivo/conciliacion", method = RequestMethod.GET)
	public void obtenerArchivoConciliacion(@RequestParam("id") Long id, HttpServletResponse response) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		BitacoraConciliacionVO bitacora = conciliacionAprobadoService.getBitacoraConciliacion(id);
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\"conciliacion_infonavit_covaf" + sdf.format(bitacora.getFechaConciliacion()) + ".xlsx\"");
		os.write(conciliacionAprobadoService.exportConciliacion2Excel(bitacora));
		os.close();
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerConciliacionFC", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraConciliacionVO> obtenerConciliacionFC(@RequestParam ("fechaConciliacion") Date fechaConciliacion,HttpSession session){
		
		LOGGER.info("Entro: "  + fechaConciliacion);
		
		return conciliacionAprobadoService.obtenerConciliacionFC(fechaConciliacion);
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerConciliacionFA", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraConciliacionVO> obtenerConciliacionFA(@RequestParam ("fechaAprobacion") Date fechaAprobacion,HttpSession session){
		
		LOGGER.info("Entro: "  + fechaAprobacion);
		
		return conciliacionAprobadoService.obtenerConciliacionFA(fechaAprobacion);
	}
	
}
