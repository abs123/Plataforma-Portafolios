package com.pro.base.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Time;
import java.util.Date;


public class ArchivoPADVO implements Serializable {

	private static final long serialVersionUID = 5456290885820469269L;

	private BigInteger idArchivo;
	private Integer idUsuarioModificacion;
	private String acronimo;
	private String nombreArchivoOrigen;
	private String extension;
	private String nombreArchivoDestino;
	private BigInteger idFuenteDatosOrigen;
	private BigInteger idFuenteDatosDestino;
	private Date fechaModificacion;
	private Integer activo;
	private Date horaInicial;
	private Date horaFinal;
	private String rutaOrigen;
	private String rutaDestino;
	private String usuarioModificacion;
	private String errorDescripcion;
	private String descripcion;
	private boolean borrarDelOrigen;
	private FuenteDatosVO fuenteDatosOrigen;
	private FuenteDatosVO fuenteDatosDestino;
	private String periodicidad;
	private String rutaLocal;
	private Integer tamanio;
	private Integer estatusCarga;
	private String proveedorOrigen;
	private String proveedorDestino;
	private Integer idPeriodicidad;
	private Integer diasDiferencia;
	private boolean existeOrigen;
	private boolean existeDestino;
	private boolean descargado;
	private boolean cargadoalDestino;
	private boolean reproceso;
	
	private Object objeto; 
	
	
	public BigInteger getIdArchivo() {
		return idArchivo;
	}
	public void setIdArchivo(BigInteger idArchivo) {
		this.idArchivo = idArchivo;
	}
	public Integer getIdUsuarioModificacion() {
		return idUsuarioModificacion;
	}
	public void setIdUsuarioModificacion(Integer idUsuarioModificacion) {
		this.idUsuarioModificacion = idUsuarioModificacion;
	}
	public String getAcronimo() {
		return acronimo;
	}
	public void setAcronimo(String acronimo) {
		this.acronimo = acronimo;
	}
	
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	
	public String getNombreArchivoOrigen() {
		return nombreArchivoOrigen;
	}
	public void setNombreArchivoOrigen(String nombreArchivoOrigen) {
		this.nombreArchivoOrigen = nombreArchivoOrigen;
	}
	public String getNombreArchivoDestino() {
		return nombreArchivoDestino;
	}
	public void setNombreArchivoDestino(String nombreArchivoDestino) {
		this.nombreArchivoDestino = nombreArchivoDestino;
	}
	public BigInteger getIdFuenteDatosOrigen() {
		return idFuenteDatosOrigen;
	}
	public void setIdFuenteDatosOrigen(BigInteger idFuenteDatosOrigen) {
		this.idFuenteDatosOrigen = idFuenteDatosOrigen;
	}
	public BigInteger getIdFuenteDatosDestino() {
		return idFuenteDatosDestino;
	}
	public void setIdFuenteDatosDestino(BigInteger idFuenteDatosDestino) {
		this.idFuenteDatosDestino = idFuenteDatosDestino;
	}
	
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public Integer getActivo() {
		return activo;
	}
	public void setActivo(Integer activo) {
		this.activo = activo;
	}
	
