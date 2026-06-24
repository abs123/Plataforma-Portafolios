package com.pro.calculadoras.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="vectoranalitico24h")
@IdClass(VectorAnalitico24HInsId.class)
public class VectorAnalitico24HIns {
		

	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "tv")
	private String tv;
	
	@Id
	@Column(name = "emisora")
	private String emisora;
	
	@Id
	@Column(name = "serie")
	private String serie;
	
	@Id
	@Column(name = "fecha_vcto")
	private Date fechaVencimiento;
	

	
	
	@Id
	@Column(name = "Titulos")
	private Integer titulos;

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

	public Integer getTitulos() {
		return titulos;
	}

	public void setTitulos(Integer titulos) {
		this.titulos = titulos;
	}


	

	
	  
}
