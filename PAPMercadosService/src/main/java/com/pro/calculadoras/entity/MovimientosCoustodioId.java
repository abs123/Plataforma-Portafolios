package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

public class MovimientosCoustodioId implements Serializable {
	
	private static final long serialVersionUID = 8157291131236008975L;

	private Date fechaArchivo;
	
	private String fondo;

//	private String tipoMovimiento;

//	private String tipoValor;

	private String emisora;

	private String serie;

	private Double titulos;
	
	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}

//	public String getTipoMovimiento() {
//		return tipoMovimiento;
//	}
//
//	public void setTipoMovimiento(String tipoMovimiento) {
//		this.tipoMovimiento = tipoMovimiento;
//	}
//
//	public String getTipoValor() {
//		return tipoValor;
//	}
//
//	public void setTipoValor(String tipoValor) {
//		this.tipoValor = tipoValor;
//	}

	public String getEmisora() {
		return emisora;
	}

	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	
}
