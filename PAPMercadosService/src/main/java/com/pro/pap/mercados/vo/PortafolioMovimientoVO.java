package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Time;
import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.ComentariosMejorEjecucion;

public class PortafolioMovimientoVO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Long id;
	private String idEncode;

	private String cvePortafolio;

	private String status;

	private String tipoMovimiento;

	private String tipoValor;

	private String emisora;

	private String serie;

	private Date fechaInicial;

	private Date fechaFinal;

	private Date fechaOperacion;

	private Date fechaLiquidacion;

	private Date fechaVencimiento;

	private String contraparte;

	private Integer claveContraparte;

	private Double titulos;

	private Double precioLimpio;

	private Double precioSucio;

	private Double monto;

	private Double montoSucio;

	private Double tasa;

	private String usuario;

	private Integer idUsuarioSolicitante;

	private Integer idUsuarioFirmado;

	private Integer idUsuarioModifica;

	private Long idModificacion;

	private String estatusSolicitado;

	private String operacion;

	private String descripcion;

	private String descripcionIng;

	private String nombreUsuarioSolicitante;

	private String nombreUsuarioModificacion;

	private String instrumento;

	private String folioCustodio;

	private String cajonOrigen;

	private String cajonDestino;

	private String tipoOperacionCustodio;

	private String respuesta;

	private Integer modulo;

	private Integer claveCustodio;

	//atributos de instacia para paginacion
	private long itemsPerPage;
	private long pageNumber;

	private Double tasaCupon;

	private Double comision;

	private Double impuesto;

	private Long idCRIMS;

	private String urlCartaConfirmacion;

	private String matutinoVespertino;

	private String monedaOperacion;

	private String monedaInstrumento;

	private Double tipoCambio;

	private String tipoLiquidacion;

	private String subtipo;

	private String clasificacionInstrumento;

	private String referencia;

	private Integer cuentaEfectivo;
	private Double importeAbono;
	private Double importeCargo;
	private String indicador;
	private String isin;
	private String nombreFiscal;
	private Integer plazo;

	private String folioIndeval;
	private Integer contrato;
	private Date fechaAutoriza;

	private List<PortafolioMovimientoVO> operaciones;
	private List<PortafolioMovimientoVO> retenciones;
	private List<PortafolioMovimientoVO> derechos;
	private List<PortafolioMovimientoVO> saldos;
	private Double adeudoTotal;
	private Double totalAbonos;
	private Double totalCargos;
	private Double cobranza;
	private Double saldoMesActual;
	private Double totalSaldoBalance;
	private Double saldoInicial;
	private Double saldoMesAnterior;
	private Double saldoFinal;
	private Double saldo;
	private String movimiento;

	private String evento;
	private String cliente;
	private Integer cuenta;
	private String nombreCta;	
	private String emisoraSerie;
	private Long posicion;
	private Double precioMerc;
	private Double valorNominal;
	private Double nvoValorNom;	
	private Double tasaInteres;
	private Date   inicioCupon;
	private Date   finCupon;
	private Double razonPago;
	private Double pagoDivisa;
	private Double udi;
	private Double impuestoMerOri;
	private Double factorAmort;
	private Long titulosAmortizar;
	private Double estimadoBruto;
	private Double estimadoNeto;
	private Date fechaPago;

	private Integer cupon;
	private String boveda;
	private Long disponible;
	private Long noDisponoble;
	private Double valuacion;
	private Date fechaReporte;	


	private Date fechaAmortizacion;
	private Date fechaPrecio;
	private String nombreDelContrato;
	private Double precio;
	private String tipoTenencia;
	private String tipoValorDescripcion;
	private Double valuacionMXN;
	private Double valuacionUSD;
	private Double porcentajePortafolio;

	private String chequeraOrigen;
	private String chequeraDestino;
	private BigInteger IdPortafolio;   
	private Boolean cheked;
	
	
	//PortafolioContrapartes
	private String NombreContraparte;
	private String IDCustodio;
	private String NumeroContrato;
	private String ContratoIndeval;
	private String email;
	private String cveCovaf;
	
	//Se agrega campo de observaciones generales
	private String observacionesGenerales;
	
	private BigInteger idComentario;
	
	private String estatus;
	
	private Byte idEstatus;
	
	//Se agregan estos campos para la bitacora de mandatarios
	private String horaConcertacion;
	
	private String medioConcertacion;
	
	private String extensionConfirmacion;
	
	private String tipoMercado;
	
	private String tipoPostura;
	
	private String tipoEjecucion;
	
	private String tiempoOrden;
	
	private Long idOrdenCrims;
	
	
	//lista de archivos de BD por idPortafolioMovimiento
	private List<ArchivoMejorEjecucionVO> listarchivoMejorEjecucionVO;
	
	//lista de comentarios de BD por idPortafolioMovimiento
	private List<ComentariosMejorEjecucionVO> listaComentariosMejorEjecucionVO;
	
	//nuevoArchivo
	private ArchivoMejorEjecucionVO archivoMejorEjecucionVO;
	
	private Boolean existeRolConsulta; 
	
	private Boolean existeRolCompliance;
	
	private Boolean existeRolFront;
	
	
	

	

	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}

	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}

	public String getTiempoOrden() {
		return tiempoOrden;
	}

	public void setTiempoOrden(String tiempoOrden) {
		this.tiempoOrden = tiempoOrden;
	}

	public Boolean getExisteRolCompliance() {
		return existeRolCompliance;
	}

	public void setExisteRolCompliance(Boolean existeRolCompliance) {
		this.existeRolCompliance = existeRolCompliance;
	}

	public Boolean getExisteRolConsulta() {
		return existeRolConsulta;
	}

	public void setExisteRolConsulta(Boolean existeRolConsulta) {
		this.existeRolConsulta = existeRolConsulta;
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

	public Byte getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(Byte idEstatus) {
		this.idEstatus = idEstatus;
	}
	public PortafolioMovimientoVO (){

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

	public Double getPrecioSucio() {
		return precioSucio;
	}

	public void setPrecioSucio(Double precioSucio) {
		this.precioSucio = precioSucio;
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

	public long getItemsPerPage() {
		return itemsPerPage;
	}

	public void setItemsPerPage(long itemsPerPage) {
		this.itemsPerPage = itemsPerPage;
	}

	public long getPageNumber() {
		return pageNumber;
	}
	public void setPageNumber(long pageNumber) {
		this.pageNumber = pageNumber;
	}
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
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

	public Integer getIdUsuarioFirmado() {
		return idUsuarioFirmado;
	}
	public void setIdUsuarioFirmado(Integer idUsuarioFirmado) {
		this.idUsuarioFirmado = idUsuarioFirmado;
	}
	public String getEstatusSolicitado() {
		return estatusSolicitado;
	}
	public void setEstatusSolicitado(String estatusSolicitado) {
		this.estatusSolicitado = estatusSolicitado;
	}
	public String getOperacion() {
		return operacion;
	}
	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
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
	public Double getMontoSucio() {
		return montoSucio;
	}
	public void setMontoSucio(Double montoSucio) {
		this.montoSucio = montoSucio;
	}
	public String getInstrumento() {
		return this.getTipoValor()+"_"+this.getEmisora()+"_"+this.getSerie();
	}
	public void setInstrumento(String instrumento) {
		this.instrumento = instrumento;
	}
	public String getFolioCustodio() {
		return folioCustodio;
	}
	public void setFolioCustodio(String folioCustodio) {
		this.folioCustodio = folioCustodio;
	}
	public String getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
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
	public String getIdEncode() {
		return idEncode;
	}
	public void setIdEncode(String idEncode) {
		this.idEncode = idEncode;
	}
	public Integer getModulo() {
		return modulo;
	}
	public void setModulo(Integer modulo) {
		this.modulo = modulo;
	}
	public Double getTasaCupon() {
		return tasaCupon;
	}

	public void setTasaCupon(Double tasaCupon) {
		this.tasaCupon = tasaCupon;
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

	public String getMatutinoVespertino() {
		return matutinoVespertino;
	}

	public void setMatutinoVespertino(String matutinoVespertino) {
		this.matutinoVespertino = matutinoVespertino;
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

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getTipoOperacionCustodio() {
		return tipoOperacionCustodio;
	}

	public void setTipoOperacionCustodio(String tipoOperacionCustodio) {
		this.tipoOperacionCustodio = tipoOperacionCustodio;
	}

	public Date getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(Date fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public Date getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(Date fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public Double getImporteAbono() {
		return importeAbono;
	}

	public void setImporteAbono(Double importeAbono) {
		this.importeAbono = importeAbono;
	}

	public Double getImporteCargo() {
		return importeCargo;
	}

	public void setImporteCargo(Double importeCargo) {
		this.importeCargo = importeCargo;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getNombreFiscal() {
		return nombreFiscal;
	}

	public void setNombreFiscal(String nombreFiscal) {
		this.nombreFiscal = nombreFiscal;
	}

	public Integer getPlazo() {
		return plazo;
	}

	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}

	public Integer getCuentaEfectivo() {
		return cuentaEfectivo;
	}

	public void setCuentaEfectivo(Integer cuentaEfectivo) {
		this.cuentaEfectivo = cuentaEfectivo;
	}

	public String getIndicador() {
		return indicador;
	}

	public void setIndicador(String indicador) {
		this.indicador = indicador;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcionIng() {
		return descripcionIng;
	}

	public void setDescripcionIng(String descripcionIng) {
		this.descripcionIng = descripcionIng;
	}

	public Integer getClaveContraparte() {
		return claveContraparte;
	}

	public void setClaveContraparte(Integer claveContraparte) {
		this.claveContraparte = claveContraparte;
	}

	public String getFolioIndeval() {
		return folioIndeval;
	}

	public void setFolioIndeval(String folioIndeval) {
		this.folioIndeval = folioIndeval;
	}

	public Integer getContrato() {
		return contrato;
	}

	public void setContrato(Integer contrato) {
		this.contrato = contrato;
	}

	public Date getFechaAutoriza() {
		return fechaAutoriza;
	}

	public void setFechaAutoriza(Date fechaAutoriza) {
		this.fechaAutoriza = fechaAutoriza;
	}

	public List<PortafolioMovimientoVO> getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(List<PortafolioMovimientoVO> operaciones) {
		this.operaciones = operaciones;
	}

	public List<PortafolioMovimientoVO> getRetenciones() {
		return retenciones;
	}

	public void setRetenciones(List<PortafolioMovimientoVO> retenciones) {
		this.retenciones = retenciones;
	}

	public List<PortafolioMovimientoVO> getDerechos() {
		return derechos;
	}

	public void setDerechos(List<PortafolioMovimientoVO> derechos) {
		this.derechos = derechos;
	}

	public Double getAdeudoTotal() {
		return adeudoTotal;
	}

	public void setAdeudoTotal(Double adeudoTotal) {
		this.adeudoTotal = adeudoTotal;
	}

	public Double getTotalAbonos() {
		return totalAbonos;
	}

	public void setTotalAbonos(Double totalAbonos) {
		this.totalAbonos = totalAbonos;
	}

	public Double getTotalCargos() {
		return totalCargos;
	}

	public void setTotalCargos(Double totalCargos) {
		this.totalCargos = totalCargos;
	}

	public Double getCobranza() {
		return cobranza;
	}

	public void setCobranza(Double cobranza) {
		this.cobranza = cobranza;
	}

	public Double getSaldoMesActual() {
		return saldoMesActual;
	}

	public void setSaldoMesActual(Double saldoMesActual) {
		this.saldoMesActual = saldoMesActual;
	}

	public Double getTotalSaldoBalance() {
		return totalSaldoBalance;
	}

	public void setTotalSaldoBalance(Double totalSaldoBalance) {
		this.totalSaldoBalance = totalSaldoBalance;
	}

	public Double getSaldoInicial() {
		return saldoInicial;
	}

	public void setSaldoInicial(Double saldoInicial) {
		this.saldoInicial = saldoInicial;
	}

	public Double getSaldoMesAnterior() {
		return saldoMesAnterior;
	}

	public void setSaldoMesAnterior(Double saldoMesAnterior) {
		this.saldoMesAnterior = saldoMesAnterior;
	}

	public Double getSaldoFinal() {
		return saldoFinal;
	}

	public void setSaldoFinal(Double saldoFinal) {
		this.saldoFinal = saldoFinal;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public String getMovimiento() {
		return movimiento;
	}

	public void setMovimiento(String movimiento) {
		this.movimiento = movimiento;
	}

	public String getEvento() {
		return evento;
	}

	public void setEvento(String evento) {
		this.evento = evento;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public Integer getCuenta() {
		return cuenta;
	}

	public void setCuenta(Integer cuenta) {
		this.cuenta = cuenta;
	}

	public String getNombreCta() {
		return nombreCta;
	}

	public void setNombreCta(String nombreCta) {
		this.nombreCta = nombreCta;
	}

	public String getEmisoraSerie() {
		return emisoraSerie;
	}

	public void setEmisoraSerie(String emisoraSerie) {
		this.emisoraSerie = emisoraSerie;
	}

	public Long getPosicion() {
		return posicion;
	}

	public void setPosicion(Long posicion) {
		this.posicion = posicion;
	}

	public Double getPrecioMerc() {
		return precioMerc;
	}

	public void setPrecioMerc(Double precioMerc) {
		this.precioMerc = precioMerc;
	}

	public Double getValorNominal() {
		return valorNominal;
	}

	public void setValorNominal(Double valorNominal) {
		this.valorNominal = valorNominal;
	}

	public Double getNvoValorNom() {
		return nvoValorNom;
	}

	public void setNvoValorNom(Double nvoValorNom) {
		this.nvoValorNom = nvoValorNom;
	}

	public Double getTasaInteres() {
		return tasaInteres;
	}

	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}

	public Date getInicioCupon() {
		return inicioCupon;
	}

	public void setInicioCupon(Date inicioCupon) {
		this.inicioCupon = inicioCupon;
	}

	public Date getFinCupon() {
		return finCupon;
	}

	public void setFinCupon(Date finCupon) {
		this.finCupon = finCupon;
	}

	public Double getRazonPago() {
		return razonPago;
	}

	public void setRazonPago(Double razonPago) {
		this.razonPago = razonPago;
	}

	public Double getPagoDivisa() {
		return pagoDivisa;
	}

	public void setPagoDivisa(Double pagoDivisa) {
		this.pagoDivisa = pagoDivisa;
	}

	public Double getUdi() {
		return udi;
	}

	public void setUdi(Double udi) {
		this.udi = udi;
	}

	public Double getImpuestoMerOri() {
		return impuestoMerOri;
	}

	public void setImpuestoMerOri(Double impuestoMerOri) {
		this.impuestoMerOri = impuestoMerOri;
	}

	public Double getFactorAmort() {
		return factorAmort;
	}

	public void setFactorAmort(Double factorAmort) {
		this.factorAmort = factorAmort;
	}

	public Long getTitulosAmortizar() {
		return titulosAmortizar;
	}

	public void setTitulosAmortizar(Long titulosAmortizar) {
		this.titulosAmortizar = titulosAmortizar;
	}

	public Double getEstimadoBruto() {
		return estimadoBruto;
	}

	public void setEstimadoBruto(Double estimadoBruto) {
		this.estimadoBruto = estimadoBruto;
	}

	public Double getEstimadoNeto() {
		return estimadoNeto;
	}

	public void setEstimadoNeto(Double estimadoNeto) {
		this.estimadoNeto = estimadoNeto;
	}

	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Integer getCupon() {
		return cupon;
	}

	public void setCupon(Integer cupon) {
		this.cupon = cupon;
	}

	public String getBoveda() {
		return boveda;
	}

	public void setBoveda(String boveda) {
		this.boveda = boveda;
	}

	public Long getDisponible() {
		return disponible;
	}

	public void setDisponible(Long disponible) {
		this.disponible = disponible;
	}

	public Long getNoDisponoble() {
		return noDisponoble;
	}

	public void setNoDisponoble(Long noDisponoble) {
		this.noDisponoble = noDisponoble;
	}

	public Double getValuacion() {
		return valuacion;
	}

	public void setValuacion(Double valuacion) {
		this.valuacion = valuacion;
	}

	public Date getFechaReporte() {
		return fechaReporte;
	}

	public void setFechaReporte(Date fechaReporte) {
		this.fechaReporte = fechaReporte;
	}

	public List<PortafolioMovimientoVO> getSaldos() {
		return saldos;
	}

	public void setSaldos(List<PortafolioMovimientoVO> saldos) {
		this.saldos = saldos;
	}

	public Date getFechaAmortizacion() {
		return fechaAmortizacion;
	}

	public void setFechaAmortizacion(Date fechaAmortizacion) {
		this.fechaAmortizacion = fechaAmortizacion;
	}

	public Date getFechaPrecio() {
		return fechaPrecio;
	}

	public void setFechaPrecio(Date fechaPrecio) {
		this.fechaPrecio = fechaPrecio;
	}

	public String getNombreDelContrato() {
		return nombreDelContrato;
	}

	public void setNombreDelContrato(String nombreDelContrato) {
		this.nombreDelContrato = nombreDelContrato;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getTipoTenencia() {
		return tipoTenencia;
	}

	public void setTipoTenencia(String tipoTenencia) {
		this.tipoTenencia = tipoTenencia;
	}

	public String getTipoValorDescripcion() {
		return tipoValorDescripcion;
	}

	public void setTipoValorDescripcion(String tipoValorDescripcion) {
		this.tipoValorDescripcion = tipoValorDescripcion;
	}

	public Double getValuacionMXN() {
		return valuacionMXN;
	}

	public void setValuacionMXN(Double valuacionMXN) {
		this.valuacionMXN = valuacionMXN;
	}

	public Double getValuacionUSD() {
		return valuacionUSD;
	}

	public void setValuacionUSD(Double valuacionUSD) {
		this.valuacionUSD = valuacionUSD;
	}

	public Double getPorcentajePortafolio() {
		return porcentajePortafolio;
	}

	public void setPorcentajePortafolio(Double porcentajePortafolio) {
		this.porcentajePortafolio = porcentajePortafolio;
	}

	public String getChequeraDestino() {
		return chequeraDestino;
	}

	public void setChequeraDestino(String chequeraDestino) {
		this.chequeraDestino = chequeraDestino;
	}

	public String getChequeraOrigen() {
		return chequeraOrigen;
	}

	public void setChequeraOrigen(String chequeraOrigen) {
		this.chequeraOrigen = chequeraOrigen;
	}

	public Integer getClaveCustodio() {
		return claveCustodio;
	}

	public void setClaveCustodio(Integer claveCustodio) {
		this.claveCustodio = claveCustodio;
	}

	public BigInteger getIdPortafolio() {
		return IdPortafolio;
	}

	public void setIdPortafolio(BigInteger idPortafolio) {
		IdPortafolio = idPortafolio;
	}


	public Boolean getCheked() {
		return cheked;
	}

	public void setCheked(Boolean cheked) {
		this.cheked = cheked;
	}
	
	
	//PortafolioContrapartes
		
	public String getNombreContraparte() {
		return NombreContraparte;
	}

	public void setNombreContraparte(String nombreContraparte) {
		NombreContraparte = nombreContraparte;
	}

	public String getIDCustodio() {
		return IDCustodio;
	}

	public void setIDCustodio(String iDCustodio) {
		IDCustodio = iDCustodio;
	}

	public String getNumeroContrato() {
		return NumeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		NumeroContrato = numeroContrato;
	}

	public String getContratoIndeval() {
		return ContratoIndeval;
	}

	public void setContratoIndeval(String contratoIndeval) {
		ContratoIndeval = contratoIndeval;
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

	public List<ArchivoMejorEjecucionVO> getListarchivoMejorEjecucionVO() {
		return listarchivoMejorEjecucionVO;
	}

	public void setListarchivoMejorEjecucionVO(List<ArchivoMejorEjecucionVO> listarchivoMejorEjecucionVO) {
		this.listarchivoMejorEjecucionVO = listarchivoMejorEjecucionVO;
	}

	public ArchivoMejorEjecucionVO getArchivoMejorEjecucionVO() {
		return archivoMejorEjecucionVO;
	}

	public void setArchivoMejorEjecucionVO(ArchivoMejorEjecucionVO archivoMejorEjecucionVO) {
		this.archivoMejorEjecucionVO = archivoMejorEjecucionVO;
	}

	public List<ComentariosMejorEjecucionVO> getListaComentariosMejorEjecucionVO() {
		return listaComentariosMejorEjecucionVO;
	}

	public void setListaComentariosMejorEjecucionVO(List<ComentariosMejorEjecucionVO> listaComentariosMejorEjecucionVO) {
		this.listaComentariosMejorEjecucionVO = listaComentariosMejorEjecucionVO;
	}
	
	
	

	public Boolean getExisteRolFront() {
		return existeRolFront;
	}

	public void setExisteRolFront(Boolean existeRolFront) {
		this.existeRolFront = existeRolFront;
	}

	@Override
	public String toString() {
		return "PortafolioMovimientoVO [id=" + id + ", idEncode=" + idEncode + ", cvePortafolio=" + cvePortafolio
				+ ", status=" + status + ", tipoMovimiento=" + tipoMovimiento + ", tipoValor=" + tipoValor
				+ ", emisora=" + emisora + ", serie=" + serie + ", fechaInicial=" + fechaInicial + ", fechaFinal="
				+ fechaFinal + ", fechaOperacion=" + fechaOperacion + ", fechaLiquidacion=" + fechaLiquidacion
				+ ", fechaVencimiento=" + fechaVencimiento + ", contraparte=" + contraparte + ", claveContraparte="
				+ claveContraparte + ", titulos=" + titulos + ", precioLimpio=" + precioLimpio + ", precioSucio="
				+ precioSucio + ", monto=" + monto + ", montoSucio=" + montoSucio + ", tasa=" + tasa + ", usuario="
				+ usuario + ", idUsuarioSolicitante=" + idUsuarioSolicitante + ", idUsuarioFirmado=" + idUsuarioFirmado
				+ ", idUsuarioModifica=" + idUsuarioModifica + ", idModificacion=" + idModificacion
				+ ", estatusSolicitado=" + estatusSolicitado + ", operacion=" + operacion + ", descripcion="
				+ descripcion + ", descripcionIng=" + descripcionIng + ", nombreUsuarioSolicitante="
				+ nombreUsuarioSolicitante + ", nombreUsuarioModificacion=" + nombreUsuarioModificacion
				+ ", instrumento=" + instrumento + ", folioCustodio=" + folioCustodio + ", cajonOrigen=" + cajonOrigen
				+ ", cajonDestino=" + cajonDestino + ", tipoOperacionCustodio=" + tipoOperacionCustodio + ", respuesta="
				+ respuesta + ", modulo=" + modulo + ", claveCustodio=" + claveCustodio + ", itemsPerPage="
				+ itemsPerPage + ", pageNumber=" + pageNumber + ", tasaCupon=" + tasaCupon + ", comision=" + comision
				+ ", impuesto=" + impuesto + ", idCRIMS=" + idCRIMS + ", urlCartaConfirmacion=" + urlCartaConfirmacion
				+ ", matutinoVespertino=" + matutinoVespertino + ", monedaOperacion=" + monedaOperacion
				+ ", monedaInstrumento=" + monedaInstrumento + ", tipoCambio=" + tipoCambio + ", tipoLiquidacion="
				+ tipoLiquidacion + ", subtipo=" + subtipo + ", clasificacionInstrumento=" + clasificacionInstrumento
				+ ", referencia=" + referencia + ", cuentaEfectivo=" + cuentaEfectivo + ", importeAbono=" + importeAbono
				+ ", importeCargo=" + importeCargo + ", indicador=" + indicador + ", isin=" + isin + ", nombreFiscal="
				+ nombreFiscal + ", plazo=" + plazo + ", folioIndeval=" + folioIndeval + ", contrato=" + contrato
				+ ", fechaAutoriza=" + fechaAutoriza + ", operaciones=" + operaciones + ", retenciones=" + retenciones
				+ ", derechos=" + derechos + ", saldos=" + saldos + ", adeudoTotal=" + adeudoTotal + ", totalAbonos="
				+ totalAbonos + ", totalCargos=" + totalCargos + ", cobranza=" + cobranza + ", saldoMesActual="
				+ saldoMesActual + ", totalSaldoBalance=" + totalSaldoBalance + ", saldoInicial=" + saldoInicial
				+ ", saldoMesAnterior=" + saldoMesAnterior + ", saldoFinal=" + saldoFinal + ", saldo=" + saldo
				+ ", movimiento=" + movimiento + ", evento=" + evento + ", cliente=" + cliente + ", cuenta=" + cuenta
				+ ", nombreCta=" + nombreCta + ", emisoraSerie=" + emisoraSerie + ", posicion=" + posicion
				+ ", precioMerc=" + precioMerc + ", valorNominal=" + valorNominal + ", nvoValorNom=" + nvoValorNom
				+ ", tasaInteres=" + tasaInteres + ", inicioCupon=" + inicioCupon + ", finCupon=" + finCupon
				+ ", razonPago=" + razonPago + ", pagoDivisa=" + pagoDivisa + ", udi=" + udi + ", impuestoMerOri="
				+ impuestoMerOri + ", factorAmort=" + factorAmort + ", titulosAmortizar=" + titulosAmortizar
				+ ", estimadoBruto=" + estimadoBruto + ", estimadoNeto=" + estimadoNeto + ", fechaPago=" + fechaPago
				+ ", cupon=" + cupon + ", boveda=" + boveda + ", disponible=" + disponible + ", noDisponoble="
				+ noDisponoble + ", valuacion=" + valuacion + ", fechaReporte=" + fechaReporte + ", fechaAmortizacion="
				+ fechaAmortizacion + ", fechaPrecio=" + fechaPrecio + ", nombreDelContrato=" + nombreDelContrato
				+ ", precio=" + precio + ", tipoTenencia=" + tipoTenencia + ", tipoValorDescripcion="
				+ tipoValorDescripcion + ", valuacionMXN=" + valuacionMXN + ", valuacionUSD=" + valuacionUSD
				+ ", porcentajePortafolio=" + porcentajePortafolio + ", chequeraOrigen=" + chequeraOrigen
				+ ", chequeraDestino=" + chequeraDestino + ", IdPortafolio=" + IdPortafolio + ", cheked=" + cheked
				+ ", NombreContraparte=" + NombreContraparte + ", IDCustodio=" + IDCustodio + ", NumeroContrato="
				+ NumeroContrato + ", ContratoIndeval=" + ContratoIndeval + ", email=" + email + ", cveCovaf="
				+ cveCovaf + ", observacionesGenerales=" + observacionesGenerales + ", idComentario=" + idComentario
				+ ", estatus=" + estatus + ", idEstatus=" + idEstatus + ", horaConcertacion=" + horaConcertacion
				+ ", medioConcertacion=" + medioConcertacion + ", extensionConfirmacion=" + extensionConfirmacion
				+ ", tipoMercado=" + tipoMercado + ", tipoPostura=" + tipoPostura + ", tipoEjecucion=" + tipoEjecucion
				+ ", listarchivoMejorEjecucionVO=" + listarchivoMejorEjecucionVO + ", listaComentariosMejorEjecucionVO="
				+ listaComentariosMejorEjecucionVO + ", archivoMejorEjecucionVO=" + archivoMejorEjecucionVO + "]";
	}

	


	
}
