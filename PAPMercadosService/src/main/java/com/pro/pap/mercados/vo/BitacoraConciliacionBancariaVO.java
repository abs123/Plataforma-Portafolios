package com.pro.pap.mercados.vo;

import java.util.Date;

 
public class BitacoraConciliacionBancariaVO {
	
	
	private Date fechaArchivo;
	private Date fechaModificacion;
	private Boolean estatus;
	private String conciliacionBancaria;
	private String documentosBa;
	private String usuarioModifica;
	private Integer page;
	private String sFechaArchivo;
	private String sFechaModificacion;
	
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
	public Boolean isEstatus() {
		return estatus;
	}
	public void setEstatus(Boolean estatus) {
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
	public Integer getPage() {
		return page;
	}
	public void setPage(Integer page) {
		this.page = page;
	}
	public String getsFechaArchivo() {
		return sFechaArchivo;
	}
	public void setsFechaArchivo(String sFechaArchivo) {
		this.sFechaArchivo = sFechaArchivo;
	}
	public String getsFechaModificacion() {
		return sFechaModificacion;
	}
	public void setsFechaModificacion(String sFechaModificacion) {
		this.sFechaModificacion = sFechaModificacion;
	}
	
	
	

}
