package com.pro.calculadoras.services;

import java.io.FileNotFoundException;

import com.pro.base.vo.ArchivoVO;

public interface VectorAnaliticoMDService {
	
	public String[] crearInsert(String arreglo[][], String tabla, int columnas, String archivo, int claveArchivo, int[] Strings, 
			String[] Decimales, int[] Fechas, int[] Ignorar, int[] Ints, String TxtTipoBursatilidad, String fecha,
			int[]Decimals, int lineaDeInicio) throws FileNotFoundException;
	
	public boolean crearInsert(String arreglo[][],String tabla,String fecha,String nombreTablaExcel);
	
	void procesar(ArchivoVO proceso, int LineaDeInicio, String TxtBursatilidadABuscar, ArchivoService archivoService) throws Exception;
	
	public boolean realizarInserts(String[][] arreglo, Integer cve_arch, String tabla, int columnas, String nombreArchivo,
			int LineaDeInicio, String fecha, String columnasXTablaTasasPrevias, String NombreTablaExcel,
			String TxtTipoBursatilidad) ;
	
	public void procesar_1019(ArchivoVO archivoVO) throws Exception;

	public void procesar_1020(ArchivoVO archivoVO) throws Exception;

	public void procesar_1021(ArchivoVO archivoVO) throws Exception;
	
	public void procesar_1016(ArchivoVO archivoVO) throws Exception;
	
	public void procesar_1018(ArchivoVO archivoVO) throws Exception;

	String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString, String tabla, int columnas,
			String nombreArchivo, int LineaDeInicio, int Clave, String fecha, String columnasXTablaTasasPrevias,
			String NombreTablaExcel, String TxtTipoBursatilidad, ArchivoService archivoService)
			throws FileNotFoundException;

	public void procesar_1009(ArchivoVO archivoVO) throws Exception;
	
}
