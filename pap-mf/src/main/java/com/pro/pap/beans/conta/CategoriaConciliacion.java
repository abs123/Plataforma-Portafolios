package com.pro.pap.beans.conta;

import java.util.List;

import com.pro.pap.mercados.vo.Conciliacion;

public class CategoriaConciliacion {
	private String categoria;
	private List<Conciliacion> cuentasInfonavit;
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public List<Conciliacion> getCuentasInfonavit() {
		return cuentasInfonavit;
	}
	public void setCuentasInfonavit(List<Conciliacion> cuentasInfonavit) {
		this.cuentasInfonavit = cuentasInfonavit;
	}
}
