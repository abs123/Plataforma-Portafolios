package com.pro.pap.mercados.vo;

import java.io.Serializable;

public class CorporativosEmisionVO implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Long idCorpEmision;
	private String instrumento;
	private String fitchCalifMan;
	private String fitchCalifFitchBmg;
	private String fitchPerManual;	
	private String fitchPerBloomberg;
	private String hr;
	private String hrPerManual;
	private String moodysCalifMan;	
	private String moodysCalifBmg;
	private String moodysPerManual;
	private String moodysPerBloomberg;
	private String SyPCalifMan;	
	private String SyPCalifBmg;
	private String SyPPerManual;
	private String SyPPrBloomberg;
	private String verum;	
	private String verumPerManual;	
	private String numeroFideicomiso;	
	private String fiduciario;	
	private String tipoGarantia;
	private String colateral;	
	private String prospecto;	
	private String avisoColocacion;
	
	public CorporativosEmisionVO() {
	
	}
	
	public Long getIdCorpEmision() {
		return idCorpEmision;
	}

	public void setIdCorpEmision(Long idCorpEmision) {
		this.idCorpEmision = idCorpEmision;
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

	public String getMoodysCalifMan() {
		return moodysCalifMan;
	}

	public void setMoodysCalifMan(String moodysCalifMan) {
		this.moodysCalifMan = moodysCalifMan;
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

	public String getFiduciario() {
		return fiduciario;
	}

	public void setFiduciario(String fiduciario) {
		this.fiduciario = fiduciario;
	}
}
