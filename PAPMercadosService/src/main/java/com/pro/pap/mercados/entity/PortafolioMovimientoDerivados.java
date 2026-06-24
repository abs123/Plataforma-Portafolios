package com.pro.pap.mercados.entity;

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
@Table(name="PortafolioMovimientoDerivados")
public class PortafolioMovimientoDerivados {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Long id;

	@Column(name = "IdCRIMS", nullable = false)
	private Long idCRIMS;

	@Column(name = "IdentificadorModulo", nullable = false)
	private Short identificadorModulo;

	@Column(name = "TipoDeSociedad", nullable = false)
	private String tipoSociedad;

	@Column(name = "CvePizarraFondo", nullable = false)
	private String cvePizarraFondo;

	@Column(name = "Emisora", nullable = false)
	private String emisora;

	@Column(name = "Serie", nullable = false)
	private String serie;

	@Column(name = "TipoValor", nullable = false)
	private String tipoValor;

	@Column(name = "TipoPosicion", nullable = false)
	private String tipoPosicion;

	@Column(name = "TipoTransaccion", nullable = false)
	private String tipoTransaccion;

	@Column(name = "TipoInversion", nullable = false)
	private String tipoInversion;

	@Column(name = "Contratos", nullable = false)
	private Double contratos;

	@Column(name = "Nocional", nullable = true)
	private Double nocional;

	@Column(name = "MonedaNocional", nullable = true)
	private String monedaNocional;

	@Column(name = "Nominal", nullable = false)
	private Double nominal;

	@Column(name = "MonedaNominal", nullable = true)
	private String monedaNominal;

	@Column(name = "ModalidadTipoCambioNominal", nullable = true)
	private String modalidadTipoCambioNominal;

	@Column(name = "TipoCambioNominal", nullable = true)
	private Double tipoCambioNominal;

	@Column(name = "PrecioPactado", nullable = false)
	private Double precioPactado;

	@Column(name = "TasaPactada", nullable = true)
	private Double tasaPactada;

	@Column(name = "GananciaOperdidaCierre", nullable = true)
	private Double gananciaPerdidaCierre;

	@Temporal(TemporalType.DATE)
	@Column(name = "FechaOperacion", nullable = false)
	private Date fechaOperacion;

	@Column(name = "FechaLiqCierre", nullable = false)
	private Date fechaLiqCierre;

	@Column(name = "Comision", nullable = false)
	private Double comision;

	@Column(name = "ImpuestoComision", nullable = false)
	private Double impuestoComision;

	@Column(name = "MonedaComision", nullable = true)
	private String monedaComision;

	@Column(name = "ModalidadTipoCambioComision", nullable = true)
	private String modalidadTipoCambioComision;

	@Column(name = "TipoCambioComision", nullable = true)
	private Double tipoCambioComision;

	@Column(name = "FechaLiquidacionComision", nullable = true)
	private Date fechaLiquidacionComision;

	@Column(name = "Intermediario", nullable = false)
	private String intermediario;

	@Column(name = "PaisDondeSeAdquirioInstrumento", nullable = true)
	private String paisDondeSeAdquirioInstrumento;

	@Column(name = "ObjetivoAlRealizarDerivado", nullable = false)
	private String objetivoAlRealizarDerivado;

	@Column(name = "TendenciaDelMercado", nullable = false)
	private String tendenciaDelMercado;

	@Column(name = "TipoEntrega", nullable = false)
	private String tipoEntrega;

	@Column(name = "Hora", nullable = true)
	private Date hora;

	@Column(name = "NumeroDeContrato", nullable = true)
	private String numeroDeContrato;

	@Column(name = "Subyacente", nullable = true)
	private String subyacente;

	@Column(name = "IdentificadorFinCadena", nullable = true)
	private String identificadorFinCadena;

	@Column(name = "MonedaResultadoPorCierre", nullable = true)
	private String monedaResultadoPorCierre;

	@Column(name = "ModalidadTipoCambioResultadoPorCierre", nullable = true)
	private String modalidadTipoCambioResultadoPorCierre;

	@Column(name = "status", nullable = true)
	private String status;

	@Column(name = "usuario", nullable = true)
	private String usuario;

	@Column(name = "URLCartaConfirmacion", nullable = true)
	private String urlCartaConfirmacion;

	@Column(name = "TipoCambioResultadoPorCierre", nullable = true)
	private Double tipoCambioResultadoPorCierre;

	@Column(name = "chk", nullable = true)
	private Boolean chk;

	@Column(name = "Contraparte", nullable = true)
	private String contraparte;

	@Column(name = "consecutivo")
	private Integer consecutivo;
	
	public Long getId() {
		return id;
	}

	public Integer getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Integer consecutivo) {
		this.consecutivo = consecutivo;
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

	public String getModalidadTipoCambioNominal() {
		return modalidadTipoCambioNominal;
	}

	public void setModalidadTipoCambioNominal(String modalidadTipoCambioNominal) {
		this.modalidadTipoCambioNominal = modalidadTipoCambioNominal;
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

}
