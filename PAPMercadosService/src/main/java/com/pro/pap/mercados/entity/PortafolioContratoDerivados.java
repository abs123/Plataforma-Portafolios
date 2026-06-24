package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PortafolioContratoDerivados")
public class PortafolioContratoDerivados {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Long id;

	@Column(name = "TipoDerivado", nullable = true)
	private String tipoDerivado;

	@Column(name = "TipoFuturo", nullable = true)
	private String tipoFuturo;

	@Column(name = "TipoValor", nullable = true)
	private String tipoValor;

	@Column(name = "Subyacente", nullable = true)
	private String subyacente;

	@Column(name = "TamContrato", nullable = true)
	private Double tamContrato;

	@Column(name = "MonedaDefault", nullable = true)
	private String monedaDefault;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipoDerivado() {
		return tipoDerivado;
	}

	public void setTipoDerivado(String tipoDerivado) {
		this.tipoDerivado = tipoDerivado;
	}

	public String getTipoFuturo() {
		return tipoFuturo;
	}

	public void setTipoFuturo(String tipoFuturo) {
		this.tipoFuturo = tipoFuturo;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public String getSubyacente() {
		return subyacente;
	}

	public void setSubyacente(String subyacente) {
		this.subyacente = subyacente;
	}

	public Double getTamContrato() {
		return tamContrato;
	}

	public void setTamContrato(Double tamContrato) {
		this.tamContrato = tamContrato;
	}

	public String getMonedaDefault() {
		return monedaDefault;
	}

	public void setMonedaDefault(String monedaDefault) {
		this.monedaDefault = monedaDefault;
	}
	
}
