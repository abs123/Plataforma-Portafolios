package com.pro.paneldeusuarios.vo;

import java.util.Date;

public class SecurityPermissionVO {
	
     private  Integer idPermission;
     private  String nombre;
     private  String url;
     private  Date   fechaInic;
     private  Date   fechaFin;
     private  boolean select;
     private  boolean insert;
     private boolean update;
     private  boolean delete;
	 private boolean activo;
	 private Integer idFunction;
	 
	 private Integer idError;
	 private String nombreRol;
	 
	 
	 

	public boolean isDelete() {
		return delete;
	}

	public void setDelete(boolean delete) {
		this.delete = delete;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	public void setUpdate(boolean update) {
		this.update = update;
	}

	public Integer getIdPermission() {
		return idPermission;
	}

	public void setIdPermission(Integer idPermission) {
		this.idPermission = idPermission;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Date getFechaInic() {
		return fechaInic;
	}

	public void setFechaInic(Date fechaInic) {
		this.fechaInic = fechaInic;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public boolean isInsert() {
		return insert;
	}

	public void setInsert(boolean insert) {
		this.insert = insert;
	}

	public boolean isUpdate() {
		return update;
	}

	public Integer getIdFunction() {
		return idFunction;
	}

	public void setIdFunction(Integer idFunction) {
		this.idFunction = idFunction;
	}

	public Integer getIdError() {
		return idError;
	}

	public void setIdError(Integer idError) {
		this.idError = idError;
	}
	
	

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	@Override
	public String toString() {
		return "SecurityPermissionVO [idPermission=" + idPermission + ", nombre=" + nombre + ", url=" + url
				+ ", fechaInic=" + fechaInic + ", fechaFin=" + fechaFin + ", select=" + select + ", insert=" + insert
				+ ", update=" + update + ", delete=" + delete + ", activo=" + activo + ", idFunction=" + idFunction
				+ ", idError=" + idError + ", nombreRol=" + nombreRol + "]";
	}

	
	
	
	
	

}
