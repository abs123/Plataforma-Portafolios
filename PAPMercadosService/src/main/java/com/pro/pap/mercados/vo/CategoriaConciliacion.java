package com.pro.pap.mercados.vo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="categoriasConciliacion")
public class CategoriaConciliacion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Integer id;
	
	@Column(name = "mayorF", nullable = false)
	private String mayorF;
	
	@Column(name = "categoria", nullable = false)
	private String categoria;
	
	@Column(name = "reglaOper", nullable = false)
	private String reglaOper;
	
	@Column(name = "grupoOrden", nullable = false)
	private Integer grupoOrden;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getMayorF() {
		return mayorF;
	}
	public void setMayorF(String mayorF) {
		this.mayorF = mayorF;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getReglaOper() {
		return reglaOper;
	}
	public void setReglaOper(String reglaOper) {
		this.reglaOper = reglaOper;
	}
	public Integer getGrupoOrden() {
		return grupoOrden;
	}
	public void setGrupoOrden(Integer grupoOrden) {
		this.grupoOrden = grupoOrden;
	}
	
}
