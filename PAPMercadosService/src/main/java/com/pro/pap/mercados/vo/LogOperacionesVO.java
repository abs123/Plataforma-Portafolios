package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class LogOperacionesVO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private BigInteger idLog;
	private BigInteger idArchivoCotizaciones;
	private String descripcionEvento;
	private Date fecha;
	private Integer id;
	public BigInteger getIdLog() {
		return idLog;
	}
	public void setIdLog(BigInteger idLog) {
		this.idLog = idLog;
	}
	public BigInteger getIdArchivoCotizaciones() {
		return idArchivoCotizaciones;
	}
	public void setIdArchivoCotizaciones(BigInteger idArchivoCotizaciones) {
		this.idArchivoCotizaciones = idArchivoCotizaciones;
	}
	public String getDescripcionEvento() {
		return descripcionEvento;
	}
	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
