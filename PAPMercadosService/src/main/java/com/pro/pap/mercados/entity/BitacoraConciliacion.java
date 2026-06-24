package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bitacora_conciliacion")
public class BitacoraConciliacion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@Column(name="fechaConciliacion")
	private Date fechaConciliacion;
	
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

	public Double getDiferencial() {
		return diferencial;
	}

	public void setDiferencial(Double diferencial) {
		this.diferencial = diferencial;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	@Column(name="fechaAprobacion")
	private Date fechaAprobacion;
	
	@Column(name="diferencial")
	private Double diferencial;
	
	@Column(name="username")
	private String username;
	
	@Column(name="descripcion")
	private String descripcion;
	
	@Column(name="status")
	private String status;
	
	@Column(name="clave_portafolio")
	private String clavePortafolio;
	
	


}
