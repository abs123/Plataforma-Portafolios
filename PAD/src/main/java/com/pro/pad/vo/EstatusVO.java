package com.pro.pad.vo;

import java.io.Serializable;

public class EstatusVO implements Serializable {
	private static final long serialVersionUID = 5456290885820469269L;
	
	private Integer idEstatus;
	private String descripcion;
	
	public Integer getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Integer idEstatus) {
		this.idEstatus = idEstatus;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

	
	
	
}
