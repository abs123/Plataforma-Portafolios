package com.pro.mejorEjecucion.service;

import java.util.Date;
import java.util.List;

import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.pap.mercados.entity.PortafolioMovimiento;

public interface ReporteService extends  Runnable{

	//byte[] generarReportt(String fecha);

	//Object reporte(String fecha);

	byte[] generarReportt(Date fecha);

	List<DesviacionEstandarCalculada> reporte(Date fecha);

	void generarMejorEjecucion();

	void setFechaOperacion(Date fechaOperacion);

	List<DesviacionEstandarCalculada> getMejorEjecucion(Date date);

	//void setPortafolioMovimiento(PortafolioMovimiento portafolioMovimiento);

	List<DesviacionEstandarCalculada> reporte(Date fecha, PortafolioMovimiento portafolioMovimiento);

	void setPortafolioMovimiento(PortafolioMovimiento portafolioMovimiento);

}
