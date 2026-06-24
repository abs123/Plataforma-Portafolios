package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.GestionaInsertMatricesService;
import com.pro.calculadoras.services.InsertaMatricesService;
import com.pro.calculadoras.services.MCambiosAccService;
import com.pro.calculadoras.utils.Constantes;

@Scope("prototype")
@Component
public class MCambiosAccServiceImpl implements MCambiosAccService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(MCambiosAccServiceImpl.class);

	
	@Autowired
	private InsertaMatricesService insertaMatricesService;
	
	@Autowired
	private Util util;
	
	@Autowired
	private ApplicationContext context;

	
	private List<String[][]> readDatos(String rutaArchivo, int claveArchivo, ArchivoService archivoService){
		List<String[][]> respuesta = null;
		int ciclos = 1000;
		LOGGER.info("Inicio de lectura de archivo :" + rutaArchivo);
		String[][] datos = null;
		
		try{
		
			File myFile = new File(rutaArchivo);

			if(myFile != null){
				respuesta = archivoService.lecturaTXT(rutaArchivo, claveArchivo,"\t", 0,1);
					
			}	
			LOGGER.info("Lectura de archivo finalizada");
		
		} catch (FileNotFoundException e) {
			LOGGER.info("Error : MCambiosAccServiceImpl. No se encuentra el archivo especificado " + rutaArchivo, e);
		} catch (IOException e) {
			LOGGER.info("Error : MCambiosAccServiceImpl. Error al momento de leer al archihvo " + rutaArchivo, e);
		}
		LOGGER.info("Finaliza la lectura de archivo");
		return respuesta;
		
	}

	@Override
	public void gestionaInserM_Cambios_ACC(String nombreCorto, String tabla, int columnas, String fecha,
			int ct_arch_cve, String extension, ArchivoVO archivoVO, ArchivoService archivoService) {
		String nombrelocal = "";
		nombrelocal = util.getHOME_LOCAL() + fecha + File.separator	+ nombreCorto + File.separator + nombreCorto +"." + extension;
		List<String[][]> listaDatos = this.readDatos(nombrelocal, ct_arch_cve, archivoService);
		
		if(listaDatos != null)
			this.generaThreads(listaDatos, ct_arch_cve, nombreCorto, fecha, archivoVO);

	}
	
	public Boolean gestionaInserM_Cambios_ACC(ArchivoVO archivoVO){
		String nombrelocal = "";
		Boolean errorInsert = false;
		String nombreCorto = archivoVO.getArchivoPadre().replace(util.getAAAAMMDD(), archivoVO.getStrFechaArchivo());	
		nombrelocal = util.getHOME_LOCAL() + archivoVO.getStrFechaArchivo() + File.separator + nombreCorto + File.separator + archivoVO.getNombreArchivo().replace(util.getAAAAMMDD(), archivoVO.getStrFechaArchivo());

		FileInputStream inputStream = null;
		String arreglo[][] = new String[Constantes.tamciclos][13];
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		int totalRegistros = 0;
		ExecutorService executor = Executors.newFixedThreadPool(10);
		List<Future<Boolean>> resultList = new ArrayList<>();
		
		try {
			inputStream = new FileInputStream(nombrelocal);
			
		} catch (FileNotFoundException e) {
			LOGGER.warn("Error gestionaInserM_Cambios_ACC: No se pudo encontrar el archivo " + nombrelocal, e);
			errorInsert = true;			
		}
		
		int aux = 0;
		if(inputStream != null){
			sc = new Scanner(inputStream, "UTF-8");
			
			do{
				line = sc.nextLine();
				tmp = line.split("\t");
				if (tmp != null){
					arreglo[aux] = tmp;
					 aux ++;
					 totalRegistros ++;
				}
				if(aux % Constantes.tamciclos == 0){
					LOGGER.debug("Se van a procesar " + arreglo.length + ", total de registros: " + totalRegistros);
					GestionaInsertMatricesService gestionaInsertMatricesService = (GestionaInsertMatricesService) context.getBean(GestionaInsertMatricesService.class);
					gestionaInsertMatricesService.init(arreglo, archivoVO);
					Future<Boolean> result = executor.submit(gestionaInsertMatricesService);
					resultList.add(result);
					//ver si se va formatear el arreglo
					arreglo = new String[Constantes.tamciclos][12];
					aux = 0;
					totalRegistros ++;					
				}			
				
			}while (sc.hasNextLine()) ;
			
			if( arreglo.length > 0){
				LOGGER.debug("Se van a procesar " + arreglo.length + ", total de registros: " + totalRegistros);
				GestionaInsertMatricesService gestionaInsertMatricesService = (GestionaInsertMatricesService) context.getBean(GestionaInsertMatricesService.class);
				gestionaInsertMatricesService.init(arreglo, archivoVO);
				Future<Boolean> result = executor.submit(gestionaInsertMatricesService);
				resultList.add(result);
			}			
		}
		
		for(Future<Boolean> future : resultList){
			try{
				if(future != null && !future.get())
					errorInsert = true;
				else 
					errorInsert = false;
			}catch (InterruptedException | ExecutionException e){
				LOGGER.warn("Error_generaThreads: Error en la ejecucion de los threads" , e);
			}
       }	
		
		return !errorInsert;
	}

	
	private void generaThreads(List<String [][]> listaDatos, Integer cveArchivo, String nombreArchivo, String fechaArchivo, ArchivoVO archivoVO){
		ExecutorService executor = Executors.newFixedThreadPool(8);
		Boolean insertTotal = true;
		LOGGER.info("Total de registros = " + listaDatos.size());
		for(String[][] datos:listaDatos){			
			insertaMatricesService.init(datos, archivoVO) ;
			LOGGER.debug("Se van a ejecutar hilos cargando informacion de tam = " + datos.length);
			executor.execute(insertaMatricesService);			
		}
		executor.shutdown();
		while (!executor.isTerminated()) {
		}	
	}	
	
	private Boolean generaThreads(ArchivoVO archivoVO, List<String [][]> listaDatos){
		ExecutorService executor = Executors.newFixedThreadPool(10);
		Boolean totalInsertsResult = true;
		List<Future<Boolean>> resultList = new ArrayList<>();
		
		LOGGER.info("Total de registros = " + listaDatos.size());
		for(String[][] datos:listaDatos){			
			GestionaInsertMatricesService gestionaInsertMatricesService = (GestionaInsertMatricesService) context.getBean(GestionaInsertMatricesService.class);
			gestionaInsertMatricesService.init(datos, archivoVO);
			
			insertaMatricesService.init(datos, archivoVO) ;
			LOGGER.debug("Se van a ejecutar hilos cargando informacion de tam = " + datos.length);
			
			Future<Boolean> result = executor.submit(gestionaInsertMatricesService);
			resultList.add(result);
		}
		
		for(Future<Boolean> future : resultList){
			try{
//				LOGGER.info("Future result is - " + " - " + future.get() + "; And Task done is " + future.isDone());
				if(!future.get())
					totalInsertsResult = false;
					
			}catch (InterruptedException | ExecutionException e){
				LOGGER.warn("Error_generaThreads: Error en la ejecucion de los threads" , e);
			}
       }
		
       //shut down the executor service now
       executor.shutdown();
       return totalInsertsResult;
	}	
}
