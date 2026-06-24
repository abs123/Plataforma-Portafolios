package com.pro.base.ctrl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

import com.pro.base.dto.BitacoraActividadVO;
import com.pro.base.service.BitacoraActividadService;

@Controller
public class BitacoraActividadesCtrl {

	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	private static final Logger logger = LoggerFactory.getLogger(BitacoraActividadesCtrl.class);

	@RequestMapping("/bitacoraActividades")
	public String bitacoraActividades() throws Exception {
		return "bitacora/bitacoraActividades";
	}
	
	@RequestMapping("/bitacoraSeguridad")
	public String bitacoraActividadesSeguridad() throws Exception {
		return "bitacora/bitacoraSeguridad";
	}
	
	@RequestMapping("/obtenerListaBitacoraActividades")
	public @ResponseBody Map<String, Object> obtenerListaBitacoraActividades(@RequestBody Map<String, String> params){
		Map<String, Object> results = new HashMap<String, Object>();
		logger.info("  filtros recibidos mapa: " + params.toString());
		BitacoraActividadVO registro = this.convertMapaToBitacoraActividadVO(params); 
		logger.info("  filtros recibidos: " + registro.toString());
		
		List<BitacoraActividadVO>  list =bitacoraActividadesService.obtenerBitacora(registro);
		
		int totalItems = bitacoraActividadesService.obtenerNumeroRegistros(registro);
		
		Map<String, List<String>> filtros  = bitacoraActividadesService.obtenerfiltro(registro, new String[]{"username","codigoEvento","descripcione","nombres","correo","intentosfallidos","status","direccion_ip","descripcionr","url_pantalla","nombre_modulo"});
		
		results.put("agg", filtros);
		results.put("list", list);
		results.put("totalItems", totalItems);
		
		logger.debug(" filtros:  " + filtros.toString());
		logger.debug("  " + results.toString());
		return results;
	}
	
	@RequestMapping("/obtenerListaDetalle")
	public @ResponseBody BitacoraActividadVO obtenerListaDetalleBitacoraActividades(@RequestBody Integer idBitacora){
		
		BitacoraActividadVO registro =  new BitacoraActividadVO();
		logger.info(" idBitacora seleccionado: " + idBitacora);
		try {
			logger.info(" idBitacora seleccionado: " + idBitacora);
			registro = bitacoraActividadesService.obtenerListaDetalleBitacoraActividades(idBitacora); 
			logger.info("Detalle: " + registro);
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace(); 
			registro =  null; 
		}
		
		return registro;
	}

	/**
	 * Metodo que setea los valores de los filtros dinamicamente al objeto bitacoraActividadVO 
	 * @param params
	 * @return
	 */
	private BitacoraActividadVO convertMapaToBitacoraActividadVO (Map<String, String> params) {
		BitacoraActividadVO registro =  new BitacoraActividadVO();
		try {
			
			logger.info("  " + params.toString());
			
			if (params.get("dfechaIni")!= null ) {
				registro.setFechaInicio(params.get("dfechaIni").substring(0, 10));
			}
			if (params.get("dfechaFin")!= null ) {
				registro.setFechaFin(params.get("dfechaFin").substring(0, 10));		
			}
			if (params.get("itemsperpage")!= null ) {
				registro.setNumeroRegistros( Integer.parseInt(params.get("itemsperpage")));
			}
			if (params.get("pagenum")!= null ) {
				registro.setPagina(Integer.parseInt(params.get("pagenum")));
			}			
			if (params.get("aggusername")!= null ) {
				registro.setUsuarioUsername(params.get("aggusername"));
			}
			if (params.get("aggcodigoEvento")!= null ) {
				registro.setCodigoEvento(params.get("aggcodigoEvento"));	
			}
			if (params.get("aggdescripcione")!= null ) {
				registro.setDescripcionEvento(params.get("aggdescripcione"));	
			}
			if (params.get("aggnombres")!= null ) {
				registro.setUsuarioNombres(params.get("aggnombres"));
			}
			if (params.get("aggcorreo")!= null ) {
				registro.setUsuarioCorreo(params.get("aggcorreo"));
			}
			if (params.get("aggintentosfallidos")!= null ) {
				registro.setIntentosFallidos(Integer.parseInt(params.get("aggintentosfallidos")));
			}
			if(params.get("aggstatus")!= null ) {
				String statusStr=  params.get("aggstatus"); 
				if (statusStr.equalsIgnoreCase("Activo")) {
					registro.setEstatusUsuarioInt(1);
				}else {
					registro.setEstatusUsuarioInt(0);
				}
			}
			if (params.get("aggdireccion_ip")!= null ) {
				registro.setDireccionIp(params.get("aggdireccion_ip"));
			}
			if (params.get("aggdescripcionr")!= null ) {
				registro.setDescripcionRole(params.get("aggdescripcionr"));
			}
			if (params.get("aggnombre_modulo")!= null ) {
				registro.setNombreModulo(params.get("aggnombre_modulo"));
			}
			if (params.get("aggurl_pantalla")!= null ) {
				registro.setUrlPantalla(params.get("aggurl_pantalla"));
			}
			logger.info("filtrosRegistrados:  " + registro.toString());
		}catch (Exception e){
			logger.error(e.getMessage());
			e.printStackTrace();
			registro =  null; 
			
		}
		return registro; 
	}
	
	@RequestMapping("/extraerListaBitacoraActividades")
	public @ResponseBody Map<String, Object> extraerListaBitacoraActividades(@RequestBody Map<String, String> params){
		Map<String, Object> results = new HashMap<String, Object>();
		logger.info("  filtros recibidos mapa: " + params.toString());
		BitacoraActividadVO registro = this.convertMapaToBitacoraActividadVO(params); 
		
		//se manda los registros full 
		registro.setNumeroRegistros(null);
		registro.setPagina(null);
		
		logger.info("  filtros recibidos: " + registro.toString());
		
		List<BitacoraActividadVO>  list =bitacoraActividadesService.obtenerBitacora(registro);
		
		results.put("list", list);
		
		logger.debug("  " + results.toString());
		return results;
	}
	

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/botonGenerico", method = RequestMethod.POST)
	public void botonGenerico(@RequestBody BitacoraActividadVO bitacoraActividadVO){
		logger.info("entra al metodo de boton Generico" + bitacoraActividadVO);
		bitacoraActividadesService.insertaBitacoraActividadDespues(bitacoraActividadVO.getIdEvento(), bitacoraActividadVO.getTabla(), bitacoraActividadVO.getQuery());
	}
	
	
	
	
}
