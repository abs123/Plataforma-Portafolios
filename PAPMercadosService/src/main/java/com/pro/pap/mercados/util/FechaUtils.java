package com.pro.pap.mercados.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.service.CalendarService;

@Service
public class FechaUtils {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(FechaUtils.class);

	@Autowired
	CalendarService calendarService;
	
	
	public static Set<Date> getFechas(String strFechas){
		Set<Date> fechas = null;
		String[] fechasTemp = null;
		String fechaInicial = null;
		String fechaFinal = null;
		Date fechaInicialD = null;
		Date fechaFinalD = null;
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));

		if(strFechas != null ){
			fechasTemp = strFechas.split("-");			

			if(fechasTemp != null && fechasTemp.length == 2){
				fechaInicial = fechasTemp[0];
				fechaFinal = fechasTemp[1];				

				try{
					fechaInicialD = formatoFecha.parse(fechasTemp[0]);
					fechaFinalD = formatoFecha.parse(fechaFinal);
					fechas = new HashSet<Date>();

					Calendar calendar = Calendar.getInstance();
					Calendar calendar2 = Calendar.getInstance();
					SimpleDateFormat simpleDateFormat =   new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));

					do{

						calendar.setTime(fechaFinalD);

						calendar2.setTime(fechaFinalD);
						if( calendar2.get(Calendar.DAY_OF_WEEK) == 1 || calendar2.get(Calendar.DAY_OF_WEEK) == 7  ){
							fechaFinalD =  getFechaDiaAnterior(fechaFinalD);
						}

						if( !(calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7)) {
							fechas.add(new Date(fechaFinalD.getTime()));
						}

						LOGGER.debug("default time zone: " + TimeZone.getDefault().getID());
						LOGGER.debug("UTC:     " + simpleDateFormat.format(calendar.getTime()));
						LOGGER.debug("Default: " + calendar.getTime());

						calendar.add(Calendar.DAY_OF_MONTH, -1);
						fechaFinalD = calendar.getTime();

					}while(fechaInicialD.getTime() <= fechaFinalD.getTime());


				}catch(Exception e){
					LOGGER.info("Error en el formato de fecha, se esperaba yyyyMMdd fechaInicial = " + fechaInicial + " fechaFinal = " + fechaFinal);
				}	
			}else if(fechasTemp != null && fechasTemp.length == 1){
				fechaInicial = fechasTemp[0];
				try {
					fechaInicialD = formatoFecha.parse(fechaInicial);
					Calendar calendar = Calendar.getInstance();
					fechas = new HashSet<Date>();
					calendar.setTime(fechaInicialD);

					if( calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7  ){
						fechaInicialD =  getFechaDiaAnterior(fechaInicialD);
					}

					if( !(calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7)) {
						fechas.add(new Date(fechaInicialD.getTime()));
					}
				} catch (ParseException e) {
					e.printStackTrace();
				}

			}
		}

		LOGGER.info("Se encontraron " + fechas.size() + " fechas " + fechas);

		return fechas;
	}


	public static Date getFechaDiaAnterior(Date fecha){

		Calendar calendar = Calendar.getInstance();
		Date fechaFinalD = null;

		calendar.setTime(fecha);


		LOGGER.info("NUMERO DE DIA : " + calendar.get(Calendar.DAY_OF_WEEK) + " " + calendar.getTime());
		
		
		calendar.add(Calendar.DAY_OF_YEAR, -1);
		fechaFinalD = calendar.getTime();
		
		LOGGER.info("NUMERO DE DIA - MENOS 1: " + calendar.get(Calendar.DAY_OF_WEEK) + " " + calendar.getTime());

		if( calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7  ){
			fechaFinalD = getFechaDiaAnterior(fechaFinalD);
		}

		return fechaFinalD;
	}

	public static Date getFechaDiaPosterior(Date fecha){
		
		Calendar calendar = Calendar.getInstance();
		Date fechaFinalD = null;
		String resultado = "";

		calendar.setTime(fecha);

		calendar.add(Calendar.DAY_OF_YEAR, 1);
		fechaFinalD = calendar.getTime();
		
		if( calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7 ){
			LOGGER.debug("fecha: " + resultado);
			return  getFechaDiaPosterior(fechaFinalD);
		}

		return fechaFinalD;
	}
	
	public Date getFechaSumarDias(Date fecha, Integer dias){

		Calendar calendar = Calendar.getInstance();
		Date fechaFinalD = null;
		String resultado = "";

		calendar.setTime(fecha);

		calendar.add(Calendar.DAY_OF_YEAR, dias);
		fechaFinalD = calendar.getTime();

		if( calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7 || !calendarService.isHabil(fechaFinalD) ){
			LOGGER.debug("fecha: " + resultado);
			int sumar = dias >= 0 ? 1 : -1;
			return  getFechaSumarDias(fechaFinalD, sumar);
		}

		return fechaFinalD;
	}
}
