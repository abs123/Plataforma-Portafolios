package com.pro.base.vo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;


public class FuenteDatosVO implements Serializable {
	
	private static final long serialVersionUID = 5456290885820469269L;
	
	private BigInteger idFuenteDatos;
	private String host;
	private Integer puerto;
	private String usuario;
	private String  password;
	private Integer activo;
	private Integer idUsuarioModificacion;
	private Date fechaModificacion;
	private String proveedor;
	public BigInteger getIdFuenteDatos() {
		return idFuenteDatos;
	}
	public void setIdFuenteDatos(BigInteger idFuenteDatos) {
		this.idFuenteDatos = idFuenteDatos;
	}
	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
	}
	public Integer getPuerto() {
		return puerto;
	}
	public void setPuerto(Integer puerto) {
		this.puerto = puerto;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Integer getActivo() {
		return activo;
	}
	public void setActivo(Integer activo) {
		this.activo = activo;
	}
	public Integer getIdUsuarioModificacion() {
		return idUsuarioModificacion;
	}
	public void setIdUsuarioModificacion(Integer idUsuarioModificacion) {
		this.idUsuarioModificacion = idUsuarioModificacion;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String toString() {
		return "FuenteDatosVO [idFuenteDatos=" + idFuenteDatos + ", host=" + host + ", puerto=" + puerto + ", usuario="
				+ usuario + ", password=" + password + ", activo=" + activo + ", idUsuarioModificacion="
				+ idUsuarioModificacion + ", fechaModificacion=" + fechaModificacion + ", proveedor=" + proveedor + "]";
	}
	
}
