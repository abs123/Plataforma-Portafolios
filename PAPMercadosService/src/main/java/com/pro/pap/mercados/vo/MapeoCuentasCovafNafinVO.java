package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.math.BigInteger;


public class MapeoCuentasCovafNafinVO implements Serializable{
	
	private static final long serialVersionUID = 1L;
	

	private BigInteger id;
	private Integer mayor_covaf;	
	private Integer n2;		
	private Integer n3;	
	private Integer n4;	
	private Integer n5;
	private Integer n6;
	private String descripcion;
	private Integer mayor_nafin;
	private Integer s1;	
	private Integer s2;	
	private Integer s3;	
	private Integer s4;	
	private Integer s5;
	private String errorDescripcion;
	private String grupo_instr;
	
	
	
	public BigInteger getId() {
		return id;
	}
	public void setId(BigInteger id) {
		this.id = id;
	}
	public Integer getMayor_covaf() {
		return mayor_covaf;
	}
	public void setMayor_covaf(Integer mayor_covaf) {
		this.mayor_covaf = mayor_covaf;
	}
	public Integer getN2() {
		return n2;
	}
	public void setN2(Integer n2) {
		this.n2 = n2;
	}
	public Integer getN3() {
		return n3;
	}
	public void setN3(Integer n3) {
		this.n3 = n3;
	}
	public Integer getN4() {
		return n4;
	}
	public void setN4(Integer n4) {
		this.n4 = n4;
	}
	public Integer getN5() {
		return n5;
	}
	public void setN5(Integer n5) {
		this.n5 = n5;
	}
	public Integer getN6() {
		return n6;
	}
	public void setN6(Integer n6) {
		this.n6 = n6;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Integer getMayor_nafin() {
		return mayor_nafin;
	}
	public void setMayor_nafin(Integer mayor_nafin) {
		this.mayor_nafin = mayor_nafin;
	}
	public Integer getS1() {
		return s1;
	}
	public void setS1(Integer s1) {
		this.s1 = s1;
	}
	public Integer getS2() {
		return s2;
	}
	public void setS2(Integer s2) {
		this.s2 = s2;
	}
	public Integer getS3() {
		return s3;
	}
	public void setS3(Integer s3) {
		this.s3 = s3;
	}
	public Integer getS4() {
		return s4;
	}
	public void setS4(Integer s4) {
		this.s4 = s4;
	}
	public Integer getS5() {
		return s5;
	}
	public void setS5(Integer s5) {
		this.s5 = s5;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	public String getErrorDescripcion() {
		return errorDescripcion;
	}
	public void setErrorDescripcion(String errorDescripcion) {
		this.errorDescripcion = errorDescripcion;
	}
	
	
	
	public String getGrupo_instr() {
		return grupo_instr;
	}
	public void setGrupo_instr(String grupo_instr) {
		this.grupo_instr = grupo_instr;
	}
	@Override
	public String toString() {
		return "MapeoCuentasCovafNafinVO [id=" + id + ", mayor_covaf=" + mayor_covaf + ", n2=" + n2 + ", n3=" + n3
				+ ", n4=" + n4 + ", n5=" + n5 + ", n6=" + n6 + ", descripcion=" + descripcion + ", mayor_nafin="
				+ mayor_nafin + ", s1=" + s1 + ", s2=" + s2 + ", s3=" + s3 + ", s4=" + s4 + ", s5=" + s5
				+ ", errorDescripcion=" + errorDescripcion + ", grupo_instr=" + grupo_instr + "]";
	}
	
	
	
	
	
	
	
	
	


}
