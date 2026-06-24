package com.pro.pap.mercados.vo;

import java.util.Date;

public class BitacoraConciliacionVO {
	private Long id;
	private Date fechaConciliacion;
	private Date fechaAprobacion;
	private Double dif;
	private String userName;
	private String descripcion;
	private String clavePortafolio;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getFechaConciliacion() {
		return fechaConciliacion;
	}
	public void setFechaConciliacion(Date fechaConciliacion) {
		this.fechaConciliacion = fechaConciliacion;
	}
	public Date getFechaAprobacion() {
		return fechaAprobacion;
	}
	public void setFechaAprobacion(Date fechaAprobacion) {
		this.fechaAprobacion = fechaAprobacion;
	}
	public Double getDif() {
		return dif;
	}
	public void setDif(Double dif) {
		this.dif = dif;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getClavePortafolio() {
		return clavePortafolio;
	}
	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}
}
