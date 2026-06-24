package com.pro.pap.beans.conta;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="RespuestaSap")
public class RespuestaSap {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Column(name="ReferenciaRegistro")
	private String referenciaRegistro;
	
	@Column(name="BudatC")
	private String budatC;
	
	@Column(name="BuksrC")
	private String buksrC;
	
	@Column(name="MensajeC")
	private String mensajeC;
	
	@Column(name="RetornoC")
	private String retornoC;
	
	@Column(name="BelnrD")
	private String belnrD;
	
	@Column(name="BlartD")
	private String blartD;
	
	@Column(name="GjahrD")
	private String gjahrD;
	
	@Column(name="Msgv1D")
	private String msgv1D;
	
	@Column(name="Msgv2D")
	private String msgv2D;
	
	@Column(name="Msgv3D")
	private String msgv3D;
	
	@Column(name="Msgv4D")
	private String msgv4D;
	
	@Column(name="XblnrD")
	private String xblnrD;
	
	@Column(name="FechaRegistro")
	private Date fechaRegistro;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getReferenciaRegistro() {
		return referenciaRegistro;
	}

	public void setReferenciaRegistro(String referenciaRegistro) {
		this.referenciaRegistro = referenciaRegistro;
	}

	public String getBudatC() {
		return budatC;
	}

	public void setBudatC(String budatC) {
		this.budatC = budatC;
	}

	public String getBuksrC() {
		return buksrC;
	}

	public void setBuksrC(String buksrC) {
		this.buksrC = buksrC;
	}

	public String getMensajeC() {
		return mensajeC;
	}

	public void setMensajeC(String mensajeC) {
		this.mensajeC = mensajeC;
	}

	public String getRetornoC() {
		return retornoC;
	}

	public void setRetornoC(String retornoC) {
		this.retornoC = retornoC;
	}

	public String getBelnrD() {
		return belnrD;
	}

	public void setBelnrD(String belnrD) {
		this.belnrD = belnrD;
	}

	public String getBlartD() {
		return blartD;
	}

	public void setBlartD(String blartD) {
		this.blartD = blartD;
	}

	public String getGjahrD() {
		return gjahrD;
	}

	public void setGjahrD(String gjahrD) {
		this.gjahrD = gjahrD;
	}

	public String getMsgv1D() {
		return msgv1D;
	}

	public void setMsgv1D(String msgv1d) {
		msgv1D = msgv1d;
	}

	public String getMsgv2D() {
		return msgv2D;
	}

	public void setMsgv2D(String msgv2d) {
		msgv2D = msgv2d;
	}

	public String getMsgv3D() {
		return msgv3D;
	}

	public void setMsgv3D(String msgv3d) {
		msgv3D = msgv3d;
	}

	public String getMsgv4D() {
		return msgv4D;
	}

	public void setMsgv4D(String msgv4d) {
		msgv4D = msgv4d;
	}

	public String getXblnrD() {
		return xblnrD;
	}

	public void setXblnrD(String xblnrD) {
		this.xblnrD = xblnrD;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

}
