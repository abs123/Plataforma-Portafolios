package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name="cartera24h")
@IdClass(Cartera24HId.class)
public class Cartera24H implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "fondo" )
	private String fondo;

	@Id
	@Column(name = "tipo_inver")
	private String tipoInversion;

	@Id
	@Column(name = "tv" )
	private String tipoValor;
	
	@Id
	@Column(name = "emisora")
	private String emisora;
	
	@Id
	@Column(name = "serie")
	private String serie;
	
	@Id
	@Column(name = "fecha_archivo")
	private Date fechaArchivo;

	@Id
	@Column(name = "titulos")
	private Double titulos;
	
	@Column(name = "fecha_liquidacion")
	private Date fechaLiquidacion;

	@Column(name = "costo")
	private Double costo;
	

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

	public Double getCosto() {
		return costo;
	}

	public void setCosto(Double costo) {
		this.costo = costo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((emisora == null) ? 0 : emisora.hashCode());
		result = prime * result + ((fondo == null) ? 0 : fondo.hashCode());
		result = prime * result + ((serie == null) ? 0 : serie.hashCode());
		result = prime * result + ((tipoInversion == null) ? 0 : tipoInversion.hashCode());
		result = prime * result + ((tipoValor == null) ? 0 : tipoValor.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cartera24H other = (Cartera24H) obj;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (fondo == null) {
			if (other.fondo != null)
				return false;
		} else if (!fondo.equals(other.fondo))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		if (tipoInversion == null) {
			if (other.tipoInversion != null)
				return false;
		} else if (!tipoInversion.equals(other.tipoInversion))
			return false;
		if (tipoValor == null) {
			if (other.tipoValor != null)
				return false;
		} else if (!tipoValor.equals(other.tipoValor))
			return false;
		return true;
	}


	@Override
	public String toString() {
		return fondo + "-" + tipoInversion + "-" + tipoValor + "-" + emisora + "-" + serie;
	}
}
