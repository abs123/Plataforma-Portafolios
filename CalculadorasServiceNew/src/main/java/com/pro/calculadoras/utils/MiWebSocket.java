package com.pro.calculadoras.utils;

import java.util.Observable;

import javax.websocket.OnMessage;
import javax.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ServerEndpoint("/mensaje")
public class MiWebSocket extends Observable {

	private final static Logger LOGGER = LoggerFactory.getLogger(MiWebSocket.class);
	
	@OnMessage
	public String mensaje(String mensaje) { 
		return "hola desde el servidor el mensaje es :" +mensaje;
	}

}
