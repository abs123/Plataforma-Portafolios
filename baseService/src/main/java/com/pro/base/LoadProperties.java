package com.pro.base;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pro.base.dto.LlaveSeguridadVO;
import com.pro.base.service.LlaveSeguridadService;

/*
 * Clase de  lectura de archivo application.properties"
 * version 1.0
 */
@Component
public class LoadProperties {





	@Autowired
	public LlaveSeguridadService llaveSeguridadService;

	private final Logger LOGGER = LoggerFactory.getLogger(LoadProperties.class);



	public synchronized String getProperty(String fileProperties, String key){
		LOGGER.debug("se recibe llave: [" + key +"]");

		String value = null;
		LlaveSeguridadVO llaveSeguridadVO = llaveSeguridadService.obtenerLLavesKey(key);
		
		if(llaveSeguridadVO == null) {
			if ((Objects.isNull(value))) {
				value = getPropertyIndicadoresInversionMF(fileProperties, key);
			}
			
			if ((Objects.isNull(value))) {
				value = getPropertyCierreDiarioPmar(fileProperties, key);
			}
			
			if ((Objects.isNull(value))) {
				value = getPropertyCierreDiarioPapMf(fileProperties, key);
			}
			
			if ((Objects.isNull(value))) {
				value = getEmisorasProperty(fileProperties, key) ;
			}
			
			if ((Objects.isNull(value))) {
				value = getPropertyMonitoreoTitulos(fileProperties, key) ;
			}
			
			if((Objects.isNull(value))) {
				value=	getPapMfProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getCalculadorasServiceProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getMejorEjecucionProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getPadProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getPanelUsuariosProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getPapMDAOProperty( fileProperties,  key);
			}
			if((Objects.isNull(value))) {
				value=	getProEmailProperty( fileProperties,  key);
			}
			
			if ((Objects.isNull(value))) {
				value = getPapSecurityMasterProperty (fileProperties,key);
			}
			
			if ((Objects.isNull(value))) {
				value = getValidadorWS(fileProperties, key) ;
			}
			
			if ((Objects.isNull(value))) {
				value = getPropertyWSRiesgos(fileProperties, key) ;
			}
			
			if ((Objects.isNull(value))) {
				value = getPropertyPADScheduller(fileProperties, key) ;
			}
			if ((Objects.isNull(value))) {
				value = getMatrizPortalInversionesProperty(fileProperties, key) ;
			}
			

			if(value != null) {

				llaveSeguridadVO = new LlaveSeguridadVO();
				llaveSeguridadVO.setLlave(key);
				llaveSeguridadVO.setValor(value);
				llaveSeguridadVO.setUsuario("SYS"); 
				
				llaveSeguridadService.insertarLlave(llaveSeguridadVO);
				llaveSeguridadVO = llaveSeguridadService.obtenerLLavesKey(key);
			}else {
				LOGGER.error("No se encontro llave " + key +" en BD y archivo de propiedades" );
				llaveSeguridadVO = new LlaveSeguridadVO();
				llaveSeguridadVO.setLlave(null);
				llaveSeguridadVO.setValor(null);
				llaveSeguridadVO.setUsuario(null); 
			}
		}


		return llaveSeguridadVO.getValor();
	}


