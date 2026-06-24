package com.pro.calculadoras.vo;

import java.io.Serializable;

public class MatrizTipoValorVO  implements Serializable{
	
private static final long serialVersionUID = 1L;
	
	private Integer id ;
	private String tipoValor ;
	private String tipoMatriz;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getTipoValor() {
		return tipoValor;
	}
	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}
	public String getTipoMatriz() {
		return tipoMatriz;
	}
	public void setTipoMatriz(String tipoMatriz) {
		this.tipoMatriz = tipoMatriz;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "MatrizTipoValorVO [id=" + id + ", tipoValor=" + tipoValor + ", tipoMatriz=" + tipoMatriz + "]";
	}
	
	
	
	
	

}
