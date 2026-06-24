package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="PortafolioMovimiento")
@EntityListeners(RegistraEntidadListener.class)
public class PortafolioMovimiento implements Serializable, Persistable<Long> {

	 
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	private Long id;

	@Column(name = "cvePortafolio", nullable = false)
	private String cvePortafolio;

	@Column(name = "Status", nullable = false)
	private String status;

	@Column(name = "TipoMovimiento", nullable = false)
	private String tipoMovimiento;

	@Column(name = "TipoValor", nullable = false)
	private String tipoValor;

	@Column(name = "Emisora", nullable = false)
	private String emisora;

	@Column(name = "Serie", nullable = false)
	private String serie;

	@Column(name = "TasaCupon", nullable = true)
	private Double tasaCupon;

	@Column(name = "FechaVencimiento", nullable = true)
	private Date fechaVencimiento;

	@Column(name = "FechaOperacion", nullable = true)
	private Date fechaOperacion;

	@Column(name = "FechaLiquidacion", nullable = true)
	private Date fechaLiquidacion;

	@Column(name = "Contraparte", nullable = true)
	private String contraparte;

	@Column(name = "Titulos", nullable = true)
	private Double titulos;

	@Column(name = "PrecioLimpio", nullable = true)
	private Double precioLimpio;

	@Column(name = "Monto", nullable = true)
	private Double monto;

	@Column(name = "Tasa", nullable = true)
	private Double tasa;

	@Column(name = "PrecioSucio", nullable = true)
	private Double precioSucio;

	@Column(name = "Comision", nullable = true)
	private Double comision;

	@Column(name = "Impuesto", nullable = true)
	private Double impuesto;

	@Column(name = "MontoSucio", nullable = true)
	private Double montoSucio;

	@Column(name = "Usuario", nullable = true)
	private String usuario;

	@Column(name = "IdCRIMS", nullable = true)
	private Long idCRIMS;

	@Column(name = "URLCartaConfirmacion", nullable = true)
	private String urlCartaConfirmacion;

	@Column(name = "MatutinoVespertino", nullable = true)
	private String matutinoVespertino;

	@Column(name = "Modulo", nullable = true)
	private Integer modulo;

	@Column(name = "MonedaOperacion", nullable = true)
	private String monedaOperacion;

	@Column(name = "MonedaInstrumento", nullable = true)
	private String monedaInstrumento;

	@Column(name = "TipoCambio", nullable = true)
	private Double tipoCambio;

	@Column(name = "TipoLiquidacion", nullable = true)
	private String tipoLiquidacion;

	@Column(name = "subtipo", nullable = true)
	private String subtipo;

	@Column(name = "ClasificacionInstrumento", nullable = true)
	private String clasificacionInstrumento;

	@Column(name = "referencia")
	private String referencia;

	@Column(name = "folio_custodio")
	private String folioCustodio;
	
	@Column(name = "cajon_origen")
	private String cajonOrigen;
	
	@Column(name = "cajon_destino", nullable = true)
	private String cajonDestino;

	@Column(name = "tipo_operacion_custodio", nullable = true)
	private String tipoOperacionCustodio;

	@Column(name = "beneficiario")
	private String beneficiario;

	@Column(name = "cuenta_origen")
	private String cuentaOrigen;

	@Column(name = "cuenta_destino")
	private String cuentaDestino;

	@Column(name = "chequera_origen")
	private String chequeraOrigen;

	@Column(name = "chequera_destino")
	private String chequeraDestino;

	@Column(name = "contrato_origen")
	private String contratoOrigen;

	@Column(name = "contrato_destino")
	private String contratoDestino;

	@Column(name = "comentarios")
	private String comentarios;
	
	@Column(name = "cliente_custodio")
	private String clienteCustodio;
	
	@Column(name = "consecutivo")
	private BigInteger consecutivo;
	
	@Column(name = "TipoMovimientoCustodio")
	private String TipoMovimientoCustodio;
	
	//Se agregan estas columnas por bitacora mandatarios
	@Column (name = "hora_concertacion")
	private String horaConcertacion;
	
	@Column (name = "medio_concertacion")
	private String medioConcertacion;
	
	@Column (name ="extension_confirmacion")
	private String extensionConfirmacion;
	
	@Column (name = "tipo_mercado")
	private String tipoMercado;
	
	@Column (name = "tipo_postura")
	private String tipoPostura;
	
