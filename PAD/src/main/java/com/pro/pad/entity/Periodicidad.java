package com.pro.pad.entity;
import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="cat_periodicidad")
@EntityListeners(RegistraEntidadListener.class)
public class Periodicidad implements Serializable ,Persistable<Integer>{

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_periodicidad", nullable = true)
	private int idPeriodicidad;

	@Column(name = "periodicidad", nullable = true)
	private String periodicidad;

	@Column(name = "valor", nullable = true)
	private String valor;
	
	@Column(name="activo")
	private Integer activo;
	
	
	 @Transient
	 private boolean isNew;


	public Integer getActivo() {
		return activo;
	}

	public void setActivo(Integer activo) {
		this.activo = activo;
	}

	public int getIdPeriodicidad() {
		return idPeriodicidad;
	}

	public void setIdPeriodicidad(int idPeriodicidad) {
		this.idPeriodicidad = idPeriodicidad;
	}

	public String getPeriodicidad() {
		return periodicidad;
	}

	public void setPeriodicidad(String periodicidad) {
		this.periodicidad = periodicidad;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public Integer getId() {
		// TODO Auto-generated method stub
		return idPeriodicidad;
	}

	@Override
	public boolean isNew() {
		 
		return isNew;
	}

	// Método para establecer el estado de la entidad
	  //TODO EIBISA01  AcitividadBitacoras 
	    public void setNew(boolean isNew) {
	        this.isNew = isNew;
	    }

	 

	

}
