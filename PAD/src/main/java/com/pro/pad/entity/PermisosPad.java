package com.pro.pad.entity;

import javax.persistence.Transient;
import java.io.Serializable;
import java.math.BigInteger;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="permisos")

	
public class PermisosPad implements Serializable  {
	private static final long serialVersionUID = 1L;
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_usuario_permisos", nullable = false)
	private Integer idUsuarioPermisos;

	@Column(name = "userName", nullable = false)
	private String userName;

	
	@Column(name = "id_permiso", nullable = false)
	private Integer idPermiso;

	@Column(name = "id_archivo", nullable = false)
	private BigInteger idArchivo;
	
	@Transient
	private String nombeArchivo;
	
	@Transient
	private Integer estatus;
	
	@Transient 
	private Integer idPermisoDescarga;
	
	@Transient
	private Boolean permisoCarga;
	
	@Transient
	private Boolean permisoDescarga;
	

	public Integer getIdUsuarioPermisos() {
		return idUsuarioPermisos;
	}

	public void setIdUsuarioPermisos(Integer idUsuarioPermisos) {
		this.idUsuarioPermisos = idUsuarioPermisos;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Integer getIdPermiso() {
		return idPermiso;
	}

	public void setIdPermiso(Integer idPermiso) {
		this.idPermiso = idPermiso;
	}

	public BigInteger getIdArchivo() {
		return idArchivo;
	}

	public void setIdArchivo(BigInteger idArchivo) {
		this.idArchivo = idArchivo;
	}
	
	

	public String getNombeArchivo() {
		return nombeArchivo;
	}

	public void setNombeArchivo(String nombeArchivo) {
		this.nombeArchivo = nombeArchivo;
	}
	
	
	

	public Integer getEstatus() {
		return estatus;
	}

	public void setEstatus(Integer estatus) {
		this.estatus = estatus;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdPermisoDescarga() {
		return idPermisoDescarga;
	}

	public void setIdPermisoDescarga(Integer idPermisoDescarga) {
		this.idPermisoDescarga = idPermisoDescarga;
	}

	public Boolean getPermisoCarga() {
		return permisoCarga;
	}

	public void setPermisoCarga(Boolean permisoCarga) {
		this.permisoCarga = permisoCarga;
	}

	public Boolean getPermisoDescarga() {
		return permisoDescarga;
	}

	public void setPermisoDescarga(Boolean permisoDescarga) {
		this.permisoDescarga = permisoDescarga;
	}
	
	

	

	


}
