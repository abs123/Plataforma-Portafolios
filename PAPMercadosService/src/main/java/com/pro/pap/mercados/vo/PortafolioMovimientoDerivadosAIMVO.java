package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

public class PortafolioMovimientoDerivadosAIMVO implements Serializable  {

	private static final long serialVersionUID = 1L;
	
	private Long id;
	
	private Long idCrims;
	
	private Short identificadorModulo;
	
	private String tipoDeSociedad;
	
	private String cvePizarraFondo;
	
	private String tipoValor;
	
	private String emisora;
	
	private String serie;
	
	private String operacion;
	
	private String cveSocioCamaraCompensacion;
	
	private Double titulos;
	
	private Double montoMovimiento;
	
	private String moneda;
	
	private String modalidadTipoCambioComision;
	
	private Double tipoCambio;
	
	private String tipoLiquidacion;
	
	private String pais;
	
	private Date fechaOperacion;
	
	private Date fechaLiquidacion;
	
	private String numeroDeContrato;
	
	private String tipoMovimientosCtasMargen;
	
	private String status;
	
	private String urlCartaConfirmacion;
	
	private Double tasa;
	
	private Integer diasBase;
	
	private Double capitalBase;
	
	private String cvePizarraSociedad;
	
	private String contraparte;
	
	private Double interes;
	
	private Boolean chk;
	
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "PortafolioMovimientoDerivadosAIMVO [id=" + id + ", idCrims=" + idCrims + ", identificadorModulo="
				+ identificadorModulo + ", tipoDeSociedad=" + tipoDeSociedad + ", cvePizarraFondo=" + cvePizarraFondo
				+ ", tipoValor=" + tipoValor + ", emisora=" + emisora + ", serie=" + serie + ", operacion=" + operacion
				+ ", cveSocioCamaraCompensacion=" + cveSocioCamaraCompensacion + ", titulos=" + titulos
				+ ", montoMovimiento=" + montoMovimiento + ", moneda=" + moneda + ", modalidadTipoCambioComision="
				+ modalidadTipoCambioComision + ", tipoCambio=" + tipoCambio + ", tipoLiquidacion=" + tipoLiquidacion
				+ ", pais=" + pais + ", fechaOperacion=" + fechaOperacion + ", fechaLiquidacion=" + fechaLiquidacion
				+ ", numeroDeContrato=" + numeroDeContrato + ", tipoMovimientosCtasMargen=" + tipoMovimientosCtasMargen
				+ ", status=" + status + ", urlCartaConfirmacion=" + urlCartaConfirmacion + ", tasa=" + tasa
				+ ", diasBase=" + diasBase + ", capitalBase=" + capitalBase + ", cvePizarraSociedad="
				+ cvePizarraSociedad + ", contraparte=" + contraparte + ", interes=" + interes + ", chk=" + chk
				+ ", linea=" + linea + "]";
	}

	
}
