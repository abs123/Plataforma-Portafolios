package com.pro.base.entity;



import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="fuente_datos")
@EntityListeners(RegistraEntidadListener.class)
public class FuenteDatos implements Serializable,Persistable<BigInteger> {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	@Column(name="id_fuente_datos")
	private BigInteger idFuenteDatos;


	@Column (name = "host",nullable = true)
	private String host;

	@Column (name = "puerto",nullable = true)
	private Integer puerto;
	
	@Column (name = "usuario",nullable = true)
	private String usuario;

	@Column (name = "password",nullable = true)
	private String password;

	@Column (name = "activo",nullable = true)
	private  Integer activo;

	@Column (name = "id_usuario_modificacion",nullable = true)
	private Integer idUsuarioModificacion;

	@Column (name = "fecha_modificacion",nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaModificacion;

	@Column (name = "proveedor",nullable = true)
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
	public BigInteger getId() {
		// TODO Auto-generated method stub
		return idFuenteDatos;
	}

	@Override
	public boolean isNew() {
		// TODO Auto-generated method stub
		return false;
	}

	



}