	@Column (name = "tipo_ejecucion")
	private String tipoEjecucion;
	
	@Column (name = "id_orden_crims")
	private Long idOrdenCrims;

	@Transient
	private String operacion;

	@Transient
	private Integer idUsuarioSolicitante;
	
	@Transient
	private Integer idUsuarioModificacion;

	@Transient
	private String nombreUsuarioSolicitante;
	
	@Transient
	private String nombreUsuarioModificacion;

	@Transient
	private Long idModificacion;
	
	@Transient
	private String estatusSolicitado;

	@Transient
	private Integer idUsuarioModifica;

	@Transient
	private Boolean esChequeraOrigen;

	@Transient
	private Boolean esChequeraDestino;

	@Transient
	private String idContraparteCustodio;

	@Transient
	private String moneda; 

	@Transient
	private String respuesta;
	
	@Transient
	private String respuestaCustodio;

	@Transient
	private Integer plazo;
	
	@Transient
	private String numeroContrato;
	
	@Transient
	private String nombreContraparte;
	
	@Transient
	private String tipoOperacion;
	
	@Transient
	private String rutaSalida;
	
	@Transient
	private String rutaTemplate;
	
	@Transient
	private String linkCarta;

	@Transient
	private BigInteger idPortafolio;
	
	@Transient
	private Boolean cheked;
	
	
	//Se agregan 
	@Transient
	private String cveCustodio;
	
	@Transient
	private String nombreContaparte;
	

	@Transient
	private String IdCustodio;
	
	@Transient
	private String NumeroContrato;
	
	@Transient
	private String ContratoIndeval;
	
	@Transient
	private String email;
	
	@Transient
	private String cveCovaf;
	
	@Transient
	private Integer difDias;

	@Transient
	private String table;
	
	@Transient
	private String record;
	
	
	//Se agrega la columna de comentario
	
	@Transient
	private String observacionesGenerales;
	
	@Transient
	private BigInteger idComentario;
	
	@Transient
	private String estatus;
	
	@Transient
	private Byte idEstatus;
	
	@Transient
	private String encabezadoCorreo;
	
	@Transient
	private String encabezadoCuerpo;
	
	@Transient
	private String correo;
	
	@Transient
	private String tiempoOrden;
	
	
	@Transient
	private List<ArchivoMejorEjecucion> ListarchivoMejorEjecucion;
	
	 
    
    
	

	public String getTable() {
		return table;
	}
	public void setTable(String table) {
		this.table = table;
	}
	public String getRecord() {
		return record;
	}
	public void setRecord(String record) {
		this.record = record;
	}

	public String getTipoMovimientoCustodio() {
		return TipoMovimientoCustodio;
	}

	public void setTipoMovimientoCustodio(String tipoMovimientoCustodio) {
		TipoMovimientoCustodio = tipoMovimientoCustodio;
	}

	public Boolean getCheked() {
		return cheked;
	}

	public void setCheked(Boolean cheked) {
		this.cheked = cheked;
	}
	
	public String getNombreContraparte() {
		return nombreContraparte;
	}

	public void setNombreContraparte(String nombreContraparte) {
		this.nombreContraparte = nombreContraparte;
	}
	
	public String getCvePortafolioC() {
		return cvePortafolioC;
	}

	public void setCvePortafolioC(String cvePortafolioC) {
		this.cvePortafolioC = cvePortafolioC;
	}

	
	@Transient
	private String cvePortafolioC;
	
	@Transient
	private Long idC;
	
	

	
	public Long getIdC() {
		return idC;
	}

	public void setIdC(Long idC) {
		this.idC = idC;
	}

	public Integer getDifDias() {
		return difDias;
	}

	public void setDifDias(Integer difDias) {
		this.difDias = difDias;
	}

	public String getCveCovaf() {
		return cveCovaf;
	}

	public void setCveCovaf(String cveCovaf) {
		this.cveCovaf = cveCovaf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContratoIndeval() {
		return ContratoIndeval;
	}

	public void setContratoIndeval(String contratoIndeval) {
		ContratoIndeval = contratoIndeval;
	}

	

	public String getIdCustodio() {
		return IdCustodio;
	}

	public void setIdCustodio(String idCustodio) {
		IdCustodio = idCustodio;
	}

	public String getCveCustodio() {
		return cveCustodio;
	}

	public void setCveCustodio(String cveCustodio) {
		this.cveCustodio = cveCustodio;
	}

	public BigInteger getIdPortafolio() {
		return idPortafolio;
	}

	public void setIdPortafolio(BigInteger idPortafolio) {
		this.idPortafolio = idPortafolio;
	}

	public Integer getPlazo() {
		return plazo;
	}

	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}

