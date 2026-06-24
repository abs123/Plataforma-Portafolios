package com.pro.pap.mercados.vo;


public class MejorEjecucionVO {
	
	
	private MejorEjecucionPKVO mejorEjecucionPK;
	
	private String tipoMovimeinto;
	private String tipoValor;
	private String emisora;
	private String serie;
	private double precioAnterior;
	private double desviacion;
	private double rango;
	private double precioMinimo;
	private double precioMaximo;
	private double precioActual;
	private double precioPromedio;
	private String observacion;

	public MejorEjecucionPKVO getMejorEjecucionPK() {
		return mejorEjecucionPK;
	}

	public void setMejorEjecucionPK(MejorEjecucionPKVO mejorEjecucionPK) {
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
