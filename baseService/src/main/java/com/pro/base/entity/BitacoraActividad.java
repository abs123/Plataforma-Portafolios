package com.pro.base.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

 

@Entity
@Table(name = "bitacora_actividad") 
public class BitacoraActividad implements Serializable{
	
	private static final long serialVersionUID = 0L;
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	@Column(name="id_bitacora")
	private BigInteger idBitacora;
	
	@Column (name = "id_pantalla",nullable = true)
	private Integer idPantalla;
	
	@Column (name = "id_usuario",nullable = true)
	private Integer idUsuario;
	
	@Column (name = "id_evento",nullable = true)
	private Integer idEvento;
	
    @Column(name = "direccion_ip")
    private String direccionIp;
	
    @Transient
	private String moduloAcceso;
	
	@Column (name = "fecha_transaccion",nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaTransaccion;
	
	@Column (name = "tabla",nullable = true)
	private String tabla;

	@Column (name = "query",nullable = true)
	private String query;	 
	
	@Transient
	private String descripcionRole;
	
	@Transient
	private String usuarioUsername;
	
	@Transient
	private String usuarioNombres;
	
	@Transient
	private String usuarioCorreo;
	
	@Transient
	private String codigoEvento;
	
	@Transient
	private String nombreEvento;
	
	@Transient
	private String descripcionEvento;
	
	@Transient
	private  String fechaInicio; 
	
	@Transient
	private  String fechaFin;
	
	@Transient
	private  Integer pagina;
	
	@Transient
	private  Integer numeroRegistros; 

	
	@Transient
	private DetalleBitacoraAtividad detalleBitacoraAtividad; 
	
	@Transient
    private String codigoTransaccion;
    
    
	@Transient
    private String nombreUsuario;
    
	@Transient
     private String correo;
     
	@Transient
    private String nombreRol;
	
	@Transient
	private Integer estatusUsuarioInt;
	
	@Transient
    private String urlPantalla;
	
	@Transient
    private String nombreModulo;
	
	@Transient
	 private Integer intentosFallidos;
	
	public BigInteger getIdBitacora() {
		return idBitacora;
	}

	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}

	public Integer getIdPantalla() {
		return idPantalla;
	}

	public void setIdPantalla(Integer idPantalla) {
		this.idPantalla = idPantalla;
	}

	public Integer getIdUsurio() {
		return idUsuario;
	}

	public void setIdUsurio(Integer idUsurio) {
		this.idUsuario = idUsurio;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public String getModuloAcceso() {
		return moduloAcceso;
	}

	public void setModuloAcceso(String moduloAcceso) {
		this.moduloAcceso = moduloAcceso;
	}

	public Date getFechaTransaccion() {
		return fechaTransaccion;
	}

	public void setFechaTransaccion(Date fechaTransaccion) {
		this.fechaTransaccion = fechaTransaccion;
	}

	public String getTabla() {
		return tabla;
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public String getDescripcionRole() {
		return descripcionRole;
	}

	public void setDescripcionRole(String descripcionRole) {
		this.descripcionRole = descripcionRole;
	}

	public String getUsuarioUsername() {
		return usuarioUsername;
	}

	public void setUsuarioUsername(String usuarioUsername) {
		this.usuarioUsername = usuarioUsername;
	}

	public String getUsuarioNombres() {
		return usuarioNombres;
	}

	public void setUsuarioNombres(String usuarioNombres) {
		this.usuarioNombres = usuarioNombres;
	}

	public String getUsuarioCorreo() {
		return usuarioCorreo;
	}

	public void setUsuarioCorreo(String usuarioCorreo) {
		this.usuarioCorreo = usuarioCorreo;
	}

	public String getCodigoEvento() {
		return codigoEvento;
	}

	public void setCodigoEvento(String codigoEvento) {
		this.codigoEvento = codigoEvento;
	}

	public String getNombreEvento() {
		return nombreEvento;
	}

	public void setNombreEvento(String nombreEvento) {
		this.nombreEvento = nombreEvento;
	}

	public String getDescripcionEvento() {
		return descripcionEvento;
	}

	public void setDescripcionEvento(String descripcionEvento) {
		this.descripcionEvento = descripcionEvento;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Integer getPagina() {
		return pagina;
	}

	public void setPagina(Integer pagina) {
		this.pagina = pagina;
	}

	public Integer getNumeroRegistros() {
		return numeroRegistros;
	}

	public void setNumeroRegistros(Integer numeroRegistros) {
		this.numeroRegistros = numeroRegistros;
	}


	public DetalleBitacoraAtividad getDetalleBitacoraAtividad() {
		return detalleBitacoraAtividad;
	}

	public void setDetalleBitacoraAtividad(DetalleBitacoraAtividad detalleBitacoraAtividad) {
		this.detalleBitacoraAtividad = detalleBitacoraAtividad;
	}

	public String getCodigoTransaccion() {
		return codigoTransaccion;
	}

	public void setCodigoTransaccion(String codigoTransaccion) {
		this.codigoTransaccion = codigoTransaccion;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getEstatusUsuarioInt() {
		return estatusUsuarioInt;
	}

	public void setEstatusUsuarioInt(Integer estatusUsuarioInt) {
		this.estatusUsuarioInt = estatusUsuarioInt;
	}

	public String getUrlPantalla() {
		return urlPantalla;
	}

	public void setUrlPantalla(String urlPantalla) {
		this.urlPantalla = urlPantalla;
	}

	public String getNombreModulo() {
		return nombreModulo;
	}

	public void setNombreModulo(String nombreModulo) {
		this.nombreModulo = nombreModulo;
	}

	public Integer getIntentosFallidos() {
		return intentosFallidos;
	}

	public void setIntentosFallidos(Integer intentosFallidos) {
		this.intentosFallidos = intentosFallidos;
	}

	@Override
	public String toString() {
		return "BitacoraActividades [idBitacora=" + idBitacora + ", idPantalla=" + idPantalla + ", idUsuario="
				+ idUsuario + ", idEvento=" + idEvento + ", direccionIp=" + direccionIp + ", moduloAcceso="
				+ moduloAcceso + ", fechaTransaccion=" + fechaTransaccion + ", tabla=" + tabla + ", query=" + query
				+ ", descripcionRole=" + descripcionRole + ", usuarioUsername=" + usuarioUsername + ", usuarioNombres="
				+ usuarioNombres + ", usuarioCorreo=" + usuarioCorreo + ", codigoEvento=" + codigoEvento
				+ ", nombreEvento=" + nombreEvento + ", descripcionEvento=" + descripcionEvento + ", fechaInicio="
				+ fechaInicio + ", fechaFin=" + fechaFin + ", pagina=" + pagina + ", numeroRegistros=" + numeroRegistros
				+ ", detalleBitacoraAtividad=" + detalleBitacoraAtividad
				+ ", codigoTransaccion=" + codigoTransaccion + ", nombreUsuario=" + nombreUsuario + ", correo=" + correo
				+ ", nombreRol=" + nombreRol + ", estatusUsuarioInt=" + estatusUsuarioInt + ", urlPantalla="
				+ urlPantalla + ", nombreModulo=" + nombreModulo + ", intentosFallidos=" + intentosFallidos + "]";
	}

	
}