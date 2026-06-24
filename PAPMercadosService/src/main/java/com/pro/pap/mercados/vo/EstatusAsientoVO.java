package com.pro.pap.mercados.vo;

import java.io.Serializable;


/**
 * The persistent class for the log database table.
 * 
 */
public class EstatusAsientoVO implements Serializable {
	
	public EstatusAsientoVO(Integer idEstatusAsiento, String descripcion) {
		super();
		this.idEstatusAsiento = idEstatusAsiento;
		this.descripcion = descripcion;
	}
	
	public EstatusAsientoVO() {
	}
	
	private static final long serialVersionUID = 1L;
	
	private Integer idEstatusAsiento;


	private String descripcion;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdEstatusAsiento() {
		return idEstatusAsiento;
	}

	public void setIdEstatusAsiento(Integer idEstatusAsiento) {
		this.idEstatusAsiento = idEstatusAsiento;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}