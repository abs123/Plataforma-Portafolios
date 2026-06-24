package com.pro.pap.beans.conta;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="cifrasControl")
public class CifraControlDTO {
	
	public CifraControlDTO(){}
	
	public CifraControlDTO(String clasificacion, String nombreClasificacion, Date fechaContable, Date fechaRegistro, String xblnr, String source, String claveSap){
		setClasificacion(clasificacion);
		setNombreClasificacion(nombreClasificacion);
		setFechaContable(fechaContable);
		setFechaRegistro(fechaRegistro);
		setSource(source);
		setNumcargos(0);
		setCargo(0d);
		setNumabonos(0);
		setAbono(0d);
		setXblnr(xblnr);
		setClaveSap(claveSap);
	}
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Column(name = "fechaContable", nullable = false)
	private String fechaContable;
	
	@Column(name = "fechaRegistro", nullable = false)
	private Date fechaRegistro;
	
	@Column(name = "clasificacion", nullable = false)
	private String clasificacion;

	@Column(name = "numcargos", nullable = false)
	private Integer numcargos;

	@Column(name = "cargo", nullable = false)
	private Double cargo;

	@Column(name = "numabonos", nullable = false)
	private Integer numabonos;

	@Column(name = "abono", nullable = false)
	private Double abono;

	@Column(name = "source", nullable = false)
	private String source;
	
	@Column(name = "nombreClasificacion", nullable = true)
	private String nombreClasificacion;
	
	@Column(name = "xblnr", nullable = true)
	private String xblnr;
	
	@Column(name = "clave_sap", nullable = true)
	private String claveSap;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFechaContable() {
		return fechaContable;
	}

	public void setFechaContable(String fechaContable) {
		this.fechaContable = fechaContable;
	}
	
	public void setFechaContable(Date fechaContable) {
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			this.fechaContable = sdf.format(fechaContable);
		}catch(Exception e){
			this.fechaContable = null;
		}
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	public Integer getNumcargos() {
		return numcargos;
	}

	public void setNumcargos(Integer numcargos) {
		this.numcargos = numcargos;
	}

	public Double getCargo() {
		return cargo;
	}

	public void setCargo(Double cargo) {
		this.cargo = cargo;
	}

	public Integer getNumabonos() {
		return numabonos;
	}

	public void setNumabonos(Integer numabonos) {
		this.numabonos = numabonos;
	}

	public Double getAbono() {
		return abono;
	}

	public void setAbono(Double abono) {
		this.abono = abono;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}
	
	public String getNombreClasificacion() {
		return nombreClasificacion;
	}

	public void setNombreClasificacion(String nombreClasificacion) {
		this.nombreClasificacion = nombreClasificacion;
	}
	
	public String getXblnr() {
		return xblnr;
	}

	public void setXblnr(String xblnr) {
		this.xblnr = xblnr;
	}

	public void add2Cargos(double cargo){
		this.cargo = this.cargo.doubleValue() + cargo;
		this.numcargos = this.numcargos.intValue() + 1;
	}
	
	public void add2Abonos(double abono){
		this.abono = this.abono.doubleValue() + abono;
		this.numabonos = this.numabonos.intValue() + 1;
	}

	public String getClaveSap() {
		return claveSap;
	}

	public void setClaveSap(String claveSap) {
		this.claveSap = claveSap;
	}
	
}
