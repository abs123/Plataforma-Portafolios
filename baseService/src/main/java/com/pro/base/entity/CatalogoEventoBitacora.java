package com.pro.base.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity
@Table(name = "cat_evento_bitacora")
public class CatalogoEventoBitacora {

	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_evento")
	private int id;

	
    private String nombre;     
    
    private String descripcion;
    @Column(name = "codigo_transaccion")
    private String codigo;
    
	@Column (name = "activo",nullable = true)
	private  Integer activo;
	
	@Column (name = "fecha_ultima_actualizacion",nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaModificacion;

	@Transient
	private Integer idUsuario;
	
	@Column(name="usuario")
	private String usuario;
	
	@Column(name="acronimo")
	private String acronimo;

    // Getters and setters
	 
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	@Override
	public String toString() {
		return "CatEvento [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", codigo=" + codigo
				+ ", activo=" + activo + ", fechaModificacion=" + fechaModificacion + ", idUsuario=" + idUsuario
				+ ", usuario=" + usuario + ", acronimo=" + acronimo + "]";
	}


	
}
