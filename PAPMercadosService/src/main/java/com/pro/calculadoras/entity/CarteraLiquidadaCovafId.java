package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

public class CarteraLiquidadaCovafId implements Serializable {
	
	private static final long serialVersionUID = 8157291131236008975L;

	private Integer IdCarteraLiquidada;
	
	private Date fechaArchivo;
	
	private String fondo;
	
	private String tipoInversion;
	
	private String tipoValor;

	private String emisora;
	
	private String serie;
	
	public Integer getIdCarteraLiquidada() {
		return IdCarteraLiquidada;
	}

	public void setIdCarteraLiquidada(Integer idCarteraLiquidada) {
		IdCarteraLiquidada = idCarteraLiquidada;
	}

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

	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}

	public String getTipoInversion() {
		return tipoInversion;
	}

	public void setTipoInversion(String tipoInversion) {
		this.tipoInversion = tipoInversion;
	}
	
}
