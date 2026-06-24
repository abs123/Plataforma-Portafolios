package com.pro.pap.mercados.service;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpEfectivoPOJO;
import com.pro.pap.mercados.service.ws.operaciones.consulta.pojo.ArrayOfOpValoresPOJO;

public interface ActualizaEstatusService {

	void actualizarOperaciones();

	void agregarOperacionesValores(ArrayOfOpValoresPOJO arrayOfOpValoresPOJO, Date fechaSistema, Portafolio portafolio,
			List<PortafolioMovimiento> portafolioCustodio) throws ParseException;

	void agregarOperacionesEfectivo(ArrayOfOpEfectivoPOJO arrayOfOpEfectivoPOJO, Date fechaSistema,
			Portafolio portafolio, List<PortafolioMovimiento> portafolioCustodio) throws ParseException;

	void guardarMovimiento(List<PortafolioMovimiento> portafolioCustodio);

	void actualizarByFolioCustodio(PortafolioMovimiento portafolioMovimiento, String usuarioCustodio);

	

	/***
	 * Metodo para consultar los estatus de monitor custudio 
	 */
	void actualizarOperacionesMonitorCustudio(String usuarioCustodio,Date fechaInicial,Date fechaFinal);

}
