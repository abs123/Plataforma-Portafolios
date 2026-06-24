package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.GarantiaPrestamoValores;

public class PrestamoValoresVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long id;
	
	private String clavePortafolio;
	
	private Long idCrims;
	
	private String status;
	
	private String tipoValor;
	
	private String emisora;
	
	private String serie;
	
	private String tipoMovimiento;
	
	private Date fechaOperacion;
	
	private Date fechaVencimiento;
	
	private Date fechaLiquidacion;
	
	private String contraparte;
	
	private Double titulos;
	
	private Double comision;
	
	private Double impuesto;
	
	private String usuario;
	
	private Double montoPremio;
	
	private Double aforo;
	
	private Double precio;
	
	private Double tasa;
	
	private List<GarantiaPrestamoValores> garantiasPrestamoValores;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public Long getIdCrims() {
		return idCrims;
	}

	public void setIdCrims(Long idCrims) {
		this.idCrims = idCrims;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	public Date getFechaOperacion() {
		return fechaOperacion;
	}

	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	public String getContraparte() {
		return contraparte;
	}

	public void setContraparte(String contraparte) {
		this.contraparte = contraparte;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public Double getComision() {
		return comision;
	}

	public void setComision(Double comision) {
		this.comision = comision;
	}

	public Double getImpuesto() {
		return impuesto;
	}

	public void setImpuesto(Double impuesto) {
		this.impuesto = impuesto;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Double getMontoPremio() {
		return montoPremio;
	}

	public void setMontoPremio(Double montoPremio) {
		this.montoPremio = montoPremio;
	}

	public Double getAforo() {
		return aforo;
	}

	public void setAforo(Double aforo) {
		this.aforo = aforo;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public List<GarantiaPrestamoValores> getGarantiasPrestamoValores() {
		return garantiasPrestamoValores;
	}

	public void setGarantiasPrestamoValores(List<GarantiaPrestamoValores> garantiasPrestamoValores) {
		this.garantiasPrestamoValores = garantiasPrestamoValores;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "PrestamoValoresVO [id=" + id + ", idCrims=" + idCrims + ", status=" + status + "]";
	}
}
