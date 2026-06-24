package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

public class CarteraLiquidadaCustodioId implements Serializable {
	
	private static final long serialVersionUID = 8157291131236008975L;

	private Date fechaArchivo;
	
	private String tipoValor;

	private String emisora;
	
	private String serie;
	
	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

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

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
