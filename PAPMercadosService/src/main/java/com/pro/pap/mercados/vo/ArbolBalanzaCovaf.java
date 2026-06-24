package com.pro.pap.mercados.vo;

import java.util.ArrayList;
import java.util.List;

public class ArbolBalanzaCovaf {
	
	private CuentaCovaf cuentaCovaf;
	private List<ArbolBalanzaCovaf> subCuentasCovaf = new ArrayList<ArbolBalanzaCovaf>();
	private List<CuentaCovaf> detalles = new ArrayList<CuentaCovaf>();
	
	public CuentaCovaf getCuentaCovaf() {
		return cuentaCovaf;
	}
	public void setCuentaCovaf(CuentaCovaf cuentaCovaf) {
		this.cuentaCovaf = cuentaCovaf;
	}
	public List<ArbolBalanzaCovaf> getSubCuentasCovaf() {
		return subCuentasCovaf;
	}
	public void setSubCuentasCovaf(List<ArbolBalanzaCovaf> subCuentasCovaf) {
		this.subCuentasCovaf = subCuentasCovaf;
	}
	public List<CuentaCovaf> getDetalles() {
		return detalles;
	}
	public void setDetalles(List<CuentaCovaf> detalles) {
		this.detalles = detalles;
	}
	
}