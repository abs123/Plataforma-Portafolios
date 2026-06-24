package com.pro.pap.beans.conta;

import com.pro.pap.mercados.entity.MatrizDispersion;

public class MapeoCovafNafin {
	
	private int id;
	private String mayor;
	private String n2;
	private String n3;
	private String n4;
	private int conceptoCovaf;
	private String descCovaf;
	private boolean aplica;
	private int conceptoNafin;
	private int operacionNafin;
	private String cargoAbono;
	private String grupoInstr;
	private boolean desglosa;
	
	private MatrizDispersion matrizDispersion;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	public int getConceptoCovaf() {
		return conceptoCovaf;
	}
	public void setConceptoCovaf(int conceptoCovaf) {
		this.conceptoCovaf = conceptoCovaf;
	}
	public String getDescCovaf() {
		return descCovaf;
	}
	public void setDescCovaf(String descCovaf) {
		this.descCovaf = descCovaf;
	}
	public boolean isAplica() {
		return aplica;
	}
	public void setAplica(boolean aplica) {
		this.aplica = aplica;
	}
	public int getConceptoNafin() {
		return conceptoNafin;
	}
	public void setConceptoNafin(int conceptoNafin) {
		this.conceptoNafin = conceptoNafin;
	}
	public int getOperacionNafin() {
		return operacionNafin;
	}
	public void setOperacionNafin(int operacionNafin) {
		this.operacionNafin = operacionNafin;
	}
//	public int getTipoEnteCargo() {
//		return tipoEnteCargo;
//	}
//	public void setTipoEnteCargo(int tipoEnteCargo) {
//		this.tipoEnteCargo = tipoEnteCargo;
//	}
//	public String getEnteCargo() {
//		return enteCargo;
//	}
//	public void setEnteCargo(String enteCargo) {
//		this.enteCargo = enteCargo;
//	}
//	public int getTipoEnteAbono() {
//		return tipoEnteAbono;
//	}
//	public void setTipoEnteAbono(int tipoEnteAbono) {
//		this.tipoEnteAbono = tipoEnteAbono;
//	}
//	public String getEnteAbono() {
//		return enteAbono;
//	}
//	public void setEnteAbono(String enteAbono) {
//		this.enteAbono = enteAbono;
//	}
//	public String getTextoNafin() {
//		return textoNafin;
//	}
//	public void setTextoNafin(String textoNafin) {
//		this.textoNafin = textoNafin;
//	}
	public String getCargoAbono() {
		return cargoAbono;
	}
	public void setCargoAbono(String cargoAbono) {
		this.cargoAbono = cargoAbono;
	}
	public String getGrupoInstr() {
		return grupoInstr;
	}
	public void setGrupoInstr(String grupoInstr) {
		this.grupoInstr = grupoInstr;
	}
	public boolean isDesglosa() {
		return desglosa;
	}
	public void setDesglosa(boolean desglosa) {
		this.desglosa = desglosa;
	}
	public MatrizDispersion getMatrizDispersion() {
		return matrizDispersion;
	}
	public void setMatrizDispersion(MatrizDispersion matrizDispersion) {
		this.matrizDispersion = matrizDispersion;
	}
	
	
}
