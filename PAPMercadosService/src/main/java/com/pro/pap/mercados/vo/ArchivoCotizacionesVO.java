package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class ArchivoCotizacionesVO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private BigInteger idArchivoCotizaciones;
	private BigInteger idBitacora;
	private BigInteger id;
	private String nombreArchivo;
	private String extension;
	private String ruta;
	private Date fechaCarga;
	private Integer tamanioArchivo;
	public BigInteger getIdArchivoCotizaciones() {
		return idArchivoCotizaciones;
	}
	public void setIdArchivoCotizaciones(BigInteger idArchivoCotizaciones) {
		this.idArchivoCotizaciones = idArchivoCotizaciones;
	}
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
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getRuta() {
		return ruta;
	}
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	public Date getFechaCarga() {
		return fechaCarga;
	}
	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}
	public Integer getTamanioArchivo() {
		return tamanioArchivo;
	}
	public void setTamanioArchivo(Integer tamanioArchivo) {
		this.tamanioArchivo = tamanioArchivo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
}
