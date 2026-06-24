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
@Table(name="bitacora_conciliacion_valores")
public class BitacoraConciliacionValores implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY )	
	@Column(name = "id_bitacora_conciliacion_valores")
	private Long idBitacoraConciliacionValores;

	@Temporal(value = TemporalType.DATE)
	@Column(name = "fecha")
	private Date fecha;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha_ejecucion")
	private Date fechaEjeucion;

	@Column(name = "estatus")
	private String estatus;

	@ManyToOne(fetch=FetchType.LAZY )
	@JoinColumn(name="id_usuario")
	private SecurityUser usuario;

	@Column(name="id_usuario", insertable = false, updatable = false)
	private Integer idUsuario;

	@Column(name = "ruta_documento")
	private String rutaDocumento;

	@Column(name = "genero_error")
	private Boolean generoError;	

	@Column(name="comentario")
	private String comentario;
	
	
	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Long getIdBitacoraConciliacionValores() {
		return idBitacoraConciliacionValores;
	}

	public void setIdBitacoraConciliacionValores(Long idBitacoraConciliacionValores) {
		this.idBitacoraConciliacionValores = idBitacoraConciliacionValores;
	}

	public Date getFechaEjeucion() {
		return fechaEjeucion;
	}

	public void setFechaEjeucion(Date fechaEjeucion) {
		this.fechaEjeucion = fechaEjeucion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public SecurityUser getUsuario() {
		return usuario;
	}

	public void setUsuario(SecurityUser usuario) {
		this.usuario = usuario;
	}

	public String getRutaDocumento() {
		return rutaDocumento;
	}

	public void setRutaDocumento(String rutaDocumento) {
		this.rutaDocumento = rutaDocumento;
	}

	public Boolean getGeneroError() {
		return generoError;
	}

	public void setGeneroError(Boolean generoError) {
		this.generoError = generoError;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}