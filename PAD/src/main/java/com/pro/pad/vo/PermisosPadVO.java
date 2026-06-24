package com.pro.pad.vo;

import java.io.Serializable;
import java.math.BigInteger;

public class PermisosPadVO implements Serializable {
	
	private static final long serialVersionUID = 5456290885820469269L;


	private Integer idUsuarioPermisos;
    private String userName;
    private Integer idPermiso;
    private Integer idPermisoDescarga;
    private BigInteger idArchivo;
    private String nombreArchivo;
    private Boolean permisoCarga;
    private Boolean permisoDescarga;
    
	public Integer getIdUsuarioPermisos() {
		return idUsuarioPermisos;
	}
	public void setIdUsuarioPermisos(Integer idUsuarioPermisos) {
		this.idUsuarioPermisos = idUsuarioPermisos;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
		public BigInteger getIdArchivo() {
		return idArchivo;
	}
	public void setIdArchivo(BigInteger idArchivo) {
		this.idArchivo = idArchivo;
	}
	
	public Integer getIdPermiso() {
		return idPermiso;
	}
	public void setIdPermiso(Integer idPermiso) {
		this.idPermiso = idPermiso;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Boolean getPermisoCarga() {
		return permisoCarga;
	}
	public void setPermisoCarga(Boolean permisoCarga) {
		this.permisoCarga = permisoCarga;
	}
	public Boolean getPermisoDescarga() {
		return permisoDescarga;
	}
	public void setPermisoDescarga(Boolean permisoDescarga) {
		this.permisoDescarga = permisoDescarga;
	}
	public Integer getIdPermisoDescarga() {
		return idPermisoDescarga;
	}
	public void setIdPermisoDescarga(Integer idPermisoDescarga) {
		this.idPermisoDescarga = idPermisoDescarga;
	}
	
	
	
    
}
