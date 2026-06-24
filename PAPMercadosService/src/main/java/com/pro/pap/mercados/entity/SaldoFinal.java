package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.springframework.data.domain.Persistable;

import com.pro.base.listener.RegistraEntidadListener;

@Entity
@Table(name="saldo_final")
@EntityListeners(RegistraEntidadListener.class)
public class SaldoFinal implements Persistable<Long>{
	
	 
	private static final long serialVersionUID = 1L;

	public SaldoFinal(){}
	
	public SaldoFinal(Date fecha, String portafolio){
		this.portafolio = portafolio;
		this.fecha = fecha;
		this.monto = 0.0;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Temporal(TemporalType.DATE)
	@Column(name="fecha")
	private Date fecha;
	
	@Column(name="portafolio")
	private String portafolio;
	
	@Column(name="monto")
	private Double monto;
	
	@Column(name="username")
	private String username;
	
	@Column(name="fecharegistro")
	private Date fecharegistro;
	
	@Column(name="comentario")
	private String comentario;
	
 

	
	//TODO EIBISA01  AcitividadBitacoras 
		@Transient
		private boolean isNew;

		// Método para establecer el estado de la entidad
	    public void setNew(boolean isNew) {
	        this.isNew = isNew;
	    } 
	  //TODO EIBISA01  AcitividadBitacoras 
	    @Override
		public boolean isNew() {
			// TODO Auto-generated method stub
			return false;
		}
		

	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getPortafolio() {
		return portafolio;
	}
	public void setPortafolio(String portafolio) {
		this.portafolio = portafolio;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Date getFecharegistro() {
		return fecharegistro;
	}
	public void setFecharegistro(Date fecharegistro) {
		this.fecharegistro = fecharegistro;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
}
