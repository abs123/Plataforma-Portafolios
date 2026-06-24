package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;

public class CatEstatusOperacionesVO implements Serializable   {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BigInteger idEstatus;
	private String descripcion;
	public BigInteger getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(BigInteger idEstatus) {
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
