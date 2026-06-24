package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.ws.BindingProvider;
import javax.xml.ws.handler.MessageContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import seguridad.TokenValidation;

@Component
public class HeaderToken {

	private static final Logger LOGGER = LoggerFactory.getLogger(HeaderToken.class);	
	
	
	public  void setToken(Object objectPortType, Boolean enviarToken, String usuarioCustodio, String tokenCustodio, Object... parametros){
		
		LOGGER.debug("usuarioCustodio: " + usuarioCustodio );
		LOGGER.debug("tokenCustodio: " + tokenCustodio);
		
		TokenValidation tokenValidtion = new TokenValidation(usuarioCustodio, tokenCustodio);

		String parametrosS = "";
		List<String> lparametros = new ArrayList<String>();

		if(parametros != null && parametros.length > 0){
			for(Object parametro: parametros){
				parametrosS = parametrosS + parametro;
				lparametros.add("'" + parametro + "' ");
			}
			if(objectPortType.getClass().getAnnotatedInterfaces() != null)
			LOGGER.debug(objectPortType.getClass().getAnnotatedInterfaces()[0].getType().getTypeName() + " parametros -> " +  lparametros.toString());
		}
		String token = tokenValidtion.generateToken(parametrosS);

		if(enviarToken){
			Map<String, Object> requestContext = ((BindingProvider)objectPortType).getRequestContext();
			Map<String, List<String>> requestHeaders = new HashMap<String, List<String>>();
			requestHeaders.put("token", Collections.singletonList(token));  
			requestContext.put(MessageContext.HTTP_REQUEST_HEADERS, requestHeaders);
		}

	}

}
