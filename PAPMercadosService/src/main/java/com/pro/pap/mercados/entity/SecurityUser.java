package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;


/**
 * The persistent class for the SecurityUser database table.
 * 
 */
@Entity
@NamedQuery(name="SecurityUser.findAll", query="SELECT s FROM SecurityUser s")
@EntityListeners(RegistraEntidadListener.class)
public class SecurityUser implements Serializable , Persistable<Integer> {
	private static final long serialVersionUID = 1L;

	@Id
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

	@Temporal(value = TemporalType.DATE)
	@Column(name="fechaAlta")
	private Date fechaAlta;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_baja")
	private Date fechaBaja;

	@Temporal(value = TemporalType.TIMESTAMP)
	@Column(name="fecha_ultimo_acceso")
	private Date fechaUltimoAcceso;
	
	@Transient
	private String nombreRol;
	
	@Transient
	private boolean isNew;

	
	//TODO EIBISA01  AcitividadBitacoras 
    public boolean isNew() {
        return isNew;
    }

    // Getters y setters adicionales
    
    // Método para establecer el estado de la entidad
  //TODO EIBISA01  AcitividadBitacoras 
    public void setNew(boolean isNew) {
        this.isNew = isNew;
    }
	
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public SecurityUser() {
	}
	
	public SecurityUser(Integer idUsuario, String nombreUsuario) {
		this.id = idUsuario;
		this.username = nombreUsuario;
	}

	public SecurityUser(Integer id) {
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
	
	

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	@Override
	public String toString() {
		return "SecurityUser [id=" + id + ", username=" + username + "]";
	}


}