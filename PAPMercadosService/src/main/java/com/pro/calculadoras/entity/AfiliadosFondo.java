package com.pro.calculadoras.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="AfiliadosFondo")
public class AfiliadosFondo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Afiliados_fondo_id")
	private Integer idAfiliadosFondos;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "Fecha", nullable = false)
	private Date fechaArchivo;
	
	@Column(name = "Fondo", nullable = false)
	private String fondo;
	
	@Column(name = "Num_afiliados")
	private Integer numeroAfiliados;
	
	@Column(name = "Usuarios_id", nullable = false)
	private Integer idUsuario;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "Fecha_actualizacion", nullable = false)
	private Date fecha;

	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}

	public Integer getNumeroAfiliados() {
		return numeroAfiliados;
	}

	public void setNumeroAfiliados(Integer numeroAfiliados) {
		this.numeroAfiliados = numeroAfiliados;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Integer getIdAfiliadosFondos() {
		return idAfiliadosFondos;
	}

	public void setIdAfiliadosFondos(Integer idAfiliadosFondos) {
		this.idAfiliadosFondos = idAfiliadosFondos;
	}

	@Override
	public String toString() {
		return "AfiliadosFondo [fechaArchivo=" + fechaArchivo + ", fondo="
				+ fondo + ", numeroAfiliados=" + numeroAfiliados + ", idUsuario=" + idUsuario + ", fecha=" + fecha
				+ "]";
	}	
}
