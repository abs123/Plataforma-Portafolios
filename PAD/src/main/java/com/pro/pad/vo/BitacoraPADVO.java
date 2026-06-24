package com.pro.pad.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;


public class BitacoraPADVO implements Serializable{

	private static final long serialVersionUID = 5456290885820469269L;
	
	private BigInteger idBitacora;
	private BigInteger idArchivo;
	private Integer idEstatus;
	private Integer idUsuario;
	private Date fecha;
	private Integer tamanio;
	private String nombreArchivo;
	private String descripcion;
	private String userName;
	private Date fechaModificacionArchivo;
	
	public BigInteger getIdBitacora() {
		return idBitacora;
	}
	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}
	public BigInteger getIdArchivo() {
		return idArchivo;
	}
	public void setIdArchivo(BigInteger idArchivo) {
		this.idArchivo = idArchivo;
	}
	public Integer getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Integer idEstatus) {
		this.idEstatus = idEstatus;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	public Integer getTamanio() {
		return tamanio;
	}
	public void setTamanio(Integer tamanio) {
		this.tamanio = tamanio;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	public Date getFechaModificacionArchivo() {
		return fechaModificacionArchivo;
	}
	public void setFechaModificacionArchivo(Date fechaModificacionArchivo) {
		this.fechaModificacionArchivo = fechaModificacionArchivo;
	}
	@Override
	public String toString() {
		return "BitacoraPADVO [idBitacora=" + idBitacora + ", idArchivo=" + idArchivo + ", idEstatus=" + idEstatus
				+ ", idUsuario=" + idUsuario + ", fecha=" + fecha + ", tamanio=" + tamanio + ", nombreArchivo="
				+ nombreArchivo + ", descripcion=" + descripcion + ", userName=" + userName + ", getIdBitacora()="
				+ getIdBitacora() + ", getIdArchivo()=" + getIdArchivo() + ", getIdEstatus()=" + getIdEstatus()
				+ ", getIdUsuario()=" + getIdUsuario() + ", getFecha()=" + getFecha() + ", getTamanio()=" + getTamanio()
				+ ", getNombreArchivo()=" + getNombreArchivo() + ", getDescripcion()=" + getDescripcion()
				+ ", getUserName()=" + getUserName() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	
	
	
	
	
	
	
	
	

}
