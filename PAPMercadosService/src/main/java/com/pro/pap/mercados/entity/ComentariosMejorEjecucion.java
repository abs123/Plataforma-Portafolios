package com.pro.pap.mercados.entity;

import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "comentarios_mejor_ejecucion")

public class ComentariosMejorEjecucion {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id_comentario", nullable = false )
	BigInteger idComentario;
	
	@Column (name = "observaciones_generales",nullable = false)
	String observacionesGenerales;
	
	@Column (name = "fecha_comentario",nullable = false)
	Date fechaComentario;
	
	@Column (name = "id",nullable = true)
	BigInteger id;
	
	@Column(name = "Username",nullable = false)
	String userName;
	
	@Column(name = "id_orden_crims",nullable = false)
	Long idOrdenCrims;
	

	public BigInteger getIdComentario() {
		return idComentario;
	}

	public void setIdComentario(BigInteger idComentario) {
		this.idComentario = idComentario;
	}

	public String getObservacionesGenerales() {
		return observacionesGenerales;
	}

	public void setObservacionesGenerales(String observacionesGenerales) {
		this.observacionesGenerales = observacionesGenerales;
	}

	public Date getFechaComentario() {
		return fechaComentario;
	}

	public void setFechaComentario(Date fechaComentario) {
		this.fechaComentario = fechaComentario;
	}

	public BigInteger getId() {
		return id;
	}

	public void setId(BigInteger id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}

	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}
	
	
	
	
	
	
	
	
}
