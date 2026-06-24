package com.pro.calculadoras.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Entity
@Table(name="vectoranalitico24h")
@IdClass(VectorAnalitico24H.class)
public class VectorAnalitico24H  implements Serializable {
	private static final long serialVersionUID = 1L;
	 
	@Column(name = "Fecha_archivo")
	private Date fechaArchivo;

	@Id
	@Column(name = "tv")
	private String tv;

	@Id
	@Column(name = "emisora")
	private String emisora;
	 
	@Column(name = "serie")
	private String serie;
	
	@Column(name = "moneda_emision")
	private String moneda;
	
	@Column(name = "Fitch")
	private String calificacion;
		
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
 
	private Double sobretasaMax;
	
	private Double sobretasaProm;
	
 
	private Double sobretasaMin;
	
	
	@Column(name = "tasa_rendimiento")
	private Double tasaRendimiento;
	
	
	
	private int totinstrumentos;
	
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
	public String getMoneda() {
		return moneda;
	}
	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}
	public String getCalificacion() {
		return calificacion;
	}
	public void setCalificacion(String calificacion) {
		this.calificacion = calificacion;
	}
	public int getTotinstrumentos() {
		return totinstrumentos;
	}
	public void setTotinstrumentos(int totinstrumentos) {
		this.totinstrumentos = totinstrumentos;
	}
	public Double getSobretasaMax() {
		return sobretasaMax;
	}
	public void setSobretasaMax(Double sobretasaMax) {
		this.sobretasaMax = sobretasaMax;
	}
	public Double getSobretasaMin() {
		return sobretasaMin;
	}
	public void setSobretasaMin(Double sobretasaMin) {
		this.sobretasaMin = sobretasaMin;
	}
	public Double getSobretasaProm() {
		return sobretasaProm;
	}
	public void setSobretasaProm(Double sobretasaProm) {
		this.sobretasaProm = sobretasaProm;
	}	
	
}
