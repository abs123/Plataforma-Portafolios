package com.pro.paneldeusuarios.entity;



import java.io.Serializable;
import java.util.Date;
import java.util.Set;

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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;





/**
 * The persistent class for the Usuario database table.
 * 
 */
@Entity
@Table(name="usuario")
@NamedQuery(name="Usuario.findAll", query="SELECT s FROM Usuario s")
public class Usuario implements Serializable {
	private static final long serialVersionUID = 1L;

	public Usuario() {
	}

	public Usuario(Integer idUsuario) {
		super();
		this.idUsuario = idUsuario;
	}

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_usuario")
	private Integer idUsuario;

	@Column(name="usuario")
	private String usuario;

	@Column(name="password")
	private String password;
	
	@Column(name="salt")
	private String salt;
	
	@Column(name="iterations")
	private Integer iterations;

	@Temporal( value = TemporalType.DATE )
	@Column(name="fecha_cambio_pw")
	private Date fechaCambioPw;

	private Integer estatus;

	@Column(name="intentos_fallidos")
	private Integer intentosFallidos;

	@Column(name="temporizador_bloqueo")
	private Date temporizadorBloqueo;

	private String nombre;
	
	private String paterno;
	
	private String materno;

	@Column(name="correo")
	private String correo;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_alta")
	private Date fechaAlta;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_ultimo_acceso")
	private Date fechaUltimoAcceso;
	
	
	@Transient 
	private Integer tramitesAsignados;

	@Column(name="cambiar_password")
	private Boolean cambiarPassword;

	@Column(name="id_prospecto")
	private Integer idProspecto;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinTable
	(
			name="usuario_rol",
					joinColumns={ @JoinColumn(name="id_usuario", referencedColumnName="id_usuario") },
					inverseJoinColumns={ @JoinColumn(name="id_rol", referencedColumnName="id_rol", unique=true ) }
			)
	private Set<Rol> roles;

	

	public Boolean getCambiarPassword() {
		return cambiarPassword;
	}

	public void setCambiarPassword(Boolean cambiarPassword) {
		this.cambiarPassword = cambiarPassword;
	}

	public Set<Rol> getRoles() {
		return roles;
	}

	public void setRoles(Set<Rol> roles) {
		this.roles = roles;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public Date getFechaUltimoAcceso() {
		return fechaUltimoAcceso;
	}

	public void setFechaUltimoAcceso(Date fechaUltimoAcceso) {
		this.fechaUltimoAcceso = fechaUltimoAcceso;
	}


	public Date getFechaCambioPw() {
		return this.fechaCambioPw;
	}

	public void setFechaCambioPw(Date fechaCambioPwd) {
		this.fechaCambioPw = fechaCambioPwd;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String hashedPassword) {
		this.password = hashedPassword;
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

	public Integer getEstatus() {
		return this.estatus;
	}

	public void setEstatus(Integer status) {
		this.estatus = status;
	}

	public Date getTemporizadorBloqueo() {
		return this.temporizadorBloqueo;
	}

	public void setTemporizadorBloqueo(Date temporizadorBloqueo) {
		this.temporizadorBloqueo = temporizadorBloqueo;
	}

	public String getUsuario() {
		return this.usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public Integer getIdProspecto() {
		return idProspecto;
	}

	public void setIdProspecto(Integer idProspecto) {
		this.idProspecto = idProspecto;
	}
	
	

	public Integer getTramitesAsignados() {
		return tramitesAsignados;
	}

	public void setTramitesAsignados(Integer tramitesAsignados) {
		this.tramitesAsignados = tramitesAsignados;
	}

	@Override
	public String toString() {
		return "Usuario [idUsuario=" + this.idUsuario + ", usuario=" + this.usuario + "]";
	}

}