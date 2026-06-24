package com.pro.pap.mercados.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="corporativos_emision")
public class CorporativosEmision implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_corporativo_emision", nullable = false)
	private Long idCorpEmision;
	
	@Column(name = "instrumento", nullable = false)
	private String instrumento;
	
	@Column(name = "fitch_calif_fitch_man", nullable = true)
	private String fitchCalifMan;
	
	@Column(name = "fitch_calif_fitch_bmg", nullable = true)
	private String fitchCalifFitchBmg;
	
	@Column(name = "fitch_per_manual", nullable = true)
	private String fitchPerManual;	
	
	@Column(name = "fitch_per_bloomberg", nullable = true)
	private String fitchPerBloomberg;
	
	@Column(name = "hr", nullable = true)
	private String hr;
	
	@Column(name = "hr_per_manual", nullable = true)
	private String hrPerManual;
	
	@Column(name = "moodys_calif_man", nullable = true)
	private String moodysCalifMan;	
	
	@Column(name = "moodys_calif_bmg", nullable = true)
	private String moodysCalifBmg;
	
	@Column(name = "moodys_per_manual", nullable = true)
	private String moodysPerManual;
	
	@Column(name = "moodys_per_bloomberg", nullable = true)
	private String moodysPerBloomberg;
	
	@Column(name = "SyP_calif_man", nullable = true)
	private String SyPCalifMan;	
	
	@Column(name = "SyP_calif_bmg", nullable = true)
	private String SyPCalifBmg;
	
	@Column(name = "SyP_per_manual", nullable = true)
	private String SyPPerManual;
	
	@Column(name = "SyP_per_bloomberg", nullable = true)
	private String SyPPrBloomberg;
	
	@Column(name = "verum", nullable = true)
	private String verum;	
	
	@Column(name = "verum_per_manual", nullable = true)
	private String verumPerManual;	
	
	@Column(name = "numero_fideicomiso", nullable = true)
	private String numeroFideicomiso;	
	
	@Column(name = "fiduciario", nullable = true)
	private String fiduciario;	
	
	@Column(name = "tipo_garantia", nullable = true)
	private String tipoGarantia;	
	
	@Column(name = "colateral", nullable = true)
	private String colateral;	
	
	@Column(name = "prospecto", nullable = true)
	private String prospecto;	
	
	@Column(name = "aviso_colocacion", nullable = true)
	private String avisoColocacion;

	public CorporativosEmision() {
		
	}

	public String getInstrumento() {
		return instrumento;
	}

	public void setInstrumento(String instrumento) {
		this.instrumento = instrumento;
	}

	public String getFitchCalifMan() {
		return fitchCalifMan;
	}

	public void setFitchCalifMan(String fitchCalifMan) {
		this.fitchCalifMan = fitchCalifMan;
	}

	public String getFitchCalifFitchBmg() {
		return fitchCalifFitchBmg;
	}

	public void setFitchCalifFitchBmg(String fitchCalifFitchBmg) {
		this.fitchCalifFitchBmg = fitchCalifFitchBmg;
	}

	public String getFitchPerManual() {
		return fitchPerManual;
	}

	public void setFitchPerManual(String fitchPerManual) {
		this.fitchPerManual = fitchPerManual;
	}

	public String getFitchPerBloomberg() {
		return fitchPerBloomberg;
	}

	public void setFitchPerBloomberg(String fitchPerBloomberg) {
		this.fitchPerBloomberg = fitchPerBloomberg;
	}

	public String getHr() {
		return hr;
	}

	public void setHr(String hr) {
		this.hr = hr;
	}

	public String getHrPerManual() {
		return hrPerManual;
	}

	public void setHrPerManual(String hrPerManual) {
		this.hrPerManual = hrPerManual;
	}

	public String getMoodysCalifBmg() {
		return moodysCalifBmg;
	}

	public void setMoodysCalifBmg(String moodysCalifBmg) {
		this.moodysCalifBmg = moodysCalifBmg;
	}

	public String getMoodysPerManual() {
		return moodysPerManual;
	}

	public void setMoodysPerManual(String moodysPerManual) {
		this.moodysPerManual = moodysPerManual;
	}

	public String getMoodysPerBloomberg() {
		return moodysPerBloomberg;
	}

	public void setMoodysPerBloomberg(String moodysPerBloomberg) {
		this.moodysPerBloomberg = moodysPerBloomberg;
	}

	public String getSyPCalifMan() {
		return SyPCalifMan;
	}

	public void setSyPCalifMan(String syPCalifMan) {
		SyPCalifMan = syPCalifMan;
	}

	public String getSyPCalifBmg() {
		return SyPCalifBmg;
	}

	public void setSyPCalifBmg(String syPCalifBmg) {
		SyPCalifBmg = syPCalifBmg;
	}

	public String getSyPPerManual() {
		return SyPPerManual;
	}

	public void setSyPPerManual(String syPPerManual) {
		SyPPerManual = syPPerManual;
	}

	public String getSyPPrBloomberg() {
		return SyPPrBloomberg;
	}

	public void setSyPPrBloomberg(String syPPrBloomberg) {
		SyPPrBloomberg = syPPrBloomberg;
	}

	public String getVerum() {
		return verum;
	}

	public void setVerum(String verum) {
		this.verum = verum;
	}

	public String getVerumPerManual() {
		return verumPerManual;
	}

	public void setVerumPerManual(String verumPerManual) {
		this.verumPerManual = verumPerManual;
	}

	public String getNumeroFideicomiso() {
		return numeroFideicomiso;
	}

	public void setNumeroFideicomiso(String numeroFideicomiso) {
		this.numeroFideicomiso = numeroFideicomiso;
	}

	public String getTipoGarantia() {
		return tipoGarantia;
	}

	public void setTipoGarantia(String tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}

	public String getColateral() {
		return colateral;
	}

	public void setColateral(String colateral) {
		this.colateral = colateral;
	}

	public String getProspecto() {
		return prospecto;
	}

	public void setProspecto(String prospecto) {
		this.prospecto = prospecto;
	}

	public String getAvisoColocacion() {
		return avisoColocacion;
	}

	public void setAvisoColocacion(String avisoColocacion) {
		this.avisoColocacion = avisoColocacion;
	}

	public Long getIdCorpEmision() {
		return idCorpEmision;
	}

	public String getMoodysCalifMan() {
		return moodysCalifMan;
	}

	public void setMoodysCalifMan(String moodysCalifMan) {
		this.moodysCalifMan = moodysCalifMan;
	}

	public String getFiduciario() {
		return fiduciario;
	}

	public void setFiduciario(String fiduciario) {
		this.fiduciario = fiduciario;
	}

	@Override
	public String toString() {
		return "CorporativosEmision [instrumento=" + instrumento + "\n fitchCalifMan=" + fitchCalifMan
				+ ", fitchCalifFitchBmg=" + fitchCalifFitchBmg + ", fitchPerManual=" + fitchPerManual
				+ ", fitchPerBloomberg=" + fitchPerBloomberg + ", hr=" + hr + ", hrPerManual=" + hrPerManual
				+ ", moodysCalifMan=" + moodysCalifMan + ", moodysCalifBmg=" + moodysCalifBmg + ", moodysPerManual="
				+ moodysPerManual + ", moodysPerBloomberg=" + moodysPerBloomberg + ", SyPCalifMan=" + SyPCalifMan
				+ ", SyPCalifBmg=" + SyPCalifBmg + ", SyPPerManual=" + SyPPerManual + ", SyPPrBloomberg="
				+ SyPPrBloomberg + ", verum=" + verum + ", verumPerManual=" + verumPerManual + ", numeroFideicomiso="
				+ numeroFideicomiso + ", fiduciario=" + fiduciario + ", tipoGarantia=" + tipoGarantia + ", colateral="
				+ colateral + ", prospecto=" + prospecto + ", avisoColocacion=" + avisoColocacion + "]";
	}	
}
