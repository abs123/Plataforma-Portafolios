package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

public class GarantiaPrestamoValoresVO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private String clavePortafolio;
	
	private Long idCrimsPrestamoValores;
	
	private String tipoValor;
	
	private String emisora;
	
	private String serie;
	
	private Double titulos;
	
	private String contraparte;
	
	private boolean vigente;
	
	private Date fechaAlta;
	
	private Date fechaBaja;
	
	private String status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public Long getIdCrimsPrestamoValores() {
		return idCrimsPrestamoValores;
	}

	public void setIdCrimsPrestamoValores(Long idCrimsPrestamoValores) {
		this.idCrimsPrestamoValores = idCrimsPrestamoValores;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public String getEmisora() {
		return emisora;
	}

	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public boolean isVigente() {
		return vigente;
	}

	public void setVigente(boolean vigente) {
		this.vigente = vigente;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaBaja() {
		return fechaBaja;
	}

	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "GarantiaPrestamoValoresVO [id=" + id + ", clavePortafolio=" + clavePortafolio
				+ ", idCrimsPrestamoValores=" + idCrimsPrestamoValores + ", tipoValor=" + tipoValor + ", emisora="
				+ emisora + ", serie=" + serie + ", titulos=" + titulos + ", contraparte=" + contraparte + ", vigente="
				+ vigente + ", fechaAlta=" + fechaAlta + ", fechaBaja=" + fechaBaja + ", status=" + status + "]";
	}
	
	
}
