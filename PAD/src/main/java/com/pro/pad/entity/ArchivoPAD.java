package com.pro.pad.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.pro.base.entity.FuenteDatos;
import com.pro.base.vo.FuenteDatosVO;


@Entity
@Table(name="archivo")
public class ArchivoPAD  implements Serializable {
	
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_archivo", nullable = true)
	private BigInteger idArchivo;

	@Column(name = "id_usuario_modificacion", nullable = true)
	private Integer idUsuarioModificacion;

	@Column(name = "acronimo", nullable = true)
	private String acronimo;

	@Column(name = "nombre_archivo_origen", nullable = true)
	private String nombreArchivoOrigen;
	
	@Column(name = "nombre_archivo_destino", nullable = true)
	private String nombreArchivoDestino;

	@Column(name = "extension", nullable = true)
	private String extension;

	@Column(name = "id_fuente_datos_origen", nullable = true)
	private BigInteger idFuenteDatosOrigen;

	@Column(name = "id_fuente_datos_destino", nullable = true)
	private BigInteger idFuenteDatosDestino;

	@Column(name = "id_periodicidad", nullable = true)
	private Integer idPeriodicidad;

	@Column(name = "fecha_modificacion", nullable = true)
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaModificacion;

	@Column(name = "activo", nullable = true)
	private Integer activo;

	@Column(name = "hora_inicial", nullable = true)
	@Temporal(TemporalType.TIME)
	private Date horaInicial;

	@Column(name = "hora_final", nullable = true)
	@Temporal(TemporalType.TIME)
	private Date horaFinal;
	
	@Column(name = "ruta_origen", nullable = false)
	private String rutaOrigen;
	
	@Column(name = "ruta_destino", nullable = false)
	private String rutaDestino;
	
	@Column(name = "descripcion", nullable = true)
	private String descripcion;
	
	@Column(name = "borrar_del_origen", nullable = true)
	private boolean borrarDelOrigen;
	
	@Column(name = "diasdiferencia", nullable = true)
	private Integer diasDiferencia;
	
	@Transient
	@Column(name = "proveedorOrigen", nullable = true)
	private String proveedorOrigen;
	
	@Transient
	@Column(name = "proveedorDestino", nullable = true)
	private String proveedorDestino;
	
	@Transient
	@Column(name = "periodicidad", nullable = true)
	private String periodicidad;
	
	@Transient
	@Column(name = "usuarioModificacion", nullable = true)
	private String usuarioModificacion;
	
	@Transient
	private boolean reproceso;
	
	@Transient
	private FuenteDatosVO fuenteDatosOrigen;
	
	@Transient
	private FuenteDatosVO fuenteDatosDestino;
	

	public BigInteger getIdArchivo() {
		return idArchivo;
	}

	public void setIdArchivo(BigInteger idArchivo) {
		this.idArchivo = idArchivo;
	}

	public Integer getIdUsuarioModificacion() {
		return idUsuarioModificacion;
	}

	public void setIdUsuarioModificacion(Integer idUsuarioModificacion) {
		this.idUsuarioModificacion = idUsuarioModificacion;
	}

	

	public String getAcronimo() {
		return acronimo;
	}

	public void setAcronimo(String acronimo) {
		this.acronimo = acronimo;
	}
	
	public String getNombreArchivoOrigen() {
		return nombreArchivoOrigen;
	}

	public void setNombreArchivoOrigen(String nombreArchivoOrigen) {
		this.nombreArchivoOrigen = nombreArchivoOrigen;
	}

	public String getNombreArchivoDestino() {
		return nombreArchivoDestino;
	}

