package com.pro.pap.mercados.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="matriz_dispersion")
public class MatrizDispersion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	Integer id;
	
	@Column(name = "concepto_nafin", nullable = false)
	Integer conceptoNafin;
	
	@Column(name = "operacion_nafin", nullable = false)
	Integer operacionNafin;
	
	@Column(name = "mayor_c", nullable = false)
	Integer mayorC	;
	
	@Column(name = "s1_c", nullable = false)
	Integer s1C;
	
	@Column(name = "s2_c", nullable = false)
	Integer s2C;	
	
	@Column(name = "s3_c", nullable = false)
	Integer s3C;	
	
	@Column(name = "s4_c", nullable = false)
	Integer s4C;
	
	@Column(name = "s5_c", nullable = false)
	Integer s5C;	
	
	@Column(name = "tipo_ente_cargo", nullable = false)
	Integer tipoEnteCargo;
	
	@Column(name = "ente_cargo", nullable = false)
	String enteCargo;
	
	@Column(name = "mayor_a", nullable = false)
	Integer mayorA;	
	
	@Column(name = "s1_a", nullable = false)
	Integer s1A;	
	
	@Column(name = "s2_a", nullable = false)
	Integer s2A;	
	
	@Column(name = "s3_a", nullable = false)
	Integer s3A;	
	
	@Column(name = "s4_a", nullable = false)
	Integer s4A;	
	
	@Column(name = "s5_a", nullable = false)
	Integer s5A;	
	
	@Column(name = "tipo_ente_abono", nullable = false)
	Integer tipoEnteAbono;
	
	@Column(name = "ente_abono", nullable = false)
	String enteAbono;
	
	@Column(name = "texto_nafin", nullable = false)
	String textoNafin;
	
	@Transient
	private int mayorCargo;

	@Transient
	private int s1Cargo;

	@Transient
	private int s2Cargo;

	@Transient
	private int s3Cargo;

	@Transient
	private int s4Cargo;

	@Transient
	private int s5Cargo;

	@Transient
	private int mayorAbono;

	@Transient
	private int s1Abono;

	@Transient
	private int s2Abono;

	@Transient
	private int s3Abono;

	@Transient
	private int s4Abono;

	@Transient
	private int s5Abono;

	@Transient
	private boolean puente;
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getConceptoNafin() {
		return conceptoNafin;
	}

	public void setConceptoNafin(Integer conceptoNafin) {
		this.conceptoNafin = conceptoNafin;
	}

	public Integer getOperacionNafin() {
		return operacionNafin;
	}

	public void setOperacionNafin(Integer operacionNafin) {
		this.operacionNafin = operacionNafin;
	}

	public Integer getMayorC() {
		return mayorC;
	}

	public void setMayorC(Integer mayorC) {
		this.mayorC = mayorC;
	}

	public Integer getS1C() {
		return s1C;
	}

	public void setS1C(Integer s1c) {
		s1C = s1c;
	}

	public Integer getS2C() {
		return s2C;
	}

	public void setS2C(Integer s2c) {
		s2C = s2c;
	}

	public Integer getS3C() {
		return s3C;
	}

	public void setS3C(Integer s3c) {
		s3C = s3c;
	}

	public Integer getS4C() {
		return s4C;
	}

	public void setS4C(Integer s4c) {
		s4C = s4c;
	}

	public Integer getS5C() {
		return s5C;
	}

	public void setS5C(Integer s5c) {
		s5C = s5c;
	}

	public Integer getTipoEnteCargo() {
		return tipoEnteCargo;
	}

	public void setTipoEnteCargo(Integer tipoEnteCargo) {
		this.tipoEnteCargo = tipoEnteCargo;
	}

	public String getEnteCargo() {
		return enteCargo;
	}

	public void setEnteCargo(String enteCargo) {
		this.enteCargo = enteCargo;
	}

	public Integer getMayorA() {
		return mayorA;
	}

	public void setMayorA(Integer mayorA) {
		this.mayorA = mayorA;
	}

	public Integer getS1A() {
		return s1A;
	}

	public void setS1A(Integer s1a) {
		s1A = s1a;
	}

	public Integer getS2A() {
		return s2A;
	}

	public void setS2A(Integer s2a) {
		s2A = s2a;
	}

	public Integer getS3A() {
		return s3A;
	}

	public void setS3A(Integer s3a) {
		s3A = s3a;
	}

	public Integer getS4A() {
		return s4A;
	}

	public void setS4A(Integer s4a) {
		s4A = s4a;
	}

	public Integer getS5A() {
		return s5A;
	}

	public void setS5A(Integer s5a) {
		s5A = s5a;
	}

	public Integer getTipoEnteAbono() {
		return tipoEnteAbono;
	}

	public void setTipoEnteAbono(Integer tipoEnteAbono) {
		this.tipoEnteAbono = tipoEnteAbono;
	}

	public String getEnteAbono() {
		return enteAbono;
	}

	public void setEnteAbono(String enteAbono) {
		this.enteAbono = enteAbono;
	}

	public String getTextoNafin() {
		return textoNafin;
	}

	public void setTextoNafin(String textoNafin) {
		this.textoNafin = textoNafin;
	}

	public int getMayorCargo() {
		return mayorCargo;
	}

	public void setMayorCargo(int mayorCargo) {
		this.mayorCargo = mayorCargo;
	}

	public int getS1Cargo() {
		return s1Cargo;
	}

	public void setS1Cargo(int s1Cargo) {
		this.s1Cargo = s1Cargo;
	}

	public int getS2Cargo() {
		return s2Cargo;
	}

	public void setS2Cargo(int s2Cargo) {
		this.s2Cargo = s2Cargo;
	}

	public int getS3Cargo() {
		return s3Cargo;
	}

	public void setS3Cargo(int s3Cargo) {
		this.s3Cargo = s3Cargo;
	}

	public int getS4Cargo() {
		return s4Cargo;
	}

	public void setS4Cargo(int s4Cargo) {
		this.s4Cargo = s4Cargo;
	}

	public int getS5Cargo() {
		return s5Cargo;
	}

	public void setS5Cargo(int s5Cargo) {
		this.s5Cargo = s5Cargo;
	}

	public int getMayorAbono() {
		return mayorAbono;
	}

	public void setMayorAbono(int mayorAbono) {
		this.mayorAbono = mayorAbono;
	}

	public int getS1Abono() {
		return s1Abono;
	}

	public void setS1Abono(int s1Abono) {
		this.s1Abono = s1Abono;
	}

	public int getS2Abono() {
		return s2Abono;
	}

	public void setS2Abono(int s2Abono) {
		this.s2Abono = s2Abono;
	}

	public int getS3Abono() {
		return s3Abono;
	}

	public void setS3Abono(int s3Abono) {
		this.s3Abono = s3Abono;
	}

	public int getS4Abono() {
		return s4Abono;
	}

	public void setS4Abono(int s4Abono) {
		this.s4Abono = s4Abono;
	}

	public int getS5Abono() {
		return s5Abono;
	}

	public void setS5Abono(int s5Abono) {
		this.s5Abono = s5Abono;
	}

	public boolean isPuente() {
		return puente;
	}

	public void setPuente(boolean puente) {
		this.puente = puente;
	}

	@Override
	public String toString() {
		return "MatrizDispersion [id=" + id + ", conceptoNafin=" + conceptoNafin + ", operacionNafin=" + operacionNafin
				+ ", mayorC=" + mayorC + ", s1C=" + s1C + ", s2C=" + s2C + ", s3C=" + s3C + ", s4C=" + s4C + ", s5C="
				+ s5C + ", tipoEnteCargo=" + tipoEnteCargo + ", enteCargo=" + enteCargo + ", mayorA=" + mayorA
				+ ", s1A=" + s1A + ", s2A=" + s2A + ", s3A=" + s3A + ", s4A=" + s4A + ", s5A=" + s5A
				+ ", tipoEnteAbono=" + tipoEnteAbono + ", enteAbono=" + enteAbono + ", textoNafin=" + textoNafin + "]";
	}

	


	
	public String toStringValida() {
		  
		  
		  
		return   this.getMayorCargo()
			+"-"+   this.getS1Cargo()
		  +"-"+this.getS2Cargo()
		  +"-"+this.getS3Cargo()
			+"-"+  this.getS4Cargo()
	 +"-"+ this.getS5Cargo()
	  +"-"+this.getMayorAbono()
		+"-"+  this.getS1Abono()
		+"-"+  this.getS2Abono()
	 +"-"+ this.getS3Abono()
		+"-"+  this.getS4Abono()
		+"-"+	  this.getS5Abono() 
		+"-"+	  this.getConceptoNafin() ;
	}
	
	

	
	
	
	
	

}
