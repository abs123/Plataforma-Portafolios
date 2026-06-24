package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

/**
 * The persistent class for the log database table.
 * 
 */

@Entity
@Table(name="modificacion_portafolio") 
@EntityListeners(RegistraEntidadListener.class)
public class ModificacionPortafolio implements Serializable ,Persistable<Serializable> {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_modificacion")
	private Long idModificacion;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "fecha_solicitud")
	private Date fechaSolicitud;
	
	@JoinColumn(name = "id_usuario_solicitante")
	@ManyToOne(fetch=FetchType.EAGER)
	private SecurityUser usuarioSolicitante;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "fecha_modificacion", nullable = true)
	private Date fechaModificacion;
	
	@JoinColumn(name = "id_usuario_modificacion", nullable = true)
	@ManyToOne(fetch=FetchType.LAZY)
	private SecurityUser usuarioModificacion;	
	
	@Column(name = "estatus", nullable = true)
	private String estatus;
	
	@JoinColumn(name = "id_portafolio_movimiento")
	@ManyToOne(fetch=FetchType.LAZY)
	private PortafolioMovimiento portafolioMovimiento;	
	
	@Column(name = "cvePortafolio", nullable = false)
	private String cvePortafolio;

	@Column(name = "status", nullable = false)
	private String status;

	@Column(name = "tipoMovimiento", nullable = false)
	private String tipoMovimiento;

	@Column(name = "tipoValor", nullable = false)
	private String tipoValor;

	@Column(name = "emisora", nullable = false)
	private String emisora;

	@Column(name = "serie", nullable = false)
	private String serie;

	@Column(name = "tasaCupon", nullable = true)
	private Double tasaCupon;

	@Column(name = "fechaVencimiento", nullable = true)
	private Date fechaVencimiento;

	@Column(name = "fechaOperacion", nullable = true)
	private Date fechaOperacion;

	@Column(name = "fechaLiquidacion", nullable = true)
	private Date fechaLiquidacion;

	@Column(name = "contraparte", nullable = true)
	private String contraparte;

	@Column(name = "titulos", nullable = true)
	private Double titulos;

	@Column(name = "precioLimpio", nullable = true)
	private Double precioLimpio;

	@Column(name = "monto", nullable = true)
	private Double monto;

	@Column(name = "tasa", nullable = true)
	private Double tasa;

	@Column(name = "precioSucio", nullable = true)
	private Double precioSucio;

	@Column(name = "comision", nullable = true)
	private Double comision;

	@Column(name = "impuesto", nullable = true)
	private Double impuesto;

	@Column(name = "montoSucio", nullable = true)
	private Double montoSucio;

	@Column(name = "usuario", nullable = true)
	private String usuario;

	@Column(name = "idCRIMS", nullable = true)
	private Long idCRIMS;

	@Column(name = "urlCartaConfirmacion", nullable = true)
	private String urlCartaConfirmacion;
	
	@Column(name = "matutinoVespertino", nullable = true)
	private String matutinoVespertino;
	
	@Column(name = "modulo", nullable = true)
	private Integer modulo;
	
	@Column(name = "monedaOperacion", nullable = true)
	private String monedaOperacion;
	
	@Column(name = "monedaInstrumento", nullable = true)
	private String monedaInstrumento;
	
	@Column(name = "tipoCambio", nullable = true)
	private Double tipoCambio;
	
	@Column(name = "tipoLiquidacion", nullable = true)
	private String tipoLiquidacion;
	
	@Column(name = "subtipo", nullable = true)
	private String subtipo;
	
	@Column(name = "clasificacionInstrumento", nullable = true)
	private String clasificacionInstrumento;
	
	public ModificacionPortafolio() {
		super();
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public PortafolioMovimiento getPortafolioMovimiento() {
		return portafolioMovimiento;
	}

	public void setPortafolioMovimiento(PortafolioMovimiento portafolioMovimiento) {
		this.portafolioMovimiento = portafolioMovimiento;
	}

	public Long getIdModificacion() {
		return idModificacion;
	}

	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}
	
	public void setIdModificacion(Long idModificacion) {
		this.idModificacion = idModificacion;
	}

	public SecurityUser getUsuarioSolicitante() {
		return usuarioSolicitante;
	}

	public void setUsuarioSolicitante(SecurityUser usuarioSolicitante) {
		this.usuarioSolicitante = usuarioSolicitante;
	}

	public SecurityUser getUsuarioModificacion() {
		return usuarioModificacion;
	}

	public void setUsuarioModificacion(SecurityUser usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getCvePortafolio() {
		return cvePortafolio;
	}

	public void setCvePortafolio(String cvePortafolio) {
		this.cvePortafolio = cvePortafolio;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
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

	public Double getTasaCupon() {
		return tasaCupon;
	}

	public void setTasaCupon(Double tasaCupon) {
		this.tasaCupon = tasaCupon;
	}

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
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

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public Double getPrecioLimpio() {
		return precioLimpio;
	}

	public void setPrecioLimpio(Double precioLimpio) {
		this.precioLimpio = precioLimpio;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Double getPrecioSucio() {
		return precioSucio;
	}

	public void setPrecioSucio(Double precioSucio) {
		this.precioSucio = precioSucio;
	}

	public Double getComision() {
		return comision;
	}

	public void setComision(Double comision) {
		this.comision = comision;
	}

	public Double getImpuesto() {
		return impuesto;
	}

	public void setImpuesto(Double impuesto) {
		this.impuesto = impuesto;
	}

	public Double getMontoSucio() {
		return montoSucio;
	}

	public void setMontoSucio(Double montoSucio) {
		this.montoSucio = montoSucio;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Long getIdCRIMS() {
		return idCRIMS;
	}

	public void setIdCRIMS(Long idCRIMS) {
		this.idCRIMS = idCRIMS;
	}

	public String getUrlCartaConfirmacion() {
		return urlCartaConfirmacion;
	}

	public void setUrlCartaConfirmacion(String urlCartaConfirmacion) {
		this.urlCartaConfirmacion = urlCartaConfirmacion;
	}

	public Integer getModulo() {
		return modulo;
	}

	public void setModulo(Integer modulo) {
		this.modulo = modulo;
	}

	public String getMonedaOperacion() {
		return monedaOperacion;
	}

	public void setMonedaOperacion(String monedaOperacion) {
		this.monedaOperacion = monedaOperacion;
	}

	public String getMonedaInstrumento() {
		return monedaInstrumento;
	}

	public void setMonedaInstrumento(String monedaInstrumento) {
		this.monedaInstrumento = monedaInstrumento;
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

	public String getSubtipo() {
		return subtipo;
	}

	public void setSubtipo(String subtipo) {
		this.subtipo = subtipo;
	}

	public String getClasificacionInstrumento() {
		return clasificacionInstrumento;
	}

	public void setClasificacionInstrumento(String clasificacionInstrumento) {
		this.clasificacionInstrumento = clasificacionInstrumento;
	}

	public String getMatutinoVespertino() {
		return matutinoVespertino;
	}

	public void setMatutinoVespertino(String matutinoVespertino) {
		this.matutinoVespertino = matutinoVespertino;
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return idModificacion;
	}

	@Override
	public boolean isNew() {
		// TODO Auto-generated method stub
		return false;
	}


	
}