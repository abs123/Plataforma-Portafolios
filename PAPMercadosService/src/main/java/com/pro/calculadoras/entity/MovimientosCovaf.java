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
@Table(name="MovimientosCovaf")
@IdClass(MovimientosCovafId.class)
public class MovimientosCovaf implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "fecha_archivo")
	private Date fechaArchivo;
	
	@Id
	@Column(name = "fondo")
	private String fondo;

	@Id
	@Column(name = "tipoMovimiento")
	private String tipoMovimiento;

	@Id
	@Column(name = "tv")
	private String tipoValor;

	@Id
	@Column(name = "emisora")
	private String emisora;

	@Id
	@Column(name = "serie")
	private String serie;

	@Id
	@Column(name = "titulos")
	private Double titulos;

	@Column(name = "concecutivo")
	private Integer concecutivo;
	
	@Column(name = "tipoInversion")
	private String tipoInversion;

	
	@Column(name = "fechaLiquidacion")
	private Date fechaLiquidacion;
	
	
	@Transient
	private String operacion;

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getConcecutivo() {
		return concecutivo;
	}

	public void setConcecutivo(Integer concecutivo) {
		this.concecutivo = concecutivo;
	}

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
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

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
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

}
