package com.pro.paneldeusuarios.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;


/*
 *  The persistent class for the SecurityUser database table.
*/
@Entity
@Table(name="SecurityUser")
public class SecurityUsers implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="Id")
	private Integer id;

	private Integer esNueva;

	@Temporal(value = TemporalType.DATE)
	@Column(name="FechaCambioPwd")
	private Date fechaCambioPwd;

	@Column(name="HashedPassword")
	private String hashedPassword;

	private Integer idAgrupacion;

	private Integer idPoliza;

	@Column(name="IdRole")
	private Integer idRole;

	@Column(name="IntentosFallidos")
	private Integer intentosFallidos;

	@Column(name="Iterations")
	private Integer iterations;

	@Column(name="Salt")
	private String salt;

	private Integer status;
	

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="TemporizadorBloqueo")
	private Date temporizadorBloqueo;

	@Column(name="Username")
	private String username;

	@Column(name="Vigencia")
	private Integer vigencia;

	private String nombres;
	
	@Temporal(value = TemporalType.DATE)
	@Column(name="fechaAlta")
	private Date fechaAlta;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_baja")
	private Date fechaBaja;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_ultimo_acceso")
	private Date fechaUltimoAcceso;
	
	
	private String correo;
	
	
	@OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "IdRole", insertable = false, updatable = false)
	  private SecurityRol rol;
	  
	  
	  
	
	
	public SecurityRol getRol() {
		return rol;
	}

	public void setRol(SecurityRol rol) {
		this.rol = rol;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SecurityUsers() {
	}
	
	public SecurityUsers(Integer idUsuario, String nombreUsuario) {
		this.id = idUsuario;
		this.username = nombreUsuario;
	}

	public SecurityUsers(Integer id) {
		this.id = id;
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
	
	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	@Override
	public String toString() {
		return "SecurityUser [id=" + id + ", username=" + username + "]";
	}


}