package com.pro.pap.beans.conta;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="sapConfirmacionLog")
public class SapConfirmacionLogDTO {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	/**
	* Fecha Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "budat", nullable = false)
	private String budat;
	
	/**
	* Tipo de confirmacion posibles valores
	* AU: Automatica
	* MA: Manual
	* AN: Anulacion
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "tipoConfirmacion", nullable = false)
	private String tipoConfirmacion;
	
	/**
	* Fecha Registro
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "fechaRegistro", nullable = true)
	private Date fechaRegistro;
	
	/**
	* Sociedad 
	* siempre es INFO
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "buksr", nullable = false)
	private String buksr;
	
	/**
	* Respuesta del Proceso
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "mensaje", nullable = false)
	private String mensaje;
	
	/**
	* Codigo de Respuesta del Proceso
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "retorno", nullable = false)
	private String retorno;
	
	/**
	* Referencia del Documento Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "xblnr", nullable = false)
	private String xblnr;
	
	/**
	* Numero de Documento Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "belnr", nullable = false)
	private String belnr;
	
	/**
	* Clase de Documento (F1,F2,etc.)
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "blart", nullable = false)
	private String blart;
	
	/**
	* Ejercicio Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "gjahr", nullable = false)
	private String gjahr;
	
	/**
	* Comentario del Documento Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "msgv1", nullable = false)
	private String msgv1;
	
	/**
	* Numero de Documento Contable de Anulacion
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "belnrAnul", nullable = false)
	private String belnrAnul;
	
	/**
	* Ejercicio Contable de Anulacion
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "gjahrAnul", nullable = false)
	private String gjahrAnul;
	
	/**
	* Comentario del Documento Contable de Anulacion
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "msgv1Anul", nullable = false)
	private String msgv1Anul;
	
	/**
	* Numero de Referencia para la Fecha Contable
	*
	* @author  ramzoide
	* @version 1.0
	* @since   2016-06-21 
	*/
	@Column(name = "numRef", nullable = false)
	private int numRef;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getBudat() {
		return budat;
	}

	public void setBudat(String budat) {
		this.budat = budat;
	}

	public String getTipoConfirmacion() {
		return tipoConfirmacion;
	}

	public void setTipoConfirmacion(String tipoConfirmacion) {
		this.tipoConfirmacion = tipoConfirmacion;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getBuksr() {
		return buksr;
	}

	public void setBuksr(String buksr) {
		this.buksr = buksr;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getRetorno() {
		return retorno;
	}

	public void setRetorno(String retorno) {
		this.retorno = retorno;
	}

	public String getXblnr() {
		return xblnr;
	}

	public void setXblnr(String xblnr) {
		this.xblnr = xblnr;
	}

	public String getBelnr() {
		return belnr;
	}

	public void setBelnr(String belnr) {
		this.belnr = belnr;
	}

	public String getBlart() {
		return blart;
	}

	public void setBlart(String blart) {
		this.blart = blart;
	}

	public String getGjahr() {
		return gjahr;
	}

	public void setGjahr(String gjahr) {
		this.gjahr = gjahr;
	}

	public String getMsgv1() {
		return msgv1;
	}

	public void setMsgv1(String msgv1) {
		this.msgv1 = msgv1;
	}

	public String getBelnrAnul() {
		return belnrAnul;
	}

	public void setBelnrAnul(String belnrAnul) {
		this.belnrAnul = belnrAnul;
	}

	public String getGjahrAnul() {
		return gjahrAnul;
	}

	public void setGjahrAnul(String gjahrAnul) {
		this.gjahrAnul = gjahrAnul;
	}

	public String getMsgv1Anul() {
		return msgv1Anul;
	}

	public void setMsgv1Anul(String msgv1Anul) {
		this.msgv1Anul = msgv1Anul;
	}

	public int getNumRef() {
		return numRef;
	}

	public void setNumRef(int numRef) {
		this.numRef = numRef;
	}

}
