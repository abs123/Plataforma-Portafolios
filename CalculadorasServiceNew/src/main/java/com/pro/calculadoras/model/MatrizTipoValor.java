package com.pro.calculadoras.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table (name="matriz_tipo_valor")
public class MatrizTipoValor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	Integer id;	
	
	@Column(name = "tipo_valor", nullable = false)
	String tipoValor ;
	
	@Column(name = "tipo_matriz", nullable = false)
	String tipoMatriz ;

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



}
