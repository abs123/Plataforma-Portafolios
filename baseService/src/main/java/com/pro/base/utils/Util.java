package com.pro.base.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pro.base.LoadProperties;
import com.pro.base.vo.ArchivoVO;
/*
 * Clase de metodos  utiles para el sistema.
 * author MSF
 * version 1.0
 */
@Component
public class Util {

	private final static Logger LOGGER = LoggerFactory.getLogger(Util.class);
	
	@Autowired 
	private LoadProperties  loadProperties;
	

	private  SimpleDateFormat sdfCambioyyyy = new SimpleDateFormat("YYYY");
	private  SimpleDateFormat sdfCambioMMMM = new SimpleDateFormat("MMMM", new Locale("es", "MX"));
	
	private String AAAAMMDD = "AAAAMMDD";

	public String getAAAAMMDD() {
		return AAAAMMDD;
	}

	public void setAAAAMMDD(String aAAAMMDD) {
		AAAAMMDD = aAAAMMDD;
	}

	public  String formatoFechaAAAAMMDD(String fecha){
		String resultado="";
		if(fecha != null){
			if(fecha.matches("^[0-9]{4}-[0-1][0-9]-[0-3][0-9]$")){
				resultado = "convert(varchar, '"+fecha+"', 112) ";
			}else{
				if(fecha.matches("^[0-9]{4}/[0-1][0-9]/[0-3][0-9]$")){
					resultado = "convert(varchar, '"+fecha+"', 112) ";
				}else{
					if(fecha.matches("^[0-9]{4}[0-1][0-9][0-3][0-9]$")){
						resultado = "convert(varchar, '"+fecha+"', 112) ";
					}else{
						resultado = "NULL";
						try{
							SimpleDateFormat sdf = new SimpleDateFormat("yyyy/dd/MM");
							SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
							resultado = "convert(varchar, '"+sdf2.format(sdf.parse(fecha))+"', 112) ";
						}catch(ParseException e){
							resultado = "NULL";
						}
					}
				}
			}
		}else{
			resultado = "NULL";
			try{
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
				resultado = "convert(varchar, '"+sdf2.format(sdf.parse(fecha))+"', 112) ";
			}catch(ParseException e){
				resultado = "NULL";
			}
		}
		return  resultado;
	}

	

	public Boolean esFormatoFechaAAAAMMDD(String fecha){
		Boolean resultado=null;
		if(fecha != null){
			resultado = fecha.matches("^[0-9]{8}$");

			try{
				SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");
				sdf2.parse(fecha);
				resultado = true;				

			}catch(ParseException e){
				resultado = false;
			}

		}else{
			resultado = false;
		}

		return  resultado;
	}

	public  double round(double value, int places) {
		if (places < 0) throw new IllegalArgumentException();

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
	}

	public  boolean isNumericInt(String str){
		boolean resultado=true;
		if(str != null){
			if(str.contains("."))
				str = str.substring(0, str.indexOf("."));				
			if(str.trim().length() > 0){
				resultado = str.matches("^[-+]?\\d*");
			}else{
				resultado = false;
			}
		}else{
			resultado = false;
		}
		return resultado;
	}
	public static  boolean isNumericDecimal(String str){   
		boolean res=true;
		if(str != null){
			res = str.matches("^[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?$");
		}else{
			res  = false;
		}
		return res;    
	}
	public String nombreMes(int month){
		String result="";
		switch(month){
		case 0:
		{
			result="ENERO";
			break;
		}
		case 1:
		{
			result="FEBRERO";
			break;
		}
		case 2:
		{
			result="MARZO";
			break;
		}
		case 3:
		{
			result="ABRIL";
			break;
		}
		case 4:
		{
			result="MAYO";
			break;
		}
		case 5:
		{
			result="JUNIO";
			break;
		}
		case 6:
		{
			result="JULIO";
			break;
		}
		case 7:
		{
			result="AGOSTO";
			break;
		}
		case 8:
		{
			result="SEPTIEMBRE";
			break;
		}
		case 9:
		{
			result="OCTUBRE";
			break;
		}
		case 10:
		{
			result="NOVIEMBRE";
			break;
		}
		case 11:
		{
			result="DICIEMBRE";
			break;
		}
		default:
		{
			result="Error";
			break;
		}
		}
		return result;
	}

