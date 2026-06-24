package com.pro.pap.mercados.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="mapeo_nafin_snapshots")
public class MapeoNafinSnapshots {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;
	
	@Column(name = "fecha_mapeo", nullable = false)
	private Date fechaMapeo;

	@Column(name = "fecha_poliza", nullable = false)
	private Date fechaPoliza;

	@Column(name = "num_poliza", nullable = true)
	private String numPoliza;

	@Column(name = "mayor", nullable = true)
	private String mayor;

	@Column(name = "n2", nullable = true)
	private String n2;

	@Column(name = "n3", nullable = true)
	private String n3;

	@Column(name = "n4", nullable = true)
	private String n4;

	@Column(name = "n5", nullable = true)
	private String n5;

	@Column(name = "n6", nullable = true)
	private String n6;

	@Column(name = "desc_cuenta", nullable = true)
	private String descCuenta;

	@Column(name = "monto", nullable = true)
	private Double monto;

	@Column(name = "cargo_abono", nullable = true)
	private String cargoAbono;

	@Column(name = "desc_poliza", nullable = true)
	private String descPoliza;

	@Column(name = "tipo_valor", nullable = true)
	private String tipoValor;

	@Column(name = "emisora", nullable = true)
	private String emisora;

	@Column(name = "concepto_covaf", nullable = true)
	private Integer conceptoCovaf;

	@Column(name = "aplica", nullable = true)
	private Boolean aplica;

	@Column(name = "nivel3", nullable = true)
	private Boolean nivel3;

	@Column(name = "nivel4", nullable = true)
	private Boolean nivel4;

	@Column(name = "desglosa", nullable = true)
	private Boolean desglosa;

	@Column(name = "regla_cargo_abono", nullable = true)
	private String reglaCargoAbono;

	@Column(name = "grupo_instr", nullable = true)
	private String grupoInstr;

	@Column(name = "concepto_nafin", nullable = true)
	private Integer conceptoNafin;

	@Column(name = "operacion_nafin", nullable = true)
	private Integer operacionNafin;

	@Column(name = "tipo_ente_cargo", nullable = true)
	private Integer tipoEnteCargo;

	@Column(name = "ente_cargo", nullable = true)
	private String enteCargo;

	@Column(name = "tipo_ente_abono", nullable = true)
	private Integer tipoEnteAbono;

	@Column(name = "ente_abono", nullable = true)
	private String enteAbono;

	@Column(name = "texto_nafin", nullable = true)
	private String textoNafin;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getFechaMapeo() {
		return fechaMapeo;
	}
	public void setFechaMapeo(Date fechaMapeo) {
		this.fechaMapeo = fechaMapeo;
	}
	public Date getFechaPoliza() {
		return fechaPoliza;
	}
	public void setFechaPoliza(Date fechaPoliza) {
		this.fechaPoliza = fechaPoliza;
	}
	public String getNumPoliza() {
		return numPoliza;
	}
	public void setNumPoliza(String numPoliza) {
		this.numPoliza = numPoliza;
	}
	public String getMayor() {
		return mayor;
	}
	public void setMayor(String mayor) {
		this.mayor = mayor;
	}
	public String getN2() {
		return n2;
	}
	public void setN2(String n2) {
		this.n2 = n2;
	}
	public String getN3() {
		return n3;
	}
	public void setN3(String n3) {
		this.n3 = n3;
	}
	public String getN4() {
		return n4;
	}
	public void setN4(String n4) {
		this.n4 = n4;
	}
	public String getN5() {
		return n5;
	}
	public void setN5(String n5) {
		this.n5 = n5;
	}
	public String getN6() {
		return n6;
	}
	public void setN6(String n6) {
		this.n6 = n6;
	}
	public String getDescCuenta() {
		return descCuenta;
	}
	public void setDescCuenta(String descCuenta) {
		this.descCuenta = descCuenta;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getCargoAbono() {
		return cargoAbono;
	}
	public void setCargoAbono(String cargoAbono) {
		this.cargoAbono = cargoAbono;
	}
	public String getDescPoliza() {
		return descPoliza;
	}
	public void setDescPoliza(String descPoliza) {
		this.descPoliza = descPoliza;
	}
	public String getTipoValor() {
		return tipoValor;
	}
	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}
	public String getEmisora() {
		return emisora;
	}
	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}
	public Integer getConceptoCovaf() {
		return conceptoCovaf;
	}
	public void setConceptoCovaf(Integer conceptoCovaf) {
		this.conceptoCovaf = conceptoCovaf;
	}
	public Boolean getAplica() {
		return aplica;
	}
	public void setAplica(Boolean aplica) {
		this.aplica = aplica;
	}
	public Boolean getNivel3() {
		return nivel3;
	}
	public void setNivel3(Boolean nivel3) {
		this.nivel3 = nivel3;
	}
	public Boolean getNivel4() {
		return nivel4;
	}
	public void setNivel4(Boolean nivel4) {
		this.nivel4 = nivel4;
	}
	public Boolean getDesglosa() {
		return desglosa;
	}
	public void setDesglosa(Boolean desglosa) {
		this.desglosa = desglosa;
	}
	public String getReglaCargoAbono() {
		return reglaCargoAbono;
	}
	public void setReglaCargoAbono(String reglaCargoAbono) {
		this.reglaCargoAbono = reglaCargoAbono;
	}
	public String getGrupoInstr() {
		return grupoInstr;
	}
	public void setGrupoInstr(String grupoInstr) {
		this.grupoInstr = grupoInstr;
	}
	public Integer getConceptoNafin() {
		return conceptoNafin;
	}
	public void setConceptoNafin(Integer conceptoNafin) {
		this.conceptoNafin = conceptoNafin;
	}
	public Integer getOperacionNafin() {
		return operacionNafin;
	}
	public void setOperacionNafin(Integer operacionNafin) {
		this.operacionNafin = operacionNafin;
	}
	public Integer getTipoEnteCargo() {
		return tipoEnteCargo;
	}
	public void setTipoEnteCargo(Integer tipoEnteCargo) {
		this.tipoEnteCargo = tipoEnteCargo;
	}
	public String getEnteCargo() {
		return enteCargo;
	}
	public void setEnteCargo(String enteCargo) {
		this.enteCargo = enteCargo;
	}
	public Integer getTipoEnteAbono() {
		return tipoEnteAbono;
	}
	public void setTipoEnteAbono(Integer tipoEnteAbono) {
		this.tipoEnteAbono = tipoEnteAbono;
	}
	public String getEnteAbono() {
		return enteAbono;
	}
	public void setEnteAbono(String enteAbono) {
		this.enteAbono = enteAbono;
	}
	public String getTextoNafin() {
		return textoNafin;
	}
	public void setTextoNafin(String textoNafin) {
		this.textoNafin = textoNafin;
	}

}
