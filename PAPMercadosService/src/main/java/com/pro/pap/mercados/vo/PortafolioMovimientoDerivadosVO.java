package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

public class PortafolioMovimientoDerivadosVO implements Serializable  {

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private Long idCRIMS;
	
	private Short identificadorModulo;
	
	private String tipoSociedad;
	
	private String cvePizarraFondo;
	
	private String emisora;
	
	private String serie;
	
	private String tipoValor;
	
	private String tipoPosicion;
	
	private String tipoTransaccion;
	
	private String tipoInversion;
	
	private Double contratos;
	
	private Double nocional;
	
	private String monedaNocional;
	
	private Double nominal;
	
	private String monedaNominal;
	
	private Double tipoCambioNominal;
	
	private Double precioPactado;
	
	private Double tasaPactada;
	
	private Double gananciaPerdidaCierre;
	
	private Date fechaOperacion;
	
	private Date fechaLiqCierre;
	
	private Double comision;
	
	private Double impuestoComision;
	
	private String monedaComision;
	
	private String modalidadTipoCambioComision;
	
	private Double tipoCambioComision;
	
	private Date fechaLiquidacionComision;
	
	private String intermediario;
	
	private String paisDondeSeAdquirioInstrumento;
	
	private String objetivoAlRealizarDerivado;
	
	private String tendenciaDelMercado;
	
	private String tipoEntrega;
	
	private Date hora;
	
	private String numeroDeContrato;
	
	private String subyacente;
	
	private String identificadorFinCadena;
	
	private String monedaResultadoPorCierre;
	
	private String modalidadTipoCambioResultadoPorCierre;

	private String status;
	
	private String usuario;
	
	private String urlCartaConfirmacion;
	
	private Double tipoCambioResultadoPorCierre;
	
	private Boolean chk;
	
	private String contraparte;
	
	private Integer consecutivo;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdCRIMS() {
		return idCRIMS;
	}

	public void setIdCRIMS(Long idCRIMS) {
		this.idCRIMS = idCRIMS;
	}

	public Short getIdentificadorModulo() {
		return identificadorModulo;
	}

	public void setIdentificadorModulo(Short identificadorModulo) {
		this.identificadorModulo = identificadorModulo;
	}

	public String getTipoSociedad() {
		return tipoSociedad;
	}

	public void setTipoSociedad(String tipoSociedad) {
		this.tipoSociedad = tipoSociedad;
	}

	public String getCvePizarraFondo() {
		return cvePizarraFondo;
	}

