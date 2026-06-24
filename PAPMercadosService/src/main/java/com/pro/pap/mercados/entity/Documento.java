package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="documento")
public class Documento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_documento")
	private Integer idDocumento;
	@Column(name="id_mejor_ejecucion")
	private Integer idMejorEjecucion;
	@Column(name = "fecha_creacion")
	private Date fechaCreacion;
	@Column(name = "tipo_documento")
	private Integer tipoDocumento;
	@Column(name = "nombre")
	private String nombre;
	@Column(name = "ruta")
	private String ruta;
	@Column(name = "id_usuario_subio")
	private Integer idUsuarioSubio;
	public Integer getIdDocumento() {
		return idDocumento;
	}
	public void setIdDocumento(Integer idDocumento) {
		this.idDocumento = idDocumento;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public Integer getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(Integer tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRuta() {
		return ruta;
	}
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	public Integer getIdMejorEjecucion() {
		return idMejorEjecucion;
	}
	public void setIdMejorEjecucion(Integer idMejorEjecucion) {
		this.idMejorEjecucion = idMejorEjecucion;
	}
	public Integer getIdUsuarioSubio() {
		return idUsuarioSubio;
	}
	public void setIdUsuarioSubio(Integer idUsuarioSubio) {
		this.idUsuarioSubio = idUsuarioSubio;
	}
	
	
	
	
	
	

}
