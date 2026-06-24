package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;


/**
 * The persistent class for the log database table.
 * 
 */
public class AsientoCovafVO implements Serializable {
	private static final long serialVersionUID = 1L;

	private String idError;

	private String descError;

	private Integer idAsientoCovaf;

	private Date fecha;
	
	private Date fechaConfirmacionInfonavit;

	private Long fechaL;

	private String descripcionCovaf;

	private String descripcionInfonavit;

	private Integer idEstatusAsiento;

	private Integer idUsuario;

	private String mayor;

	private String n2;

	private String n3;

	private String n4;

	private String n5;

	private String n6;

	private String mayorF;

	private String s1;

	private String s2;

	private String s3;

	private String s4;

	private String cuentaINFONAVIT;
	private String cuentaINFONAVITG;
	private String cuentaCOVAF;
	private String cuentaCOVAFG;

	private SecurityUserVO securityUserVO;

	private EstatusAsientoVO estatusAsientoVO;
	
	private String clavePortafolio;

	public SecurityUserVO getSecurityUserVO() {
		return securityUserVO;
	}

	public void setSecurityUserVO(SecurityUserVO securityUserVO) {
		this.securityUserVO = securityUserVO;
	}

	public EstatusAsientoVO getEstatusAsientoVO() {
		return estatusAsientoVO;
	}

	public void setEstatusAsientoVO(EstatusAsientoVO estatusAsientoVO) {
		this.estatusAsientoVO = estatusAsientoVO;
	}

	public Date getFechaConfirmacionInfonavit() {
		return fechaConfirmacionInfonavit;
	}

	public void setFechaConfirmacionInfonavit(Date fechaConfirmacionInfonavit) {
		this.fechaConfirmacionInfonavit = fechaConfirmacionInfonavit;
	}

	public String getIdError() {
		return idError;
	}

	public void setIdError(String idError) {
		this.idError = idError;
	}

	public String getDescError() {
		return descError;
	}

	public void setDescError(String descError) {
		this.descError = descError;
	}

	public Long getFechaL() {
		return fechaL;
	}

	public void setFechaL(Long fechaL) {
		this.fechaL = fechaL;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getMayorF() {
		return mayorF;
	}

	public void setMayorF(String mayorF) {
		this.mayorF = mayorF;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdAsientoCovaf() {
		return idAsientoCovaf;
	}

	public Integer getIdEstatusAsiento() {
		return idEstatusAsiento;
	}

	public void setIdEstatusAsiento(Integer idEstatusAsiento) {
		this.idEstatusAsiento = idEstatusAsiento;
	}

	public void setIdAsientoCovaf(Integer idAsientoCovaf) {
		this.idAsientoCovaf = idAsientoCovaf;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getDescripcionCovaf() {
		return descripcionCovaf;
	}

	public void setDescripcionCovaf(String descripcionCovaf) {
		this.descripcionCovaf = descripcionCovaf;
	}

	public String getDescripcionInfonavit() {
		return descripcionInfonavit;
	}

	public void setDescripcionInfonavit(String descripcionInfonavit) {
		this.descripcionInfonavit = descripcionInfonavit;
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

	public String getClavePortafolio() {
		return clavePortafolio;
	}

	public void setClavePortafolio(String clavePortafolio) {
		this.clavePortafolio = clavePortafolio;
	}

	public String getCuentaCOVAF() {
		return mayor + n2 + n3 + n4 + n5 + n6;
	}	

	public String getCuentaCOVAFG() {
		if(mayor != null && n2 != null && n3 != null && n4 != null && n5 != null)
		return mayor + "-" + n2 + "-" + n3 + "-" + n4 + "-" + n5 + "-" + n6;
		else
			return "";
	}
	public String getCuentaINFONAVIT() {
		return mayorF + s1 + s2 + s3 + s4 ;
	}

	public String getCuentaINFONAVITG() {
		if(mayorF != null && s1 != null && s2 != null && s3 != null)
			return mayorF + "-" + s1 + "-" + s2 + "-" + s3 + "-" + s4 ;
		else
			return "";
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

}