	public void setCvePizarraFondo(String cvePizarraFondo) {
		this.cvePizarraFondo = cvePizarraFondo;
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

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public String getTipoPosicion() {
		return tipoPosicion;
	}

	public void setTipoPosicion(String tipoPosicion) {
		this.tipoPosicion = tipoPosicion;
	}

	public String getTipoTransaccion() {
		return tipoTransaccion;
	}

	public void setTipoTransaccion(String tipoTransaccion) {
		this.tipoTransaccion = tipoTransaccion;
	}

	public String getTipoInversion() {
		return tipoInversion;
	}

	public void setTipoInversion(String tipoInversion) {
		this.tipoInversion = tipoInversion;
	}

	public Double getContratos() {
		return contratos;
	}

	public void setContratos(Double contratos) {
		this.contratos = contratos;
	}

	public Double getNocional() {
		return nocional;
	}

	public void setNocional(Double nocional) {
		this.nocional = nocional;
	}

	public String getMonedaNocional() {
		return monedaNocional;
	}

	public void setMonedaNocional(String monedaNocional) {
		this.monedaNocional = monedaNocional;
	}

	public Double getNominal() {
		return nominal;
	}

	public void setNominal(Double nominal) {
		this.nominal = nominal;
	}

	public String getMonedaNominal() {
		return monedaNominal;
	}

	public void setMonedaNominal(String monedaNominal) {
		this.monedaNominal = monedaNominal;
	}

	public Double getTipoCambioNominal() {
		return tipoCambioNominal;
	}

	public void setTipoCambioNominal(Double tipoCambioNominal) {
		this.tipoCambioNominal = tipoCambioNominal;
	}

	public Double getPrecioPactado() {
		return precioPactado;
	}

	public void setPrecioPactado(Double precioPactado) {
		this.precioPactado = precioPactado;
	}

	public Double getTasaPactada() {
		return tasaPactada;
	}

	public void setTasaPactada(Double tasaPactada) {
		this.tasaPactada = tasaPactada;
	}

	public Double getGananciaPerdidaCierre() {
		return gananciaPerdidaCierre;
	}

	public void setGananciaPerdidaCierre(Double gananciaPerdidaCierre) {
		this.gananciaPerdidaCierre = gananciaPerdidaCierre;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public Date getFechaLiqCierre() {
		return fechaLiqCierre;
	}

	public void setFechaLiqCierre(Date fechaLiqCierre) {
		this.fechaLiqCierre = fechaLiqCierre;
	}

	public Double getComision() {
		return comision;
	}

	public void setComision(Double comision) {
		this.comision = comision;
	}

	public Double getImpuestoComision() {
		return impuestoComision;
	}

	public void setImpuestoComision(Double impuestoComision) {
		this.impuestoComision = impuestoComision;
	}

	public String getMonedaComision() {
		return monedaComision;
	}

	public void setMonedaComision(String monedaComision) {
		this.monedaComision = monedaComision;
	}

	public String getModalidadTipoCambioComision() {
		return modalidadTipoCambioComision;
	}

	public void setModalidadTipoCambioComision(String modalidadTipoCambioComision) {
		this.modalidadTipoCambioComision = modalidadTipoCambioComision;
	}

	public Double getTipoCambioComision() {
		return tipoCambioComision;
	}

	public void setTipoCambioComision(Double tipoCambioComision) {
		this.tipoCambioComision = tipoCambioComision;
	}

	public Date getFechaLiquidacionComision() {
		return fechaLiquidacionComision;
	}

	public void setFechaLiquidacionComision(Date fechaLiquidacionComision) {
		this.fechaLiquidacionComision = fechaLiquidacionComision;
	}

	public String getIntermediario() {
		return intermediario;
	}

	public void setIntermediario(String intermediario) {
		this.intermediario = intermediario;
	}

	public String getPaisDondeSeAdquirioInstrumento() {
		return paisDondeSeAdquirioInstrumento;
	}

	public void setPaisDondeSeAdquirioInstrumento(String paisDondeSeAdquirioInstrumento) {
		this.paisDondeSeAdquirioInstrumento = paisDondeSeAdquirioInstrumento;
	}

	public String getObjetivoAlRealizarDerivado() {
		return objetivoAlRealizarDerivado;
	}

	public void setObjetivoAlRealizarDerivado(String objetivoAlRealizarDerivado) {
		this.objetivoAlRealizarDerivado = objetivoAlRealizarDerivado;
	}

	public String getTendenciaDelMercado() {
		return tendenciaDelMercado;
	}

	public void setTendenciaDelMercado(String tendenciaDelMercado) {
		this.tendenciaDelMercado = tendenciaDelMercado;
	}

	public String getTipoEntrega() {
		return tipoEntrega;
	}

	public void setTipoEntrega(String tipoEntrega) {
		this.tipoEntrega = tipoEntrega;
	}

	public Date getHora() {
		return hora;
	}

	public void setHora(Date hora) {
		this.hora = hora;
	}

	public String getNumeroDeContrato() {
		return numeroDeContrato;
	}

	public void setNumeroDeContrato(String numeroDeContrato) {
		this.numeroDeContrato = numeroDeContrato;
	}

	public String getSubyacente() {
		return subyacente;
	}

	public void setSubyacente(String subyacente) {
		this.subyacente = subyacente;
	}

	public String getIdentificadorFinCadena() {
		return identificadorFinCadena;
	}

	public void setIdentificadorFinCadena(String identificadorFinCadena) {
		this.identificadorFinCadena = identificadorFinCadena;
	}

	public String getMonedaResultadoPorCierre() {
		return monedaResultadoPorCierre;
	}

	public void setMonedaResultadoPorCierre(String monedaResultadoPorCierre) {
		this.monedaResultadoPorCierre = monedaResultadoPorCierre;
	}

	public String getModalidadTipoCambioResultadoPorCierre() {
		return modalidadTipoCambioResultadoPorCierre;
	}

	public void setModalidadTipoCambioResultadoPorCierre(String modalidadTipoCambioResultadoPorCierre) {
		this.modalidadTipoCambioResultadoPorCierre = modalidadTipoCambioResultadoPorCierre;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getUrlCartaConfirmacion() {
		return urlCartaConfirmacion;
	}

	public void setUrlCartaConfirmacion(String urlCartaConfirmacion) {
		this.urlCartaConfirmacion = urlCartaConfirmacion;
	}

	public Double getTipoCambioResultadoPorCierre() {
		return tipoCambioResultadoPorCierre;
	}

	public void setTipoCambioResultadoPorCierre(Double tipoCambioResultadoPorCierre) {
		this.tipoCambioResultadoPorCierre = tipoCambioResultadoPorCierre;
	}

	public Boolean getChk() {
		return chk;
	}

	public void setChk(Boolean chk) {
		this.chk = chk;
	}

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public Integer getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Integer consecutivo) {
		this.consecutivo = consecutivo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "PortafolioMovimientoDerivadosVO [id=" + id + ", idCRIMS=" + idCRIMS + ", status=" + status
				+ ", usuario=" + usuario + "]";
	}
	
}
