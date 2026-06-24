package com.pro.calculadoras.vo;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class InstrumentosVO {



	private static final long serialVersionUID = 1L;
  
	private String tipoValor;
	 
	private String emisora;
	 
	private String serie; 
	
	private int montoComp;
	
	private int montoInicial;
	
	private int suscripcion;
	
	private Date fechaPeriodoInversion;
	
	private Date fechaVenc; 
	
	public Date getFechaVenc() {
		return fechaVenc;
	}

	public void setFechaVenc(Date fechaVenc) {
		this.fechaVenc = fechaVenc;
	}

	private int total;
	private int idInstrumento;
	
	
	private List<PledgeDetailVO> detailInstr;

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

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public List<PledgeDetailVO> getDetailInstr() {
		return detailInstr;
	}

	public void setDetailInstr(List<PledgeDetailVO> detailInstr) {
		this.detailInstr = detailInstr;
	}

	public int getIdInstrumento() {
		return idInstrumento;
	}

	public void setIdInstrumento(int idInstrumento) {
		this.idInstrumento = idInstrumento;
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

	public Date getFechaPeriodoInversion() {
		return fechaPeriodoInversion;
	}

	public void setFechaPeriodoInversion(Date fechaPeriodoInversion) {
		this.fechaPeriodoInversion = fechaPeriodoInversion;
	}

	
}
