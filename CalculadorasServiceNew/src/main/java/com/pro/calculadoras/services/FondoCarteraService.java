package com.pro.calculadoras.services;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.List;

import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.vo.Cartera24HVO;

public interface FondoCarteraService {
	
	boolean insertaTablaPS(String array[][], String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException;
	
	List<Cartera24HVO> consultaRegistros(Date fechaArchivo, String fondo);
	
	Double obtenerTotalCartera(Date fechaArchivo);

	Integer gestionaInsert(List<ArchivoVO> archivos, String archivoPadre, int ct_arch_cve, String fecha,
			String numeroProcesos, Boolean reproceso, ArchivoService archivoService);

	Integer gestionaInsert_fondo_cartera(ArchivoVO archivoVO, ArchivoService archivoService);

	Integer gestionaInsert(ArchivoVO archivoVO, ArchivoService archivoService);
}
