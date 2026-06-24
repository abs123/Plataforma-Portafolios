package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="AsientosInstitutoReglas")
public class AsientosInstitutoReglas implements Serializable {
	private static final long serialVersionUID = 1L;

	private String CargoAbono;
	private String Descripcion;
	@Column(name = "Mayor")
	private String mayor;
	@Column(name = "N2")
	private String n2;
	@Column(name = "N3")
	private String n3;
	@Column(name = "N4")
	private String n4;
	@Column(name = "N5")
	private String n5;
	@Column(name = "N6")
	private String n6;
	@Column(name = "Mvto")
	private String mvto;
	private String OpcnF;
	private String Poliza;
	private String Regla;
	@Column(name = "MayorF")
	private String mayorF;
	@Column(name = "S1")
	private String s1;
	@Column(name = "S2")
	private String s2;
	@Column(name = "S3")
	private String s3;
	@Column(name = "S4")
	private String s4;
	private String Sts;
	private String TipoValor;
	private Date FechaAlta;
	private Date FechaActualizacion;
	private boolean bConciliacionCovaf;
	@Column(name = "clave_portafolio")
	private String clavePortafolio;
	

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	private long id;
	
	public boolean isbConciliacionCovaf() {
		return bConciliacionCovaf;
	}

	public void setbConciliacionCovaf(boolean bConciliacionCovaf) {
		this.bConciliacionCovaf = bConciliacionCovaf;
	}

	public String getCargoAbono() {
		return CargoAbono;
	}

	public void setCargoAbono(String cargoAbono) {
		CargoAbono = cargoAbono;
	}

	public String getDescripcion() {
		return Descripcion;
	}

	public void setDescripcion(String descripcion) {
		Descripcion = descripcion;
	}

	public String getMayor() {
		return mayor;
	}

	public void setMayor(String mayor) {
		this.mayor = mayor;
	}

	public String getMvto() {
		return mvto;
	}

	public void setMvto(String mvto) {
		this.mvto = mvto;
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

	public String getOpcnF() {
		return OpcnF;
	}

	public void setOpcnF(String opcnF) {
		OpcnF = opcnF;
	}

	public String getPoliza() {
		return Poliza;
	}

	public void setPoliza(String poliza) {
		Poliza = poliza;
	}

	public String getRegla() {
		return Regla;
	}

	public void setRegla(String regla) {
		Regla = regla;
	}

	public String getS1() {
		return s1;
	}

	public void setS1(String s1) {
		this.s1 = s1;
	}

	public String getS2() {
		return s2;
	}

	public void setS2(String s2) {
		this.s2 = s2;
	}

	public String getS3() {
		return s3;
	}

	public void setS3(String s3) {
		this.s3 = s3;
	}

	public String getS4() {
		return s4;
	}

	public void setS4(String s4) {
		this.s4 = s4;
	}

	public String getSts() {
		return Sts;
	}

	public void setSts(String sts) {
		Sts = sts;
	}

	public String getTipoValor() {
		return TipoValor;
	}

	public String getMayorF() {
		return mayorF;
	}

	public void setMayorF(String mayorF) {
		this.mayorF = mayorF;
	}

	public void setTipoValor(String tipoValor) {
		TipoValor = tipoValor;
	}

	public Date getFechaAlta() {
		return FechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		FechaAlta = fechaAlta;
	}

	public Date getFechaActualizacion() {
		return FechaActualizacion;
	}

	public void setFechaActualizacion(Date fechaActualizacion) {
		FechaActualizacion = fechaActualizacion;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

}