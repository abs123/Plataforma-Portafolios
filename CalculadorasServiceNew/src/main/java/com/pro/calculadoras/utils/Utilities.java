/**
 * 
 */
package com.pro.calculadoras.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
/**
 * @author Administrador
 *
 */
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.base.vo.ArchivoVO;



public class Utilities {

	private final static Logger LOGGER = LoggerFactory.getLogger(Utilities.class);


	public static String getValueFormat(String format,double value){

		Locale locale  = new Locale("es", "MX");
		String pattern = format;

		DecimalFormat decimalFormat = (DecimalFormat)NumberFormat.getNumberInstance(locale);
		decimalFormat.applyPattern(pattern);

		String valor = decimalFormat.format(value);

		return valor;
	}

	public static Set<Date> getFechas(String fechasString, int difDias){
		Set<Date> fechas = null;
		String[] fechasTemp = null;
		String fechaInicial = null;
		String fechaFinal = null;
		Date fechaInicialD = null;
		Date fechaFinalD = null;
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));

		if(fechasString != null ){
			fechasTemp = fechasString.split("-");            
			
			if(fechasTemp != null && fechasTemp.length == 2){
				fechaInicial = fechasTemp[0];
				fechaFinal = fechasTemp[1];                

				try{
					fechaInicialD = formatoFecha.parse(fechasTemp[0]);
					fechaFinalD = formatoFecha.parse(fechaFinal);
					fechas = new HashSet<Date>();

					TimeZone timeZone = TimeZone.getTimeZone("UTC");
					Calendar calendar = Calendar.getInstance(timeZone);
					Calendar calendar2 = Calendar.getInstance(timeZone);
					SimpleDateFormat simpleDateFormat =   new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));
					simpleDateFormat.setTimeZone(timeZone);

					do{

						calendar.setTime(fechaFinalD);

						fechaFinalD = sumaDias(calendar.getTime(), difDias);

						calendar2.setTime(fechaFinalD);
						if( calendar2.get(Calendar.DAY_OF_WEEK) == 1 || calendar2.get(Calendar.DAY_OF_WEEK) == 7  ){
							fechaFinalD =  getFechaDiaAnterior(fechaFinalD);
						}

						if( !(calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7) || !(calendar2.get(Calendar.DAY_OF_WEEK) == 1 || calendar2.get(Calendar.DAY_OF_WEEK) == 7)) {
							fechas.add(new Date(fechaFinalD.getTime()));
						}

						LOGGER.debug("Time zone: " + timeZone.getID());
						LOGGER.debug("default time zone: " + TimeZone.getDefault().getID());
						LOGGER.debug("UTC:     " + simpleDateFormat.format(calendar.getTime()));
						LOGGER.debug("Default: " + calendar.getTime());

						calendar.add(Calendar.DAY_OF_MONTH, -1);
						fechaFinalD = calendar.getTime();

					}while(fechaInicialD.getTime() <= fechaFinalD.getTime());

				}catch(Exception e){
					LOGGER.info("Error en el formato de fecha, se esperaba yyyyMMdd fechaInicial = " + fechaInicial + " fechaFinal = " + fechaFinal);
				}    
			}else
				LOGGER.info("Error en el formato de rango de fechas, separar por guion medio, se esperaba yyyyMMdd-yyyyMMdd");        
		}



		LOGGER.info("Se encontraron " + fechas.size() + " fechas " + fechas);



		return fechas;
	}



	public static Date sumaDias(Date fecha, int difDias){



		TimeZone timeZone = TimeZone.getTimeZone("UTC");
		Calendar calendar = Calendar.getInstance(timeZone);
		Date fechaFinalD = null;
		calendar.setTime(fecha);



		calendar.add(Calendar.DAY_OF_MONTH, difDias);
		fechaFinalD = calendar.getTime();



		return fechaFinalD;
	}
	public static Date getFechaDiaAnterior(Date fecha){

		TimeZone timeZone = TimeZone.getTimeZone("UTC");
		Calendar calendar = Calendar.getInstance(timeZone);
		Date fechaFinalD = null;
		String resultado = "";

		calendar.setTime(fecha);

		calendar.add(Calendar.DAY_OF_MONTH, -1);
		fechaFinalD = calendar.getTime();

		if( calendar.get(Calendar.DAY_OF_WEEK) == 1 || calendar.get(Calendar.DAY_OF_WEEK) == 7  ){
			LOGGER.debug("fecha: " + resultado);
			return  getFechaDiaAnterior(fechaFinalD);
		}

		return fechaFinalD;
	}

	public static void unzipFile(String sourceFile, String destUnzip) {
		FileInputStream srcFile = null;
		try {
			srcFile = new FileInputStream(sourceFile);
		} catch (FileNotFoundException fnfe) {
			LOGGER.error("Archivo no encontrado", fnfe);
		}

		if(srcFile != null){
			ZipInputStream zis = new ZipInputStream(srcFile);
			byte[] buffer = new byte[1024];

			try {
				ZipEntry zipEntry = zis.getNextEntry();
				while (zipEntry != null) {
					String fileName = zipEntry.getName();
					File newFile = new File(destUnzip + File.separator +  fileName);

					FileOutputStream fos = new FileOutputStream(newFile);
					int len;
					while ((len = zis.read(buffer)) > 0) {
						fos.write(buffer, 0, len);					
					}
					fos.close();
					zipEntry = zis.getNextEntry();
					//					}

					//					zipEntry = zis.getNextEntry();

				}
			} catch (IOException ioe) {
				LOGGER.error("Error ocurrido al procesar el archivo .zip", ioe);
			}
		}			
	}

	public static void creaDirectorioLocal(String src) {
		Path pathDir = Paths.get(src);
		//Si el directorio existe?
		if (!Files.exists(pathDir)) {
			try {
				LOGGER.info("Creando el directorio : " + src);
				Files.createDirectories(pathDir);
			} catch (IOException ioe) {
				//Falla al crear el directorio
				LOGGER.info("Error al crear directorio", ioe);
			}
		}		
	}
	
	public static ArchivoVO getFechas(ArchivoVO archivoVO){
		Date fechaFinalD = null;
		ArchivoVO resultado  =  null;
		if(archivoVO.getDateFechaArchivo() != null ){	
			resultado =  archivoVO;

				try{

					TimeZone timeZone = TimeZone.getTimeZone("UTC");
					Calendar calendar = Calendar.getInstance(timeZone);
					Calendar calendar2 = Calendar.getInstance(timeZone);
					SimpleDateFormat simpleDateFormat =   new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));
					simpleDateFormat.setTimeZone(timeZone);
					
					fechaFinalD =  archivoVO.getDateFechaArchivo();
					calendar.setTime(fechaFinalD);

					fechaFinalD = sumaDias(calendar.getTime(),archivoVO.getDiferenciaDias());
					
					calendar2.setTime(fechaFinalD);
					if( calendar2.get(Calendar.DAY_OF_WEEK) == 1 || calendar2.get(Calendar.DAY_OF_WEEK) == 7  ){
						fechaFinalD =  getFechaDiaAnterior(fechaFinalD);
					}

					LOGGER.debug("Time zone: " + timeZone.getID());
					LOGGER.debug("default time zone: " + TimeZone.getDefault().getID());
					LOGGER.debug("UTC:     " + simpleDateFormat.format(calendar.getTime()));
					LOGGER.debug("Default: " + calendar.getTime());

					calendar.add(Calendar.DAY_OF_MONTH, -1);
					fechaFinalD = calendar.getTime();
					
					resultado.setDateFechaArchivo(fechaFinalD);
					resultado.setStrFechaArchivo(simpleDateFormat.format(fechaFinalD));

				}catch(Exception e){
					LOGGER.error("Error en ajuste de dias para el archivo= " + archivoVO.getClaveArchivo() );
				}	
				return resultado; 
		}
		LOGGER.error("Error no se recibio la fecha en el archivo= " + archivoVO.getClaveArchivo() );
		return null;
	}
	
		
}
