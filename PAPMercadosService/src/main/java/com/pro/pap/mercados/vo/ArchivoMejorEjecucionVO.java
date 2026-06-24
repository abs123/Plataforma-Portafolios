package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;


public class ArchivoMejorEjecucionVO implements Serializable {

	private static final long serialVersionUID = 1L;
	private BigInteger id_archivo;
	private BigInteger id;
	private String nombreArchivo;
	private String extension;
	private String ruta;
	private Date fechaCarga;
	private Integer tamanioArchivo;
	private Long idOrdenCrims;
	
	public BigInteger getId_archivo() {
		return id_archivo;
	}
	public void setId_archivo(BigInteger id_archivo) {
		this.id_archivo = id_archivo;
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
	
	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}
	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}
	@Override
	public String toString() {
		return "ArchivoMejorEjecucionVO [id_archivo=" + id_archivo + ", id=" + id + ", nombreArchivo=" + nombreArchivo
				+ ", extension=" + extension + ", ruta=" + ruta + ", fechaCarga=" + fechaCarga + ", tamanioArchivo="
				+ tamanioArchivo + "]";
	}
	
	
	
}
