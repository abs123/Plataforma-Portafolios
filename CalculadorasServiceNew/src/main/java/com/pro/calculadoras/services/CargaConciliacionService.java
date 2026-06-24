package com.pro.calculadoras.services;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.Map;

public interface CargaConciliacionService {

//	Integer cargaProceso(Integer proceso, String fecha, Boolean reproceso);

	Map<String, String> cargaProcesoConciliacion(Integer proceso, Date fecha, Boolean reproceso, Boolean forzar) throws FileNotFoundException;
}
