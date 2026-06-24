package com.pro.pap.mercados.vo;

import java.util.Date;

public class TipoCambioVO {
	

	private Integer idTipoCambio;

	private Date fecha;
	
	private Date fechaTipoCambio;
	
	private String moneda;

	private Integer idUsuario;
	
	private Double valor;
	
	public TipoCambioVO(){
		
	}
	
	public TipoCambioVO(Date fechaTipoCambio, String moneda){
		this.fechaTipoCambio = fechaTipoCambio;
		this.moneda = moneda;
		this.valor = 0.0;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public Integer getIdTipoCambio() {
		return idTipoCambio;
	}

	public void setIdTipoCambio(Integer idTipoCambio) {
		this.idTipoCambio = idTipoCambio;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Date getFechaTipoCambio() {
		return fechaTipoCambio;
	}

	public void setFechaTipoCambio(Date fechaTipoCambio) {
		this.fechaTipoCambio = fechaTipoCambio;
	}

	public String getMoneda() {
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	@Override
	public String toString() {
		return "TipoCambioVO [fechaTipoCambio=" + fechaTipoCambio + ", moneda=" + moneda + ", valor=" + valor + "]";
	}


	
}
