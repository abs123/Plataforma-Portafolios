package com.pro.paneldeusuarios.vo;



public class SecurityFunctionVO {
	
	
	public Integer idSecurityFucntion;
	public String nombreFunction;
	public String descripcion;
    public boolean activo;
    private Integer idRol;
    private Integer idError;
    private String url;
    private String nombreRol;
    
	public Integer getIdSecurityFucntion() {
		return idSecurityFucntion;
	}
	public void setIdSecurityFucntion(Integer idSecurityFucntion) {
		this.idSecurityFucntion = idSecurityFucntion;
	}
	public String getNombreFunction() {
		return nombreFunction;
	}
	public void setNombreFunction(String nombreFunction) {
		this.nombreFunction = nombreFunction;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	public Integer getIdRol() {
		return idRol;
	}
	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}
	public Integer getIdError() {
		return idError;
	}
	public void setIdError(Integer idError) {
		this.idError = idError;
	}
	
	
	
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	
	
	
	public String getNombreRol() {
		return nombreRol;
	}
	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}
	@Override
	public String toString() {
		return "SecurityFunctionVO [idSecurityFucntion=" + idSecurityFucntion + ", nombreFunction=" + nombreFunction
				+ ", descripcion=" + descripcion + ", activo=" + activo + ", idRol=" + idRol + ", idError=" + idError
				+ ", url=" + url + ", nombreRol=" + nombreRol + "]";
	}
	
	

}
