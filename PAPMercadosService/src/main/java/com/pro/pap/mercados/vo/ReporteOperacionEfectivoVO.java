package com.pro.pap.mercados.vo;

import java.util.List;


public class ReporteOperacionEfectivoVO {

    private List<PortafolioMovimientoVO> operaciones;
    
    private List<PortafolioMovimientoVO> retenciones;
    
    private List<PortafolioMovimientoVO> derechos;

    private Double saldoFinal;

    private Integer cuentaEfectivo;

    private String nombreFiscal;

    private Double totalAbonos;

    private Double totalCargos;
    
    private Double totalSaldoBalance;

    private Double saldoInicial;

	public List<PortafolioMovimientoVO> getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(List<PortafolioMovimientoVO> operaciones) {
		this.operaciones = operaciones;
	}

	public List<PortafolioMovimientoVO> getRetenciones() {
		return retenciones;
	}

	public void setRetenciones(List<PortafolioMovimientoVO> retenciones) {
		this.retenciones = retenciones;
	}

	public List<PortafolioMovimientoVO> getDerechos() {
		return derechos;
	}

	public void setDerechos(List<PortafolioMovimientoVO> derechos) {
		this.derechos = derechos;
	}

	public Double getSaldoFinal() {
		return saldoFinal;
	}

	public void setSaldoFinal(Double saldoFinal) {
		this.saldoFinal = saldoFinal;
	}

	public Integer getCuentaEfectivo() {
		return cuentaEfectivo;
	}

	public void setCuentaEfectivo(Integer cuentaEfectivo) {
		this.cuentaEfectivo = cuentaEfectivo;
	}

	public String getNombreFiscal() {
		return nombreFiscal;
	}

	public void setNombreFiscal(String nombreFiscal) {
		this.nombreFiscal = nombreFiscal;
	}

	public Double getTotalAbonos() {
		return totalAbonos;
	}

	public void setTotalAbonos(Double totalAbonos) {
		this.totalAbonos = totalAbonos;
	}

	public Double getTotalCargos() {
		return totalCargos;
	}

	public void setTotalCargos(Double totalCargos) {
		this.totalCargos = totalCargos;
	}

	public Double getTotalSaldoBalance() {
		return totalSaldoBalance;
	}

	public void setTotalSaldoBalance(Double totalSaldoBalance) {
		this.totalSaldoBalance = totalSaldoBalance;
	}

	public Double getSaldoInicial() {
		return saldoInicial;
	}

	public void setSaldoInicial(Double saldoInicial) {
		this.saldoInicial = saldoInicial;
	}
    
}
