package com.pro.pap.mercados.entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="performance_attribution")
public class PerformanceAttribution {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_performance_attribution")
	private Long idPerformanceAttribution;
    @Column(name="instrumento")
	private String instrumento;
    @Column(name="tipo_inver")
	private String tipoInver;
    @Column(name="emisora_serie")
	private String emisoraSerie;
    @Column(name="valor_mercado_t1")
	private Double valorMercadoT1;
    @Column(name="valor_mercado_compra")
	private Double valorMercadoCompra;
    @Column(name="valor_mercado_derechos_compra")
	private Double valorMercadoDerechosCompra;
    @Column(name="valor_mercado_inicial")
	private Double valorMercadoInicial;
    @Column(name="valor_mercado_venta")
	private Double valorMercadoVenta;
    @Column(name="valor_mercado_derechos_venta")
    private Double valorMercadoDerechosVenta;
    @Column(name="valor_mercado_final")
	private Double valorMercadoFinal;
    @Column(name="flujo_derechos")
	private Double flujoDerechos;
    @Column(name="numerador")
	private Double numerador;
    @Column(name="denominador")
	private Double denominador;
    @Column(name="rendimiento")
	private Double rendimiento;
    @Column(name="valor_indice")
	private Double valorIndice;
    @Column(name="fecha")
    private java.util.Date fecha;
    
	public String getInstrumento() {
		return instrumento;
	}
	public void setInstrumento(String instrumento) {
		this.instrumento = instrumento;
	}
	public String getTipoInver() {
		return tipoInver;
	}
	public void setTipoInver(String tipoInver) {
		this.tipoInver = tipoInver;
	}
	public String getEmisoraSerie() {
		return emisoraSerie;
	}
	public void setEmisoraSerie(String emisoraSerie) {
		this.emisoraSerie = emisoraSerie;
	}
	public Double getValorMercadoT1() {
		return valorMercadoT1;
	}
	public void setValorMercadoT1(Double valorMercadoT1) {
		this.valorMercadoT1 = valorMercadoT1;
	}
	public Double getValorMercadoCompra() {
		return valorMercadoCompra;
	}
	public void setValorMercadoCompra(Double valorMercadoCompra) {
		this.valorMercadoCompra = valorMercadoCompra;
	}

	
	public Double getValorMercadoDerechosCompra() {
		return valorMercadoDerechosCompra;
	}
	public void setValorMercadoDerechosCompra(Double valorMercadoDerechosCompra) {
		this.valorMercadoDerechosCompra = valorMercadoDerechosCompra;
	}
	public Double getValorMercadoInicial() {
		return valorMercadoInicial;
	}
	public void setValorMercadoInicial(Double valorMercadoInicial) {
		this.valorMercadoInicial = valorMercadoInicial;
	}
	public Double getValorMercadoVenta() {
		return valorMercadoVenta;
	}
	public void setValorMercadoVenta(Double valorMercadoVenta) {
		this.valorMercadoVenta = valorMercadoVenta;
	}
	public Double getValorMercadoFinal() {
		return valorMercadoFinal;
	}
	public void setValorMercadoFinal(Double valorMercadoFinal) {
		this.valorMercadoFinal = valorMercadoFinal;
	}
	public Double getFlujoDerechos() {
		return flujoDerechos;
	}
	public void setFlujoDerechos(Double flujoDerechos) {
		this.flujoDerechos = flujoDerechos;
	}
	public Double getNumerador() {
		return numerador;
	}
	public void setNumerador(Double numerador) {
		this.numerador = numerador;
	}
	public Double getDenominador() {
		return denominador;
	}
	public void setDenominador(Double denominador) {
		this.denominador = denominador;
	}
	public Double getRendimiento() {
		return rendimiento;
	}
	public void setRendimiento(Double rendimiento) {
		this.rendimiento = rendimiento;
	}
	public Double getValorIndice() {
		return valorIndice;
	}
	public void setValorIndice(Double valorIndice) {
		this.valorIndice = valorIndice;
	}
	public java.util.Date getFecha() {
		return fecha;
	}
	public void setFecha(java.util.Date fecha) {
		this.fecha = fecha;
	}
	public Double getValorMercadoDerechosVenta() {
		return valorMercadoDerechosVenta;
	}
	public void setValorMercadoDerechosVenta(Double valorMercadoDerechosVenta) {
		this.valorMercadoDerechosVenta = valorMercadoDerechosVenta;
	}
	public Long getIdPerformanceAttribution() {
		return idPerformanceAttribution;
	}
	public void setIdPerformanceAttribution(Long idPerformanceAttribution) {
		this.idPerformanceAttribution = idPerformanceAttribution;
	}
	
	



}
