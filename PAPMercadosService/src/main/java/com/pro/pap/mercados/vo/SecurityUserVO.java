package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

import com.pro.pap.mercados.entity.SecurityUser;


/**
 * The persistent class for the SecurityUser database table.
 * 
 */
public class SecurityUserVO implements Serializable {
	
	public SecurityUserVO(Integer id, String username) {
		super();
		this.id = id;
		this.username = username;
	}
	
	private static final long serialVersionUID = 1L;

	private Integer id;

	private Integer esNueva;

	private Date fechaCambioPwd;

	private String hashedPassword;

	private Integer idAgrupacion;

	private Integer idPoliza;

	private Integer idRole;

	private Integer intentosFallidos;

	private Integer iterations;

	private String salt;

	private Integer status;

	private Date temporizadorBloqueo;

	private String username;

	private Integer vigencia;

	private Date fechaAlta;

	private Date fechaBaja;

	private Date fechaUltimoAcceso;
	
	private String nombreRol;
	
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SecurityUserVO() {
	}
	
	public SecurityUserVO(SecurityUser user) {
		this.id = user.getId();
		this.username = user.getUsername();
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getEsNueva() {
		return this.esNueva;
	}

	public void setEsNueva(Integer esNueva) {
		this.esNueva = esNueva;
	}

	public Date getFechaCambioPwd() {
		return this.fechaCambioPwd;
	}

	public void setFechaCambioPwd(Date fechaCambioPwd) {
		this.fechaCambioPwd = fechaCambioPwd;
	}

	public String getHashedPassword() {
		return this.hashedPassword;
	}

	public void setHashedPassword(String hashedPassword) {
		this.hashedPassword = hashedPassword;
	}

	public Integer getIdAgrupacion() {
		return this.idAgrupacion;
	}

	public void setIdAgrupacion(Integer idAgrupacion) {
		this.idAgrupacion = idAgrupacion;
	}

	public Integer getIdPoliza() {
		return this.idPoliza;
	}

	public void setIdPoliza(Integer idPoliza) {
		this.idPoliza = idPoliza;
	}

	public Integer getIdRole() {
		return this.idRole;
	}

	public void setIdRole(Integer idRole) {
		this.idRole = idRole;
	}

	public Integer getIntentosFallidos() {
		return this.intentosFallidos;
	}

	public void setIntentosFallidos(Integer intentosFallidos) {
		this.intentosFallidos = intentosFallidos;
	}

	public Integer getIterations() {
		return this.iterations;
	}

	public void setIterations(Integer iterations) {
		this.iterations = iterations;
	}

	public String getSalt() {
		return this.salt;
	}

	public void setSalt(String salt) {
		this.salt = salt;
	}

	public Integer getStatus() {
		return this.status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Date getTemporizadorBloqueo() {
		return this.temporizadorBloqueo;
	}

	public void setTemporizadorBloqueo(Date temporizadorBloqueo) {
		this.temporizadorBloqueo = temporizadorBloqueo;
	}

	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getVigencia() {
		return this.vigencia;
	}

	public void setVigencia(Integer vigencia) {
		this.vigencia = vigencia;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaBaja() {
		return fechaBaja;
	}

	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}

	public Date getFechaUltimoAcceso() {
		return fechaUltimoAcceso;
	}

	public void setFechaUltimoAcceso(Date fechaUltimoAcceso) {
		this.fechaUltimoAcceso = fechaUltimoAcceso;
	}
	
	

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	@Override
	public String toString() {
		return "SecurityUserVO [id=" + id + ", username=" + username + "]";
	}


}