package com.pro.pap.mercados.service;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import com.pro.pap.mercados.vo.CorporativosEmisionVO;
import com.pro.pap.mercados.vo.CorporativosEmisorVO;

public interface AnalisisCorporativosService{
	
	Map<String, Sheet> obtenerHojasCorporativos(InputStream archivoExcel);

	List<CorporativosEmisorVO> obtenerDatosEmisor(Sheet hoja);
	
	List<CorporativosEmisionVO> obtenerDatosEmision(Sheet hoja);
	
	List<CorporativosEmisorVO> obtenerRegistrosEmisor();
	
	List<CorporativosEmisionVO> obtenerRegistrosEmision();
	
	List<String> obtenerValoresPorColumna(String tabla, String columna);
	
	Map<String, List<Object>> obtenerRegistrosPorFiltro(String columna, String tabla);
	
	List<CorporativosEmisorVO> obtenerRegistrosEmisor(String columna, List<Map<String,Object>> filtros);
	
	Map<String, List<Object>> obtenerRegistrosPorFiltro(String tabla, String columna, List<Map<String,Object>> filtros, String tipoValores);	
}
