package com.pro.pap.ctrls.datosGrafica;

 
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.mercados.service.datosGrafica.DatosGraficaService;

@Controller
@RequestMapping("/datosGrafica")
public class DatosGraficaCtrl {
	
	@Autowired
	UsuarioService usuarioService;

	
	@Autowired
	private DatosGraficaService dgs;
	
	
	@RequestMapping( "" )
	public String index() {
		return "/datosGrafica/datosGrafica";
	}
	
	
	@RequestMapping(value="/datos",method=RequestMethod.POST)
	public @ResponseBody Map<String, Double> getReporteOperaciones(@RequestBody String obj,	HttpSession session ) {
		Map<String, Double> respuesta = new HashMap<String, Double>();
		
		
		 String username = (String) session.getAttribute("AttrUserName");
		 String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
				
		 JsonParser parser = new JsonParser();
		 JsonElement jsonTree = parser.parse( obj);
		 JsonObject jsonObject = jsonTree.getAsJsonObject();
		 
		 String portafolio  = jsonObject.get("portafolio").getAsString();
		 String fecha  = jsonObject.get("fecha").getAsString();
		 
		 
		 
		respuesta = dgs.datos(fecha,portafolio,usuarioCustodio);

		return respuesta;
	}
	
	
	

}
