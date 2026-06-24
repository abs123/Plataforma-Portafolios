package com.pro.pap.mercados.util;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Converter {
	
	private final static Logger logger = LoggerFactory.getLogger(Converter.class);
	
	private final static String[] DATE_FORMATS= {"yyyyMMdd HH:mm:ss"};
	
	public static Long convertToLong(String data) throws Exception{
		try{
			return Long.parseLong(cleanData4Number(data)); 
		}catch(Exception e){
			logger.error("Hubo un error al convertir el dato a Long: " + data);
			throw e;
		}
	}
	
	public static Double convertToDouble(String data) throws Exception{
		try{
			return Double.parseDouble(cleanData4Number(data)); 
		}catch(Exception e){
			logger.error("Hubo un error al convertir el dato a Double: " + data);
			throw e;
		}
	}
	
	public static Boolean convertToBoolean(String data) throws Exception{
		try{
			return Boolean.parseBoolean(cleanData4Number(data)); 
		}catch(Exception e){
			logger.error("Hubo un error al convertir el dato a Boolean: " + data);
			throw e;
		}
	}
	
	public static Date convertToDate(String data, String format, Date defaultDate) throws Exception{
		try{
			SimpleDateFormat sdf = new SimpleDateFormat(format);
			return sdf.parse(data); 
		}catch(Exception e){
			return defaultDate;
		}
	}
	
	public static Date convertToDate(String data, String format) throws Exception{
		try{
			SimpleDateFormat sdf = new SimpleDateFormat(format);
			return sdf.parse(data); 
		}catch(Exception e){
			try{
				return convertToDate(data, 0);
			}catch(Exception e1){
				logger.error("Hubo un error al convertir el dato a Date: " + data + " con formato: " + format);
				throw e;
			}
		}
	}
	
	public static Date convertToDate(Date data, String format) throws Exception{
		try{
			SimpleDateFormat sdf = new SimpleDateFormat(format);
			return sdf.parse(sdf.format(data)); 
		}catch(Exception e){
				logger.error("Hubo un error al convertir el dato a Date: " + data + " con formato: " + format);
				throw e;
		}
	}
	
	private static Date convertToDate(String data, int formatNum) throws Exception{
		try{
			SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMATS[formatNum]);
			return sdf.parse(data); 
		}catch(Exception e){
			if(formatNum+1 < DATE_FORMATS.length){
				return convertToDate(data, formatNum +1);
			}else{
				logger.error("Hubo un error al convertir el dato a Date, no se encontro algun formato para convertir.");
				throw e;
			}
		}
	}
	
	public static Integer convertToInteger(String data) throws Exception{
		try{
			String strdata = cleanData4Number(data);
			if(strdata==null){
				return null;
			}else{
				return Integer.parseInt(strdata);
			}
		}catch(Exception e){
			logger.error("Hubo un error al convertir el dato a Integere: " + data);
			throw e;
		}
	}
	
	public static String convertToValidString(String data) throws Exception{
		String valid = "";
		try{
			for(int x=0; x<data.length(); x++){
				if((byte)data.charAt(x)!=-1){
					valid += data.charAt(x);
				}
			}
			return valid;
		}catch(Exception e){
			logger.error("Hubo un error al convertir el dato a una cadena valida: " + data);
			throw e;
		}
	}
	
	public static String cleanData4Number(String data){
		if(data.trim().isEmpty()){
			data = "0";
		}
		if(data.equalsIgnoreCase("na")){
			data = null;
		}
		return data;
		
	}
	
}
