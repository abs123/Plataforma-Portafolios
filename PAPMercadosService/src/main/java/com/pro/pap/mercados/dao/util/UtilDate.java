package com.pro.pap.mercados.dao.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UtilDate {

	private static final Logger LOGGER = LoggerFactory.getLogger(UtilDate.class);

	public static boolean validaFecha(Date fechaOperacion){
		boolean fechaValida = false;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String fechaString = null;
		fechaString = sdf.format(fechaOperacion);
		if(fechaString != null)
			fechaValida = false;
		else
			fechaValida = true;
			
			return fechaValida;
	}
	
	public static Date getFechaFromyyyyMMdd(String strFecha){
		Date fechaDate = null;
		DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");	
		try {
			fechaDate = sdf.parse(strFecha);
		} catch (ParseException e) {
			LOGGER.error("", e);
		}
		return fechaDate;
	}

	public static String getFechayyyyMMdd(Date fechaDate){
		String fechaString = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");	
		fechaString = sdf.format(fechaDate);
		return fechaString;
	}
}
