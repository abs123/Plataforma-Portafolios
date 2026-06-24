package com.pro.calculadoras.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name="vectoranalitico24h")
@IdClass(VectorAnalitico24HValmerId.class)
public class VectorAnalitico24HValmer {
	
	@Id
	@Column(name = "fecha_archivo")
	private Date fechaArchivo;
	
	@Id
	@Column(name = "tv")
	private String tv;
	
	@Id
	@Column(name = "emisora")
	private String emisora;
	
	@Id
	@Column(name = "serie")
	private String serie;
	
	@Column(name = "precio_limpio")
	private Double precioLimpio;
	
	@Column(name = "precio_sucio")
	private Double precioSucio;
	
	@Column(name = "intereses_acumulados")
	private Double interesesAcumulados;
	
	@Column(name = "cupon_actual")
	private Double cuponActual;
	
	@Column(name = "sobretasa")
	private Double sobretasa;
	
	@Column(name = "tasa_rendimiento")
	private Double tasaRendimiento;
	
	public Date getFechaArchivo() {
		return fechaArchivo;
	}
	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}
	public String getTv() {
		return tv;
	}
	public void setTv(String tv) {
		this.tv = tv;
	}
	public String getEmisora() {
		return emisora;
	}
	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public Double getPrecioLimpio() {
		return precioLimpio;
	}
	public void setPrecioLimpio(Double precioLimpio) {
		this.precioLimpio = precioLimpio;
	}
	public Double getPrecioSucio() {
		return precioSucio;
	}
	public void setPrecioSucio(Double precioSucio) {
		this.precioSucio = precioSucio;
	}
	public Double getInteresesAcumulados() {
		return interesesAcumulados;
	}
	public void setInteresesAcumulados(Double interesesAcumulados) {
		this.interesesAcumulados = interesesAcumulados;
	}
	public Double getCuponActual() {
		return cuponActual;
	}
	public void setCuponActual(Double cuponActual) {
		this.cuponActual = cuponActual;
	}
	public Double getSobretasa() {
		return sobretasa;
	}
	public void setSobretasa(Double sobretasa) {
		this.sobretasa = sobretasa;
	}
	public Double getTasaRendimiento() {
		return tasaRendimiento;
	}
	public void setTasaRendimiento(Double tasaRendimiento) {
		this.tasaRendimiento = tasaRendimiento;
	}
	
}
