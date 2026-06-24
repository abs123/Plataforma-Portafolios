package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="fanvit1_riesgos_operativos")
public class Fanvit1RiesgosOperativos {
	
	@Id
	@Column(name ="id_fanvit1_riesgos_operativos")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer idFanvit1RiesgosOperativos;
	@Column(name ="fecha")
	private Date fecha;
	@Column(name ="tipo")
	private String tipo;
	@Column(name ="evento")
	private String  evento;
	@Column(name ="causa")
	private String causa;
	@Column(name ="origen") 
	private String origen;
	@Column(name ="ndpdo")
	private String ndpdo;
	@Column(name ="gravedad")
	private String gravedad;
	@Column(name ="refman")
	private String refman;
	@Column(name ="mitigantes")
	private String mitigantes;
	@Column(name ="controles")
	private String controles;
	@Column(name ="solucion") 
	private String solucion;
	@Column(name ="responsables")
	private String responsables;
	@Column(name ="consecuencias")
	private String consecuencias;
	@Column(name ="costo")
	private String costo;
	@Column(name ="pdmnf")
	private String pdmnf;
	@Column(name ="riesrep")
	private String riesrep;
	
	
	public Integer getIdFanvit1RiesgosOperativos() {
		return idFanvit1RiesgosOperativos;
	}
	public void setIdFanvit1RiesgosOperativos(Integer idFanvit1RiesgosOperativos) {
		this.idFanvit1RiesgosOperativos = idFanvit1RiesgosOperativos;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getEvento() {
		return evento;
	}
	public void setEvento(String evento) {
		this.evento = evento;
	}
	public String getCausa() {
		return causa;
	}
	public void setCausa(String causa) {
		this.causa = causa;
	}
	public String getOrigen() {
		return origen;
	}
	public void setOrigen(String origen) {
		this.origen = origen;
	}
	public String getNdpdo() {
		return ndpdo;
	}
	public void setNdpdo(String ndpdo) {
		this.ndpdo = ndpdo;
	}
	public String getGravedad() {
		return gravedad;
	}
	public void setGravedad(String gravedad) {
		this.gravedad = gravedad;
	}
	public String getRefman() {
		return refman;
	}
	public void setRefman(String refman) {
		this.refman = refman;
	}
	public String getMitigantes() {
		return mitigantes;
	}
	public void setMitigantes(String mitigantes) {
		this.mitigantes = mitigantes;
	}
	public String getControles() {
		return controles;
	}
	public void setControles(String controles) {
		this.controles = controles;
	}
	public String getSolucion() {
		return solucion;
	}
	public void setSolucion(String solucion) {
		this.solucion = solucion;
	}
	public String getResponsables() {
		return responsables;
	}
	public void setResponsables(String responsables) {
		this.responsables = responsables;
	}
	public String getConsecuencias() {
		return consecuencias;
	}
	public void setConsecuencias(String consecuencias) {
		this.consecuencias = consecuencias;
	}
	public String getCosto() {
		return costo;
	}
	public void setCosto(String costo) {
		this.costo = costo;
	}
	public String getPdmnf() {
		return pdmnf;
	}
	public void setPdmnf(String pdmnf) {
		this.pdmnf = pdmnf;
	}
	public String getRiesrep() {
		return riesrep;
	}
	public void setRiesrep(String riesrep) {
		this.riesrep = riesrep;
	}
	
	
	
	

}
