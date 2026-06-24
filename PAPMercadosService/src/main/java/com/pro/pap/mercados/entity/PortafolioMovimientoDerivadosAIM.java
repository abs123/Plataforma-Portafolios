package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="PortafolioMovimientoDerivadosAIM")
public class PortafolioMovimientoDerivadosAIM implements Serializable, Comparable<PortafolioMovimientoDerivadosAIM> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id")
	private Long id;

	@Column(name = "IdCRIMS", nullable = false)
	private Long idCrims;

	@Column(name = "IdentificadorModulo", nullable = false)
	private Short identificadorModulo;

	@Column(name = "TipoDeSociedad", nullable = false)
	private String tipoDeSociedad;

	@Column(name = "CvePizarraFondo", nullable = false)
	private String cvePizarraFondo;

	@Column(name = "TipoValor", nullable = false)
	private String tipoValor;

	@Column(name = "Emisora", nullable = false)
	private String emisora;

	@Column(name = "Serie", nullable = true)
	private String serie;

	@Column(name = "Operacion", nullable = false)
	private String operacion;

	@Column(name = "CveSocioCamaraCompensacion", nullable = true)
	private String cveSocioCamaraCompensacion;

	@Column(name = "Titulos", nullable = false)
	private Double titulos;

	@Column(name = "MontoMovimiento", nullable = false)
	private Double montoMovimiento;

	@Column(name = "Moneda", nullable = false)
	private String moneda;

	@Column(name = "ModalidadTipoCambioComision", nullable = true)
	private String modalidadTipoCambioComision;

	@Column(name = "TipoCambio", nullable = true)
	private Double tipoCambio;

	@Column(name = "TipoLiquidacion", nullable = true)
	private String tipoLiquidacion;

	@Column(name = "Pais", nullable = true)
	private String pais;

	@Column(name = "FechaOperacion", nullable = true)
	@Temporal(TemporalType.DATE)
	private Date fechaOperacion;

	@Column(name = "FechaLiquidacion", nullable = true)
	private Date fechaLiquidacion;

	@Column(name = "NumeroDeContrato", nullable = true)
	private String numeroDeContrato;

	@Column(name = "TipoMovimientosCtasMargen", nullable = true)
	private String tipoMovimientosCtasMargen;

	@Column(name = "status", nullable = true)
	private String status;

	@Column(name = "URLCartaConfirmacion", nullable = true)
	private String urlCartaConfirmacion;

	@Column(name = "Tasa", nullable = true)
	private Double tasa;

	@Column(name = "DiasBase", nullable = true)
	private Integer diasBase;

	@Column(name = "CapitalBase", nullable = true)
	private Double capitalBase;

	@Column(name = "CvePizarraSociedad", nullable = true)
	private String cvePizarraSociedad;

	@Column(name = "Contraparte", nullable = true)
	private String contraparte;

	@Column(name = "Interes", nullable = true)
	private Double interes;

	@Column(name = "chk", nullable = true)
	private Boolean chk;

	@Column(name = "linea", nullable = true)
	private String linea;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdCrims() {
		return idCrims;
	}

	public void setIdCrims(Long idCrims) {
		this.idCrims = idCrims;
	}

	public Short getIdentificadorModulo() {
		return identificadorModulo;
	}

	public void setIdentificadorModulo(Short identificadorModulo) {
		this.identificadorModulo = identificadorModulo;
	}

	public String getTipoDeSociedad() {
		return tipoDeSociedad;
	}

	public void setTipoDeSociedad(String tipoDeSociedad) {
		this.tipoDeSociedad = tipoDeSociedad;
	}

	public String getCvePizarraFondo() {
		return cvePizarraFondo;
	}

	public void setCvePizarraFondo(String cvePizarraFondo) {
		this.cvePizarraFondo = cvePizarraFondo;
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

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public String getCveSocioCamaraCompensacion() {
		return cveSocioCamaraCompensacion;
	}

	public void setCveSocioCamaraCompensacion(String cveSocioCamaraCompensacion) {
		this.cveSocioCamaraCompensacion = cveSocioCamaraCompensacion;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public Double getMontoMovimiento() {
		return montoMovimiento;
	}

	public void setMontoMovimiento(Double montoMovimiento) {
		this.montoMovimiento = montoMovimiento;
	}

	public String getMoneda() {
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public String getModalidadTipoCambioComision() {
		return modalidadTipoCambioComision;
	}

	public void setModalidadTipoCambioComision(String modalidadTipoCambioComision) {
		this.modalidadTipoCambioComision = modalidadTipoCambioComision;
	}

	public Double getTipoCambio() {
		return tipoCambio;
	}

	public void setTipoCambio(Double tipoCambio) {
		this.tipoCambio = tipoCambio;
	}

	public String getTipoLiquidacion() {
		return tipoLiquidacion;
	}

	public void setTipoLiquidacion(String tipoLiquidacion) {
		this.tipoLiquidacion = tipoLiquidacion;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	public String getNumeroDeContrato() {
		return numeroDeContrato;
	}

	public void setNumeroDeContrato(String numeroDeContrato) {
		this.numeroDeContrato = numeroDeContrato;
	}

	public String getTipoMovimientosCtasMargen() {
		return tipoMovimientosCtasMargen;
	}

	public void setTipoMovimientosCtasMargen(String tipoMovimientosCtasMargen) {
		this.tipoMovimientosCtasMargen = tipoMovimientosCtasMargen;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUrlCartaConfirmacion() {
		return urlCartaConfirmacion;
	}

	public void setUrlCartaConfirmacion(String urlCartaConfirmacion) {
		this.urlCartaConfirmacion = urlCartaConfirmacion;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Integer getDiasBase() {
		return diasBase;
	}

	public void setDiasBase(Integer diasBase) {
		this.diasBase = diasBase;
	}

	public Double getCapitalBase() {
		return capitalBase;
	}

	public void setCapitalBase(Double capitalBase) {
		this.capitalBase = capitalBase;
	}

	public String getCvePizarraSociedad() {
		return cvePizarraSociedad;
	}

	public void setCvePizarraSociedad(String cvePizarraSociedad) {
		this.cvePizarraSociedad = cvePizarraSociedad;
	}

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Boolean getChk() {
		return chk;
	}

	public void setChk(Boolean chk) {
		this.chk = chk;
	}

	public String getLinea() {
		return linea;
	}

	public void setLinea(String linea) {
		this.linea = linea;
	}

	@Override
	public String toString() {
		return "[" + cvePizarraFondo + "-" + tipoValor + "-" + emisora + "-" + serie + "-" + titulos + "-" + moneda + "-" + montoMovimiento + tasa + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((cvePizarraFondo == null) ? 0 : cvePizarraFondo.hashCode());
		result = prime * result + ((emisora == null) ? 0 : emisora.hashCode());
		result = prime * result + ((serie == null) ? 0 : serie.hashCode());
		result = prime * result + ((tipoValor == null) ? 0 : tipoValor.hashCode());
		result = prime * result + ((titulos == null) ? 0 : titulos.hashCode());
		result = prime * result + ((moneda == null) ? 0 : moneda.hashCode());
		result = prime * result + ((montoMovimiento == null) ? 0 : montoMovimiento.hashCode());
		result = prime * result + ((tasa == null) ? 0 : tasa.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PortafolioMovimientoDerivadosAIM other = (PortafolioMovimientoDerivadosAIM) obj;
		if (cvePizarraFondo == null) {
			if (other.cvePizarraFondo != null)
				return false;
		} else if (!cvePizarraFondo.equals(other.cvePizarraFondo))
			return false;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		if (tipoValor == null) {
			if (other.tipoValor != null)
				return false;
		} else if (!tipoValor.equals(other.tipoValor))
			return false;
		if (titulos == null) {
			if (other.titulos != null)
				return false;
		} else if (!titulos.equals(other.titulos))
			return false;
		if (moneda == null) {
			if (other.moneda != null)
				return false;
		} else if (!moneda.equals(other.moneda))
			return false;
		if (montoMovimiento == null) {
			if (other.montoMovimiento != null)
				return false;
		} else if (!montoMovimiento.equals(other.montoMovimiento))
			return false;
		if (tasa == null) {
			if (other.tasa != null)
				return false;
		} else if (!tasa.equals(other.tasa))
			return false;
		
		return true;
	}
	
	@Override
	public int compareTo(PortafolioMovimientoDerivadosAIM paramT) {
		return this.toString().compareTo(paramT.toString());
	}
	
}
