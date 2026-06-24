package com.pro.pap.mercados.vo;

import java.util.Date;

public class CarteraLiquidadaVO {
	
	private Integer idCarteraLiquidada;
	
	private Date fecha;

	private Date fechaCarteraLiquidada;
	
	private Date fechaOperacion;
	
	private String bolsa;
	
	private Double monto;
	
	private Double montoCartera;

	private Double montoPDF;
	
	private Double montoPDFOriginal;
	
	private Double diferencia;
	
	private Integer idUsuario;
	
	private TipoCambioVO tipoCambioVO;
	
	public CarteraLiquidadaVO(){
		
	}
	
	public CarteraLiquidadaVO(Date fechaCarteraLiquidada, Double montoCartera, Double montoPDF){
		this.fechaCarteraLiquidada = fechaCarteraLiquidada;
		this.montoCartera = montoCartera;
		this.montoPDF = montoPDF;
	}

	public void setIdCarteraLiquidada(Integer idCarteraLiquidada) {
		this.idCarteraLiquidada = idCarteraLiquidada;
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

	public Double getMontoPDFOriginal() {
		return montoPDFOriginal;
	}

	public void setMontoPDFOriginal(Double montoPDFOriginal) {
		this.montoPDFOriginal = montoPDFOriginal;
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

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public TipoCambioVO getTipoCambioVO() {
		return tipoCambioVO;
	}

	public void setTipoCambioVO(TipoCambioVO tipoCambioVO) {
		this.tipoCambioVO = tipoCambioVO;
	}

	@Override
	public String toString() {
		return "CarteraLiquidadaVO [fechaCarteraLiquidada=" + fechaCarteraLiquidada + ", bolsa=" + bolsa + 
				", montoCartera=" + montoCartera + ", montoPDF=" + montoPDF + ", diferencia=" + diferencia + 
				", idUsuario=" + idUsuario + "]";
	}
}
