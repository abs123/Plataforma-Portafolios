package com.pro.pap.beans;

import com.pro.pap.mercados.entity.MatrizDispersion;

public class PolizaCovafNafinBean {
	
	private String fecha;
	private int numPoliza;
	private String tipoPoliza;
	private int mayorCovaf;
	private int n2;
	private int n3;
	private int n4;
	private int n5;
	private int n6;
	private String descCuenta;
	private Double cargo;
	private Double abono;
	private double dif;
	private String descPoliza;
	private String tipoValor;
	private String emisora;
	private String serie;
	private String intermediario;
	private String reglaCA;
	
	private int mayorNafin;
	private int s1;
	private int s2;
	private int s3;
	private int s4;
	private int s5;
	private String grupoInstr;
	private boolean aplica;
	private boolean checked;
	private String error;
	private boolean desglosa;
	
	private MatrizDispersion matrizDispersion;
	
	public boolean isDesglosa() {
		return desglosa;
	}
	public void setDesglosa(boolean desglosa) {
		this.desglosa = desglosa;
	}
	
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public int getNumPoliza() {
		return numPoliza;
	}
	public void setNumPoliza(int numPoliza) {
		this.numPoliza = numPoliza;
	}
	public String getTipoPoliza() {
		return tipoPoliza;
	}
	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	public int getMayorCovaf() {
		return mayorCovaf;
	}
	public void setMayorCovaf(int mayorCovaf) {
		this.mayorCovaf = mayorCovaf;
	}
	public int getN2() {
		return n2;
	}
	public void setN2(int n2) {
		this.n2 = n2;
	}
	public int getN3() {
		return n3;
	}
	public void setN3(int n3) {
		this.n3 = n3;
	}
	public int getN4() {
		return n4;
	}
	public void setN4(int n4) {
		this.n4 = n4;
	}
	public int getN5() {
		return n5;
	}
	public void setN5(int n5) {
		this.n5 = n5;
	}
	public int getN6() {
		return n6;
	}
	public void setN6(int n6) {
		this.n6 = n6;
	}
	public String getDescCuenta() {
		return descCuenta;
	}
	public void setDescCuenta(String descCuenta) {
		this.descCuenta = descCuenta;
	}
	public Double getCargo() {
		return cargo;
	}
	public void setCargo(Double cargo) {
		this.cargo = cargo;
	}
	public Double getAbono() {
		return abono;
	}
	public void setAbono(Double abono) {
		this.abono = abono;
	}
	public double getDif() {
		return dif;
	}
	public void setDif(double dif) {
		this.dif = dif;
	}
	public String getDescPoliza() {
		return descPoliza;
	}
	public void setDescPoliza(String descPoliza) {
		this.descPoliza = descPoliza;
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
	public String getIntermediario() {
		return intermediario;
	}
	public void setIntermediario(String intermediario) {
		this.intermediario = intermediario;
	}
	public String getReglaCA() {
		if (cargo.doubleValue() != 0) {
			return "C";
		} else {
			return "A";
		}
//		return reglaCA;
	}
//	public void setReglaCA(String reglaCA) {
//		this.reglaCA = reglaCA;
//	}
	public int getMayorNafin() {
		return mayorNafin;
	}
	public void setMayorNafin(int mayorNafin) {
		this.mayorNafin = mayorNafin;
	}
	public int getS1() {
		return s1;
	}
	public void setS1(int s1) {
		this.s1 = s1;
	}
	public int getS2() {
		return s2;
	}
	public void setS2(int s2) {
		this.s2 = s2;
	}
	public int getS3() {
		return s3;
	}
	public void setS3(int s3) {
		this.s3 = s3;
	}
	public int getS4() {
		return s4;
	}
	public void setS4(int s4) {
		this.s4 = s4;
	}
	public int getS5() {
		return s5;
	}
	public void setS5(int s5) {
		this.s5 = s5;
	}
	public String getGrupoInstr() {
		return grupoInstr;
	}
	public void setGrupoInstr(String grupoInstr) {
		this.grupoInstr = grupoInstr;
	}
	public boolean isAplica() {
		return aplica;
	}
	public void setAplica(boolean aplica) {
		this.aplica = aplica;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public boolean isChecked() {
		return checked;
	}
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
	public MatrizDispersion getMatrizDispersion() {
		return matrizDispersion;
	}
	public void setMatrizDispersion(MatrizDispersion matrizDispersion) {
		this.matrizDispersion = matrizDispersion;
	}
	@Override
	public String toString() {
		return "PolizaCovafNafinBean [fecha=" + fecha + ", numPoliza=" + numPoliza + ", tipoPoliza=" + tipoPoliza
				+ ", mayorCovaf=" + mayorCovaf + ", n2=" + n2 + ", n3=" + n3 + ", n4=" + n4 + ", n5=" + n5 + ", n6="
				+ n6 + ", descCuenta=" + descCuenta + ", cargo=" + cargo + ", abono=" + abono + ", dif=" + dif
				+ ", descPoliza=" + descPoliza + ", tipoValor=" + tipoValor + ", emisora=" + emisora + ", serie="
				+ serie + ", intermediario=" + intermediario + ", reglaCA=" + reglaCA + ", mayorNafin=" + mayorNafin
				+ ", s1=" + s1 + ", s2=" + s2 + ", s3=" + s3 + ", s4=" + s4 + ", s5=" + s5 + ", grupoInstr="
				+ grupoInstr + ", aplica=" + aplica + ", checked=" + checked + ", error=" + error + ", desglosa="
				+ desglosa + ", matrizDispersion=" + matrizDispersion + "]";
	}
	
	public String toStringValida() {
		  return this.getReglaCA()
		        +"-"+ this.getMayorNafin()  
				+"-"+ this.getS1() 
				+"-"+ this.getS2() 
				+"-"+ this.getS3() 
				+"-"+ this.getS4() 
				+"-"+ this.getS5();
	}
	
	
	public String toStringValidaMapeo() {
		  return  
		         this.getMayorCovaf()  
				+"-"+ this.getN2() 
				+"-"+ this.getN3() 
				+"-"+ this.getN4() 
				+"-"+ this.getN5() 
				+"-"+ this.getN6();
	}
	

}
