package com.pro.pap.mercados.entity;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;


@Table (name="MatrizIndicador")
public class MatrizIndicador {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NombreIndicador", nullable = false)
	private String NombreIndicador;
	
	@Column(name = "ValorIndicador", nullable = false)
	private BigDecimal ValorIndicador;

	@Column(name = "Variacion", nullable = false)
	private BigDecimal Variacion;

	@Column(name = "TipoVariacion", nullable = false)
	private Integer TipoVariacion;

	public String getNombreIndicador() {
		return NombreIndicador;
	}

	public void setNombreIndicador(String nombreIndicador) {
		NombreIndicador = nombreIndicador;
	}

	public BigDecimal getValorIndicador() {
		return ValorIndicador;
	}

	public void setValorIndicador(BigDecimal valorIndicador) {
		ValorIndicador = valorIndicador;
	}

	public BigDecimal getVariacion() {
		return Variacion;
	}

	public void setVariacion(BigDecimal variacion) {
		Variacion = variacion;
	}

	public Integer getTipoVariacion() {
		return TipoVariacion;
	}

	public void setTipoVariacion(Integer tipoVariacion) {
		TipoVariacion = tipoVariacion;
	}
	
	
}
