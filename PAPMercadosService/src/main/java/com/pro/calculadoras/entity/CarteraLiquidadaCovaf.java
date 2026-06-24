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
@Table(name="CarteraLiquidadaCovaf")
@IdClass(CarteraLiquidadaCovafId.class)
public class CarteraLiquidadaCovaf implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
	@Column(name = "IdCarteraLiquidada")
	private Integer IdCarteraLiquidada;
	
	@Id
	@Column(name = "Fecha_archivo")
	private Date fechaArchivo;

	@Column(name = "Fondo")
	private String fondo;

	@Id
	@Column(name = "TipoInversion")
	private String tipoInversion;

	@Id
	@Column(name = "Tv" )
	private String tipoValor;
	
	@Id
	@Column(name = "Emisora")
	private String emisora;
	
	@Id
	@Column(name = "Serie")
	private String serie;
	
	@Column(name = "TitulosFechaLiquidacion")
	private Double titulos;

	@Column(name = "PrecioMD")
	private Double precio;

	@Column(name = "Posicion")
	private Double posicicion;

	@Transient
	private Double costo;
	
	@Transient
	private String operacion;
	
	
	public Integer getIdCarteraLiquidada() {
		return IdCarteraLiquidada;
	}

	public void setIdCarteraLiquidada(Integer idCarteraLiquidada) {
		IdCarteraLiquidada = idCarteraLiquidada;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Double getPosicicion() {
		return posicicion;
	}

	public void setPosicicion(Double posicicion) {
		this.posicicion = posicicion;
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
