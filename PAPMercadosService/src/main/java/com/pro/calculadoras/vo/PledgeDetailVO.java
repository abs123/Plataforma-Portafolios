package com.pro.calculadoras.vo;

import java.util.Date;

public class PledgeDetailVO {
	private int id;
  
	private String tipoValor2;
	 
	private String emisora2;
	 
	private String serie2; 
	
	private int qry;	
	
	private Integer idInstrumento;
	
	private Date fechaVenc; 

	private int montoIniSuscrip;//calcular 
	
	private int compResta;//calcular 

	private double periodoInvrestante;//calcular
	
	private double inversionAnio; //calcular
	
	private long titulosGarantia;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipoValor2() {
		return tipoValor2;
	}

	public void setTipoValor2(String tipoValor2) {
		this.tipoValor2 = tipoValor2;
	}

	public String getEmisora2() {
		return emisora2;
	}

	public void setEmisora2(String emisora2) {
		this.emisora2 = emisora2;
	}

	public String getSerie2() {
		return serie2;
	}

	public void setSerie2(String serie2) {
		this.serie2 = serie2;
	}

	public int getQry() {
		return qry;
	}

	public void setQry(int qry) {
		this.qry = qry;
	}

	public Integer getIdInstrumento() {
		return idInstrumento;
	}

	public void setIdInstrumento(Integer idInstrumento) {
		this.idInstrumento = idInstrumento;
	}

	public Date getFechaVenc() {
		return fechaVenc;
	}

	public void setFechaVenc(Date fechaVenc) {
		this.fechaVenc = fechaVenc;
	}

	public int getMontoIniSuscrip() {
		return montoIniSuscrip;
	}

	public void setMontoIniSuscrip(int montoIniSuscrip) {
		this.montoIniSuscrip = montoIniSuscrip;
	}

	public int getCompResta() {
		return compResta;
	}

	public void setCompResta(int compResta) {
		this.compResta = compResta;
	}

	public double getPeriodoInvrestante() {
		return periodoInvrestante;
	}

	public void setPeriodoInvrestante(double periodoInvrestante) {
		this.periodoInvrestante = periodoInvrestante;
	}

	public double getInversionAnio() {
		return inversionAnio;
	}

	public void setInversionAnio(double inversionAnio) {
		this.inversionAnio = inversionAnio;
	}

	public long getTitulosGarantia() {
		return titulosGarantia;
	}

	public void setTitulosGarantia(long titulosGarantia) {
		this.titulosGarantia = titulosGarantia;
	}
	
	
}
