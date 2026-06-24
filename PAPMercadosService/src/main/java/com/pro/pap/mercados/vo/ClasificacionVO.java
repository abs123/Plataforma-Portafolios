package com.pro.pap.mercados.vo;

import java.io.Serializable;


/**
 * The persistent class for the log database table.
 * 
 */
public class ClasificacionVO implements Serializable {
	
	public ClasificacionVO(Integer idClasificacion, String clasificacionCovaf, String descripcion) {
		super();
		this.idClasificacion = idClasificacion;
		this.clasificacionCovaf = clasificacionCovaf;
		this.descripcion = descripcion;
	}
	
	public ClasificacionVO() {

	}

	private static final long serialVersionUID = 1L;

	private Integer idClasificacion;

	private String clasificacionCovaf;

	private String descripcion;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdClasificacion() {
		return idClasificacion;
	}

	public void setIdClasificacion(Integer idClasificacion) {
		this.idClasificacion = idClasificacion;
	}

	public String getClasificacionCovaf() {
		return clasificacionCovaf;
	}

	public void setClasificacionCovaf(String clasificacionCovaf) {
		this.clasificacionCovaf = clasificacionCovaf;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}