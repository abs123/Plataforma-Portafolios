package com.pro.calculadoras.vo;

import java.util.Date;

public class DerechosAplicadosVO {

	private String fondo;
	
	private String derecho;
	
	private String cuenta;
	
	private String emisoraSerie;
	
	private String emisora;
	
	private String estatus;
	
	private String serie;
	
	private String nuevaEmisoraSerie;
	
	private String nuevaEmisora;
	
	private String nuevaSerie;
	
	private Integer cupon;
	
	private Integer nuevoCupon;
	
	private Integer posicion;
	
	private Integer nuevaPosicion;

	private Double precio;

	private Double premio;
	
	private Double razon;
	
	private Double importeBruto;
	
	private Double importeNeto;
	
	private Double impuesto;
	
	private Double porcientoPosicion;
	
    //acciones nuevas
	private Integer acciones;
	
	private Date exCupon;
	
	private Date liquidacion;
	
	private Date fechaArchivo;
	
	private String cliente;

	public String getFondo() {
		return fondo;
	}

	public String getDerecho() {
		return derecho;
	}

	public String getCuenta() {
		return cuenta;
	}

	public String getEmisoraSerie() {
		return emisoraSerie;
	}

	public String getEmisora() {
		return emisora;
	}

	public String getSerie() {
		return serie;
	}

	public String getNuevaEmisoraSerie() {
		return nuevaEmisoraSerie;
	}

	public String getNuevaEmisora() {
		return nuevaEmisora;
	}

	public String getNuevaSerie() {
		return nuevaSerie;
	}

	public Integer getCupon() {
		return cupon;
	}

	public Integer getNuevoCupon() {
		return nuevoCupon;
	}

	public Integer getPosicion() {
		return posicion;
	}

	public Integer getNuevaPosicion() {
		return nuevaPosicion;
	}

	public Double getPrecio() {
		return precio;
	}

	public Double getRazon() {
		return razon;
	}

	public Double getImporteBruto() {
		return importeBruto;
	}

	public Double getImpuesto() {
		return impuesto;
	}

	public Double getPorcientoPosicion() {
		return porcientoPosicion;
	}

	public Integer getAcciones() {
		return acciones;
	}

	public Date getExCupon() {
		return exCupon;
	}

	public Date getLiquidacion() {
		return liquidacion;
	}

	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}

	public void setDerecho(String derecho) {
		this.derecho = derecho;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public void setEmisoraSerie(String emisoraSerie) {
		this.emisoraSerie = emisoraSerie;
	}

	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public void setNuevaEmisoraSerie(String nuevaEmisoraSerie) {
		this.nuevaEmisoraSerie = nuevaEmisoraSerie;
	}

	public void setNuevaEmisora(String nuevaEmisora) {
		this.nuevaEmisora = nuevaEmisora;
	}

	public void setNuevaSerie(String nuevaSerie) {
		this.nuevaSerie = nuevaSerie;
	}

	public void setCupon(Integer cupon) {
		this.cupon = cupon;
	}

	public void setNuevoCupon(Integer nuevoCupon) {
		this.nuevoCupon = nuevoCupon;
	}

	public void setPosicion(Integer posicion) {
		this.posicion = posicion;
	}

	public void setNuevaPosicion(Integer nuevaPosicion) {
		this.nuevaPosicion = nuevaPosicion;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public void setRazon(Double razon) {
		this.razon = razon;
	}

	public void setImporteBruto(Double importeBruto) {
		this.importeBruto = importeBruto;
	}

	public void setImpuesto(Double impuesto) {
		this.impuesto = impuesto;
	}

	public void setPorcientoPosicion(Double porcientoPosicion) {
		this.porcientoPosicion = porcientoPosicion;
	}

	public void setAcciones(Integer acciones) {
		this.acciones = acciones;
	}

	public void setExCupon(Date exCupon) {
		this.exCupon = exCupon;
	}

	public void setLiquidacion(Date liquidacion) {
		this.liquidacion = liquidacion;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getImporteNeto() {
		return importeNeto;
	}

	public void setImporteNeto(Double importeNeto) {
		this.importeNeto = importeNeto;
	}

	public Double getPremio() {
		return premio;
	}

	public void setPremio(Double premio) {
		this.premio = premio;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}	
	
	
}
