package com.pro.pap.mercados.vo;

import java.io.Serializable;
import java.util.Date;

import org.springframework.beans.BeanUtils;

import com.pro.pap.mercados.entity.ModificacionPortafolio;

public class ModificacionPortafolioVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long idModificacion;
	
	private Date fechaSolicitud;
	
	private Double montoSolicitud;
	
	private Double precioLimpioSolicitud;
	
	private SecurityUserVO usuarioSolicitante;
	
	private Date fechaModificacion;
	
	private Double montoModificacion;
	
	private Double precioLimpioModificacion;
	
	private SecurityUserVO usuarioModificacion;
		
	private PortafolioMovimientoVO portafolioMovimiento;
	
	public ModificacionPortafolioVO(ModificacionPortafolio modificacion){
		this.idModificacion = modificacion.getIdModificacion();
		this.fechaSolicitud = modificacion.getFechaOperacion();
		this.montoSolicitud = modificacion.getMonto();
		this.precioLimpioSolicitud = modificacion.getPrecioLimpio();
		this.usuarioSolicitante = new SecurityUserVO(modificacion.getUsuarioSolicitante());	
		if(modificacion.getUsuarioModificacion() != null)
			this.usuarioModificacion = new SecurityUserVO(modificacion.getUsuarioModificacion());	
		this.portafolioMovimiento = new PortafolioMovimientoVO();		
		BeanUtils.copyProperties(modificacion.getPortafolioMovimiento(), this.portafolioMovimiento);
	}
	
	public ModificacionPortafolioVO(){
		
	}

	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}

	public PortafolioMovimientoVO getPortafolioMovimiento() {
		return portafolioMovimiento;
	}

	public void setPortafolioMovimiento(PortafolioMovimientoVO portafolioMovimiento) {
		this.portafolioMovimiento = portafolioMovimiento;
	}

	public SecurityUserVO getUsuarioSolicitante() {
		return usuarioSolicitante;
	}

	public void setUsuarioSolicitante(SecurityUserVO usuarioSolicitante) {
		this.usuarioSolicitante = usuarioSolicitante;
	}

	public Double getMontoSolicitud() {
		return montoSolicitud;
	}

	public void setMontoSolicitud(Double montoSolicitud) {
		this.montoSolicitud = montoSolicitud;
	}

	public Double getPrecioLimpioSolicitud() {
		return precioLimpioSolicitud;
	}

	public void setPrecioLimpioSolicitud(Double precioLimpioSolicitud) {
		this.precioLimpioSolicitud = precioLimpioSolicitud;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public Double getMontoModificacion() {
		return montoModificacion;
	}

	public void setMontoModificacion(Double montoModificacion) {
		this.montoModificacion = montoModificacion;
	}

	public Double getPrecioLimpioModificacion() {
		return precioLimpioModificacion;
	}

	public void setPrecioLimpioModificacion(Double precioLimpioModificacion) {
		this.precioLimpioModificacion = precioLimpioModificacion;
	}

	public SecurityUserVO getUsuarioModificacion() {
		return usuarioModificacion;
	}

	public void setUsuarioModificacion(SecurityUserVO usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}	

	public Long getIdModificacion() {
		return idModificacion;
	}

	public void setIdModificacion(Long idModificacion) {
		this.idModificacion = idModificacion;
	}

	@Override
	public String toString() {
		return "ModificacionPortafolioVO [fechaSolicitud=" + fechaSolicitud + ", montoSolicitud=" + montoSolicitud
				+ ", precioLimpioSolicitud=" + precioLimpioSolicitud + ", usuarioSolicitante=" + usuarioSolicitante.getUsername()
				+ ", fechaModificacion=" + fechaModificacion + ", montoModificacion=" + montoModificacion
				+ ", precioLimpioModificacion=" + precioLimpioModificacion + ", usuarioModificacion="
				+ usuarioModificacion.getUsername() + ", portafolioMovimiento=" + portafolioMovimiento + "]";
	}	
}
