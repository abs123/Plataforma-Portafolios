package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import javax.persistence.Transient;

public class BitacoraOperacionesVO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BigInteger idBitacora;
	private BigInteger id;
	private Byte idEstatus;
	private Date fechaEvento;
	private String  descripcionEvento;
	private String usuario;
	private Long idOrdenCrims;
	private String usuarioCrims;
	private String tipoMovimiento;
	private Double precioSucio;
	private Double tasas;
	private Double titulos;
	private String contraparte;
	private String tipoMercado;
	private String tipoPostura;
	private String tipoEjecucion;
	private Date fechaOperacion;
	private String horaConcertacion;
	private String medioConcertacion;
	private String extensionConfirmacion;
	private Double monto;
	private String monedaInstrumento;
	private String cvePortafolio;
	private Double montoSucio;
	private String tipoValor;
	private Double precioLimpio;
	
	private String observacionesGenerales;
	private String estatus;
	private Date fechaInicio;
	private Date fechaFin;
	private String errorDescripcion;
	private boolean existeRolConsulta;
	private String tiempoOrden;

	private Boolean existeRolCompliance;
	private Boolean existeRolFront;
	private Date fechaLiquidacion;
	private Boolean  cheked;
	private String correo;
	
	private String monedaOperacion;
	
	private String emisora;
	private String serie;
	private Integer  idEvento;
	private Boolean existeProrroga;
    private Boolean mostrarBotonArchivos;
    private Boolean mostrarBotonComentarios;
    private Boolean mostrarBotonLogs;
	
	// lista de archivos de BD por idPortafolioMovimiento
	private List<ArchivoMejorEjecucionVO> listarchivoMejorEjecucionVO;

	// lista de comentarios de BD por idPortafolioMovimiento
	private List<ComentariosMejorEjecucionVO> listaComentariosMejorEjecucionVO;
	
	private List<BitacoraOperacionesVO> listaLogVO;

	// nuevoArchivo
	private ArchivoMejorEjecucionVO archivoMejorEjecucionVO;
	
	public BigInteger getIdBitacora() {
		return idBitacora;
	}
	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}
	public BigInteger getId() {
		return id;
	}
	public void setId(BigInteger id) {
		this.id = id;
	}
	public Byte getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Byte idEstatus) {
		this.idEstatus = idEstatus;
	}
	public Date getFechaEvento() {
		return fechaEvento;
	}
	public void setFechaEvento(Date fechaEvento) {
		this.fechaEvento = fechaEvento;
	}
	public String getDescripcionEvento() {
		return descripcionEvento;
	}
	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}
	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}
	public String getUsuarioCrims() {
		return usuarioCrims;
	}
	public void setUsuarioCrims(String usuarioCrims) {
		this.usuarioCrims = usuarioCrims;
	}
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public Double getPrecioSucio() {
		return precioSucio;
	}
	public void setPrecioSucio(Double precioSucio) {
		this.precioSucio = precioSucio;
	}
	public Double getTasas() {
		return tasas;
	}
	public void setTasas(Double tasas) {
		this.tasas = tasas;
	}
	public Double getTitulos() {
		return titulos;
	}
	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}
	public String getContraparte() {
		return contraparte;
	}
	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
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
	public Date getFechaOperacion() {
		return fechaOperacion;
	}
	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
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
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getMonedaInstrumento() {
		return monedaInstrumento;
	}
	public void setMonedaInstrumento(String monedaInstrumento) {
		this.monedaInstrumento = monedaInstrumento;
	}
	public String getCvePortafolio() {
		return cvePortafolio;
	}
	public void setCvePortafolio(String cvePortafolio) {
		this.cvePortafolio = cvePortafolio;
	}
	public String getObservacionesGenerales() {
		return observacionesGenerales;
	}
	public void setObservacionesGenerales(String observacionesGenerales) {
		this.observacionesGenerales = observacionesGenerales;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public Date getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getErrorDescripcion() {
		return errorDescripcion;
	}
	public void setErrorDescripcion(String errorDescripcion) {
		this.errorDescripcion = errorDescripcion;
	}
	public Double getMontoSucio() {
		return montoSucio;
	}
	public void setMontoSucio(Double montoSucio) {
		this.montoSucio = montoSucio;
	}
	public String getTipoValor() {
		return tipoValor;
	}
	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}
	public Double getPrecioLimpio() {
		return precioLimpio;
	}
	public void setPrecioLimpio(Double precioLimpio) {
		this.precioLimpio = precioLimpio;
	}
	public boolean isExisteRolConsulta() {
		return existeRolConsulta;
	}
	public void setExisteRolConsulta(boolean existeRolConsulta) {
		this.existeRolConsulta = existeRolConsulta;
	}
	public String getTiempoOrden() {
		return tiempoOrden;
	}
	public void setTiempoOrden(String tiempoOrden) {
		this.tiempoOrden = tiempoOrden;
	}
	public List<ArchivoMejorEjecucionVO> getListarchivoMejorEjecucionVO() {
		return listarchivoMejorEjecucionVO;
	}
	public void setListarchivoMejorEjecucionVO(List<ArchivoMejorEjecucionVO> listarchivoMejorEjecucionVO) {
		this.listarchivoMejorEjecucionVO = listarchivoMejorEjecucionVO;
	}
	public List<ComentariosMejorEjecucionVO> getListaComentariosMejorEjecucionVO() {
		return listaComentariosMejorEjecucionVO;
	}
	public void setListaComentariosMejorEjecucionVO(List<ComentariosMejorEjecucionVO> listaComentariosMejorEjecucionVO) {
		this.listaComentariosMejorEjecucionVO = listaComentariosMejorEjecucionVO;
	}
	public ArchivoMejorEjecucionVO getArchivoMejorEjecucionVO() {
		return archivoMejorEjecucionVO;
	}
	public void setArchivoMejorEjecucionVO(ArchivoMejorEjecucionVO archivoMejorEjecucionVO) {
		this.archivoMejorEjecucionVO = archivoMejorEjecucionVO;
	}
	public Boolean getExisteRolCompliance() {
		return existeRolCompliance;
	}
	public void setExisteRolCompliance(Boolean existeRolCompliance) {
		this.existeRolCompliance = existeRolCompliance;
	}
	public Boolean getExisteRolFront() {
		return existeRolFront;
	}
	public void setExisteRolFront(Boolean existeRolFront) {
		this.existeRolFront = existeRolFront;
	}
	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}
	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}
	public List<BitacoraOperacionesVO> getListaLogVO() {
		return listaLogVO;
	}
	public void setListaLogVO(List<BitacoraOperacionesVO> listaLogVO) {
		this.listaLogVO = listaLogVO;
	}
	public Boolean getCheked() {
		return cheked;
	}
	public void setCheked(Boolean cheked) {
		this.cheked = cheked;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getMonedaOperacion() {
		return monedaOperacion;
	}
	public void setMonedaOperacion(String monedaOperacion) {
		this.monedaOperacion = monedaOperacion;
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
	public Integer getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}
	public Boolean getExisteProrroga() {
		return existeProrroga;
	}
	public void setExisteProrroga(Boolean existeProrroga) {
		this.existeProrroga = existeProrroga;
	}
	public Boolean getMostrarBotonArchivos() {
		return mostrarBotonArchivos;
	}
	public void setMostrarBotonArchivos(Boolean mostrarBotonArchivos) {
		this.mostrarBotonArchivos = mostrarBotonArchivos;
	}
	public Boolean getMostrarBotonComentarios() {
		return mostrarBotonComentarios;
	}
	public void setMostrarBotonComentarios(Boolean mostrarBotonComentarios) {
		this.mostrarBotonComentarios = mostrarBotonComentarios;
	}
	public Boolean getMostrarBotonLogs() {
		return mostrarBotonLogs;
	}
	public void setMostrarBotonLogs(Boolean mostrarBotonLogs) {
		this.mostrarBotonLogs = mostrarBotonLogs;
	}
	
	@Override
	public String toString() {
		return "BitacoraOperacionesVO [idBitacora=" + idBitacora + ", id=" + id + ", idEstatus=" + idEstatus
				+ ", fechaEvento=" + fechaEvento + ", descripcionEvento=" + descripcionEvento + ", usuario=" + usuario
				+ ", idOrdenCrims=" + idOrdenCrims + ", usuarioCrims=" + usuarioCrims + ", tipoMovimiento="
				+ tipoMovimiento + ", precioSucio=" + precioSucio + ", tasas=" + tasas + ", titulos=" + titulos
				+ ", contraparte=" + contraparte + ", tipoMercado=" + tipoMercado + ", tipoPostura=" + tipoPostura
				+ ", tipoEjecucion=" + tipoEjecucion + ", fechaOperacion=" + fechaOperacion + ", horaConcertacion="
				+ horaConcertacion + ", medioConcertacion=" + medioConcertacion + ", extensionConfirmacion="
				+ extensionConfirmacion + ", monto=" + monto + ", monedaInstrumento=" + monedaInstrumento
				+ ", cvePortafolio=" + cvePortafolio + ", montoSucio=" + montoSucio + ", tipoValor=" + tipoValor
				+ ", precioLimpio=" + precioLimpio + ", observacionesGenerales=" + observacionesGenerales + ", estatus="
				+ estatus + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", errorDescripcion="
				+ errorDescripcion + ", existeRolConsulta=" + existeRolConsulta + ", tiempoOrden=" + tiempoOrden
				+ ", existeRolCompliance=" + existeRolCompliance + ", existeRolFront=" + existeRolFront
				+ ", fechaLiquidacion=" + fechaLiquidacion + ", cheked=" + cheked + ", correo=" + correo
				+ ", monedaOperacion=" + monedaOperacion + ", emisora=" + emisora + ", serie=" + serie + ", idEvento="
				+ idEvento + ", existeProrroga=" + existeProrroga + ", mostrarBotonArchivos=" + mostrarBotonArchivos
				+ ", mostrarBotonComentarios=" + mostrarBotonComentarios + ", mostrarBotonLogs=" + mostrarBotonLogs
				+ ", listarchivoMejorEjecucionVO=" + listarchivoMejorEjecucionVO + ", listaComentariosMejorEjecucionVO="
				+ listaComentariosMejorEjecucionVO + ", listaLogVO=" + listaLogVO + ", archivoMejorEjecucionVO="
				+ archivoMejorEjecucionVO + "]";
	}
	
}
