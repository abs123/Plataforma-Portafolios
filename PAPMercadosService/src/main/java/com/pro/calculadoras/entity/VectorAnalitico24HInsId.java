package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;
 

public class VectorAnalitico24HInsId implements Serializable{
		 

	
	private static final long serialVersionUID = 8157291131236008975L;
	private String tv;
	 
	private String emisora;
	 
	private String serie;
	 
	private Date fechaVencimiento;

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

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
	  
}