	public PortafolioMovimiento() {
	}

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Integer getIdUsuarioSolicitante() {
		return idUsuarioSolicitante;
	}

	public void setIdUsuarioSolicitante(Integer idUsuarioSolicitante) {
		this.idUsuarioSolicitante = idUsuarioSolicitante;
	}

	public Integer getIdUsuarioModifica() {
		return idUsuarioModifica;
	}

	public void setIdUsuarioModifica(Integer idUsuarioModifica) {
		this.idUsuarioModifica = idUsuarioModifica;
	}

	public Long getIdModificacion() {
		return idModificacion;
	}

	public void setIdModificacion(Long idModificacion) {
		this.idModificacion = idModificacion;
	}

	public String getEstatusSolicitado() {
		return estatusSolicitado;
	}

	public void setEstatusSolicitado(String estatusSolicitado) {
		this.estatusSolicitado = estatusSolicitado;
	}

	public Integer getIdUsuarioModificacion() {
		return idUsuarioModificacion;
	}

	public void setIdUsuarioModificacion(Integer idUsuarioModificacion) {
		this.idUsuarioModificacion = idUsuarioModificacion;
	}

	public String getNombreUsuarioSolicitante() {
		return nombreUsuarioSolicitante;
	}

	public void setNombreUsuarioSolicitante(String nombreUsuarioSolicitante) {
		this.nombreUsuarioSolicitante = nombreUsuarioSolicitante;
	}

	public String getNombreUsuarioModificacion() {
		return nombreUsuarioModificacion;
	}

	public void setNombreUsuarioModificacion(String nombreUsuarioModificacion) {
		this.nombreUsuarioModificacion = nombreUsuarioModificacion;
	}

	public String getMatutinoVespertino() {
		return matutinoVespertino;
	}

	public void setMatutinoVespertino(String matutinoVespertino) {
		this.matutinoVespertino = matutinoVespertino;
	}

	public Boolean getEsChequeraOrigen() {
		return esChequeraOrigen;
	}

	public void setEsChequeraOrigen(Boolean esChequeraOrigen) {
		this.esChequeraOrigen = esChequeraOrigen;
	}

	public Boolean getEsChequeraDestino() {
		return esChequeraDestino;
	}

	public void setEsChequeraDestino(Boolean esChequeraDestino) {
		this.esChequeraDestino = esChequeraDestino;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getIdContraparteCustodio() {
		return idContraparteCustodio;
	}

	public void setIdContraparteCustodio(String idContraparteCustodio) {
		this.idContraparteCustodio = idContraparteCustodio;
	}

	public String getMoneda() {
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public String getBeneficiario() {
		return beneficiario;
	}

	public void setBeneficiario(String beneficiario) {
		this.beneficiario = beneficiario;
	}

	public String getCuentaOrigen() {
		return cuentaOrigen;
	}

	public void setCuentaOrigen(String cuentaOrigen) {
		this.cuentaOrigen = cuentaOrigen;
	}

	public String getCuentaDestino() {
		return cuentaDestino;
	}

	public void setCuentaDestino(String cuentaDestino) {
		this.cuentaDestino = cuentaDestino;
	}

	public String getChequeraOrigen() {
		return chequeraOrigen;
	}

	public void setChequeraOrigen(String chequeraOrigen) {
		this.chequeraOrigen = chequeraOrigen;
	}

	public String getChequeraDestino() {
		return chequeraDestino;
	}

	public void setChequeraDestino(String chequeraDestino) {
		this.chequeraDestino = chequeraDestino;
	}

	public String getComentarios() {
		return comentarios;
	}

	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}

	public String getClienteCustodio() {
		return clienteCustodio;
	}

	public void setClienteCustodio(String clienteCustodio) {
		this.clienteCustodio = clienteCustodio;
	}

	public String getFolioCustodio() {
		return folioCustodio;
	}

	public void setFolioCustodio(String folioCustodio) {
		this.folioCustodio = folioCustodio;
	}

	public String getCajonOrigen() {
		return cajonOrigen;
	}

	public void setCajonOrigen(String cajonOrigen) {
		this.cajonOrigen = cajonOrigen;
	}

	public String getCajonDestino() {
		return cajonDestino;
	}

	public void setCajonDestino(String cajonDestino) {
		this.cajonDestino = cajonDestino;
	}

	public String getTipoOperacionCustodio() {
		return tipoOperacionCustodio;
	}

	public void setTipoOperacionCustodio(String tipoOperacionCustodio) {
		this.tipoOperacionCustodio = tipoOperacionCustodio;
	}

	public String getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}

