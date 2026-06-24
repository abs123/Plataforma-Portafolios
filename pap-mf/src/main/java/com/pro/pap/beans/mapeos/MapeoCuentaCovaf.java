package com.pro.pap.beans.mapeos;

public class MapeoCuentaCovaf {
	private Long id;
	private String cuentaInfonavit;
	private String cuentaCovaf;
	private String descripcion;
	private String movimiento;
	private boolean bConciliacionCovaf;
	private String categoria;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCuentaInfonavit() {
		return cuentaInfonavit;
	}
	public void setCuentaInfonavit(String cuentaInfonavit) {
		this.cuentaInfonavit = cuentaInfonavit;
	}
	public String getCuentaCovaf() {
		return cuentaCovaf;
	}
	public void setCuentaCovaf(String cuentaCovaf) {
		this.cuentaCovaf = cuentaCovaf;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getMovimiento() {
		return movimiento;
	}
	public void setMovimiento(String movimiento) {
		this.movimiento = movimiento;
	}
	public boolean isbConciliacionCovaf() {
		return bConciliacionCovaf;
	}
	public void setbConciliacionCovaf(boolean bConciliacionCovaf) {
		this.bConciliacionCovaf = bConciliacionCovaf;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	
}
