package com.pro.paneldeusuarios.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="SecurityPermission")
public class SecurityPermission {
	 
	 @Id
	 @Column(name="Id")
     private  Integer idPermission;
	 @Column(name="Nombre")
     private  String nombre;
	 @Column(name="Url")
     private  String url;
	 @Column(name="Fechaini")
     private  Date   fechaInic;
	 @Column(name="Fechafin")
     private  Date   fechaFin;
	 @Column(name="Select")
     private  boolean select;
	 @Column(name="Insert")
     private  boolean insert;
	 @Column(name="Update")
     private boolean update;
	 @Column(name="Delete")
     private  boolean delete;
	 
	 @Transient
	 private boolean activo;
	 @Transient
	 private Integer idFunction;
	 
	 @Transient
	 private String nombreRol;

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

	public void setUpdate(boolean update) {
		this.update = update;
	}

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

	public Integer getIdFunction() {
		return idFunction;
	}

	public void setIdFunction(Integer idFunction) {
		this.idFunction = idFunction;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}
	 
	 
	 
     
}
