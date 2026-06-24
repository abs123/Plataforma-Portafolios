package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="cifras_control_nafin")
public class CifraControlNafin {
		
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Column(name = "fecha_contable", nullable = false)
	private Date fechaContable;
	
	@Column(name = "fecha_registro", nullable = false)
	private Date fechaRegistro;

	@Column(name = "num_cargos", nullable = false)
	private Integer numcargos = 0;

	@Column(name = "cargo", nullable = false)
	private Double cargo = 0.0;

	@Column(name = "num_abonos", nullable = false)
	private Integer numabonos = 0;

	@Column(name = "abono", nullable = false)
	private Double abono = 0.0;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getFechaContable() {
		return fechaContable;
	}

	public void setFechaContable(Date fechaContable) {
		this.fechaContable = fechaContable;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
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

	public void add2Cargos(double cargo){
		this.cargo = this.cargo.doubleValue() + cargo;
		this.numcargos = this.numcargos.intValue() + 1;
	}
	
	public void add2Abonos(double abono){
		this.abono = this.abono.doubleValue() + abono;
		this.numabonos = this.numabonos.intValue() + 1;
	}
	
}
