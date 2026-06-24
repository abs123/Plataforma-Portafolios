package com.pro.pap.mercados.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="corporativos_emisor")
public class CorporativosEmisor implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_corporativo_emisor", nullable = false)
	private Long idCorpEmisor;
	
	@Column(name = "emisora", nullable = false)
	private String emisora;
	
	@Column(name = "FANVIT", nullable = true)
	private String fanvit;
	
	@Column(name = "sector_consar", nullable = true)
	private String sectorConsar;
	
	@Column(name = "sector", nullable = true)
	private String sector;	

	@Column(name = "elaboración_BD", nullable = true)
	private Boolean elaboracionBD;
	
	@Column(name = "razones_financieras", nullable = true)
	private Boolean razonesFinancieras;
	
	@Column(name = "z_score", nullable = true)
	private Boolean zScore;
	
	@Column(name = "m_score", nullable = true)
	private Boolean mScore;
	
	@Column(name = "ultima_actualizacion", nullable = true)
	private String ultimaActualizacion;
	
	@Column(name = "elaboracion_documento", nullable = true)
	private Boolean elaboracionDoc;
	
	@Column(name = "posicion_cartera", nullable = true)
	private Double posicionCartera;
	
	@Column(name = "porcentaje", nullable = true)
	private Double porcentaje;
	
	@Column(name = "recomendacion_riesgo", nullable = true)
	private String recomendacionRiesgo;
	
	@Column(name = "razones_rentabilidad", nullable = true)
	private String razonesRentabilidad;
	
	@Column(name = "des_m_score", nullable = true)
	private String desMScore;
	
	@Column(name = "DSCR", nullable = true)
	private String dscr;
	
	@Column(name = "dscr_z_score", nullable = true)
	private String dscrZScore;
	
	@Column(name = "gobierno_corp", nullable = true)
	private String gobiernoCorp;
	
	@Column(name = "premio_vs_fundamental", nullable = true)
	private String premiovsFundamental;
	
	@Column(name = "garantia", nullable = true)
	private String garantia;
	
	@Column(name = "fanvit_sector", nullable = true)
	private String fanvitSector;
	
	@Column(name = "fanvit_sharpe_ratio", nullable = true)
	private String fanvitSharpeRatio;
	
	@Column(name = "ruta", nullable = true)
	private String ruta;
	
	@Column(name = "inversionista_nombre", nullable = true)
	private String inversionistaNombre;
	
	@Column(name = "inversionista_numero", nullable = true)
	private String inversionistaNumero;
	
	@Column(name = "inversionista_correo", nullable = true)
	private String inversionistaCorreo;
	
	public CorporativosEmisor() {
		super();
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

	public Boolean getElaboracionBD() {
		return elaboracionBD;
	}

	public void setElaboracionBD(Boolean elaboracionBD) {
		this.elaboracionBD = elaboracionBD;
	}

	public Boolean getRazonesFinancieras() {
		return razonesFinancieras;
	}

	public void setRazonesFinancieras(Boolean razonesFinancieras) {
		this.razonesFinancieras = razonesFinancieras;
	}

	public Boolean getzScore() {
		return zScore;
	}

	public void setzScore(Boolean zScore) {
		this.zScore = zScore;
	}

	public Boolean getmScore() {
		return mScore;
	}

	public void setmScore(Boolean mScore) {
		this.mScore = mScore;
	}
	
	public String getUltimaActualizacion() {
		return ultimaActualizacion;
	}

	public void setUltimaActualizacion(String ultimaActualizacion) {
		this.ultimaActualizacion = ultimaActualizacion;
	}

	public Boolean getElaboracionDoc() {
		return elaboracionDoc;
	}

	public void setElaboracionDoc(Boolean elaboracionDoc) {
		this.elaboracionDoc = elaboracionDoc;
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

	public Long getIdCorpEmisor() {
		return idCorpEmisor;
	}	
}
