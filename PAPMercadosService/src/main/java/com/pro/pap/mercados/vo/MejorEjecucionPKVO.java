package com.pro.pap.mercados.vo;

import java.util.Date;

public class MejorEjecucionPKVO {
	
	private Date fechaOperacion;
    private Integer idPortaFolioMovimiento;
	private Integer iDcrims;
    
	public Date getFechaOperacion() {
		return fechaOperacion;
	}
	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}
	public Integer getIdPortaFolioMovimiento() {
		return idPortaFolioMovimiento;
	}
	public void setIdPortaFolioMovimiento(Integer idPortaFolioMovimiento) {
		this.idPortaFolioMovimiento = idPortaFolioMovimiento;
	}
	public Integer getiDcrims() {
		return iDcrims;
	}
	public void setiDcrims(Integer iDcrims) {
		this.iDcrims = iDcrims;
	}
   
    
    
}
