package com.pro.pap.mercados.dao;

import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.CorporativosEmisor;


public interface CorporativosEmisorDAO {
	
	void tuncaTabla();
	
	void guardar(List<CorporativosEmisor> datos);

	List<CorporativosEmisor> obtenerTodosRegistros();
	
	List<CorporativosEmisor> obtenerCorporativosPorFiltro(String columna, List<Map<String,Object>> filtros);
	
	List<String> obtenerValoresPorColumna(String tabla, String columna);
		
	Map<String, List<Object>> obtenerDatosPorFiltro(String columna, List<Map<String,Object>> filtros);
	
	Map<String, List<Object>> obtenerDatosPorFiltro(String tabla, String columna,
				List<Map<String, Object>> filtros, String tipoValores);
}
