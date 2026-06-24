package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="asiento_covaf")
public class AsientoCovaf implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "id_asiento_covaf")
	private Integer idAsientoCovaf;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name = "fecha")
	private Date fecha;

	@Column(name = "descripcion_covaf")
	private String descripcionCovaf;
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

	@Column(name = "descripcion_infonavit")
	private String descripcionInfonavit;
	private String mayorF;
	@Column(name = "S1")
	private String s1;
	@Column(name = "S2")
	private String s2;
	@Column(name = "S3")
	private String s3;
	@Column(name = "S4")
	private String s4;

	@Column(name = "id_estatus_asiento")
	private Integer idEstatusAsiento;
	
	@Column(name = "id_usuario")
	private Integer idUsuario;
	
	@Column(name = "clave_portafolio")
	private String clavePortafolio;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="id_usuario", nullable=false, insertable=false, updatable=false)
	private SecurityUser securityUser;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="id_estatus_asiento", nullable=false, insertable=false, updatable=false)
	private EstatusAsiento estatusAsiento;
	
	
	public SecurityUser getSecurityUser() {
		return securityUser;
	}

	public void setSecurityUser(SecurityUser securityUser) {
		this.securityUser = securityUser;
	}

	public EstatusAsiento getEstatusAsiento() {
		return estatusAsiento;
	}

	public void setEstatusAsiento(EstatusAsiento estatusAsiento) {
		this.estatusAsiento = estatusAsiento;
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
	public String getCuentaCOVAF() {
		return mayor + n2 + n3 + n4 + n5 + n6;
	}
	public String getCuentaINFONAVIT() {
		return mayorF + s1 + s2 + s3 + s4 ;
	}
	public String getCuentaCOVAFG() {
		return mayor + "-" + n2 + "-" + n3 + "-" + n4 + "-" + n5 + "-" + n6;
	}
	public String getCuentaINFONAVITG() {
		return mayorF + "-" + s1 + "-" + s2 + "-" + s3 + "-" + s4 ;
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
}