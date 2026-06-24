package com.pro.base.dto;

import java.util.Date;

public class SecurityUserLoginVO {
	
	
	    private Date fechaCambioPwd;
	    private Date fechaUltimoAcceso;
	    private int status;
	    private int intentosFallidos;
	    private String correo;
	    private String nombreRol;

	    public SecurityUserLoginVO(Date fechaCambioPwd, Date fechaUltimoAcceso, int status, int intentosFallidos, String correo) {
	        this.fechaCambioPwd = fechaCambioPwd;
	        this.fechaUltimoAcceso = fechaUltimoAcceso;
	        this.status = status;
	        this.intentosFallidos = intentosFallidos;
	        this.correo = correo;
	    }

	    // Getters and Setters
	    public Date getFechaCambioPwd() {
	        return fechaCambioPwd;
	    }

	    public void setFechaCambioPwd(Date fechaCambioPwd) {
	        this.fechaCambioPwd = fechaCambioPwd;
	    }

	    public Date getFechaUltimoAcceso() {
	        return fechaUltimoAcceso;
	    }

	    public void setFechaUltimoAcceso(Date fechaUltimoAcceso) {
	        this.fechaUltimoAcceso = fechaUltimoAcceso;
	    }

	    public int getStatus() {
	        return status;
	    }

	    public void setStatus(int status) {
	        this.status = status;
	    }

	    public int getIntentosFallidos() {
	        return intentosFallidos;
	    }

	    public void setIntentosFallidos(int intentosFallidos) {
	        this.intentosFallidos = intentosFallidos;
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
	    
	    

}
