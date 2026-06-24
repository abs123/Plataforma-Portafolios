package com.pro.pap.beans;

import java.util.ArrayList;
import java.util.List;

public class BloquePoliza {
	private int numPoliza;
	private boolean desglosa;
	private List<PolizaCovafNafinBean> listPolizas = new ArrayList<PolizaCovafNafinBean>();
	
	public int getNumPoliza() {
		return numPoliza;
	}
	public void setNumPoliza(int numPoliza) {
		this.numPoliza = numPoliza;
	}
	public boolean isDesglosa() {
		return desglosa;
	}
	public void setDesglosa(boolean desglosa) {
		this.desglosa = desglosa;
	}
	public List<PolizaCovafNafinBean> getListPolizas() {
		return listPolizas;
	}
	public void setListPolizas(List<PolizaCovafNafinBean> listPolizas) {
		this.listPolizas = listPolizas;
	}
	
	
	@Override
	public String toString() {
		return "BloquePoliza [numPoliza=" + numPoliza + ", desglosa=" + desglosa + ", listPolizas=" + listPolizas + "]";
	}
	
	
	

}
