package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PortafolioContrapartes")
public class PortafolioContrapartes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "NombreContraparte", nullable = true)
	private String nombreContraparte;

	@Column(name = "IDCRIMS", nullable = true)
	private String idCrims;

	@Column(name = "IDCustodio", nullable = true)
	private String idCustodio;

	@Column(name = "NumeroContrato", nullable = true)
	private String numeroContrato;

	@Column(name = "ContratoIndeval", nullable = true)
	private String contratoIndeval;

	@Column(name = "cvePortafolio", nullable = true)
	private String cvePortafolio;

	@Column(name = "email", nullable = true)
	private String email;

	@Column(name = "cveCovaf", nullable = true)
	private String cveCovaf;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreContraparte() {
		return nombreContraparte;
	}

	public void setNombreContraparte(String nombreContraparte) {
		this.nombreContraparte = nombreContraparte;
	}

	public String getIdCrims() {
		return idCrims;
	}

	public void setIdCrims(String idCrims) {
		this.idCrims = idCrims;
	}

	public String getIdCustodio() {
		return idCustodio;
	}

	public void setIdCustodio(String idCustodio) {
		this.idCustodio = idCustodio;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getContratoIndeval() {
		return contratoIndeval;
	}

	public void setContratoIndeval(String contratoIndeval) {
		this.contratoIndeval = contratoIndeval;
	}

	public String getCvePortafolio() {
		return cvePortafolio;
	}

	public void setCvePortafolio(String cvePortafolio) {
		this.cvePortafolio = cvePortafolio;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCveCovaf() {
		return cveCovaf;
	}

	public void setCveCovaf(String cveCovaf) {
		this.cveCovaf = cveCovaf;
	}

}
