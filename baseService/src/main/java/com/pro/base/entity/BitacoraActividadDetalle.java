
package com.pro.base.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
 

@Entity
@Table(name ="bitacora_actividad_detalle")
public class BitacoraActividadDetalle implements Serializable {
	
	private static final long serialVersionUID = 1L;
	 
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_log")
    private BigInteger idLog;
 
    @Column(name = "id_registro_modificado")
    private BigInteger idRegistroModificado;
 
    @Column(name = "nombre_entidad", nullable = true, length = 50)
    private String nombreEntidad;
 
    @Column(name = "tipo_operacion", nullable = true, length = 50)
    private String tipoOperacion;
 
    @Column(name = "estado_anterior", nullable = true, columnDefinition = "VARCHAR(MAX)")
    private String estadoAnterior;
 
    @Column(name = "estado_posterior", nullable = true, columnDefinition = "VARCHAR(MAX)")
    private String estadoPosterior;
    
    @Column(name = "fecha_registro")
    private Date fechaRegistro;
     
    @Column(name = "id_bitacora", nullable = false)
    private BigInteger idBitacora;

    
 // Constructors
    public BitacoraActividadDetalle() {}


	public BigInteger getIdLog() {
		return idLog;
	}


	public void setIdLog(BigInteger idLog) {
		this.idLog = idLog;
	}


	public BigInteger getIdRegistroModificado() {
		return idRegistroModificado;
	}


	public void setIdRegistroModificado(BigInteger idRegistroModificado) {
		this.idRegistroModificado = idRegistroModificado;
	}


	public String getNombreEntidad() {
		return nombreEntidad;
	}


	public void setNombreEntidad(String nombreEntidad) {
		this.nombreEntidad = nombreEntidad;
	}


	public String getTipoOperacion() {
		return tipoOperacion;
	}


	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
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


	public Date getFechaRegistro() {
		return fechaRegistro;
	}


	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}


	public BigInteger getIdBitacora() {
		return idBitacora;
	}


	public void setIdBitacora(BigInteger idBitacora) {
		this.idBitacora = idBitacora;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	@Override
	public String toString() {
		return "RegistraLog [idLog=" + idLog + ", idRegistroModificado=" + idRegistroModificado + ", nombreEntidad="
				+ nombreEntidad + ", tipoOperacion=" + tipoOperacion + ", estadoAnterior=" + estadoAnterior
				+ ", estadoPosterior=" + estadoPosterior + ", fechaRegistro=" + fechaRegistro + ", idBitacora="
				+ idBitacora + "]";
	}

    
    
     

	
}
