package com.pro.pap.mercados.entity;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TipoDeCambio")
public class TipoDeCambio {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Integer id;

	@Column(name = "TipoCambio", nullable = false)
	private String TipoCambio;
	
	@Column(name = "Ticker", nullable = false)
	private String Ticker;

	@Column(name = "UltimoPrecio", nullable = false)
	private BigDecimal UltimoPrecio;

	@Column(name = "VolatilidadAnualizada", nullable = false)
	private Integer VolatilidadAnualizada;
	
	@Column(name = "Momentum", nullable = false)
	private BigDecimal Momentum;

	@Column(name = "ScSv", nullable = false)
	private String ScSv;

	@Column(name = "MACD", nullable = false)
	private BigDecimal MACD;

	@Column(name = "Diff", nullable = false)
	private String Diff;

	@Column(name = "BandaBollingerA", nullable = false)
	private BigDecimal BandaBollingerA;

	@Column(name = "BandaBollingerB", nullable = false)
	private BigDecimal BandaBollingerB;
	
	@Column(name = "DMI", nullable = false)
	private BigDecimal DMI;
	
	@Column(name = "Dmiff", nullable = false)
	private String Dmiff;
	
	@Column(name = "FechaOperacion", nullable = false)
	private Date FechaOperacion;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTipoCambio() {
		return TipoCambio;
	}

	public void setTipoCambio(String tipoCambio) {
		TipoCambio = tipoCambio;
	}

	public String getTicker() {
		return Ticker;
	}

	public void setTicker(String ticker) {
		Ticker = ticker;
	}

	public BigDecimal getUltimoPrecio() {
		return UltimoPrecio;
	}

	public void setUltimoPrecio(BigDecimal ultimoPrecio) {
		UltimoPrecio = ultimoPrecio;
	}

	public Integer getVolatilidadAnualizada() {
		return VolatilidadAnualizada;
	}

	public void setVolatilidadAnualizada(Integer volatilidadAnualizada) {
		VolatilidadAnualizada = volatilidadAnualizada;
	}

	public BigDecimal getMomentum() {
		return Momentum;
	}

	public void setMomentum(BigDecimal momentum) {
		Momentum = momentum;
	}

	public String getScSv() {
		return ScSv;
	}

	public void setScSv(String scSv) {
		ScSv = scSv;
	}

	public BigDecimal getMACD() {
		return MACD;
	}

	public void setMACD(BigDecimal mACD) {
		MACD = mACD;
	}

	public String getDiff() {
		return Diff;
	}

	public void setDiff(String diff) {
		Diff = diff;
	}

	public BigDecimal getBandaBollingerA() {
		return BandaBollingerA;
	}

	public void setBandaBollingerA(BigDecimal bandaBollingerA) {
		BandaBollingerA = bandaBollingerA;
	}

	public BigDecimal getBandaBollingerB() {
		return BandaBollingerB;
	}

	public void setBandaBollingerB(BigDecimal bandaBollingerB) {
		BandaBollingerB = bandaBollingerB;
	}

	public BigDecimal getDMI() {
		return DMI;
	}

	public void setDMI(BigDecimal dMI) {
		DMI = dMI;
	}

	public String getDmiff() {
		return Dmiff;
	}

	public void setDmiff(String dmiff) {
		Dmiff = dmiff;
	}

	public Date getFechaOperacion() {
		return FechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		FechaOperacion = fechaOperacion;
	}
	
	
}
