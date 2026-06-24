package com.pro.base.dto;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class BitacoraActividadDetalleVO implements Serializable {
	private static final long serialVersionUID = 0L;
	
	private BigInteger idDetalleBitacoraAtividad;
	private BigInteger idBitacora;
	private BigInteger idRegistroModificado;
	private Date  fechaRegistro;
	private String tipo_operacion;
	private String estadoAnterior;
	private String estadoPosterior;
	private String nombreEntidad;
	
	
	
	public BigInteger getIdDetalleBitacoraAtividad() {
		return idDetalleBitacoraAtividad;
	}
	public void setIdDetalleBitacoraAtividad(BigInteger idDetalleBitacoraAtividad) {
		this.idDetalleBitacoraAtividad = idDetalleBitacoraAtividad;
	}
	public BigInteger getIdBitacora() {
		return idBitacora;
	}
	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}
	public BigInteger getIdRegistroModificado() {
		return idRegistroModificado;
	}
	public void setIdRegistroModificado(BigInteger idRegistroModificado) {
		this.idRegistroModificado = idRegistroModificado;
	}
	public Date getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public String getTipo_operacion() {
		return tipo_operacion;
	}
	public void setTipo_operacion(String tipo_operacion) {
		this.tipo_operacion = tipo_operacion;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getEstadoAnterior() {
		return estadoAnterior;
	}
	public void setEstadoAnterior(String estadoAnterior) {
		this.estadoAnterior = estadoAnterior;
	}
	public String getEstadoPosterior() {
		return estadoPosterior;
	}
	public void setEstadoPosterior(String estadoPosterior) {
		this.estadoPosterior = estadoPosterior;
	}
	public String getNombreEntidad() {
		return nombreEntidad;
	}
	public void setNombreEntidad(String nombreEntidad) {
		this.nombreEntidad = nombreEntidad;
	}
	@Override
	public String toString() {
		return "DetalleBitacoraAtividadVO [idDetalleBitacoraAtividad=" + idDetalleBitacoraAtividad + ", idBitacora="
				+ idBitacora + ", idRegistroModificado=" + idRegistroModificado + ", fechaRegistro=" + fechaRegistro
				+ ", tipo_operacion=" + tipo_operacion + ", estadoAnterior=" + estadoAnterior + ", estadoPosterior="
				+ estadoPosterior + ", nombreEntidad=" + nombreEntidad + "]";
	}

	
	
}
	