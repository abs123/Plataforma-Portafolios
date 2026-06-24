package com.pro.base.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SecurityUser")
public class SecurityUserLogin {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Username", nullable = false, unique = true)
    private String username;

    @Column(name = "IdRole", nullable = false)
    private Integer idRole;

    @Column(name = "HashedPassword", nullable = false)
    private String hashedPassword;

    @Column(name = "Salt", nullable = false)
    private String salt;

    @Column(name = "Iterations", nullable = false)
    private Integer iterations;

    @Column(name = "FechaCambioPwd")
    private Date fechaCambioPwd;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "idAgrupacion")
    private Integer idAgrupacion;

    @Column(name = "idPoliza")
    private Integer idPoliza;

    @Column(name = "Vigencia")
    private Integer vigencia;

    @Column(name = "esNueva")
    private Boolean esNueva;

    @Column(name = "IntentosFallidos")
    private Integer IntentosFallidos;

    @Column(name = "TemporizadorBloqueo")
    private Date temporizadorBloqueo;

    @Column(name = "fechaAlta")
    private Date fechaAlta;

    @Column(name = "fecha_baja")
    private Date fechaBaja;

    @Column(name = "fecha_ultimo_acceso")
    private Date fechaUltimoAcceso;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "nombres")
    private String nombres;

    @Column(name = "correo")
    private String correo;

    @Column(name = "usuarioCrims")
    private String usuarioCrims;

    
    
    
    
    // Getters and Setters
    
    
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getIdRole() {
		return idRole;
	}

	public void setIdRole(Integer idRole) {
		this.idRole = idRole;
	}

	public String getHashedPassword() {
		return hashedPassword;
	}

	public void setHashedPassword(String hashedPassword) {
		this.hashedPassword = hashedPassword;
	}

	public String getSalt() {
		return salt;
	}

	public void setSalt(String salt) {
		this.salt = salt;
	}

	public Integer getIterations() {
		return iterations;
	}

	public void setIterations(Integer iterations) {
		this.iterations = iterations;
	}

	public Date getFechaCambioPwd() {
		return fechaCambioPwd;
	}

	public void setFechaCambioPwd(Date fechaCambioPwd) {
		this.fechaCambioPwd = fechaCambioPwd;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Integer getIdAgrupacion() {
		return idAgrupacion;
	}

	public void setIdAgrupacion(Integer idAgrupacion) {
		this.idAgrupacion = idAgrupacion;
	}

	public Integer getIdPoliza() {
		return idPoliza;
	}

	public void setIdPoliza(Integer idPoliza) {
		this.idPoliza = idPoliza;
	}

	public Integer getVigencia() {
		return vigencia;
	}

	public void setVigencia(Integer vigencia) {
		this.vigencia = vigencia;
	}

	public Boolean getEsNueva() {
		return esNueva;
	}

	public void setEsNueva(Boolean esNueva) {
		this.esNueva = esNueva;
	}

	public Integer getIntegerentosFallidos() {
		return IntentosFallidos;
	}

	public void setIntegerentosFallidos(Integer IntentosFallidos) {
		this.IntentosFallidos = IntentosFallidos;
	}

	public Date getTemporizadorBloqueo() {
		return temporizadorBloqueo;
	}

	public void setTemporizadorBloqueo(Date temporizadorBloqueo) {
		this.temporizadorBloqueo = temporizadorBloqueo;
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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getUsuarioCrims() {
		return usuarioCrims;
	}

	public void setUsuarioCrims(String usuarioCrims) {
		this.usuarioCrims = usuarioCrims;
	}

	@Override
	public String toString() {
		return "SecurityUserLogin [username=" + username + ", idRole=" + idRole + ", IntentosFallidos="
				+ IntentosFallidos + ", fechaAlta=" + fechaAlta + ", fechaBaja=" + fechaBaja + ", fechaUltimoAcceso="
				+ fechaUltimoAcceso + ", correo=" + correo + ", nombres=" + nombres + " ]";
	}
 
	
	

	
  


}
