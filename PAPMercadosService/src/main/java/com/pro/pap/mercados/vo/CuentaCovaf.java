package com.pro.pap.mercados.vo;

public class CuentaCovaf implements CovafAccount{
	
	private String mayor;
	private String n2;
	private String n3;
	private String n4;
	private String n5;
	private String n6;
	private String cuentaCovaf;
	private Double montoCovaf = 0d;
	private String descripcion;
	private String clavePortafolio;
	
	public CuentaCovaf(){}
	
	public CuentaCovaf(String cuenta){
		this.cuentaCovaf = cuenta;
	}
	
	public String getMayor() {
		return mayor;
	}
	public void setMayor(String mayor) {
		this.mayor = mayor;
	}
	public String getN2() {
		return n2;
	}
	public void setN2(String n2) {
		this.n2 = n2;
	}
	public String getN3() {
		return n3;
	}
	public void setN3(String n3) {
		this.n3 = n3;
	}
	public String getN4() {
		return n4;
	}
	public void setN4(String n4) {
		this.n4 = n4;
	}
	public String getN5() {
		return n5;
	}
	public void setN5(String n5) {
		this.n5 = n5;
	}
	public String getN6() {
		return n6;
	}
	public void setN6(String n6) {
		this.n6 = n6;
	}
	public String getCuentaCovaf() {
		return cuentaCovaf;
	}
	public void setCuentaCovaf(String cuentaCovaf) {
		this.cuentaCovaf = cuentaCovaf;
	}
	public Double getMontoCovaf() {
		return montoCovaf;
	}
	public void setMontoCovaf(Double montoCovaf) {
		this.montoCovaf = montoCovaf;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}		
	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public String getCuentaCovafFormatted() {
		if(mayor==null){
			return "SIN INFORMACION";
		}else{
			return mayor + "-" + n2 + "-" + n3 + "-" + n4 + "-" + n5 + "-" + n6;
		}
	}
}
