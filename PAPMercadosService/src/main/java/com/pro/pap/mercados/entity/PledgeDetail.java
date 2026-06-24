package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PLEDGE_DETAIL")
public class PledgeDetail {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ID")
	private int idpledgeD ;
 
	@Column(name="ID_I_P" )
	private int instrumento;


	@Column(name="TipoValor2")
	private String TipoValor2;

	@Column(name="Emisora2")
	private String Emisora2;

	@Column(name="Serie2")
	private String Serie2;
	
	@Column(name="QRY")
	private int qry;
	
	@Column(name = "fecha_vencimiento") 
	
	private Date fechaVen;

	public Date getFechaVen() {
		return fechaVen;
	}

	public void setFechaVen(Date fechaVen) {
		this.fechaVen = fechaVen;
	}

	public int getIdpledgeD() {
		return idpledgeD;
	}

	public void setIdpledgeD(int idpledgeD) {
		this.idpledgeD = idpledgeD;
	}

	public int getInstrumento() {
		return instrumento;
	}

	public void setInstrumento(int instrumento) {
		this.instrumento = instrumento;
	}

	public String getTipoValor2() {
		return TipoValor2;
	}

	public void setTipoValor2(String tipoValor2) {
		TipoValor2 = tipoValor2;
	}

	public String getEmisora2() {
		return Emisora2;
	}

	public void setEmisora2(String emisora2) {
		Emisora2 = emisora2;
	}

	public String getSerie2() {
		return Serie2;
	}

	public void setSerie2(String serie2) {
		Serie2 = serie2;
	}

	public int getQry() {
		return qry;
	}

	public void setQry(int qry) {
		this.qry = qry;
	}

	
}
