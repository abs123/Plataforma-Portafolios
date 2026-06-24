package com.pro.paneldeusuarios.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SecurityFunction")
public class SecurityFunction {
	@Id
	@Column(name="Id",nullable=false)
	public Integer idSecurityFucntion;
	
	@Column(name="NombreFuncion")
	public String nombreFunction;
	@Column(name="Descripción")
	public String descripcion;
	@Transient
    public boolean activo;
	@Transient
	private Integer idRol;
	
	@Transient
	private String urlPagina;
	
	@Transient
	private String nombreRol;
	
	public Integer getIdSecurityFucntion() {
		return idSecurityFucntion;
	}
	public void setIdSecurityFucntion(Integer idSecurityFucntion) {
		this.idSecurityFucntion = idSecurityFucntion;
	}
	public String getNombreFunction() {
		return nombreFunction;
	}
	public void setNombreFunction(String nombreFunction) {
		this.nombreFunction = nombreFunction;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	public Integer getIdRol() {
		return idRol;
	}
	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}
	public String getUrlPagina() {
		return urlPagina;
	}
	public void setUrlPagina(String urlPagina) {
		this.urlPagina = urlPagina;
	}
	public String getNombreRol() {
		return nombreRol;
	}
	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}
	
	
	
	
	
	
    
    
	

}
