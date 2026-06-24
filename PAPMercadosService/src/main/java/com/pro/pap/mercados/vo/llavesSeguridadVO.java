package com.pro.pap.mercados.vo;

import java.io.Serializable;

public class llavesSeguridadVO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Integer id ;
	private String lave ;
	private String valor ;
	private String usuario;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getLave() {
		return lave;
	}
	public void setLave(String lave) {
		this.lave = lave;
	}
	public String getValor() {
		return valor;
	}
	public void setValor(String valor) {
		this.valor = valor;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
}
