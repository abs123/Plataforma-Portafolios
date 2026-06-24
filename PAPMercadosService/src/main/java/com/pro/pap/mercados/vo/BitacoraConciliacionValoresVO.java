package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

import com.pro.pap.mercados.entity.BitacoraConciliacionValores;


/**
 * The persistent class for the log database table.
 * 
 */
public class BitacoraConciliacionValoresVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long idBitacoraConciliacionValores;

	private Date fecha;

	private Date fechaEjeucion;

	private String estatus;
	
	private String usuario;
	
	private Integer idUsuario;

	private String rutaDocumento;

	private Boolean generoError;

	private String resultado;
	
	private String comentario;
	
	public BitacoraConciliacionValoresVO(){
		
	}
	
	public Integer getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}


	public String getComentario() {
		return comentario;
	}


	public void setComentario(String comentario) {
		this.comentario = comentario;
	}


	public BitacoraConciliacionValoresVO(BitacoraConciliacionValores bitacora){
		this.idBitacoraConciliacionValores = bitacora.getIdBitacoraConciliacionValores();
		this.fecha = new Date(bitacora.getFecha().getTime());
		this.fechaEjeucion = bitacora.getFechaEjeucion();
		this.estatus = bitacora.getEstatus();
		this.generoError = bitacora.getGeneroError();
		this.idUsuario = bitacora.getIdUsuario();
		this.comentario = bitacora.getComentario();
		if(bitacora.getUsuario() != null)
			this.usuario = bitacora.getUsuario().getUsername();
		else
			this.usuario= "SISTEMA";
		this.rutaDocumento = bitacora.getRutaDocumento();
	}

	public Long getIdBitacoraConciliacionValores() {
		return idBitacoraConciliacionValores;
	}

	public void setIdBitacoraConciliacionValores(Long idBitacoraConciliacionValores) {
		this.idBitacoraConciliacionValores = idBitacoraConciliacionValores;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Date getFechaEjeucion() {
		return fechaEjeucion;
	}

	public void setFechaEjeucion(Date fechaEjeucion) {
		this.fechaEjeucion = fechaEjeucion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getRutaDocumento() {
		return rutaDocumento;
	}

	public void setRutaDocumento(String rutaDocumento) {
		this.rutaDocumento = rutaDocumento;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Boolean getGeneroError() {
		return generoError;
	}

	public void setGeneroError(Boolean generoError) {
		this.generoError = generoError;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		this.resultado = resultado;
	}	
	
}