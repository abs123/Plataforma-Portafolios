package com.pro.pap.mercados.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="prestamos_valores")
public class PrestamoValores {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Column(name = "clave_portafolio", nullable = false)
	private String clavePortafolio;
	
	@Column(name = "id_crims", nullable = false)
	private Long idCrims;
	
	@Column(name = "status", nullable = false)
	private String status;
	
	@Column(name = "tipo_valor", nullable = false)
	private String tipoValor;
	
	@Column(name = "emisora", nullable = false)
	private String emisora;
	
	@Column(name = "serie", nullable = false)
	private String serie;
	
	@Column(name = "tipo_movimiento", nullable = false)
	private String tipoMovimiento;
	
	@Column(name = "fecha_operacion", nullable = false)
	private Date fechaOperacion;
	
	@Column(name = "fecha_vencimiento", nullable = false)
	private Date fechaVencimiento;
	
	@Column(name = "fecha_liquidacion", nullable = false)
	private Date fechaLiquidacion;
	
	@Column(name = "contraparte", nullable = false)
	private String contraparte;
	
	@Column(name = "titulos", nullable = false)
	private Double titulos;
	
	@Column(name = "comision", nullable = false)
	private Double comision;
	
	@Column(name = "impuesto", nullable = false)
	private Double impuesto;
	
	@Column(name = "usuario", nullable = false)
	private String usuario;
	
	@Column(name = "monto_premio", nullable = false)
	private Double montoPremio;
	
	@Column(name = "aforo", nullable = false)
	private Double aforo;
	
	@Column(name = "precio", nullable = false)
	private Double precio;
	
	@Column(name = "tasa", nullable = false)
	private Double tasa;
	
	@Transient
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

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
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
	
}
