package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="CarteraLiquidadaCustodio")
@IdClass(CarteraLiquidadaCustodioId.class)
public class CarteraLiquidadaCustodio implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "Fecha_archivo")
	private Date fechaArchivo;

	@Column(name = "Fondo")
	private String fondo;

	@Id
	@Column(name = "Tv" )
	private String tipoValor;
	
	@Id
	@Column(name = "Emisora")
	private String emisora;
	
	@Id
	@Column(name = "Serie")
	private String serie;

	@Column(name = "UdfChar1")
	private String tipoInversion;

	@Column(name = "OriginCost")
	private Double costo;
	
	@Column(name = "QtySod")
	private Double titulos;

	@Transient
	private String operacion;
	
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

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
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

	public Double getCosto() {
		return costo;
	}

	public void setCosto(Double costo) {
		this.costo = costo;
	}

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
