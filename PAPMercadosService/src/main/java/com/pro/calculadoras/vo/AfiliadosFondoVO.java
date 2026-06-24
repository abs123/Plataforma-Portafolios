package com.pro.calculadoras.vo;

import java.util.Date;

public class AfiliadosFondoVO {
	
	private Integer idAfiliadosFondo;	
	
	private Date fechaArchivo;
	
	private String fondo;
	
	private Integer numeroAfiliados;
	
	private Integer idUsuario;
	
	private Date fecha;

	/*
	 * Constructores
	 * 
	 */
	public AfiliadosFondoVO(Date fechaArchivo, String fondo, Integer numeroAfiliados, Date fecha) {
		super();
		this.fechaArchivo = fechaArchivo;
		this.fondo = fondo;
		this.numeroAfiliados = numeroAfiliados;
		this.fecha = fecha;
	}
	
	public AfiliadosFondoVO(){
		
	}
	
	public AfiliadosFondoVO(Date fechaArchivo, String fondo){
		this.fechaArchivo = fechaArchivo;
		this.fondo = fondo;		
		this.numeroAfiliados = 0;
	}
	
	/*
	 *Getters and setters
	 */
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

	public Integer getIdAfiliadosFondo() {
		return idAfiliadosFondo;
	}

	public void setIdAfiliadosFondo(Integer idAfiliadosFondo) {
		this.idAfiliadosFondo = idAfiliadosFondo;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AfiliadosFondoVO [fechaArchivo=");
		builder.append(fechaArchivo);
		builder.append(", fondo=");
		builder.append(fondo);
		builder.append(", numeroAfiliados=");
		builder.append(numeroAfiliados);
		builder.append(", fecha=");
		builder.append(fecha);
		builder.append("]");
		return builder.toString();
	}
	
	
}
