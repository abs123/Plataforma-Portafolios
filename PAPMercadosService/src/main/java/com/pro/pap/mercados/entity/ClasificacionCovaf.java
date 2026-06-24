package com.pro.pap.mercados.entity;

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


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="clasificacion_covaf")
public class ClasificacionCovaf implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )
	@Column(name = "id_clasificacion_covaf")
	private Integer idClasificacionCovaf;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha")
	private Date fecha;

	@Column(name = "id_estatus_clasificacion")
	private Integer idEstatusClasificacion;

	@Column(name = "consecutivo")
	private String consecutivo;

	@Column(name = "descripcion")
	private String descripcion;

	@Column(name = "clasificacion_covaf")
	private String  clasificacionCovaf;
	

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="clasificacion_covaf", referencedColumnName="clasificacion_covaf", nullable=false, insertable=false, updatable=false)
	private Clasificacion clasificacionDescCovaf;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="clasificacion_infonavit", referencedColumnName="clasificacion_covaf", nullable=false, insertable=false, updatable=false)
	private Clasificacion clasificacionDescInfonavit;

	@Column(name = "clasificacion_infonavit")
	private String clasificacionInfonavit;
	
	@Column(name = "id_usuario")
	private Integer idUsuario;

	@ManyToOne(fetch=FetchType.LAZY )
	@JoinColumn(name="id_usuario", nullable=false, insertable=false, updatable=false)
	private SecurityUser securityUser;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="id_estatus_clasificacion", nullable=false, insertable=false, updatable=false)
	private EstatusClasificacion estatusClasificacion;
	
	@Column(name = "clave_portafolio")
	private String  clavePortafolio;
	

	public EstatusClasificacion getEstatusClasificacion() {
		return estatusClasificacion;
	}

	public void setEstatusClasificacion(EstatusClasificacion estatusClasificacion) {
		this.estatusClasificacion = estatusClasificacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdClasificacionCovaf() {
		return idClasificacionCovaf;
	}

	public void setIdClasificacionCovaf(Integer idClasificacionCovaf) {
		this.idClasificacionCovaf = idClasificacionCovaf;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Integer getIdEstatusClasificacion() {
		return idEstatusClasificacion;
	}

	public void setIdEstatusClasificacion(Integer idEstatusClasificacion) {
		this.idEstatusClasificacion = idEstatusClasificacion;
	}

	public String getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(String consecutivo) {
		this.consecutivo = consecutivo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getClasificacionCovaf() {
		return clasificacionCovaf;
	}

	public void setClasificacionCovaf(String clasificacionCovaf) {
		this.clasificacionCovaf = clasificacionCovaf;
	}

	public String getClasificacionInfonavit() {
		return clasificacionInfonavit;
	}

	public void setClasificacionInfonavit(String clasificacionInfonavit) {
		this.clasificacionInfonavit = clasificacionInfonavit;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public SecurityUser getSecurityUser() {
		return securityUser;
	}

	public void setSecurityUser(SecurityUser securityUser) {
		this.securityUser = securityUser;
	}

	public Clasificacion getClasificacionDescCovaf() {
		return clasificacionDescCovaf;
	}

	public void setClasificacionDescCovaf(Clasificacion clasificacionDescCovaf) {
		this.clasificacionDescCovaf = clasificacionDescCovaf;
	}

	public Clasificacion getClasificacionDescInfonavit() {
		return clasificacionDescInfonavit;
	}

	public void setClasificacionDescInfonavit(Clasificacion clasificacionDescInfonavit) {
		this.clasificacionDescInfonavit = clasificacionDescInfonavit;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}



}