package com.pro.pap.ctrls.analisis;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Sheet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.base.LoadProperties;
import com.pro.pap.mercados.service.AnalisisCorporativosService;
import com.pro.pap.mercados.service.DropBoxService;
import com.pro.pap.mercados.vo.CorporativosEmisionVO;
import com.pro.pap.mercados.vo.CorporativosEmisorVO;

/*
 **
 * @author Jose Luis Campillo Lopez
 *
 */
@Controller
public class AnalisisCorporativosController {
	private static final Logger LOGGER = LoggerFactory.getLogger(AnalisisCorporativosController.class);

	@Autowired
	private AnalisisCorporativosService analisisCorporativosService;
	
	@Autowired
	DropBoxService dropboxService;
	
	@Autowired
	LoadProperties loadProperties;
	
	@RequestMapping("/analisisCorporativos")
	public String analisisCorporativos() throws Exception {
		return "analisis/analisisCorporativos";
	}
	
	@RequestMapping("/templateModal")
	public String templateMmodal() throws Exception {
		return "templates/modal_template";
	}
	
	@RequestMapping(value="/leerArchivoExcel", method = RequestMethod.POST)
	public @ResponseBody String cargaInfoCorporativos(@RequestParam("File") MultipartFile archivo) throws Exception{
		Map<String, Object> map = new HashMap<>();
		Map<String, Sheet> hojoaExcel = null;
		List<CorporativosEmisorVO> corporativosEmisor = null;;
		List<CorporativosEmisionVO> corporativosEmision = null;
		
		InputStream file = archivo.getInputStream();
		
		hojoaExcel = analisisCorporativosService.obtenerHojasCorporativos(file);

		
		if(!hojoaExcel.isEmpty() && hojoaExcel.size() >= 2){			
			corporativosEmisor = analisisCorporativosService.obtenerDatosEmisor(hojoaExcel.get("corporativosEmisor"));
			corporativosEmision = analisisCorporativosService.obtenerDatosEmision(hojoaExcel.get("corporativosEmision"));
		}
		
		map.put("corporativosEmisor", corporativosEmisor);
		map.put("corporativosEmision", corporativosEmision);
		
		if((corporativosEmisor != null && !corporativosEmisor.isEmpty()) && (corporativosEmision != null && !corporativosEmision.isEmpty())){
//		if(corporativosEmisor != null && !corporativosEmisor.isEmpty()){	
			Path pathDir = Paths.get(loadProperties.getProperty("rutas", "ruta.back.corporativos"));
	        if (!Files.exists(pathDir)) {
	            try {
	                Files.createDirectories(pathDir.getParent());
	                
	            } catch (IOException ioe) {
	                //Falla al crear el directorio
	            	LOGGER.info("Error al crear directorio", ioe);
//	            	return false;
	            }
	        }
	        file = archivo.getInputStream();
	        File corporativoFile = new File(loadProperties.getProperty("rutas", "ruta.back.corporativos"));
	        
	        Files.copy(
	        		file, 
	        		corporativoFile.toPath(), 
	          StandardCopyOption.REPLACE_EXISTING);
	        file.close();

		}
		
		ObjectMapper mapper = new ObjectMapper();
		if(map != null && !map.isEmpty())
			LOGGER.info("Finaliza exitosamente la carga del archivo");
		return mapper.writeValueAsString(map);
	}
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/consulta/valores/columnas", method = RequestMethod.POST)
	public @ResponseBody List<Map<String, String>> cargaValoresPorColumna(@RequestBody Map<String, Object> datoColumna) throws JsonProcessingException{
		List<Map<String, String>> map = new ArrayList<Map<String, String>>();
		List<String> valores = null;
		Map<String, String>  itemMap  = null;
		
		String tabla = (String)datoColumna.get("corporativo");
		String columna = ((Map<String, String>)datoColumna.get("columna")).get("value");
		
		if(tabla.equals("emisor"))
			valores = analisisCorporativosService.obtenerValoresPorColumna("corporativos_emisor", columna);
		if(tabla.equals("emision"))
			valores = analisisCorporativosService.obtenerValoresPorColumna("corporativos_emision",columna);
		
		for(String valor:valores) {
			itemMap = new HashMap<>();
			itemMap.put("palabra", valor);
			map.add(itemMap);			
		}
		
		return map;
	}
	
	@RequestMapping(value = "/consulta/baseDatos", method = RequestMethod.POST)
	public @ResponseBody String cargaInformacionDropbox() throws JsonProcessingException{
		Map<String, Object> map = new HashMap<>();
		List<CorporativosEmisorVO> corporativosEmisor = null;
		List<CorporativosEmisionVO> corporativosEmision = null;
		
		corporativosEmisor = analisisCorporativosService.obtenerRegistrosEmisor();
		corporativosEmision = analisisCorporativosService.obtenerRegistrosEmision();
		map.put("corporativosEmisor", corporativosEmisor);
		map.put("corporativosEmision", corporativosEmision);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);	
	}
	
	@RequestMapping(value = "/descarga/documentacion", method = RequestMethod.POST)
	public @ResponseBody void descargaDocumentoCorporativos(@RequestBody Object[] parametros ,HttpServletResponse response)throws Exception{
		InputStream dbxFile = null;
		ServletOutputStream responseOut = null;
		
		String nombreArchivo = (String) parametros[0];
		String tipoCorporativo = (String) parametros[1];
		String dropboxPath = null;
		
		dropboxPath = loadProperties.getProperty("dropbox", "drbx.corporativos.emision.base.path");
	
		if(nombreArchivo != null && tipoCorporativo != null) {
			//dbxFile = dropboxService.downloadDocumento(dropboxPath + nombreArchivo);
			
		}else{
			File initialFile = new File(loadProperties.getProperty("rutas", "ruta.back.corporativos"));
			dbxFile = new FileInputStream(initialFile);
		}
		
		
		if(dbxFile != null){		
			byte[] buffer = new byte[1024];
			int len;
			while ((len = dbxFile.read(buffer)) > -1 ) {
				response.getOutputStream().write(buffer, 0, len);
			}
			responseOut = (ServletOutputStream) response.getOutputStream();
			responseOut.close();
		}
	}
	
	@SuppressWarnings("unchecked")
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/datos/grafica/corporativos", method = RequestMethod.POST)
	public @ResponseBody Map<String, List<Object>> getDataPieChartUpdate(@RequestBody Object[] parametros )throws JsonProcessingException{
		List<Map<String,Object>> filtros = null;
		Map<String, List<Object>> map = new HashMap<String, List<Object>>();
		
		Map<String,String> filtroInicial = (Map<String,String>)parametros[0];
		if(parametros[1] != null)
			filtros = (List<Map<String,Object>>)parametros[1];
		String tabla = filtroInicial.get("corporativo").toLowerCase();	
		String tipoValores = (String)parametros[2];		
		
		LOGGER.info("Valor recibido " + filtros);
		
		map = analisisCorporativosService.obtenerRegistrosPorFiltro("corporativos_" + tabla, filtroInicial.get("columna"), filtros, tipoValores);	
		return map;
	}	
}
