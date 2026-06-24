package com.pro.pap.mercados.entity;

import java.util.Date;

public class InstrumentoPledgeDetail {
	private String tipoValor;
	private String emisora;
	private String serie; 
	private Date fechaPeriodoInversion;
	
	
	private String tipoValor2;
	private String emisora2;
	private String serie2; 
	private int qry;		
	private Date fechaVenc; 		
	private int montoComp;	
	private int montoInicial;	
	private int suscripcion;	
	private int montoIniSuscrip;//calcular	
	private int compResta;//calcular 	
	private double periodoInvrestante;//calcular	
	private double inversionAnio; //calcular	
	private long titulosGarantia;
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
	public Date getFechaPeriodoInversion() {
		return fechaPeriodoInversion;
	}
	public void setFechaPeriodoInversion(Date fechaPeriodoInversion) {
		this.fechaPeriodoInversion = fechaPeriodoInversion;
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
	public Date getFechaVenc() {
		return fechaVenc;
	}
	public void setFechaVenc(Date fechaVenc) {
		this.fechaVenc = fechaVenc;
	}
	public int getMontoComp() {
		return montoComp;
	}
	public void setMontoComp(int montoComp) {
		this.montoComp = montoComp;
	}
	public int getMontoInicial() {
		return montoInicial;
	}
	public void setMontoInicial(int montoInicial) {
		this.montoInicial = montoInicial;
	}
	public int getSuscripcion() {
		return suscripcion;
	}
	public void setSuscripcion(int suscripcion) {
		this.suscripcion = suscripcion;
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
