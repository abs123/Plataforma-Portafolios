package com.pro.pap.mercados.vo;

import java.util.Date;



public class DocumentoVO {
	
	private Integer idDocumento;
	private Integer idMejorEjecucion;
	private Date fechaCreacion;
	private Integer tipoDocumento;
	private String nombre;
	private String ruta;
	private Integer idUsuarioSubio;
	
	public Integer getIdDocumento() {
		return idDocumento;
	}
	public void setIdDocumento(Integer idDocumento) {
		this.idDocumento = idDocumento;
	}
	public Integer getIdMejorEjecucion() {
		return idMejorEjecucion;
	}
	public void setIdMejorEjecucion(Integer idMejorEjecucion) {
		this.idMejorEjecucion = idMejorEjecucion;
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
	public Integer getIdUsuarioSubio() {
		return idUsuarioSubio;
	}
	public void setIdUsuarioSubio(Integer idUsuarioSubio) {
		this.idUsuarioSubio = idUsuarioSubio;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
		result = prime * result + ((ruta == null) ? 0 : ruta.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DocumentoVO other = (DocumentoVO) obj;
		if (nombre == null) {
			if (other.nombre != null)
				return false;
		} else if (!nombre.equals(other.nombre))
			return false;
		if (ruta == null) {
			if (other.ruta != null)
				return false;
		} else if (!ruta.equals(other.ruta))
			return false;
		return true;
	}
	
	
	

}
