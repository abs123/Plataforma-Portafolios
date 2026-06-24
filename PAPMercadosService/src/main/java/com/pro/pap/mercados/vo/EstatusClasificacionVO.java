package com.pro.pap.mercados.vo;

import java.io.Serializable;


/**
 * The persistent class for the log database table.
 * 
 */
public class EstatusClasificacionVO implements Serializable {
	
	public EstatusClasificacionVO(Integer idEstatusClasificacion, String descripcion) {
		super();
		this.idEstatusClasificacion = idEstatusClasificacion;
		this.descripcion = descripcion;
	}

	public EstatusClasificacionVO() {
	}

	private static final long serialVersionUID = 1L;
	
	private Integer idEstatusClasificacion;

	private String descripcion;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdEstatusClasificacion() {
		return idEstatusClasificacion;
	}

	public void setIdEstatusClasificacion(Integer idEstatusClasificacion) {
		this.idEstatusClasificacion = idEstatusClasificacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}