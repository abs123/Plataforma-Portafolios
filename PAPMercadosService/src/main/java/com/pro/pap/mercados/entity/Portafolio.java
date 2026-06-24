package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="Portafolio")
public class Portafolio {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Integer id;

	@Column(name = "cvePortafolio", nullable = false)
	private String cvePortafolio;

	@Column(name = "Portafolio", nullable = true)
	private String portafolio;

	@Column(name = "tipoPortafolio", nullable = true)
	private Integer tipoPortafolio;

	@Column(name = "cveCustodio", nullable = true)
	private String cveCustodio;

	@Column(name = "clienteCustodio", nullable = true)
	private String clienteCustodio;

	@Column(name = "CustodioID", nullable = true)
	private Integer custodioId;

	@Column(name = "valuadorID", nullable = true)
	private Short valuadorId;

	@Column(name = "idGrupoEnvio", nullable = true)
	private Short idGrupoEnvio;

	@Column(name = "serie", nullable = true)
	private String serie;
	
	@Column(name = "socioLiquidador", nullable = true)
	private String socioLiquidador;
	
	@Column(name = "clave_covaf", nullable = true)
	private String claveCovaf;
	
	@Column(name = "b_envio_sap", nullable = true)
	private Boolean bEnvioSap;

	@Column(name = "clave_sap", nullable = true)
	private String claveSap;
	
	@Column(name = "activo")
	private Boolean activo;

	@Transient
	private Date fecha;
	
	@Transient
	private String cuenta;
	
	@Transient
	private String chequera;
	

	@Transient
	private String beneficiario;
	
	@Transient
	private Integer tipoSaldo;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCvePortafolio() {
		return cvePortafolio;
	}

	public void setCvePortafolio(String cvePortafolio) {
		this.cvePortafolio = cvePortafolio;
	}

	public String getPortafolio() {
		return portafolio;
	}

	public void setPortafolio(String portafolio) {
		this.portafolio = portafolio;
	}

	public Integer getTipoPortafolio() {
		return tipoPortafolio;
	}

	public void setTipoPortafolio(Integer tipoPortafolio) {
		this.tipoPortafolio = tipoPortafolio;
	}

	public String getCveCustodio() {
		return cveCustodio;
	}

	public void setCveCustodio(String cveCustodio) {
		this.cveCustodio = cveCustodio;
	}

	public Integer getCustodioId() {
		return custodioId;
	}

	public void setCustodioId(Integer custodioId) {
		this.custodioId = custodioId;
	}

	public Short getValuadorId() {
		return valuadorId;
	}

	public void setValuadorId(Short valuadorId) {
		this.valuadorId = valuadorId;
	}

	public Short getIdGrupoEnvio() {
		return idGrupoEnvio;
	}

	public void setIdGrupoEnvio(Short idGrupoEnvio) {
		this.idGrupoEnvio = idGrupoEnvio;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getSocioLiquidador() {
		return socioLiquidador;
	}

	public void setSocioLiquidador(String socioLiquidador) {
		this.socioLiquidador = socioLiquidador;
	}

	public String getClaveCovaf() {
		return claveCovaf;
	}

	public void setClaveCovaf(String claveCovaf) {
		this.claveCovaf = claveCovaf;
	}

	public Boolean isbEnvioSap() {
		return bEnvioSap;
	}

	public void setbEnvioSap(Boolean bEnvioSap) {
		this.bEnvioSap = bEnvioSap;
	}

	public String getClaveSap() {
		return claveSap;
	}

	public void setClaveSap(String claveSap) {
		this.claveSap = claveSap;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Boolean getbEnvioSap() {
		return bEnvioSap;
	}

	public String getClienteCustodio() {
		return clienteCustodio;
	}

	public void setClienteCustodio(String clienteCustodio) {
		this.clienteCustodio = clienteCustodio;
	}

	public String getChequera() {
		return chequera;
	}

	public void setChequera(String chequera) {
		this.chequera = chequera;
	}

	public String getBeneficiario() {
		return beneficiario;
	}

	public void setBeneficiario(String beneficiario) {
		this.beneficiario = beneficiario;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Integer getTipoSaldo() {
		return tipoSaldo;
	}

	public void setTipoSaldo(Integer tipoSaldo) {
		this.tipoSaldo = tipoSaldo;
	}

}
