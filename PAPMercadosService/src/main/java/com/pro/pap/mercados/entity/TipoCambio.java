package com.pro.pap.mercados.entity;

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
@Table(name="tipo_cambio")
public class TipoCambio {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_tipo_cambio")
	private Integer idTipoCambio;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "fecha", nullable = false)
	private Date fecha;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "fecha_tipo_cambio", nullable = false)
	private Date fechaTipoCambio;
	
	@Column(name = "moneda", nullable = false)
	private String moneda;

	@Column(name = "id_usuario", nullable = false)
	private Integer idUsuario;

	@Column(name = "valor", nullable = false)
	private Double valor;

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

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	@Override
	public String toString() {
		return "TipoCambio [fechaTipoCambio=" + fechaTipoCambio + ", moneda=" + moneda + ", valor=" + valor + "]";
	}
	
	
}
