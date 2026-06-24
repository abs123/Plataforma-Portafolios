package com.pro.pap.mercados.entity;
/**
 * The persistent class for the log database table.
 * 
 */

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="INSTRUMENTO_PLEDGE")
public class InstrumentoPledge {
	private static final long serialVersionUID = 1L;
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "ID_I_P")
	private Integer idInstrumento;
	
	@Column(name = "TipoValor")
	private String tipoValor;

	@Column(name = "Emisora")
	private String emisora;
	
	@Column(name = "Serie")
	private String serie;	
	

	@Column(name = "finPeriodoInversion")
	private Date fechaPeriodoInversion;

	
	@Column(name = "fecha_vencimiento")
	private Date fechaVen;
	
	
	
	
	@Column(name = "montoComp")
	private int montoComp;
	
	@Column(name = "montoInicial")
	private int montoInicial;
	
	@Column(name = "suscripciones")
	private int suscripcion;
	
	private int total;

	public Integer getIdInstrumento() {
		return idInstrumento;
	}

	public void setIdInstrumento(Integer idInstrumento) {
		this.idInstrumento = idInstrumento;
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

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public Date getFechaPeriodoInversion() {
		return fechaPeriodoInversion;
	}

	public void setFechaPeriodoInversion(Date fechaPeriodoInversion) {
		this.fechaPeriodoInversion = fechaPeriodoInversion;
	}

	public Date getFechaVen() {
		return fechaVen;
	}

	public void setFechaVen(Date fechaVen) {
		this.fechaVen = fechaVen;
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




	
}
