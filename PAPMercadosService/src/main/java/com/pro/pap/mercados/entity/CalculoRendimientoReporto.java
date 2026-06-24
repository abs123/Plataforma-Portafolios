package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="calculo_rendimiento_reporto")
public class CalculoRendimientoReporto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_calculo_rendimeinto")
	private Long idCalculoRendimientoReporto;
	@Column(name="valor_razonable_t_menos_1")
	private Double valorRazonableTMenosUno;
	@Column(name="CR_t1")
	private Double crT1;
	@Column(name="valor_razonable_t1")
	private Double valorRazonableT1;
	@Column(name="vencimiento_t1")
	private Double vencimientoT1;
	@Column(name="numerado")
	private Double numerador;
	@Column(name="denominador")
	private Double denominador;
	@Column(name="rendimienro")
	private Double rendimiento;
	@Column(name="fecha")
	private java.util.Date fecha;
	
	public Long getIdCalculoRendimientoReporto() {
		return idCalculoRendimientoReporto;
	}
	public void setIdCalculoRendimientoReporto(Long idCalculoRendimientoReporto) {
		this.idCalculoRendimientoReporto = idCalculoRendimientoReporto;
	}
	public Double getValorRazonableTMenosUno() {
		return valorRazonableTMenosUno;
	}
	public void setValorRazonableTMenosUno(Double valorRazonableTMenosUno) {
		this.valorRazonableTMenosUno = valorRazonableTMenosUno;
	}
	public Double getCrT1() {
		return crT1;
	}
	public void setCrT1(Double crT1) {
		this.crT1 = crT1;
	}
	public Double getValorRazonableT1() {
		return valorRazonableT1;
	}
	public void setValorRazonableT1(Double valorRazonableT1) {
		this.valorRazonableT1 = valorRazonableT1;
	}
	public Double getVencimientoT1() {
		return vencimientoT1;
	}
	public void setVencimientoT1(Double vencimientoT1) {
		this.vencimientoT1 = vencimientoT1;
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
	public java.util.Date getFecha() {
		return fecha;
	}
	public void setFecha(java.util.Date fecha) {
		this.fecha = fecha;
	}
	
	
	
	
	

}
