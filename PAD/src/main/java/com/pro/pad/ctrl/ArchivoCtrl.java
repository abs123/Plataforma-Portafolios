package com.pro.pad.ctrl;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.base.vo.ArchivoPADVO;
import com.pro.pad.entity.ArchivoPAD;
import com.pro.pad.service.ArchivoServicePAD;

@Controller
public class ArchivoCtrl {
	
	@RequestMapping("archivo")
	public String archivo() {
		return "pad/archivo";
	}
	
	@RequestMapping("archivoNuevo")
	public String archivoNuevo() {
		return "pad/archivoNuevo";
	}
	
	@RequestMapping("reproceso")
	public String reproceso() {
		return "pad/reproceso";
	}

	@Autowired 
	private ArchivoServicePAD  archivoServicePAD;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(ArchivoCtrl.class);
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarArchivo", method = RequestMethod.POST)
	public @ResponseBody ArchivoPADVO guardar(@RequestBody ArchivoPADVO archivoVO, HttpSession session) throws ParseException{
		logger.info(session.toString());
		/* 
		 DateFormat formatoHora = new SimpleDateFormat("hh:mm");
		 formatoHora.format(archivoVO.getHoraInicial());
		 formatoHora.format(archivoVO.getHoraFinal());
		  
		 
		
		 logger.info("horaInicio: " + formatoHora.format(archivoVO.getHoraInicial()));
		 logger.info("horaFin: " + formatoHora.format(archivoVO.getHoraFinal()));
		*/
		Integer username = (Integer) session.getAttribute("AttrUserId");
		String user = (String)session.getAttribute("AttrUserName");
		logger.info(username.toString() + "   "+user);
		archivoVO.setIdUsuarioModificacion(username);
		archivoVO.setFechaModificacion(new Date());
		archivoServicePAD.guardar(archivoVO);
		
		return archivoVO;
	}
	
	/**
	 * Baja logica de archivos PAD
	 * @param idArchivo
	 * @param session
	 * @return
	 */
	@RequestMapping(value="/borradoLogicoArchivo", method = RequestMethod.POST)
	public @ResponseBody ArchivoPADVO eliminar(@RequestBody BigInteger idArchivo ,HttpSession session ) {
		logger.info("Entro idArchivo:" + idArchivo);
		archivoServicePAD.bajaLogicaArchivo(idArchivo);
		return null;
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerArchivoVOActivos", method = RequestMethod.POST)
	public @ResponseBody List<ArchivoPADVO> obtenerArchivoVOActivos(){
		logger.info("Entro");
		return archivoServicePAD.obtenerArchivoVOActivos(); 
	}
	
	/**
	 * Se reprocesa archivo por acronimo a partir de una fecha PAD
	 * @param acronimo
	 * @param fecha
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/reprocesaAcronimoDesdeFecha", method = RequestMethod.GET)
	@ResponseBody
	public String reprocesaAcronimoDesdeFecha(@RequestParam("acronimo") String acronimo ,@RequestParam("fecha") String fecha   ,HttpSession session ) {
		logger.info("Entro acronimo:" + acronimo + "  ,desde fecha: " + fecha);
		logger.info( session.getAttribute("AttrUserId").toString());
		Integer idUsuario = (Integer) session.getAttribute("AttrUserId");
		String retorno = "" ; 
		DateFormat sdfFecha = new SimpleDateFormat("yyyyMMdd");
		Date fechaInicial= null;
		try {
			ArchivoPADVO archivo= archivoServicePAD.obtenerArchivoPADActivoPorAcronimo(acronimo);
			List<ArchivoPADVO> listaArchivoPADVO = new ArrayList<>(); 
			List<String> listaRetorno = new ArrayList<>(); 
			listaArchivoPADVO.add(archivo);
			fechaInicial = sdfFecha.parse(fecha);
			logger.info("fechaParseada: " + fechaInicial);
			listaRetorno = archivoServicePAD.reprocesaAcronimoDesdeFecha(listaArchivoPADVO, fechaInicial, idUsuario);
			if (listaRetorno != null) {
				retorno = listaRetorno.get(0); 
			}
		} catch (Exception e) {
			logger.error("Error "+   e.getMessage());
			e.printStackTrace();
			retorno = "Error reprocesado archivoAcronimo: " + acronimo + " ,fechaInicial:" + fecha ; 
		} 
		
		return retorno ;
	}
	
	/**
	 * Verifica proceso de copia de PAD desde fecha dada a archivos activos
	 * @param acronimo
	 * @param fecha
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/verificarProcesoCopiadoPADDesdeFecha", method = RequestMethod.GET)
	@ResponseBody
	public String verificarProcesoCopiadoPADDesdeFecha(@RequestParam("fecha") String fecha  ) {
		logger.info("Entro verficiacion ,desde fecha: " + fecha);
		String retorno = "" ; 
		DateFormat sdfFecha = new SimpleDateFormat("yyyyMMdd");
		Date fechaInicial= null;
		try {
			fechaInicial = sdfFecha.parse(fecha);
			logger.info("fechaParseada: " + fechaInicial);
			retorno = archivoServicePAD.verificarProcesoCopiadoPADDesdeFecha( fechaInicial);
		} catch (Exception e) {
			logger.error("Error "+   e.getMessage());
			e.printStackTrace();
			retorno = "Error validando desde fechaInicial:" + fecha ; 
		} 
		
		return retorno ;
	}/**
	 * Se reprocesa archivo por acronimo a partir de una fecha PAD
	 * @param acronimo
	 * @param fecha
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/reprocesaTodoDeFecha", method = RequestMethod.POST)
	public @ResponseBody List<String> reprocesaTodoDesdeFecha(@RequestBody Date fecha  ,HttpSession session ) {
		logger.info( session.getAttribute("AttrUserId").toString());
		Integer idUsuario = (Integer) session.getAttribute("AttrUserId");
		
		
		List<String> retornoGral = new ArrayList<>();
		
		try {
			logger.info("fecha: " + fecha + " ,idUsuario:" + idUsuario);
			retornoGral = archivoServicePAD.reprocesaAcronimoDesdeFechaXFuenteDatos(fecha, idUsuario);
			
		} catch (Exception e) {
			logger.error("Error "+   e.getMessage());
			e.printStackTrace();
		} 


		logger.info("------------ termino Reproceso  ----------" );

		return retornoGral ;
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/reprocesaTodoDeFechayyyyMMdd", method = RequestMethod.GET)
	public @ResponseBody List<String> reprocesaTodoDesdeFecha(@ModelAttribute("fechaStr") String fechaStr  ,HttpSession session ) {
		logger.info("Entro " +  fechaStr); 
		DateFormat sdfFecha = new SimpleDateFormat("yyyyMMdd");
		List<String> retornoGral = new ArrayList<>();
		try {
			Date fecha = sdfFecha.parse(fechaStr);
			logger.info( session.getAttribute("AttrUserId").toString());
			Integer idUsuario = (Integer) session.getAttribute("AttrUserId");
			
			logger.info("fecha: " + fecha + " ,usuario:" + idUsuario);
			retornoGral = archivoServicePAD.reprocesaAcronimoDesdeFechaXFuenteDatos(fecha, idUsuario);
			
			logger.info("------------ termino Reproceso de fecha  ----------" + fechaStr);
		} catch (Exception e) {
			logger.error("Error "+   e.getMessage());
			e.printStackTrace();
			
		}
		return retornoGral ;
	}
}