	public String getRespuestaCustodio() {
		return respuestaCustodio;
	}

	public void setRespuestaCustodio(String respuestaCustodio) {
		this.respuestaCustodio = respuestaCustodio;
	}

	public String getContratoOrigen() {
		return contratoOrigen;
	}

	public void setContratoOrigen(String contratoOrigen) {
		this.contratoOrigen = contratoOrigen;
	}

	public String getContratoDestino() {
		return contratoDestino;
	}

	public void setContratoDestino(String contratoDestino) {
		this.contratoDestino = contratoDestino;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}


	public String getTipoOperacion() {
		return tipoOperacion;
	}

	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
	}

	public String getRutaSalida() {
		return rutaSalida;
	}

	public void setRutaSalida(String rutaSalida) {
		this.rutaSalida = rutaSalida;
	}

	public String getRutaTemplate() {
		return rutaTemplate;
	}

	public void setRutaTemplate(String rutaTemplate) {
		this.rutaTemplate = rutaTemplate;
	}

	public String getLinkCarta() {
		return linkCarta;
	}

	public void setLinkCarta(String linkCarta) {
		this.linkCarta = linkCarta;
	}
	
	

	

	public BigInteger getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(BigInteger consecutivo) {
		this.consecutivo = consecutivo;
	}
	

	public String getObservacionesGenerales() {
		return observacionesGenerales;
	}
	public void setObservacionesGenerales(String observacionesGenerales) {
		this.observacionesGenerales = observacionesGenerales;
	}
	
	
	public BigInteger getIdComentario() {
		return idComentario;
	}
	public void setIdComentario(BigInteger idComentario) {
		this.idComentario = idComentario;
	}
	
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
	public Byte getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Byte idEstatus) {
		this.idEstatus = idEstatus;
	}

	public String getHoraConcertacion() {
		return horaConcertacion;
	}
	public void setHoraConcertacion(String horaConcertacion) {
		this.horaConcertacion = horaConcertacion;
	}
	public String getMedioConcertacion() {
		return medioConcertacion;
	}
	public void setMedioConcertacion(String medioConcertacion) {
		this.medioConcertacion = medioConcertacion;
	}
	public String getExtensionConfirmacion() {
		return extensionConfirmacion;
	}
	public void setExtensionConfirmacion(String extensionConfirmacion) {
		this.extensionConfirmacion = extensionConfirmacion;
	}
	public String getTipoMercado() {
		return tipoMercado;
	}
	public void setTipoMercado(String tipoMercado) {
		this.tipoMercado = tipoMercado;
	}
	public String getTipoPostura() {
		return tipoPostura;
	}
	public void setTipoPostura(String tipoPostura) {
		this.tipoPostura = tipoPostura;
	}
	public String getTipoEjecucion() {
		return tipoEjecucion;
	}
	public void setTipoEjecucion(String tipoEjecucion) {
		this.tipoEjecucion = tipoEjecucion;
	}
	
	public String getTiempoOrden() {
		return tiempoOrden;
	}
	public void setTiempoOrden(String tiempoOrden) {
		this.tiempoOrden = tiempoOrden;
	}
	
	
	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}
	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((emisora == null) ? 0 : emisora.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((idCRIMS == null) ? 0 : idCRIMS.hashCode());
		result = prime * result + ((serie == null) ? 0 : serie.hashCode());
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
		PortafolioMovimiento other = (PortafolioMovimiento) obj;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (idCRIMS == null) {
			if (other.idCRIMS != null)
				return false;
		} else if (!idCRIMS.equals(other.idCRIMS))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		return true;
	}
	
	
	public List<ArchivoMejorEjecucion> getListarchivoMejorEjecucion() {
		return ListarchivoMejorEjecucion;
	}
	public void setListarchivoMejorEjecucion(List<ArchivoMejorEjecucion> listarchivoMejorEjecucion) {
		ListarchivoMejorEjecucion = listarchivoMejorEjecucion;
	}
	
	@Override
	public String toString() {
		return "PortafolioMovimiento [id=" + id + ", cvePortafolio=" + cvePortafolio + ", status=" + status
				+ ", tipoMovimiento=" + tipoMovimiento + ", tipoValor=" + tipoValor + ", emisora=" + emisora
				+ ", serie=" + serie + ", tasaCupon=" + tasaCupon + ", fechaVencimiento=" + fechaVencimiento
				+ ", fechaOperacion=" + fechaOperacion + ", fechaLiquidacion=" + fechaLiquidacion + ", contraparte="
				+ contraparte + ", titulos=" + titulos + ", precioLimpio=" + precioLimpio + ", monto=" + monto
				+ ", tasa=" + tasa + ", precioSucio=" + precioSucio + ", comision=" + comision + ", impuesto="
				+ impuesto + ", montoSucio=" + montoSucio + ", usuario=" + usuario + ", idCRIMS=" + idCRIMS
				+ ", urlCartaConfirmacion=" + urlCartaConfirmacion + ", matutinoVespertino=" + matutinoVespertino
				+ ", modulo=" + modulo + ", monedaOperacion=" + monedaOperacion + ", monedaInstrumento="
				+ monedaInstrumento + ", tipoCambio=" + tipoCambio + ", tipoLiquidacion=" + tipoLiquidacion
				+ ", subtipo=" + subtipo + ", clasificacionInstrumento=" + clasificacionInstrumento + ", referencia="
				+ referencia + ", folioCustodio=" + folioCustodio + ", cajonOrigen=" + cajonOrigen + ", cajonDestino="
				+ cajonDestino + ", tipoOperacionCustodio=" + tipoOperacionCustodio + ", beneficiario=" + beneficiario
				+ ", cuentaOrigen=" + cuentaOrigen + ", cuentaDestino=" + cuentaDestino + ", chequeraOrigen="
				+ chequeraOrigen + ", chequeraDestino=" + chequeraDestino + ", contratoOrigen=" + contratoOrigen
				+ ", contratoDestino=" + contratoDestino + ", comentarios=" + comentarios + ", clienteCustodio="
				+ clienteCustodio + ", consecutivo=" + consecutivo + ", TipoMovimientoCustodio="
				+ TipoMovimientoCustodio + ", operacion=" + operacion + ", idUsuarioSolicitante=" + idUsuarioSolicitante
				+ ", idUsuarioModificacion=" + idUsuarioModificacion + ", nombreUsuarioSolicitante="
				+ nombreUsuarioSolicitante + ", nombreUsuarioModificacion=" + nombreUsuarioModificacion
				+ ", idModificacion=" + idModificacion + ", estatusSolicitado=" + estatusSolicitado
				+ ", idUsuarioModifica=" + idUsuarioModifica + ", esChequeraOrigen=" + esChequeraOrigen
				+ ", esChequeraDestino=" + esChequeraDestino + ", idContraparteCustodio=" + idContraparteCustodio
				+ ", moneda=" + moneda + ", respuesta=" + respuesta + ", respuestaCustodio=" + respuestaCustodio
				+ ", plazo=" + plazo + ", numeroContrato=" + numeroContrato + ", nombreContraparte=" + nombreContraparte
				+ ", tipoOperacion=" + tipoOperacion + ", rutaSalida=" + rutaSalida + ", rutaTemplate=" + rutaTemplate
				+ ", linkCarta=" + linkCarta + ", idPortafolio=" + idPortafolio + ", cheked=" + cheked
				+ ", cveCustodio=" + cveCustodio + ", nombreContaparte=" + nombreContaparte + ", IdCustodio="
				+ IdCustodio + ", NumeroContrato=" + NumeroContrato + ", ContratoIndeval=" + ContratoIndeval
				+ ", email=" + email + ", cveCovaf=" + cveCovaf + ", difDias=" + difDias + ", table=" + table
				+ ", record=" + record + ", observacionesGenerales=" + observacionesGenerales + ", idComentario="
				+ idComentario + ", estatus=" + estatus + ", ListarchivoMejorEjecucion=" + ListarchivoMejorEjecucion
				+ ", cvePortafolioC=" + cvePortafolioC + ", idC=" + idC + "]";
	}
	
	
	@Override
	public boolean isNew() {
		// TODO Auto-generated method stub
		return false;
	}


	
	
}
