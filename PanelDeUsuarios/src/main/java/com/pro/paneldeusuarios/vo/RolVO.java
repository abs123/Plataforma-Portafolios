package com.pro.paneldeusuarios.vo;



import java.io.Serializable;
import java.util.Set;


@SuppressWarnings("serial")
public class RolVO implements Serializable, Comparable<RolVO> {

    private Integer idRol;
    private String descripcion;
    private String nombre;
	private boolean activo;
	private Boolean seleccionado;
	private String idError;
    private String descripcionError;
	

	public Boolean getSeleccionado() {
		return seleccionado;
	}

	public void setSeleccionado(Boolean seleccionado) {
		this.seleccionado = seleccionado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getIdError() {
		return idError;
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

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public boolean getActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	@Override
	public int compareTo(RolVO o) {
		if(this.getIdRol()>  o.getIdRol())
			return 0;
		else
			return -1;
	}

	@Override
	public String toString() {
//		if( descripcion != null)
//			return descripcion.toUpperCase();

		return descripcion;
	}
}
