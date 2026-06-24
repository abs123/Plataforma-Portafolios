package com.pro.calculadoras.vo;

import java.io.Serializable;
import java.util.Date;

import com.pro.base.vo.ArchivoVO;

public class EstadoTransferVO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer idEstadoTransfer;

	private Date fechaEstado;

	private Integer claveEstado;
	
	private Integer claveArchivo;
	
	private ArchivoVO archivo;

	private Date fechaArchivo;
	
	private String nombreArchivo;

	public Integer getIdEstadoTransfer() {
		return idEstadoTransfer;
	}

	public void setIdEstadoTransfer(Integer idEstadoTransfer) {
		this.idEstadoTransfer = idEstadoTransfer;
	}

	public Date getFechaEstado() {
		return fechaEstado;
	}

	public void setFechaEstado(Date fechaEstado) {
		this.fechaEstado = fechaEstado;
	}

	public Integer getClaveEstado() {
		return claveEstado;
	}

	public void setClaveEstado(Integer claveEstado) {
		this.claveEstado = claveEstado;
	}

	public Integer getClaveArchivo() {
		return claveArchivo;
	}

	public void setClaveArchivo(Integer claveArchivo) {
		this.claveArchivo = claveArchivo;
	}

	public ArchivoVO getArchivo() {
		return archivo;
	}

	public void setArchivo(ArchivoVO archivo) {
		this.archivo = archivo;
	}

	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
