package com.pro.base.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="llaves_seguridad_admin")
@EntityListeners(RegistraEntidadListener.class)
public class LlaveSeguridad implements Serializable , Persistable<Integer> {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id", nullable = false)
	Integer id;
	
	
	@Column(name = "llave", nullable = false)
	String llave ;
	
	
	@Column(name = "valor", nullable = false)
	String valor ;
	
	@Column(name = "usuario", nullable = false)
	String usuario;
	
	@Column(name = "fecha_creacion", nullable = false)
	Date fechaCreacion;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getLlave() {
		return llave;
	}

	public void setLlave(String llave) {
		this.llave = llave;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	} 
	

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	@Override
	public String toString() {
		return "LlaveSeguridad [id=" + id + ", llave=" + llave + ", valor=" + valor + ", usuario=" + usuario
				+ ", fechaCreacion=" + fechaCreacion + "]";
	}

	@Override
	public boolean isNew() {
		// TODO Auto-generated method stub
		return false;
	}

	

	
}
