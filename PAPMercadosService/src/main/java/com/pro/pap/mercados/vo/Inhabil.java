package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Inhabil implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Date fecha;
	private String descripcion;
	private Boolean inhabil;
	private String fechaRaw;
	private Integer dias;
	
	public Inhabil(Date fecha, Integer dias, String descripcion) {
		super();
		this.fecha = fecha;
		this.descripcion = descripcion;
		this.dias = dias;
	}
	
	public Inhabil() {

	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Boolean getInhabil() {
		return inhabil;
	}
	public void setInhabil(Boolean inhabil) {
		this.inhabil = inhabil;
	}
	public String getFechaRaw() {
		return fechaRaw;
	}
	public void setFechaRaw(String fechaRaw) {
		
		this.fechaRaw = fechaRaw;
	}
	
	public Integer getDias() {
		return dias;
	}
	public void setDias(Integer dias) {
		this.dias = dias;
	}
	public void parseFechaRaw() throws Exception{
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		try{
//			this.fecha = sdf.parse("2016-04-01T18:50:06.483Z");
			this.fecha = sdf.parse(this.fechaRaw);
		}catch(Exception e){
			throw new Exception("Error al parsear la fecha: " + e.getMessage());		
		}
	}

	@Override
	public String toString() {
		return "Inhabil [fecha=" + fecha + ", descripcion=" + descripcion + ", inhabil=" + inhabil + ", fechaRaw="
				+ fechaRaw + ", dias=" + dias + "]";
	}
	
	
	
	
}
