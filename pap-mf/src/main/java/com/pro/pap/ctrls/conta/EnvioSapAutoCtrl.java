package com.pro.pap.ctrls.conta;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.base.LoadProperties;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.beans.vo.ContaFileVO;
import com.pro.pap.services.conta.EnvioSap6_0AutoService;
import com.pro.pap.services.conta.EnvioSapAutoService;
 

import mx.org.infonavit.interfacesproasset.ws.interfacesproassetws.InterfacesProassetServiceWSStub.SimulacionPeticion;

@Controller
public class EnvioSapAutoCtrl {

	@Autowired
	private EnvioSap6_0AutoService envioSap6_0AutoService;
	
	@Autowired
	private EnvioSapAutoService envioSapAutoService;

	@Autowired
	private LoadProperties loadProperties;

	private final static Logger LOGGER = LoggerFactory.getLogger(EnvioSapAutoCtrl.class);

	@RequestMapping(value = "/enviosapauto", method = RequestMethod.GET)
	public ModelAndView envioSapAuto(@RequestParam("date") String dateFile, @RequestParam("portafolio") String portafolio, HttpSession session) throws Exception {
		session.removeAttribute("listSimulacionPeticion");
		session.removeAttribute("contaFile");
		
		ModelAndView model = new ModelAndView("conta/enviosapauto");
		model.addObject("dateFile", dateFile);
		model.addObject("portafolio", portafolio);
		return model;
	}

	 
	@RequestMapping(value = "/obtener/previo/enviosap/auto", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String loadDataFile(@RequestParam("date") String date, @RequestParam("portafolio") String portafolio, HttpSession session, HttpServletResponse response){
		try{
			String username = (String) session.getAttribute("AttrUserName");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Map<String, Object> map = envioSapAutoService.getPreviewEnvioSap(sdf.parse(date), username, portafolio);
			 
			
            LOGGER.info("Se gnerar el listado de Simula");
			map.remove("cadena");
			//map.remove("listaCadenas");
			//map.remove("listSimulacionPeticion");

			LOGGER.debug(map.toString());
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(map);
		}catch(Exception e){
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}
	 
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/enviar/poliza/sap", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String sentPolizaSap(@RequestParam("date") String date, @RequestParam("portafolio") String portafolio, HttpSession session, HttpServletResponse response){
			Map<String, Object> map = null; 
			List<String > listaErrores = new ArrayList<>(); 
			List<String> erroresWS = new ArrayList<String>();
		try{	
			LOGGER.info("Preparado para el envio por Simula");
			
			LOGGER.info("===========================================================");
			LOGGER.info("Se reciben fecha:" + date+  "  y Portafolio para el envio: " + portafolio ); 
			LOGGER.info("===========================================================");
			
			String username = (String) session.getAttribute("AttrUserName");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			map = envioSapAutoService.getPreviewEnvioSap(sdf.parse(date), username, portafolio);
            
			if(map == null){
			    throw new Exception("No se obtuvo respuesta de getPreviewEnvioSap");
			}
			
			LOGGER.info("llave del mapa: " +  map.keySet() );

			List<SimulacionPeticion> listSimulacionPeticion = map.containsKey("listSimulacionPeticion")? (List<SimulacionPeticion>) map.get("listSimulacionPeticion"): null; 
			
			listaErrores = map.containsKey("errores") ? (List<String>) map.get("errores"): null; 
			LOGGER.info("listaErrores: " + listaErrores);
			// se debe de imprimir cadenas
			String cadenaSap = map.containsKey("cadena") ? (String) map.get("cadena"): null; 
			List<String> listaCadenas = map.containsKey("listaCadenas") ? (List<String>) map.get("listaCadenas"): null; 
			
			List<ContaFileVO> listaContaFileGenerado =  (List<ContaFileVO>) map.get("listaContaFile");
			
			if(listaContaFileGenerado == null || listaContaFileGenerado.isEmpty()){
			    throw new Exception("No existe información de ContaFile");
			}
			
			LOGGER.debug("Lista de cadenas " + listaCadenas);
			ContaFile contaFileGenerado = new ContaFile();
			BeanUtils.copyProperties(listaContaFileGenerado.get(0), contaFileGenerado);
			
			 

			
			String flagEnvioSAP = loadProperties.getProperty("sap","ws.sap.send");
			LOGGER.info("envio a SAP: " + flagEnvioSAP);

			LOGGER.info("Servicios Rest nuevos para los envios de simula " );
			
			// ======================================================
			// VALIDAR ERRORES DE SIMULACIÓN
			// ======================================================
			if(listaErrores!= null && listaErrores.size()==0 && flagEnvioSAP!=null && flagEnvioSAP.equals("true") ){
				//Este fragmento es para el envio real de polizas
				LOGGER.info("Iniciando envio de simulacion a SAP (servicio REST activo)");
				
				erroresWS = envioSap6_0AutoService.enviaSimulacionSapNuevo6_0(listSimulacionPeticion, username);
				
				LOGGER.info("Retorna de enviaSimulacionSapNuevo errores: " + (erroresWS!= null && erroresWS.size()>0 ? "numero de errores:" +  erroresWS.size(): "______Sin errores____"));
				
				envioSap6_0AutoService.setCadena(cadenaSap);
				envioSap6_0AutoService.setListSimulacionPeticion(listSimulacionPeticion); 
				envioSap6_0AutoService.setUsername(username);
				envioSap6_0AutoService.setCadena(cadenaSap);
				envioSap6_0AutoService.setClavePortafolio(contaFileGenerado.getClavePortafolio());
				envioSap6_0AutoService.setListaCadenas (listaCadenas);
				envioSap6_0AutoService.setContaFile(contaFileGenerado);
				
				LOGGER.info("============================");		
				LOGGER.info("Termina envió  Piloza Simula");		
				LOGGER.info("============================");	
				
				
				
				LOGGER.info("============================");
				LOGGER.info("Error saliendo de simula "   + erroresWS);	
				LOGGER.info("============================");	
				
				
				LOGGER.info("Entrando al servicio REST Registra ");	
				
				if(erroresWS != null && !erroresWS.isEmpty()&& "La póliza fue enviada correctamente a SAP.".equals(erroresWS.get(0)))
					{
					    envioSap6_0AutoService.start();// inicia hilo para poliza registra 
					}
								
				LOGGER.info("============================");	
				LOGGER.info("Termina envió Poliza Regitra");	
				LOGGER.info("============================");	
			}
		 

			listaErrores.addAll(erroresWS );			
			
			
		}catch(Exception e){ 
			  LOGGER.error("Error durante el envío de póliza a SAP", e);

			    String mensajeError = e.getMessage();

			    if (mensajeError == null || mensajeError.trim().isEmpty()) {
			        mensajeError = "No fue posible procesar la solicitud.";
			    }

			    listaErrores.add(mensajeError);

			    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		} 
			int status = HttpServletResponse.SC_CREATED; response.setStatus(status);
			   LOGGER.info("Respuesta del envío a SAP " + status);
        
            
		
		return listaErrores.toString(); 
	}
	 
}
