package com.pro.calculadoras.vo;

import java.text.DecimalFormat;


public class CkdVO {

	private String tv;
	
	private String emisora;
	
	private String serie;
	
	private String sector;
	
	private Double costo;
	
	private Long titulos;	

	/**
	 * 
	 */
	public CkdVO() {
		// TODO Auto-generated constructor stub
	}

	public CkdVO(String tv, String emisora, String serie, Double costo, Long titulos) {
		super();
		this.tv = tv;
		this.emisora = emisora;
		this.serie = serie;
		this.costo = costo;
		this.titulos = titulos;
	}

	public String getTv() {
		return tv;
	}

	public void setTv(String tv) {
		this.tv = tv;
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
	
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public Double getCosto() {
		return costo;
	}

	public void setCosto(Double costo) {
		this.costo = costo;
	}

	public Long getTitulos() {
		return titulos;
	}

	public void setTitulos(Long titulos) {
		this.titulos = titulos;
	}

	@Override
	public String toString() {
		DecimalFormat dFmt = new DecimalFormat("#.##");
		StringBuilder builder = new StringBuilder();
		builder.append("CkdVO [tv=");
		builder.append(tv);
		builder.append(", emisora=");
		builder.append(emisora);
		builder.append(", serie=");
		builder.append(serie);
		builder.append(", costo= $");
		builder.append(dFmt.format(costo));
		builder.append(", titulos=");
		builder.append(titulos);
		builder.append("]");
		return builder.toString();
	}	
}
