package com.pro.paneldeusuarios.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="SecurityRole")
public class SecurityRol {
	@Id
	@Column(name="Id")
	private Integer id;
	@Column(name="Nombre")
	private String  nombre;
	@Column(name="Estatus")
	private Integer estatus;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Integer getEstatus() {
		return estatus;
	}
	public void setEstatus(Integer estatus) {
		this.estatus = estatus;
	}
	
	

}
