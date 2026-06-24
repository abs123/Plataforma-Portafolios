package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

public class VectorAnalitico24HValmerId implements Serializable {
	
	private static final long serialVersionUID = 8157291131236008975L;

	private Date fechaArchivo;
	
	private String tv;

	private String emisora;
	
	private String serie;
	
	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getTv() {
		return tv;
	}

	public void setTv(String tv) {
		this.tv = tv;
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
	
}
