package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "mejor_ejecucion")
public class MejorEjecucion {
	@EmbeddedId
	private MejorEjecucionPK mejorEjecucionPK;

	@Column(name = "tipo_movimiento")
	private String tipoMovimeinto;
	@Column(name = "tipo_valor")
	private String tipoValor;
	@Column(name = "emisora")
	private String emisora;
	@Column(name = "serie")
	private String serie;
	@Column(name = "precio_anterior")
	private double precioAnterior;
	@Column(name = "desviacion")
	private double desviacion;
	@Column(name = "rango")
	private double rango;
	@Column(name = "precio_minimo")
	private double precioMinimo;
	@Column(name = "precio_maximo")
	private double precioMaximo;
	@Column(name = "precio_actual")
	private double precioActual;
	@Column(name = "Observacion")
	private String observacion;
	@Column(name = "precio_promedio")
	private double precioPromedio;

	public MejorEjecucionPK getMejorEjecucionPK() {
		return mejorEjecucionPK;
	}

	public void setMejorEjecucionPK(MejorEjecucionPK mejorEjecucionPK) {
		this.mejorEjecucionPK = mejorEjecucionPK;
	}



	public String getTipoMovimeinto() {
		return tipoMovimeinto;
	}

	public void setTipoMovimeinto(String tipoMovimeinto) {
		this.tipoMovimeinto = tipoMovimeinto;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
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

	public double getPrecioAnterior() {
		return precioAnterior;
	}

	public void setPrecioAnterior(double precioAnterior) {
		this.precioAnterior = precioAnterior;
	}

	public double getDesviacion() {
		return desviacion;
	}

	public void setDesviacion(double desviacion) {
		this.desviacion = desviacion;
	}

	public double getRango() {
		return rango;
	}

	public void setRango(double rango) {
		this.rango = rango;
	}

	public double getPrecioMinimo() {
		return precioMinimo;
	}

	public void setPrecioMinimo(double precioMinimo) {
		this.precioMinimo = precioMinimo;
	}

	public double getPrecioMaximo() {
		return precioMaximo;
	}

	public void setPrecioMaximo(double precioMaximo) {
		this.precioMaximo = precioMaximo;
	}

	public double getPrecioActual() {
		return precioActual;
	}

	public void setPrecioActual(double precioActual) {
		this.precioActual = precioActual;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public double getPrecioPromedio() {
		return precioPromedio;
	}

	public void setPrecioPromedio(double precioPromedio) {
		this.precioPromedio = precioPromedio;
	}
	
	

}
