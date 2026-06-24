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
@Table(name="cartera_liquidada")
public class CarteraLiquidada {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cartera_liquidada", nullable = false)
	private Integer idCarteraLiquidada;

	@Column(name = "fecha" )
	@Temporal(TemporalType.TIMESTAMP)
	private Date fecha;

	@Column(name = "fecha_cartera_liquidada" )
	@Temporal(TemporalType.DATE)
	private Date fechaCarteraLiquidada;

	@Column(name = "bolsa" )
	private String bolsa;

	@Column(name = "monto" )
	private Double monto;

	@Column(name = "monto_cartera" )
	private Double montoCartera;

	@Column(name = "monto_pdf" )
	private Double montoPDF;

	@Column(name = "monto_pdf_original" )
	private Double montoPDFOriginal;

	@Column(name = "diferencia" )
	private Double diferencia;

	@Column(name = "id_usuario" )
	private Integer idUsuario;
	
	public CarteraLiquidada(){
		
	}
	
	public CarteraLiquidada(Date fechaCarteraLiquidada, Double montoCartera, Double montoPDF){
		this.fechaCarteraLiquidada = fechaCarteraLiquidada;
		this.montoCartera = montoCartera;
		this.montoPDF = montoPDF;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Date getFechaCarteraLiquidada() {
		return fechaCarteraLiquidada;
	}

	public void setFechaCarteraLiquidada(Date fechaCarteraLiquidada) {
		this.fechaCarteraLiquidada = fechaCarteraLiquidada;
	}

	public String getBolsa() {
		return bolsa;
	}

	public void setBolsa(String bolsa) {
		this.bolsa = bolsa;
	}

	public Double getMontoCartera() {
		return montoCartera;
	}

	public void setMontoCartera(Double montoCartera) {
		this.montoCartera = montoCartera;
	}

	public Double getMontoPDF() {
		return montoPDF;
	}

	public void setMontoPDF(Double montoPDF) {
		this.montoPDF = montoPDF;
	}

	public Double getDiferencia() {
		return diferencia;
	}

	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getIdCarteraLiquidada() {
		return idCarteraLiquidada;
	}	

	public void setIdCarteraLiquidada(Integer idCarteraLiquidada) {
		this.idCarteraLiquidada = idCarteraLiquidada;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Double getMontoPDFOriginal() {
		return montoPDFOriginal;
	}

	public void setMontoPDFOriginal(Double montoPDFOriginal) {
		this.montoPDFOriginal = montoPDFOriginal;
	}

	@Override
	public String toString() {
		return "CarteraLiquidada [fechaCarteraLiquidada=" + fechaCarteraLiquidada + ", monto=" + monto + "]";
	}


}
