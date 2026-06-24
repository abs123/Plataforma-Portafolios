package com.pro.pap.mercados.service.datosGrafica;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface DatosGraficaService {

	 

	 
	 

	 

	
	Map<String, Double> datos(String fecha, String cvePortafolio, String usuarioCustodio);

}
