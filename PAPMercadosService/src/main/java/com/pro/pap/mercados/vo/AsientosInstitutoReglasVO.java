package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;


/**
 * The persistent class for the log database table.
 * 
 */
@SuppressWarnings("unused")
public class AsientosInstitutoReglasVO implements Serializable {
	private static final long serialVersionUID = 1L;

	private String CargoAbono;
	private String Descripcion;
	private String mayor;
	private String n2;
	private String n3;
	private String n4;
	private String n5;
	private String n6;
	private String Mvto;
	private String OpcnF;
	private String Poliza;
	private String Regla;
	private String mayorF;
	private String s1;
	private String s2;
	private String s3;
	private String s4;
	private String Sts;
	private String TipoValor;
	private Date FechaAlta;
	private Date FechaActualizacion;
	private long id;

	private String cuentaINFONAVIT;
	private String cuentaINFONAVITG;
	private String cuentaCOVAF;
	private String cuentaCOVAFG;
	private String clavePortafolio;
	
	//Atributos de instacia para paginacion
	private long itemsPerPage;
	private long pagenumber;
	private Date fecha;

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

	public String getMayorF() {
		return mayorF;
	}

	public void setMayorF(String mayorF) {
		this.mayorF = mayorF;
	}

	public String getMvto() {
		return Mvto;
	}

	public void setMvto(String mvto) {
		Mvto = mvto;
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
		return this.s1;
	}

	public void setS1(String s1) {
		this.s1 = s1;
	}

	public String getS2() {
		return this.s2;
	}

	public void setS2(String s2) {
		this.s2 = s2;
	}

	public String getS3() {
		return this.s3;
	}

	public void setS3(String s3) {
		this.s3 = s3;
	}

	public String getS4() {
		return this.s4;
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
	public String getCuentaCOVAF() {
		return mayor + n2 + n3 + n4 + n5 + n6;
	}

	public String getCuentaCOVAFG() {
		return mayor + "-" + n2 + "-" + n3 + "-" + n4 + "-" + n5 + "-" + n6;
	}
	public String getCuentaINFONAVIT() {
		return mayorF + s1 + s2 + s3 + s4 ;
	}

	public String getCuentaINFONAVITG() {
		return mayorF + "-" + s1 + "-" + s2 + "-" + s3 + "-" + s4 ;
	}

	public void setCuentaINFONAVIT(String cuentaINFONAVIT) {
		this.cuentaINFONAVIT = cuentaINFONAVIT;
	}
	public void setCuentaINFONAVITG(String cuentaINFONAVITG) {
		this.cuentaINFONAVITG = cuentaINFONAVITG;
	}

	public void setCuentaCOVAFG(String cuentaCOVAFG) {
		this.cuentaCOVAFG = cuentaCOVAFG;
	}

	public void setCuentaCOVAF(String cuentaCOVAF) {
		this.cuentaCOVAF = cuentaCOVAF;
	}

	public long getItemsPerPage() {
		return itemsPerPage;
	}

	public void setItemsPerPage(long itemsPerPage) {
		this.itemsPerPage = itemsPerPage;
	}

	public long getPagenumber() {
		return pagenumber;
	}

	public void setPagenumber(long pagenumber) {
		this.pagenumber = pagenumber;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}	
}