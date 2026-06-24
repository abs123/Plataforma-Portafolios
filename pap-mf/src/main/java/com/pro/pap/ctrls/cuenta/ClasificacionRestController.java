package com.pro.pap.ctrls.cuenta;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pro.pap.mercados.service.ClasificacionCovafService;
import com.pro.pap.mercados.service.ClasificacionService;
import com.pro.pap.mercados.service.EstatusClasificacionService;
import com.pro.pap.mercados.vo.ClasificacionCovafVO;
import com.pro.pap.mercados.vo.ClasificacionVO;
import com.pro.pap.mercados.vo.EstatusClasificacionVO;

@RestController
public class ClasificacionRestController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(ClasificacionRestController.class);
	
	@Autowired
	ClasificacionCovafService clasificacionCovafService; 

	@Autowired
	EstatusClasificacionService estatusClasificacionService;
	
	@Autowired
	ClasificacionService clasificacionService;

	@RequestMapping(value = "/getClasificacionCovaf/{itemsPerPage}/{pagenumber}/{fecha}/{estatus}/{usuario}" )	
	public @ResponseBody Map<String, Object> getClasificacionCovaf(@PathVariable long itemsPerPage, @PathVariable long pagenumber, @PathVariable Date fecha, 
			@PathVariable Integer estatus, @PathVariable Integer usuario) {		
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("Fetching listLog with itemsPerPage " + itemsPerPage + " pagenumber " + pagenumber);
		LOGGER.info("fecha:" + fecha + " estatus:" + estatus + " usuario:" + usuario);

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("itemsPerPage", itemsPerPage);
		parametros.put("pageNumber", pagenumber);
		if(fecha != null && !fecha.equals("") ){

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(fecha);
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
				parametros.put("fecha", fechas);

		}

		if(estatus > 0  ){
			parametros.put("estatus", estatus);
		}

		if(usuario > 0 ){
			parametros.put("usuario", usuario);
		}

		List<ClasificacionCovafVO> listaCuenta = clasificacionCovafService.buscar(parametros);
		respuesta.put("data",listaCuenta);
		respuesta.put("total_count",clasificacionCovafService.contar(parametros));
		return respuesta;
	}

	@RequestMapping(value = "/getEstatusClasificacion")
	public ResponseEntity<List<EstatusClasificacionVO>> getEstatusClasificacion() {
		List<EstatusClasificacionVO> estatuss = estatusClasificacionService.buscarTodos();
		estatuss.add(0, new EstatusClasificacionVO(0, "Todos"));
		if(estatuss.isEmpty()){
			return new ResponseEntity<List<EstatusClasificacionVO>>(HttpStatus.NO_CONTENT);//You many decide to return HttpStatus.NOT_FOUND
		}
		return new ResponseEntity<List<EstatusClasificacionVO>>(estatuss, HttpStatus.OK);
	}

	@RequestMapping(value = "/getClasificacion")
	public ResponseEntity<List<ClasificacionVO>> getClasificacion() {
		List<ClasificacionVO> clasificciones = clasificacionService.buscarTodos();
		for(ClasificacionVO clasificacionVO : clasificciones){
			clasificacionVO.setDescripcion(clasificacionVO.getClasificacionCovaf() + " - " + clasificacionVO.getDescripcion().toUpperCase());
		}
		if(clasificciones.isEmpty()){
			return new ResponseEntity<List<ClasificacionVO>>(HttpStatus.NO_CONTENT);//You many decide to return HttpStatus.NOT_FOUND
		}
		return new ResponseEntity<List<ClasificacionVO>>(clasificciones, HttpStatus.OK);
	}

}