package com.pro.calculadoras.services.impl;

public class ConciliacionRenglon {
	
	private Integer numeroRenglon;
	private Integer numeroColumna;
	
	public Integer getNumeroRenglon() {
		return numeroRenglon;
	}
	public void setNumeroRenglon(Integer numeroRenglon) {
		this.numeroRenglon = numeroRenglon;
	}
	public Integer getNumeroColumna() {
		return numeroColumna;
	}
	public void setNumeroColumna(Integer numeroColumna) {
		this.numeroColumna = numeroColumna;
	}
	@Override
	public String toString() {
		return "ConciliacionRenglon [numeroRenglon=" + numeroRenglon + ", numeroColumna=" + numeroColumna + "]";
	}
	
}
