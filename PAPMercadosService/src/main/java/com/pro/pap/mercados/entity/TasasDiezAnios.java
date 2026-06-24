package com.pro.pap.mercados.entity;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="TasasDiezAnios")
public class TasasDiezAnios {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Integer id;

	@Column(name = "Tasas", nullable = false)
	private String Tasas;
	
	@Column(name = "Ticker", nullable = false)
	private String Ticker;

	@Column(name = "UltimaTasa", nullable = false)
	private BigDecimal UltimaTasa;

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
	
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTasas() {
		return Tasas;
	}

	public void setTasas(String tasas) {
		Tasas = tasas;
	}

	public String getTicker() {
		return Ticker;
	}

	public void setTicker(String ticker) {
		Ticker = ticker;
	}

	public BigDecimal getUltimaTasa() {
		return UltimaTasa;
	}

	public void setUltimaTasa(BigDecimal ultimaTasa) {
		UltimaTasa = ultimaTasa;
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

	@Override
	public String toString() {
		return "TasasDiezAnios [id=" + id + ", Tasas=" + Tasas + ", Ticker=" + Ticker + ", UltimaTasa=" + UltimaTasa
				+ ", VolatilidadAnualizada=" + VolatilidadAnualizada + ", Momentum=" + Momentum + ", ScSv=" + ScSv
				+ ", MACD=" + MACD + ", Diff=" + Diff + ", BandaBollingerA=" + BandaBollingerA + ", BandaBollingerB="
				+ BandaBollingerB + "]";
	}

	
	
}
