package com.pro.pad.vo;

import java.io.Serializable;
import java.math.BigInteger;

public class PeriodicidadVO implements Serializable {
	
	private static final long serialVersionUID = 5456290885820469269L;

	private int idPeriodicidad;
	private String periodicidad;
	private String valor;
	private Integer activo;
	public int getIdPeriodicidad() {
		return idPeriodicidad;
	}
	public int getActivo() {
		return activo;
	}
	public void setActivo(Integer activo) {
		this.activo = activo;
	}
	public void setIdPeriodicidad(int idPeriodicidad) {
		this.idPeriodicidad = idPeriodicidad;
	}
	public String getPeriodicidad() {
		return periodicidad;
	}
	public void setPeriodicidad(String periodicidad) {
		this.periodicidad = periodicidad;
	}
	public String getValor() {
		return valor;
	}
	public void setValor(String valor) {
		this.valor = valor;
	}
	
	
}
