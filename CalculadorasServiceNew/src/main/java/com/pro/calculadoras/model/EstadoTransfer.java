package com.pro.calculadoras.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


@Entity
@Table(name="ct_estado_transfer" )
public class EstadoTransfer implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY) 
	@Column(name = "ct_edotran_cve")
	private Integer idEstadoTransfer;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "ct_edotran_fecha")
	private Date fechaEstado;
	
	@Column(name = "ct_catedo_cve")
	private Integer claveEstado;
	
	@JoinColumn(name = "ct_arch_cve")
	@ManyToOne(fetch=FetchType.EAGER)
	private Archivo procesoArchivo;
//	@Column(name = "ct_arch_cve")
//	private Integer claveArchivo;

	@Temporal(TemporalType.DATE)
	@Column(name = "ct_arch_fecha")
	private Date fechaArchivo;
	
	@Column(name = "ct_arch_nom_real")
	private String nombreArchivo;
	
	@Transient
	private String catEdoDesc;

	public String getCatEdoDesc() {
		return catEdoDesc;
	}

	public void setCatEdoDesc(String catEdoDesc) {
		this.catEdoDesc = catEdoDesc;
	}

	public Integer getIdEstadoTransfer() {
		return idEstadoTransfer;
	}

	public void setIdEstadoTransfer(Integer idEstadoTransfer) {
		this.idEstadoTransfer = idEstadoTransfer;
	}

	public Archivo getProcesoArchivo() {
		return procesoArchivo;
	}

	public void setProcesoArchivo(Archivo procesoArchivo) {
		this.procesoArchivo = procesoArchivo;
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

//	public Integer getClaveArchivo() {
//		return claveArchivo;
//	}
//
//	public void setClaveArchivo(Integer claveArchivo) {
//		this.claveArchivo = claveArchivo;
//	}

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