	private String getPapMfProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "pap-mf" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("pap-mf existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	private String getCalculadorasServiceProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "pap-calculadoras" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			LOGGER.info("file " + file);
			if (directorio.exists()) {
				LOGGER.info("pap-calculadoras existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	private String getMejorEjecucionProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "mejor-ejecucion" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties" );
			File file = new File(catalina_home);
			LOGGER.info("file " + file);
			if (directorio.exists()) {
				LOGGER.info("mejor-ejecucion existe " + file);
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	private String getPadProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "pad" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("pad existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
			
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	private String getPanelUsuariosProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "panel-usuarios" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("panel-usuarios existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
			

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	private String getPapMDAOProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "crims-pap-mf" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("crims-pap-mf existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
			

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}


	private String getProEmailProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {

			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator+ "correo-service" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("correo-service existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
			

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}


	public synchronized String getRuta(){

		String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "pap-mf" + File.separator ;

		LOGGER.info("value:" + catalina_home);
		return catalina_home;
	}
	
	
	private String getPapSecurityMasterProperty(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "sec-master" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("sec-master existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}
	
	
	public String getValidadorWS(String fileProperties, String key) {
		LOGGER.info("key ValidadorWS:" + key);
		String value = null;

		try {
			LOGGER.info("Entra a buscar en archivo de configuracion");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator
					+ "validador" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key[" + key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("directrio ValidadorWS existe");
				URL[] urls = new URL[] { file.toURI().toURL() };
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			} else {
				LOGGER.error("Error archivo no encontrado " + fileProperties + ".properties");
			}

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		}

		return value;
	}
	
	public  String getPropertyWSRiesgos(String fileProperties, String key){
		LOGGER.info("key:" + key);

		String value = null;

		try {
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "wsRiesgos" + File.separator ;
			LOGGER.info("rutaArchivoPropiedades:" + catalina_home);
			File file = new File(catalina_home);
			URL[] urls = new URL[]{file.toURI().toURL()};
			ClassLoader loader = new URLClassLoader(urls);

			ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
			value = rb.getString(key);


		} catch (IOException e) {
			LOGGER.error("", e);
			e.printStackTrace();
		} 

		LOGGER.trace("value:" + value);
		return value;
	}

	
	public  String getPropertyPADScheduller(String fileProperties, String key){
		LOGGER.info("key:" + key);

		String value = null;

		try {
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "schedulerpad" + File.separator ;
			LOGGER.info("rutaArchivoPropiedades:" + catalina_home);
			File file = new File(catalina_home);
			URL[] urls = new URL[]{file.toURI().toURL()};
			ClassLoader loader = new URLClassLoader(urls);

			ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
			value = rb.getString(key);


		} catch (IOException e) {
			LOGGER.error("", e);
			e.printStackTrace();
		} 

		LOGGER.trace("value:" + value);
		return value;
	}
	
	
	
	public String getPropertyCierreDiarioPmar(String fileProperties, String key) {
		LOGGER.info("key CierreDiarioPmar:" + key);
		String value = null;

		try {
			LOGGER.info("Entra a buscar en archivo de configuracion");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator
					+ "cierre-diario-pmar" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key[" + key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("directrio CierreDiarioPmar existe");
				URL[] urls = new URL[] { file.toURI().toURL() };
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			} else {
				LOGGER.error("Error archivo no encontrado " + fileProperties + ".properties");
			}

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		}

		return value;
	}
	
	
	
	private String getEmisorasProperty(String fileProperties, String key) {
		LOGGER.info("emisoras key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf"  + File.separator+ "gmail2dropbox"  + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("existe directorio emisoras" + directorio);
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}
	
	
	private String getMatrizPortalInversionesProperty(String fileProperties, String key) {
		LOGGER.info("Matriz portal inversiones key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf"  + File.separator+ "matriz-portal-inversiones"  + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("existe directorio matriz portal" + directorio);
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}

	
	
	private String getPropertyMonitoreoTitulos(String fileProperties, String key) {
		LOGGER.info("key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "Monitoreo-Titulos" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("pap-mf existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}
	
	
	private String getPropertyCierreDiarioPapMf(String fileProperties, String key) {
		LOGGER.info("cierre-diario-mf key:" + key);
		String value = null;
		try {
			LOGGER.info("no encontro la llave en base");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator + "cierre-diario-mf" + File.separator ;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key["+ key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("cierre-diario-mf key existe");
				URL[] urls = new URL[]{file.toURI().toURL()};
				ClassLoader loader = new URLClassLoader(urls);
				
				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			}else {
				LOGGER.error("Error archivo no encontrado "  + fileProperties + ".properties" );
			}
		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		} 

		return value;
	}
	
	public String getPropertyIndicadoresInversionMF(String fileProperties, String key) {
		LOGGER.info("key indicadores inversion:" + key);
		String value = null;

		try {
			LOGGER.info("Entra a buscar en archivo de configuracion");
			String catalina_home = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator
					+ "indicador-inversion" + File.separator;
			LOGGER.info("catalina_home:" + catalina_home + fileProperties + ".properties key[" + key + "]");
			File directorio = new File(catalina_home + fileProperties + ".properties");
			File file = new File(catalina_home);
			if (directorio.exists()) {
				LOGGER.info("directrio indiicador mf existe");
				URL[] urls = new URL[] { file.toURI().toURL() };
				ClassLoader loader = new URLClassLoader(urls);

				ResourceBundle rb = ResourceBundle.getBundle(fileProperties, Locale.getDefault(), loader);
				value = rb.getString(key);
			} else {
				LOGGER.error("Error archivo no encontrado " + fileProperties + ".properties");
			}

		} catch (Exception e) {
			LOGGER.error("Error buscando la llave " + key + " en el archivo " + fileProperties + ".properties", e);
		}

		return value;
	}
	

}

