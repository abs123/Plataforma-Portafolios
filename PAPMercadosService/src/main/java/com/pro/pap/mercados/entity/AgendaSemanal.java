package com.pro.pap.mercados.entity;


import java.io.Serializable;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="agenda_semanal")
public class AgendaSemanal implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
	private AgendaSemanalPK agendaSemanalPK;
	
	private String per;
	private String esp;
	private String ant;
	private String act;
	public AgendaSemanalPK getAgendaSemanalPK() {
		return agendaSemanalPK;
	}
	public void setAgendaSemanalPK(AgendaSemanalPK agendaSemanalPK) {
		this.agendaSemanalPK = agendaSemanalPK;
	}
	public String getPer() {
		return per;
	}
	public void setPer(String per) {
		this.per = per;
	}
	public String getAnt() {
		return ant;
	}
	public void setAnt(String ant) {
		this.ant = ant;
	}
	public String getAct() {
		return act;
	}
	public void setAct(String act) {
		this.act = act;
	}
	public String getEsp() {
		return esp;
	}
	public void setEsp(String esp) {
		this.esp = esp;
	}
	 
	
	
	

}
