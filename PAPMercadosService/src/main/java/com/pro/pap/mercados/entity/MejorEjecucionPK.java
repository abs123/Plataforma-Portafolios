package com.pro.pap.mercados.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class MejorEjecucionPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Column(name = "fecha_operacion")
	private Date fechaOperacion;
	@Column(name = "id_portafolio_movimiento")
	private Integer idPortafolioMovimiento;
	@Column(name = "id_crims")
	private Integer iDcrims;
	
	public Date getFechaOperacion() {
		return fechaOperacion;
	}
	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}
	public Integer getIdPortafolioMovimiento() {
		return idPortafolioMovimiento;
	}
	public void setIdPortafolioMovimiento(Integer idPortafolioMovimiento) {
		this.idPortafolioMovimiento = idPortafolioMovimiento;
	}
	public Integer getiDcrims() {
		return iDcrims;
	}
	public void setiDcrims(Integer iDcrims) {
		this.iDcrims = iDcrims;
	}

	

	
	
	

}
