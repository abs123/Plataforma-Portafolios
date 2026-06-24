package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * The serializable class for the log database table.
 * 
 */
public class BitacoraVO implements Serializable {
	private static final long serialVersionUID = 1L;

	private String descEvento;

	private Timestamp fecha;

	private long id;

	private String nivel;

	private String tipoEvento;

	private String usuario;

	public BitacoraVO() {
	}

	public BitacoraVO(long id, String descEvento) {
		super();
		this.descEvento = descEvento;
		this.id = id;
	}

	public String getDescEvento() {
		return this.descEvento;
	}

	public void setDescEvento(String descEvento) {
		this.descEvento = descEvento;
	}

	public Timestamp getFecha() {
		return this.fecha;
	}

	public void setFecha(Timestamp fecha) {
		this.fecha = fecha;
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNivel() {
		return this.nivel;
	}

	public void setNivel(String nivel) {
		this.nivel = nivel;
	}

	public String getTipoEvento() {
		return this.tipoEvento;
	}

	public void setTipoEvento(String tipoEvento) {
		this.tipoEvento = tipoEvento;
	}

	public String getUsuario() {
		return this.usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

}