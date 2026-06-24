package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.pro.email.dao.entity.EventoPlantilla;


/**
 * The persistent class for the destinatario database table.
 * 
 */
@Entity
@Table(name="bitacora_envio_correo")
@NamedQuery(name="BitacoraEnvioCorreo.findAll", query="SELECT d FROM Destinatario d")
public class BitacoraEnvioCorreo implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_bitacora_envio_correo")
	private int idBitacoraDestinatario;

	@Column(name="mensaje_eviado")
	private String mensajeEviado;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="fecha_envio")
	private Date fechaEnvio;

//	@Column(name="id_evento_plantilla")
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="id_evento_plantilla", nullable=false, insertable=false, updatable=false)
	private EventoPlantilla eventoPlantilla;

	public int getIdBitacoraDestinatario() {
		return idBitacoraDestinatario;
	}

	public void setIdBitacoraDestinatario(int idBitacoraDestinatario) {
		this.idBitacoraDestinatario = idBitacoraDestinatario;
	}

	public String getMensajeEviado() {
		return mensajeEviado;
	}

	public void setMensajeEviado(String mensajeEviado) {
		this.mensajeEviado = mensajeEviado;
	}

	public Date getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(Date fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public EventoPlantilla getEventoPlantilla() {
		return eventoPlantilla;
	}

	public void setEventoPlantilla(EventoPlantilla eventoPlantilla) {
		this.eventoPlantilla = eventoPlantilla;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}