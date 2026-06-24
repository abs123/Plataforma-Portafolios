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
@Table(name="asiento_bitacora")
public class AsientoBitacora implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "id_asientos_bitacora")
	private Long idAsientoBitacora;

	@Column(name = "id_usuario_modifica")
	private Integer idUsuarioModifica;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha")
	private Date fecha;

	@Column(name = "id_estatus_asiento")
	private Integer idEstatusAsiento;
	
	@Column(name = "id_asiento_covaf")
	private Integer idAsientoCovaf;

	@ManyToOne(fetch=FetchType.LAZY )
	@JoinColumn(name="id_usuario_modifica", nullable=false, insertable=false, updatable=false)
	private SecurityUser securityUser;

	public SecurityUser getSecurityUser() {
		return securityUser;
	}

	public void setSecurityUser(SecurityUser securityUser) {
		this.securityUser = securityUser;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Long getIdAsientoBitacora() {
		return idAsientoBitacora;
	}

	public void setIdAsientoBitacora(Long idAsientoBitacora) {
		this.idAsientoBitacora = idAsientoBitacora;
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

	public Integer getIdEstatusAsiento() {
		return idEstatusAsiento;
	}

	public void setIdEstatusAsiento(Integer idEstatusAsiento) {
		this.idEstatusAsiento = idEstatusAsiento;
	}

	public Integer getIdAsientoCovaf() {
		return idAsientoCovaf;
	}

	public void setIdAsientoCovaf(Integer idAsientoCovaf) {
		this.idAsientoCovaf = idAsientoCovaf;
	}

}