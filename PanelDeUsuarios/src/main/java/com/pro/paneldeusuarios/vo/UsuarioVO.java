package com.pro.paneldeusuarios.vo;



import java.io.Serializable;
import java.util.Date;
import java.util.Set;



public class UsuarioVO implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long itemsPerPage;
	
	private Long pageNumber;

	private Integer idUsuario;

	private Date fechaCambioPw;

	private String password;

	private Integer intentosFallidos;
	
	private String bloqueadoPorIntentos;

	private Integer iterations;

	private String salt;

	private Integer estatus;
	
	private String estatusDesc;

	private Date temporizadorBloqueo;

	private String usuario;

	private String nombre;

	private String paterno;
	
	private String materno;

	private String correo;

	private Integer vigencia;

	private Date fechaAlta;

	private Date fechaBaja;

	private Date fechaUltimoAcceso;

	private Boolean generarPassword;
	
	private Set<RolVO> roles;

	private Integer idRol;
	
	private Integer idPospecto;
	
	private String idError;
	
	private String descripcionError;
	
	private String descripcionRoles;
	
	private Boolean cambiarPassword;
	
	private String rfc;
	
	private String url;


	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getDescripcionRoles() {
		return descripcionRoles;
	}

	public void setDescripcionRoles(String descripcionRoles) {
		if(descripcionRoles != null && !descripcionRoles.equals(""))
			descripcionRoles = descripcionRoles.replaceAll("\\[", "").replaceAll("\\]", "");
		this.descripcionRoles = descripcionRoles;
	}

	public Boolean getCambiarPassword() {
		return cambiarPassword;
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

	public void setCambiarPassword(Boolean cambiarPassword) {
		this.cambiarPassword = cambiarPassword;
	}

	public String getIdError() {
		return idError;
	}

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public void setIdError(String idError) {
		this.idError = idError;
	}

	public String getDescripcionError() {
		return descripcionError;
	}

	public void setDescripcionError(String descripcionError) {
		this.descripcionError = descripcionError;
	}

	public Set<RolVO> getRoles() {
		return roles;
	}

	public void setRoles(Set<RolVO> roles) {
		this.roles = roles;
	}

	public Boolean getGenerarPassword() {
		return generarPassword;
	}

	public void setGenerarPassword(Boolean generarPassword) {
		this.generarPassword = generarPassword;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getBloqueadoPorIntentos() {
		return bloqueadoPorIntentos;
	}

	public void setBloqueadoPorIntentos(String bloqueadoPorIntentos) {
		this.bloqueadoPorIntentos = bloqueadoPorIntentos;
	}

	public Long getItemsPerPage() {
		return itemsPerPage;
	}

	public void setItemsPerPage(Long itemsPerPage) {
		this.itemsPerPage = itemsPerPage;
	}

	public Long getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(Long pageNumber) {
		this.pageNumber = pageNumber;
	}

	public Integer getEstatus() {
		return estatus;
	}

	public void setEstatus(Integer estatus) {
		this.estatus = estatus;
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

	public UsuarioVO() {
	}

	public Integer getIdUsuario() {
		return this.idUsuario;
	}

	public void setId(Integer id) {
		this.idUsuario = id;
	}

	public Date getFechaCambioPw() {
		return this.fechaCambioPw;
	}

	public void setFechaCambioPw(Date fechaCambioPwd) {
		this.fechaCambioPw = fechaCambioPwd;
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
	
	

	public Integer getIdPospecto() {
		return idPospecto;
	}

	public void setIdPospecto(Integer idPospecto) {
		this.idPospecto = idPospecto;
	}

	public String getNombre() {
		return nombre;
	}

	public String getNombreCompleto() {
		StringBuilder sb = new StringBuilder();
		sb.append(nombre != null && !nombre.equals("") ? nombre : "");
		sb.append(paterno != null && !paterno.equals("") ? " " + paterno : "");
		sb.append(materno != null && !materno.equals("") ? " " + materno : "");
		
		return sb.toString();
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEstatusDesc() {
		return estatusDesc;
	}

	public void setEstatusDesc(String estatusDesc) {
		this.estatusDesc = estatusDesc;
	}

	public Integer getVigencia() {
		return vigencia;
	}

	public void setVigencia(Integer vigencia) {
		this.vigencia = vigencia;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@Override
	public String toString() {
		return "UsuarioVO [idUsuario=" + this.idUsuario + ", usuario=" + this.usuario + "]";
	}


}