package com.pro.pap.mercados.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * The persistent class for the log database table.
 * 
 */
@Entity
@Table(name="cat_estatus_asiento")
public class EstatusAsiento implements Serializable {
	private static final long serialVersionUID = 1L;

	public static int RECIBIDA_COVAV = 1;
	public static int CONFIRMADA_INFONAVIT = 2;
	public static int CONFIRMADA_COVAF = 3;
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO )	
	@Column(name = "id_estatus_asiento")
	private Integer idEstatusAsiento;

	@Column(name = "descripcion")
	private String descripcion;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Integer getIdEstatusAsiento() {
		return idEstatusAsiento;
	}

	public void setIdEstatusAsiento(Integer idEstatusAsiento) {
		this.idEstatusAsiento = idEstatusAsiento;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}