package com.pro.pap.mercados.service.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;


public class Utils {
	

	public static boolean isNull(Object o) {
		if(o== null)
			return true;
		else
			return false;
	}

	public static void notAllowNull(Object object, String message) {
		if (object == null) {
			throw new IllegalArgumentException(message);
		}
	}

	public static void notAllowNullOrEmpty(Object object, String message) {
		if (object == null) {
			throw new IllegalArgumentException(message);
		}
		if (object instanceof List ){
			if (((List<?>)object).size() <= 0)
				throw new IllegalArgumentException(message);
		}
	}
	
	public static String getValueFormat(String format,double value){
		
		Locale locale  = new Locale("es", "MX");
		String pattern = format;

		DecimalFormat decimalFormat = (DecimalFormat)NumberFormat.getNumberInstance(locale);
		decimalFormat.applyPattern(pattern);

		String valor = decimalFormat.format(value);
	
		return valor;
	}
	
	public static void creaDirectorioLocal(String src) {
		Path pathDir = Paths.get(src);
        //Si el directorio existe?
        if (!Files.exists(pathDir)) {
            try {
//            	LOGGER.info("Creando el directorio : " + src);
                Files.createDirectories(pathDir);
            } catch (IOException ioe) {
                //Falla al crear el directorio
//            	LOGGER.info("Error al crear directorio", ioe);
            }
        }		
	}
}
