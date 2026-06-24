package com.pro.pap.mercados.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="clasificacionPolizas")
public class ClasificacionPolizas implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "id")
	private Integer id;

	@Column(name = "consecutivo")
	private String consecutivo;

	@Column(name = "descripcion")
	private String descripcion;
	
	@Column(name = "clasif")
	private String  clasificacionCovaf;

	@Column(name = "clasifSap")
	private String clasificacionSap;

	@Column(name = "clave_portafolio")
	private String clavePortafolio;
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(String consecutivo) {
		this.consecutivo = consecutivo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getClasificacionCovaf() {
		return clasificacionCovaf;
	}

	public void setClasificacionCovaf(String clasificacionCovaf) {
		this.clasificacionCovaf = clasificacionCovaf;
	}

	public String getClasificacionSap() {
		return clasificacionSap;
	}

	public void setClasificacionSap(String clasificacionSap) {
		this.clasificacionSap = clasificacionSap;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

}