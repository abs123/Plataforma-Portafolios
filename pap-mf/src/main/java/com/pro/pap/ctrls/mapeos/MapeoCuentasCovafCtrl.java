package com.pro.pap.ctrls.mapeos;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.mapeos.MapeoCuentaCovaf;
import com.pro.pap.services.mapeos.MapeoCuentasCovafService;

@Controller
public class MapeoCuentasCovafCtrl {
	
	@RequestMapping(value = "/mapeocuentascovaf")
	public String mapeoCovaf(){
		return "mapeos/mapeocuentascovaf";
	}
	
	@RequestMapping(value = "/obtener/mapeo/cuentas/covaf", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public  @ResponseBody String obtenerMapeoCuentasCovaf() throws Exception  {
		List<MapeoCuentaCovaf> mapeos = MapeoCuentasCovafService.getAllMapeoCuentasCovaf();
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(mapeos);
	}

}
