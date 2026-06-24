package com.pro.pap.mercados.vo;

import java.io.Serializable;

import javax.persistence.Column;

public class CatalogoEntesNafinVO implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Integer id;	
	private Integer clave;		
	private String numero;		
	private String nombre;	 	
	private String patron;	
	private String serie;
	private String errorDescripcion;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getClave() {
		return clave;
	}
	public void setClave(Integer clave) {
		this.clave = clave;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		this.numero = numero;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPatron() {
		return patron;
	}
	public void setPatron(String patron) {
		this.patron = patron;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public String getErrorDescripcion() {
		return errorDescripcion;
	}
	public void setErrorDescripcion(String errorDescripcion) {
		this.errorDescripcion = errorDescripcion;
	}
	@Override
	public String toString() {
		return "CatalogoEntesNafinVO [id=" + id + ", clave=" + clave + ", numero=" + numero + ", nombre=" + nombre
				+ ", patron=" + patron + ", serie=" + serie + "]";
	}
	
	
}
