package com.pro.base.dto;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

public class CatalogoPantallaBitacoraVO implements Serializable {
	private static final long serialVersionUID = 0L;
	        	
	private Integer idPantalla;

    private String nombre;

    private String urlPantalla;

    private Integer activo;

    private Date fechaUltimaActualizacion;

    private String usuario;

    private Integer idModulo;

	private String modulo;

	public Integer getIdPantalla() {
		return idPantalla;
	}

	public void setIdPantalla(Integer idPantalla) {
		this.idPantalla = idPantalla;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getUrlPantalla() {
		return urlPantalla;
	}

	public void setUrlPantalla(String urlPantalla) {
		this.urlPantalla = urlPantalla;
	}

	public Integer getActivo() {
		return activo;
	}

	public void setActivo(Integer activo) {
		this.activo = activo;
	}

	public Date getFechaUltimaActualizacion() {
		return fechaUltimaActualizacion;
	}

	public void setFechaUltimaActualizacion(Date fechaUltimaActualizacion) {
		this.fechaUltimaActualizacion = fechaUltimaActualizacion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Integer getIdModulo() {
		return idModulo;
	}

	public void setIdModulo(Integer idModulo) {
		this.idModulo = idModulo;
	}

	public String getModulo() {
		return modulo;
	}

	public void setModulo(String modulo) {
		this.modulo = modulo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "CatPantallaBitacoraVO [idPantalla=" + idPantalla + ", nombre=" + nombre + ", urlPantalla=" + urlPantalla
				+ ", activo=" + activo + ", fechaUltimaActualizacion=" + fechaUltimaActualizacion + ", usuario="
				+ usuario + ", idModulo=" + idModulo + ", modulo=" + modulo + "]";
	}
    
    
}
