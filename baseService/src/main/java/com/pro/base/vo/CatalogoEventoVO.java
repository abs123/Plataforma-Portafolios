package com.pro.base.vo;

import java.io.Serializable;
import java.util.Date;

public class CatalogoEventoVO implements Serializable {
	private static final long serialVersionUID = 0L;
	
	private int idEvento;
    private String nombre;     
    private String descripcion;
    private String codigo;
	private  Integer activo;
	private Date fechaModificacion;
	private String usuario;
	private Integer idUsuario;
	
	
	public int getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(int idEvento) {
		this.idEvento = idEvento;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public Integer getActivo() {
		return activo;
	}
	public void setActivo(Integer activo) {
		this.activo = activo;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	@Override
	public String toString() {
		return "CatalogoEventoVO [idEvento=" + idEvento + ", nombre=" + nombre + ", descripcion=" + descripcion
				+ ", codigo=" + codigo + ", activo=" + activo + ", fechaModificacion=" + fechaModificacion
				+ ", usuario=" + usuario + ", idUsuario=" + idUsuario + "]";
	}

	
	

}