	public void setNombreArchivoDestino(String nombreArchivoDestino) {
		this.nombreArchivoDestino = nombreArchivoDestino;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public BigInteger getIdFuenteDatosOrigen() {
		return idFuenteDatosOrigen;
	}

	public void setIdFuenteDatosOrigen(BigInteger idFuenteDatosOrigen) {
		this.idFuenteDatosOrigen = idFuenteDatosOrigen;
	}

	public BigInteger getIdFuenteDatosDestino() {
		return idFuenteDatosDestino;
	}

	public void setIdFuenteDatosDestino(BigInteger idFuenteDatosDestino) {
		this.idFuenteDatosDestino = idFuenteDatosDestino;
	}

	public Integer getIdPeriodicidad() {
		return idPeriodicidad;
	}

	public void setIdPeriodicidad(Integer idPeriodicidad) {
		this.idPeriodicidad = idPeriodicidad;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	

	public Integer getActivo() {
		return activo;
	}

	public void setActivo(Integer activo) {
		this.activo = activo;
	}

	public Date getHoraInicial() {
		return horaInicial;
	}

	public void setHoraInicial(Date horaInicial) {
		this.horaInicial = horaInicial;
	}

	public Date getHoraFinal() {
		return horaFinal;
	}

	public void setHoraFinal(Date horaFinal) {
		this.horaFinal = horaFinal;
	}

	public String getRutaOrigen() {
		return rutaOrigen;
	}

	public void setRutaOrigen(String rutaOrigen) {
		this.rutaOrigen = rutaOrigen;
	}

	public String getRutaDestino() {
		return rutaDestino;
	}

	public void setRutaDestino(String rutaDestino) {
		this.rutaDestino = rutaDestino;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public boolean isBorrarDelOrigen() {
		return borrarDelOrigen;
	}

	public void setBorrarDelOrigen(boolean borrarDelOrigen) {
		this.borrarDelOrigen = borrarDelOrigen;
	}


	public String getProveedorOrigen() {
		return proveedorOrigen;
	}

	public void setProveedorOrigen(String proveedorOrigen) {
		this.proveedorOrigen = proveedorOrigen;
	}

	public String getProveedorDestino() {
		return proveedorDestino;
	}

	public void setProveedorDestino(String proveedorDestino) {
		this.proveedorDestino = proveedorDestino;
	}

	public String getPeriodicidad() {
		return periodicidad;
	}

	public void setPeriodicidad(String periodicidad) {
		this.periodicidad = periodicidad;
	}

	public String getUsuarioModificacion() {
		return usuarioModificacion;
	}

	public void setUsuarioModificacion(String usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}

	public Integer getDiasDiferencia() {
		return diasDiferencia;
	}

	public void setDiasDiferencia(Integer diasDiferencia) {
		this.diasDiferencia = diasDiferencia;
	}

	public boolean isReproceso() {
		return reproceso;
	}

	public void setReproceso(boolean reproceso) {
		this.reproceso = reproceso;
	}
	
	

	public FuenteDatosVO getFuenteDatosOrigen() {
		return fuenteDatosOrigen;
	}

	public void setFuenteDatosOrigen(FuenteDatosVO fuenteDatosOrigen) {
		this.fuenteDatosOrigen = fuenteDatosOrigen;
	}

	public FuenteDatosVO getFuenteDatosDestino() {
		return fuenteDatosDestino;
	}

	public void setFuenteDatosDestino(FuenteDatosVO fuenteDatosDestino) {
		this.fuenteDatosDestino = fuenteDatosDestino;
	}

	@Override
	public String toString() {
		return "ArchivoPAD [idArchivo=" + idArchivo + ", idUsuarioModificacion=" + idUsuarioModificacion + ", acronimo="
				+ acronimo + ", nombreArchivoOrigen=" + nombreArchivoOrigen + ", nombreArchivoDestino="
				+ nombreArchivoDestino + ", extension=" + extension + ", idFuenteDatosOrigen=" + idFuenteDatosOrigen
				+ ", idFuenteDatosDestino=" + idFuenteDatosDestino + ", idPeriodicidad=" + idPeriodicidad
				+ ", fechaModificacion=" + fechaModificacion + ", activo=" + activo + ", horaInicial=" + horaInicial
				+ ", horaFinal=" + horaFinal + ", rutaOrigen=" + rutaOrigen + ", rutaDestino=" + rutaDestino
				+ ", descripcion=" + descripcion + ", borrarDelOrigen=" + borrarDelOrigen + ", diasDiferencia="
				+ diasDiferencia + ", proveedorOrigen=" + proveedorOrigen + ", proveedorDestino=" + proveedorDestino
				+ ", periodicidad=" + periodicidad + ", usuarioModificacion=" + usuarioModificacion + ", reproceso="
				+ reproceso + ", fuenteDatosOrigen=" + fuenteDatosOrigen + ", fuenteDatosDestino=" + fuenteDatosDestino
				+ "]";
	}
	
}