	public boolean isDateValid(String dateString, String pattern)
	{   
		if (dateString == null || dateString.equals(""))
			return false;
		try
		{
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			if (sdf.format(sdf.parse(dateString)).equals(dateString))
				return true;
		}
		catch (ParseException pe) {}

		return false;
	}

	public List<String> obtieneSubcadenas(String cad, String delimitador){
		List<String> resultado = new ArrayList<String>(); 
		String[] tmp;

		tmp = cad.split(delimitador,2);
		if(tmp != null){
			for(int i =0; i < tmp.length ; i++){
				if(i == 1)
					tmp[i] = tmp[i].replace(" ","");
				resultado.add(tmp[i]);
			}
		}		
		return resultado;
	}

	public String quitarComas(String texto) {

		if(texto.contains(",")){
			texto = texto.replaceAll(",", "");
		}		

		return texto;
	}	

	public Date obtieneFecha (String strFecha,char delimitador){
		Date result = null;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy/MM/dd");	
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");	

		int pos =  strFecha.indexOf(delimitador);
		try {
			switch (pos){
			case 2:				
				result =  formatter.parse(strFecha);				
				break;
			case 4:
				result = formatter2.parse(strFecha);
				break;
			default:
				return result;	
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return result;
		}			
		return result;
	}


	public String getHOME_LOCAL_SECURITY() {
		return loadProperties.getProperty("calculadoras", "Home_Local");
	}

	public String getYYYYMMDD() {
		return loadProperties.getProperty("calculadoras", "Date_Change");
	}

	public String getZIP() {
		return loadProperties.getProperty("calculadoras", "Zip");
	}

	public String getPROASSET_HOME() {
		return loadProperties.getProperty("calculadoras", "proasset_Home");
	}



	public String getHOME_LOCAL() {
		return loadProperties.getProperty("calculadoras", "Home_Local");
	}


	public String getHOME_COVAF() {
		return loadProperties.getProperty("calculadoras", "covaf_Home");
	}


	public String getINSERT() {
		return loadProperties.getProperty("calculadoras", "Insert");
	}

	public String getVALUES() {
		return loadProperties.getProperty("calculadoras", "Values");
	}

	public String getTotal_Ciclo() {
		return loadProperties.getProperty("calculadoras", "total_Ciclo");
	}

	public String getDROPBOX_CONFIG() {
		return loadProperties.getProperty("calculadoras", "dropbox.config");
	}

	public String getDROPBOX_TOKEN() {
		return loadProperties.getProperty("calculadoras", "dropbox.token");
	}

	public String getDROPBOX_HOME() {
		return loadProperties.getProperty("calculadoras", "dropbox.home");
	}

	public String getDROPBOX_BASE() {
		return loadProperties.getProperty("calculadoras", "dropbox.home");
	}

	public String getPIP_HOME() {
		return loadProperties.getProperty("calculadoras", "pip_Home");
	}

	public String getACCIONES() {
		return loadProperties.getProperty("tipovalor", "Acciones");
	}

	public String getDEUDA() {
		return loadProperties.getProperty("tipovalor", "Deuda");
	}

	public String getINDICES() {
		return loadProperties.getProperty("tipovalor", "Indices");
	}

	public String getHOME_CIF() {
		return loadProperties.getProperty("calculadoras", "cif.Home");
	}
	
	public String getHOME_COVAFTESO() {
		return loadProperties.getProperty("calculadoras", "covafTeso.Home");
	}

	public SimpleDateFormat getSdfCambioyyyy() {
		return sdfCambioyyyy;
	}

	public void setSdfCambioyyyy(SimpleDateFormat sdfCambioyyyy) {
		this.sdfCambioyyyy = sdfCambioyyyy;
	}

	public SimpleDateFormat getSdfCambioMMMM() {
		return sdfCambioMMMM;
	}

	public void setSdfCambioMMMM(SimpleDateFormat sdfCambioMMMM) {
		this.sdfCambioMMMM = sdfCambioMMMM;
	}
	
	//Se agregan estos metodos 
	
	
	public String getAAAAMMDD_SECURITY_MATER() {
		return loadProperties.getProperty("sec-master", "Fecha_Cambio"); 
	}
	

	public String getHOME_LOCAL_SECURITY_MATER() {
		return loadProperties.getProperty("sec-master", "Home_Local_Security"); 
	}

	public String getHOME_COVAF_SECURITY_MASTER() {
		return loadProperties.getProperty("sec-master", "covaf_Home");
	}

	public String getINSERT_SECURITY_MASTER() {
		return loadProperties.getProperty("sec-master", "Insert");
	}

	public String getVALUES_SECURITY_MASTER() {
		return loadProperties.getProperty("sec-master", "Values");
	}

	public String getTotal_Ciclo_SECURITY_MASTER() {
		return loadProperties.getProperty("sec-master", "total_Ciclo"); 
	}

	public Integer obtenerEntero (String strInt){
		Integer valor = null;
		Float numTemp = null;
		if(isNumericInt(strInt)){
			numTemp = Float.parseFloat(strInt);
			valor = numTemp.intValue();
		}		
		return valor;
	}

	public  String actualizaNombreConFecha(ArchivoVO archivoVO) {
		String nombreArchivo ="";


		try {
			String strFechaArchivo = archivoVO.getStrFechaArchivo();
			SimpleDateFormat sdfCambio = new SimpleDateFormat("yyyyMMdd");
			Date fechaArchivo = sdfCambio.parse(strFechaArchivo);


			if (archivoVO.getNombreArchivo() != null) {
				nombreArchivo= archivoVO.getNombreArchivo();

				if(nombreArchivo.contains("@@yyyy@@")) {
					if(fechaArchivo != null ) {
						nombreArchivo = nombreArchivo.replace("@@yyyy@@",this.getSdfCambioyyyy().format(fechaArchivo));
					}else {
						LOGGER.error("no se tiene fechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}

				}
				if(nombreArchivo.contains("@@MMMM@@")) {
					if(fechaArchivo != null ) {
						nombreArchivo = nombreArchivo.replace("@@MMMM@@",this.getSdfCambioMMMM().format(fechaArchivo).toUpperCase());	
					}else {
						LOGGER.error("no se tiene fechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}

				}
				if(nombreArchivo.contains("@@fondo@@")) {
					if(archivoVO.getFondo() != null ) {
						nombreArchivo = nombreArchivo.replace("@@fondo@@",archivoVO.getFondo());
					}else {
						LOGGER.error("no se tiene fondo para actualizar nombreArchivo" +nombreArchivo);
					}
				}
				if(nombreArchivo.contains("@@ddMMyyyy@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioddMMyyyy = new SimpleDateFormat("ddMMyyyy");
						nombreArchivo = nombreArchivo.replace("@@ddMMyyyy@@",sdfCambioddMMyyyy.format(fechaArchivo));	
					}else {
						LOGGER.error("no se tiene fechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}

				}
				if(nombreArchivo.contains("@@yyyyMMdd@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioyyyyMMdd = new SimpleDateFormat("yyyyMMdd");
						nombreArchivo = nombreArchivo.replace("@@yyyyMMdd@@", sdfCambioyyyyMMdd.format(fechaArchivo));
					}else {
						LOGGER.error("no se tiene fechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}
				}
				if(nombreArchivo.contains("@@MMMMyyyy@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioMMMMyyyy = new SimpleDateFormat("MMMMyyyy", new Locale("es", "MX"));
						nombreArchivo = nombreArchivo.replace("@@MMMMyyyy@@", sdfCambioMMMMyyyy.format(fechaArchivo).toUpperCase());	
					}else {
						LOGGER.error("no se tiene fechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}
				}

				if(nombreArchivo.contains("AAAAMMDD")) {
					if(strFechaArchivo != null ) {
						nombreArchivo = nombreArchivo.replace("AAAAMMDD",strFechaArchivo);	
					}else {
						LOGGER.error("no se tiene strFechaArchivo para actualizar nombreArchivo" +nombreArchivo);
					}
				}

				if(!nombreArchivo.contains(".") ) {
					if (archivoVO.getExtension()!= null ) {
						nombreArchivo =  nombreArchivo + "." + archivoVO.getExtension();
					}else if (archivoVO.getExtension()== null && archivoVO.getRutaDescarga() == null  ) {
						nombreArchivo =  nombreArchivo + ".zip";
					}	
				}
			}
		} catch (ParseException e) {
			//Falla al crear el directorio
			LOGGER.error(e.toString());
			e.getStackTrace() ; 
		}	

		return nombreArchivo;
	}

	public  String actualizaRutaConFecha(ArchivoVO archivoVO) {

		String rutaArchivoOrigen ="";
		try {
			String strFechaArchivo = archivoVO.getStrFechaArchivo();
			SimpleDateFormat sdfCambio = new SimpleDateFormat("yyyyMMdd");
			Date fechaArchivo = sdfCambio.parse(strFechaArchivo);


			if (archivoVO.getRutaDescarga() != null) {
				rutaArchivoOrigen = archivoVO.getRutaDescarga();


				if(rutaArchivoOrigen.contains("@@yyyy@@")) {
					if(fechaArchivo != null ) {
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@yyyy@@",this.getSdfCambioyyyy().format(fechaArchivo));
					}else {
						LOGGER.error("no se tiene fecha para actualizar RutaARchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@MMMM@@")) {
					if(fechaArchivo != null ) {
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@MMMM@@",this.getSdfCambioMMMM().format(fechaArchivo).toUpperCase());			
					}else {
						LOGGER.error("no se tiene fecha para actualizar RutaARchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@fondo@@")) {
					if(archivoVO.getFondo() != null ) {
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@fondo@@",archivoVO.getFondo());	
					}else {
						LOGGER.error("no se tiene fondo para actualizar rutaArchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@ddMMyyyy@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioddMMyyyy = new SimpleDateFormat("ddMMyyyy");
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@ddMMyyyy@@",sdfCambioddMMyyyy.format(fechaArchivo));	
					}else {
						LOGGER.error("no se tiene fechaArchivo para  para actualizar rutaArchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@yyyyMMdd@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioyyyyMMdd = new SimpleDateFormat("yyyyMMdd");
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@yyyyMMdd@@", sdfCambioyyyyMMdd.format(fechaArchivo));		
					}else {
						LOGGER.error("no se tiene fechaArchivo para  para actualizar rutaArchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@MMMMyyyy@@")) {
					if(fechaArchivo != null ) {
						SimpleDateFormat sdfCambioMMMMyyyy = new SimpleDateFormat("MMMMyyyy", new Locale("es", "MX"));
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@MMMMyyyy@@", sdfCambioMMMMyyyy.format(fechaArchivo).toUpperCase());	
					}else {
						LOGGER.error("no se tiene fechaArchivo para  para actualizar rutaArchivoOrigen");
					}
				}
				if(rutaArchivoOrigen.contains("@@AAAAMMDD@@")) {
					if(strFechaArchivo != null ) {
						rutaArchivoOrigen = rutaArchivoOrigen.replace("@@AAAAMMDD@@",strFechaArchivo);	
					}else {
						LOGGER.error("no se tiene strFechaArchivo para actualizar nombreArchivo" + rutaArchivoOrigen);
					}
				}
			}else {
				rutaArchivoOrigen = null; 
			}
		} catch (ParseException e) {
			//Falla al crear el directorio
			LOGGER.error(e.toString());
			e.getStackTrace() ; 
		}		
		return rutaArchivoOrigen;
	}

}
