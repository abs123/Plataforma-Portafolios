package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="clasificacion_bitacora")
public class ClasificacionBitacora implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "id_clasificacion_bitacora")
	private Long idClasificacionBitacora;
	
	@Column(name = "id_clasificacion_covaf")
	private Integer idClasificacionCovaf;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha")
	private Date fecha;

	@Column(name = "id_usuario_modifica")
	private Integer idUsuarioModifica;

	@Column(name = "id_estatus_clasificacion")
	private Integer idEstatusClasificacion;
	

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Long getIdClasificacionBitacora() {
		return idClasificacionBitacora;
	}

	public void setIdClasificacionBitacora(Long idClasificacionBitacora) {
		this.idClasificacionBitacora = idClasificacionBitacora;
	}

	public Integer getIdUsuarioModifica() {
		return idUsuarioModifica;
	}

	public void setIdUsuarioModifica(Integer idUsuarioModifica) {
		this.idUsuarioModifica = idUsuarioModifica;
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

	public Integer getIdClasificacionCovaf() {
		return idClasificacionCovaf;
	}

	public void setIdClasificacionCovaf(Integer idClasificacionCovaf) {
		this.idClasificacionCovaf = idClasificacionCovaf;
	}

}