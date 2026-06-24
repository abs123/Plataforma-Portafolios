package com.pro.pad.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;



@Entity
@Table(name="bitacora")
public class BitacoraPAD implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_bitacora", nullable = true)
	private BigInteger idBitacora;

	@Column(name = "id_archivo", nullable = true)
	private BigInteger idArchivo;

	@Column(name = "id_estatus", nullable = true)
	private Integer idEstatus;

	@Column(name = "id_usuario", nullable = true)
	private Integer idUsuario;

	@Column(name = "fecha_carga", nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaCarga;

	@Column(name = "tamanio", nullable = true)
	private Integer tamanio;
	
	@Column (name = "nombre_archivo",nullable = true)
	private String nombreArchivo;
	
	@Column (name = "descripcion",nullable = true)
	private String descripcion;
	
	@Column (name = "Username",nullable = true)
	private String userName;
	
	@Column(name = "fecha_modificacion_archivo", nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaModificacionArchivo;
	
	@Transient
	@Column (name = "estatus",nullable = true)
	private String estatus;
	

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

	public Date getFechaCarga() {
		return fechaCarga;
	}

	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}

	public Integer getTamanio() {
		return tamanio;
	}

	public void setTamanio(Integer tamanio) {
		this.tamanio = tamanio;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
	
	
	
	
	

	


}
