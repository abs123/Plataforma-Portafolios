package com.pro.pap.mercados.entity;

import java.math.BigInteger;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "archivo_mejor_ejecucion")
public class ArchivoMejorEjecucion {

	@Id
	@GeneratedValue(
			strategy = GenerationType.IDENTITY
			)
	@Column(
			name = "id_archivo",
			nullable = false
			)
	BigInteger id_archivo;

	@Column(
			name = "id",
			nullable = true
			)
	private BigInteger id;

	@Column(
			name = "nombre_archivo",
			nullable = false
			)
	private String nombreArchivo;

	@Column(
			name = "extension",
			nullable = false
			)
	private String extension;

	@Column(
			name = "ruta",
			nullable = false
			)
	private String ruta;

	@Column(
			name = "fecha_carga",
			nullable = false
			)
	private Date fechaCarga;

	@Column(
			name = "tamanio_archivo",
			nullable = false
			)
	private Integer tamanioArchivo;
	
	
	@Column(
			name = "id_orden_crims",
			nullable = false
			)
	private Long idOrdenCrims;
	

	public BigInteger getId_archivo() {
		return id_archivo;
	}

	public void setId_archivo(BigInteger id_archivo) {
		this.id_archivo = id_archivo;
	}

	public BigInteger getId() {
		return id;
	}

	public void setId(BigInteger id) {
		this.id = id;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	public Date getFechaCarga() {
		return fechaCarga;
	}

	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}

	public Integer getTamanioArchivo() {
		return tamanioArchivo;
	}

	public void setTamanioArchivo(Integer tamanioArchivo) {
		this.tamanioArchivo = tamanioArchivo;
	}
	
	
	

	public Long getIdOrdenCrims() {
		return idOrdenCrims;
	}

	public void setIdOrdenCrims(Long idOrdenCrims) {
		this.idOrdenCrims = idOrdenCrims;
	}

	@Override
	public String toString() {
		return "ArchivoMejorEjecucion [id_archivo=" + id_archivo + ", id=" + id + ", nombreArchivo=" + nombreArchivo
				+ ", extension=" + extension + ", ruta=" + ruta + ", fechaCarga=" + fechaCarga + ", tamanioArchivo="
				+ tamanioArchivo + ", idOrdenCrims=" + idOrdenCrims + "]";
	}

	

	

}