	public Date getHoraInicial() {
		return horaInicial;
	}
	public void setHoraInicial(Date horaInicial) {
		this.horaInicial = horaInicial;
	}
	public Date getHoraFinal() {
		return horaFinal;
	}
	public void setHoraFinal(Date horaFinal) {
		this.horaFinal = horaFinal;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getRutaOrigen() {
		return rutaOrigen;
	}
	public void setRutaOrigen(String rutaOrigen) {
		this.rutaOrigen = rutaOrigen;
	}
	public String getRutaDestino() {
		return rutaDestino;
	}
	public void setRutaDestino(String rutaDestino) {
		this.rutaDestino = rutaDestino;
	}
	public String getUsuarioModificacion() {
		return usuarioModificacion;
	}
	public void setUsuarioModificacion(String usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}
	public String getErrorDescripcion() {
		return errorDescripcion;
	}
	public void setErrorDescripcion(String errorDescripcion) {
		this.errorDescripcion = errorDescripcion;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public boolean isBorrarDelOrigen() {
		return borrarDelOrigen;
	}
	public void setBorrarDelOrigen(boolean borrarDelOrigen) {
		this.borrarDelOrigen = borrarDelOrigen;
	}
	public FuenteDatosVO getFuenteDatosOrigen() {
		return fuenteDatosOrigen;
	}
	public void setFuenteDatosOrigen(FuenteDatosVO fuenteDatosOrigen) {
		this.fuenteDatosOrigen = fuenteDatosOrigen;
	}
	public FuenteDatosVO getFuenteDatosDestino() {
		return fuenteDatosDestino;
	}
	public void setFuenteDatosDestino(FuenteDatosVO fuenteDatosDestino) {
		this.fuenteDatosDestino = fuenteDatosDestino;
	}
	
	
	public String getPeriodicidad() {
		return periodicidad;
	}
	public void setPeriodicidad(String periodicidad) {
		this.periodicidad = periodicidad;
	}
	public String getRutaLocal() {
		return rutaLocal;
	}
	public void setRutaLocal(String rutaLocal) {
		this.rutaLocal = rutaLocal;
	}
	public Integer getTamanio() {
		return tamanio;
	}
	public void setTamanio(Integer tamanio) {
		this.tamanio = tamanio;
	}
	public Integer getEstatusCarga() {
		return estatusCarga;
	}
	public void setEstatusCarga(Integer estatusCarga) {
		this.estatusCarga = estatusCarga;
	}
	public String getProveedorOrigen() {
		return proveedorOrigen;
	}
	public void setProveedorOrigen(String proveedorOrigen) {
		this.proveedorOrigen = proveedorOrigen;
	}
	public String getProveedorDestino() {
		return proveedorDestino;
	}
	public void setProveedorDestino(String proveedorDestino) {
		this.proveedorDestino = proveedorDestino;
	}
	
	
	public Integer getIdPeriodicidad() {
		return idPeriodicidad;
	}
	public void setIdPeriodicidad(Integer idPeriodicidad) {
		this.idPeriodicidad = idPeriodicidad;
	}
	
	public Integer getDiasDiferencia() {
		return diasDiferencia;
	}
	public void setDiasDiferencia(Integer diasDiferencia) {
		this.diasDiferencia = diasDiferencia;
	}
	
	public boolean isExisteOrigen() {
		return existeOrigen;
	}
	public void setExisteOrigen(boolean existeOrigen) {
		this.existeOrigen = existeOrigen;
	}
	public boolean isExisteDestino() {
		return existeDestino;
	}
	public void setExisteDestino(boolean existeDestino) {
		this.existeDestino = existeDestino;
	}
	public boolean isDescargado() {
		return descargado;
	}
	public void setDescargado(boolean descargado) {
		this.descargado = descargado;
	}
	public boolean isCargadoalDestino() {
		return cargadoalDestino;
	}
	public void setCargadoalDestino(boolean cargadoalDestino) {
		this.cargadoalDestino = cargadoalDestino;
	}
	
	
	public Object getObjeto() {
		return objeto;
	}
	public void setObjeto(Object objeto) {
		this.objeto = objeto;
	}
	
	public boolean isReproceso() {
		return reproceso;
	}
	public void setReproceso(boolean reproceso) {
		this.reproceso = reproceso;
	}
	@Override
	public String toString() {
		return "ArchivoVO [idArchivo=" + idArchivo + ", idUsuarioModificacion=" + idUsuarioModificacion + ", acronimo="
				+ acronimo + ", nombreArchivoOrigen=" + nombreArchivoOrigen + ", extension=" + extension
				+ ", nombreArchivoDestino=" + nombreArchivoDestino + ", idFuenteDatosOrigen=" + idFuenteDatosOrigen
				+ ", idFuenteDatosDestino=" + idFuenteDatosDestino + ", fechaModificacion=" + fechaModificacion
				+ ", activo=" + activo + ", horaInicial=" + horaInicial + ", horaFinal=" + horaFinal + ", rutaOrigen="
				+ rutaOrigen + ", rutaDestino=" + rutaDestino + ", usuarioModificacion=" + usuarioModificacion
				+ ", errorDescripcion=" + errorDescripcion + ", descripcion=" + descripcion + ", borrarDelOrigen="
				+ borrarDelOrigen + ", fuenteDatosOrigen=" + fuenteDatosOrigen + ", fuenteDatosDestino="
				+ fuenteDatosDestino + ", periodicidad=" + periodicidad + ", rutaLocal=" + rutaLocal + ", tamanio="
				+ tamanio + ", estatusCarga=" + estatusCarga + ", proveedorOrigen=" + proveedorOrigen
				+ ", proveedorDestino=" + proveedorDestino + ", idPeriodicidad=" + idPeriodicidad + ", diasDiferencia="
				+ diasDiferencia + ", existeOrigen=" + existeOrigen + ", existeDestino=" + existeDestino
				+ ", descargado=" + descargado + ", cargadoalDestino=" + cargadoalDestino + ", reproceso=" + reproceso +  "]";

	}
	
}
