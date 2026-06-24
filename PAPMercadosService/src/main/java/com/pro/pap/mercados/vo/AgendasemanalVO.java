package com.pro.pap.mercados.vo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

 

@JsonIgnoreProperties(ignoreUnknown = true)
public class AgendasemanalVO {
	
	private Date fechaCarga;
	@JsonProperty("column0")
	private String fecha;
	@JsonProperty("column2")
	private String C;
	@JsonProperty("column3")
	private String evento;
	@JsonProperty("column4")
	private String per;
	@JsonProperty("column5")
	private String esp;
	@JsonProperty("column6")
	private String ant;
	@JsonProperty("column7")
	private String act;
	public Date getFechaCarga() {
		return fechaCarga;
	}
	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getC() {
		return C;
	}
	public void setC(String c) {
		C = c;
	}
	public String getEvento() {
		return evento;
	}
	public void setEvento(String evento) {
		this.evento = evento;
	}
	public String getPer() {
		return per;
	}
	public void setPer(String per) {
		this.per = per;
	}
	public String getEsp() {
		return esp;
	}
	public void setEsp(String esp) {
		this.esp = esp;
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
	@Override
	public String toString() {
		return    fecha  + C + evento
				+ per + esp + ant  + act ;
	}
	
	 
	 
	
	
	

}
