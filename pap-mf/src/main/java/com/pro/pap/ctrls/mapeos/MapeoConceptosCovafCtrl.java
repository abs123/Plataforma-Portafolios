package com.pro.pap.ctrls.mapeos;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.mapeos.MapeoConceptoCovaf;
import com.pro.pap.services.mapeos.MapeoConceptosCovafService;

@Controller
public class MapeoConceptosCovafCtrl {
	
	@RequestMapping(value = "/mapeoconceptoscovaf")
	public String mapeoCovaf(){
		return "mapeos/mapeoconceptoscovaf";
	}
	
	@RequestMapping(value = "/obtener/mapeo/conceptos/covaf", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public  @ResponseBody String obtenerMapeoConceptosCovaf() throws Exception  {
		List<MapeoConceptoCovaf> mapeos = MapeoConceptosCovafService.getAllMapeoConceptosCovaf();
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(mapeos);
	}

}
