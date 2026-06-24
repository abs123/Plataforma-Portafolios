package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bitacora_conciliacion_bancaria")
public class BitacoraConciliacionBancaria {
	
	@Id
	@Column(name="fecha_archivo")
	private Date fechaArchivo;
	@Column(name="fecha_modificacion")
	private Date fechaModificacion;
	@Column(name="estatus")
	private boolean estatus;
	@Column(name="conciliacion_bancaria")
	private String conciliacionBancaria;
	@Column(name="documentos_ba")
	private String documentosBa;
	@Column(name="usuario_modifica")
	private String usuarioModifica;
	
	public Date getFechaArchivo() {
		return fechaArchivo;
	}
	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public boolean isEstatus() {
		return estatus;
	}
	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}
	public String getConciliacionBancaria() {
		return conciliacionBancaria;
	}
	public void setConciliacionBancaria(String conciliacionBancaria) {
		this.conciliacionBancaria = conciliacionBancaria;
	}
	public String getDocumentosBa() {
		return documentosBa;
	}
	public void setDocumentosBa(String documentosBa) {
		this.documentosBa = documentosBa;
	}
	public String getUsuarioModifica() {
		return usuarioModifica;
	}
	public void setUsuarioModifica(String usuarioModifica) {
		this.usuarioModifica = usuarioModifica;
	}
	
	
	

}
