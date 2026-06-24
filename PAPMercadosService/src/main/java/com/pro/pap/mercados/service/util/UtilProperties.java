package com.pro.pap.mercados.service.util;


import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

public class UtilProperties {
	
	private static String errorDescripcion = "";
	private static boolean hayError;

	private static Properties getProperties() {
		Properties propiedades = null;
		try {
			// se crea una instancia a la clase Properties
			propiedades = new Properties();
			// se leen el archivo .properties
			propiedades.load(new InputStreamReader(UtilProperties.class.getClassLoader().getResourceAsStream("config.properties")));

		} catch (IOException ex) {
			errorDescripcion = "IOException revise la ubicacion del archivo";
			hayError = true;
			ex.printStackTrace();
		}
		// si el archivo de propiedades NO esta vacio retornan las propiedes
		if (propiedades.isEmpty()) {
			propiedades = null;
		} 
		return propiedades;
	}
	
	public static String getProperty(String key){
		String value = null;
		Properties prop = getProperties();
		if(prop != null){
			value = prop.getProperty(key);
		}
		return value;
	}

	public static String getErrorDescripcion() {
		return errorDescripcion;
	}

	public static boolean isHayError() {
		return hayError;
	}
	
}

