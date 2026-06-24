package com.pro.pap.mercados.vo;

import java.io.Serializable;

public class CorporativosEmisorVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long idCorpEmisor;
	private String emisora;
	private String fanvit;
	private String sectorConsar;
	private String sector;	
	private String elaboracionBDStr;
	private String razonesFinancierasStr;
	private String zScoreStr;
	private String mScoreStr;
	private String elaboracionDocStr;	
	private String ultimaActualizacion;
	private Double posicionCartera;
	private Double porcentaje;
	
	private String recomendacionRiesgo;
	private String razonesRentabilidad;
	private String desMScore;
	private String dscr;
	private String dscrZScore;
	private String gobiernoCorp;
	private String premiovsFundamental;
	private String garantia;
	private String fanvitSector;
	private String fanvitSharpeRatio;
	private String ruta;
	private String inversionistaNombre;
	private String inversionistaNumero;
	private String inversionistaCorreo;
	
	public CorporativosEmisorVO() {
		super();
	}

	public Long getIdCorpEmisor() {
		return idCorpEmisor;
	}

	public void setIdCorpEmisor(Long idCorpEmisor) {
		this.idCorpEmisor = idCorpEmisor;
	}

	public String getEmisora() {
		return emisora;
	}

	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}

	public String getFanvit() {
		return fanvit;
	}

	public void setFanvit(String fanvit) {
		this.fanvit = fanvit;
	}

	public String getSectorConsar() {
		return sectorConsar;
	}

	public void setSectorConsar(String sectorConsar) {
		this.sectorConsar = sectorConsar;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String geUltimaActualizacion() {
		return ultimaActualizacion;
	}

	public void setUltimaActualizacion(String trimestre) {
		this.ultimaActualizacion = trimestre;
	}

	public String getElaboracionBDStr() {
		return elaboracionBDStr;
	}

	public void setElaboracionBDStr(String elaboracionBDStr) {
		this.elaboracionBDStr = elaboracionBDStr;
	}

	public String getRazonesFinancierasStr() {
		return razonesFinancierasStr;
	}

	public void setRazonesFinancierasStr(String razonesFinancierasStr) {
		this.razonesFinancierasStr = razonesFinancierasStr;
	}

	public String getzScoreStr() {
		return zScoreStr;
	}

	public void setzScoreStr(String zScoreStr) {
		this.zScoreStr = zScoreStr;
	}

	public String getmScoreStr() {
		return mScoreStr;
	}

	public void setmScoreStr(String mScoreStr) {
		this.mScoreStr = mScoreStr;
	}	

	public String getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	public String getElaboracionDocStr() {
		return elaboracionDocStr;
	}

	public void setElaboracionDocStr(String elaboracionDocStr) {
		this.elaboracionDocStr = elaboracionDocStr;
	}

	public Double getPosicionCartera() {
		return posicionCartera;
	}

	public void setPosicionCartera(Double posicionCartera) {
		this.posicionCartera = posicionCartera;
	}

	public Double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public String getRecomendacionRiesgo() {
		return recomendacionRiesgo;
	}

	public void setRecomendacionRiesgo(String recomendacionRiesgo) {
		this.recomendacionRiesgo = recomendacionRiesgo;
	}

	public String getRazonesRentabilidad() {
		return razonesRentabilidad;
	}

	public void setRazonesRentabilidad(String razonesRentabilidad) {
		this.razonesRentabilidad = razonesRentabilidad;
	}

	public String getDesMScore() {
		return desMScore;
	}

	public void setDesMScore(String desMScore) {
		this.desMScore = desMScore;
	}

	public String getDscr() {
		return dscr;
	}

	public void setDscr(String dscr) {
		this.dscr = dscr;
	}

	public String getDscrZScore() {
		return dscrZScore;
	}

	public void setDscrZScore(String dscrZScore) {
		this.dscrZScore = dscrZScore;
	}

	public String getGobiernoCorp() {
		return gobiernoCorp;
	}

	public void setGobiernoCorp(String gobiernoCorp) {
		this.gobiernoCorp = gobiernoCorp;
	}

	public String getPremiovsFundamental() {
		return premiovsFundamental;
	}

	public void setPremiovsFundamental(String premiovsFundamental) {
		this.premiovsFundamental = premiovsFundamental;
	}

	public String getGarantia() {
		return garantia;
	}

	public void setGarantia(String garantia) {
		this.garantia = garantia;
	}

	public String getFanvitSector() {
		return fanvitSector;
	}

	public void setFanvitSector(String fanvitSector) {
		this.fanvitSector = fanvitSector;
	}

	public String getFanvitSharpeRatio() {
		return fanvitSharpeRatio;
	}

	public void setFanvitSharpeRatio(String fanvitSharpeRatio) {
		this.fanvitSharpeRatio = fanvitSharpeRatio;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	public String getInversionistaNombre() {
		return inversionistaNombre;
	}

	public void setInversionistaNombre(String inversionistaNombre) {
		this.inversionistaNombre = inversionistaNombre;
	}

	public String getInversionistaNumero() {
		return inversionistaNumero;
	}

	public void setInversionistaNumero(String inversionistaNumero) {
		this.inversionistaNumero = inversionistaNumero;
	}

	public String getInversionistaCorreo() {
		return inversionistaCorreo;
	}

	public void setInversionistaCorreo(String inversionistaCorreo) {
		this.inversionistaCorreo = inversionistaCorreo;
	}
}
