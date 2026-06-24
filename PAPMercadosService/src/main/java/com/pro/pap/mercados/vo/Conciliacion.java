package com.pro.pap.mercados.vo;

import java.util.ArrayList;
import java.util.List;

public class Conciliacion implements Comparable<Conciliacion>{
	private String portafolio;
	private String cuentaInfonavit;
	private String cuentaInfonavitFormatted;
	private String descripcion;
	private Double montoInfonavit = 0d;
	private Double montoDif;
	//	private List<CuentaCovaf> cuentasCovaf;
	private String cuentasCovafCsv;
	private String cuentasCovafFormatted;
	private Double montoCovafTotal = 0d;
	//	private String categoriaConciliacion;
	private Short expColor; 
	//	private String reglaOper;
	private List<ArbolBalanzaCovaf> arbolesBalanzaCovaf;
	private CategoriaConciliacion categoriaConciliacion = new CategoriaConciliacion();

	private String mayorInfo;
	private String s1;
	private String s2;
	private String s3;
	private String s4;

	public String getPortafolio() {
		return portafolio;
	}
	public void setPortafolio(String portafolio) {
		this.portafolio = portafolio;
	}
	public String getCuentaInfonavit() {
		return cuentaInfonavit;
	}
	public String getCuentaInfonavitFormatted() {
		if(cuentaInfonavitFormatted==null){
			this.cuentaInfonavitFormatted = "";
		}else{
			this.cuentaInfonavitFormatted = mayorInfo + "-" + s1 + "-" + s2 + "-" + s3 + "-" + s4;
		}
		return cuentaInfonavitFormatted;
	}
	public void setCuentaInfonavit(String cuentaInfonavit) {

		if(cuentaInfonavit != null && !cuentaInfonavit.contains("-")){
			this.mayorInfo = cuentaInfonavit.substring(0, 4);
			this.s1 = cuentaInfonavit.substring(4, 6);
			this.s2 = cuentaInfonavit.substring(6, 8);
			this.s3 = cuentaInfonavit.substring(8, 10);
			this.s4 = "00";
			if(cuentaInfonavitFormatted == null || !cuentaInfonavitFormatted.contains("-"))
			this.cuentaInfonavitFormatted = this.mayorInfo + "-" + this.s1 + "-" + this.s2 + "-" + this.s3 + "-" + this.s4;
		}

//		this.cuentaInfonavitFormatted = cuentaInfonavit;
		this.cuentaInfonavit = cuentaInfonavit;
	}

	public String getCuentasCovafFormatted() {

		cuentasCovafFormatted = cuentasCovafCsv;
		if (cuentasCovafCsv != null  && cuentasCovafCsv.contains("null"))
			cuentasCovafFormatted = "SIN INFORMACION";

		return cuentasCovafFormatted;
	}

	public void setCuentasCovafFormatted(String cuentasCovafFormatted) {
		this.cuentasCovafFormatted = cuentasCovafFormatted;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Double getMontoInfonavit() {
		return montoInfonavit;
	}

	public void setMontoInfonavit(Double montoInfonavit) {
		this.montoInfonavit = montoInfonavit;
	}

	public String getCuentasCovafCsv() {
		return cuentasCovafCsv;
	}
	public void setCuentasCovafCsv(String cuentasCovafCsv) {
		this.cuentasCovafCsv = cuentasCovafCsv;
	}
	public Double getMontoCovafTotal() {
		return montoCovafTotal;
	}
	public void setMontoCovafTotal(Double montoCovafTotal) {
		this.montoCovafTotal = montoCovafTotal;
	}

	public Double getMontoDif() {
		try{
			int mult1 = this.categoriaConciliacion.getReglaOper().charAt(0)=='+' ? 1 : -1;
			int mult2 = this.categoriaConciliacion.getReglaOper().charAt(1)=='+' ? 1 : -1;
			this.montoDif = (this.montoInfonavit * mult1) + (this.montoCovafTotal * mult2);
		}catch(Exception e){
			if(this.montoDif == null)
				this.montoDif = null;
		}
		return this.montoDif;
	}
	public Double getMontoDifr() {

		return this.montoDif;
	}

	public void addArbolBalanzaCovaf(ArbolBalanzaCovaf arbol){
		if(this.arbolesBalanzaCovaf == null){
			this.arbolesBalanzaCovaf = new ArrayList<ArbolBalanzaCovaf>();
		}
		this.arbolesBalanzaCovaf.add(arbol);
		this.cuentasCovafCsv = generateCuentasCovafCsv();
		this.montoCovafTotal = generateMontoCovafTotal();
	}

	public String generateCuentasCovafCsv() {
		String cuentas = "";
		if(arbolesBalanzaCovaf != null && arbolesBalanzaCovaf.size()>0){
			if(arbolesBalanzaCovaf.get(0).getCuentaCovaf().getMayor() != null){
				cuentas = arbolesBalanzaCovaf.get(0).getCuentaCovaf().getCuentaCovafFormatted();
				for(int x=1; x<arbolesBalanzaCovaf.size(); x++){
					cuentas += ", " + arbolesBalanzaCovaf.get(x).getCuentaCovaf().getCuentaCovafFormatted(); 
				}
			}
		}
		return cuentas;
	}

	public double generateMontoCovafTotal() {
		double total = 0d;
		if(arbolesBalanzaCovaf != null && arbolesBalanzaCovaf.size()>0){
			for(ArbolBalanzaCovaf arbol : arbolesBalanzaCovaf){
				total += arbol.getCuentaCovaf().getMontoCovaf().doubleValue();
			}
		}
		return total;
	}

	public Short getExpColor() {
		return expColor;
	}
	public void setExpColor(Short expColor) {
		this.expColor = expColor;
	}

	public List<ArbolBalanzaCovaf> getArbolesBalanzaCovaf() {
		return arbolesBalanzaCovaf;
	}
	public void setArbolesBalanzaCovaf(List<ArbolBalanzaCovaf> arbolesBalanzaCovaf) {
		this.arbolesBalanzaCovaf = arbolesBalanzaCovaf;
	}
	public String getMayorInfo() {
		return mayorInfo;
	}
	public void setMayorInfo(String mayorInfo) {
		this.mayorInfo = mayorInfo;
	}
	public String getS1() {
		return s1;
	}
	public void setS1(String s1) {
		this.s1 = s1;
	}
	public String getS2() {
		return s2;
	}
	public void setS2(String s2) {
		this.s2 = s2;
	}
	public String getS3() {
		return s3;
	}
	public void setS3(String s3) {
		this.s3 = s3;
	}
	public String getS4() {
		return s4;
	}
	public void setS4(String s4) {
		this.s4 = s4;
	}
	public void setMontoDif(Double montoDif) {
		this.montoDif = montoDif;
	}
	//	@Override
	//	public String toString() {
	//		return "Conciliacion [portafolio=" + portafolio + ", categoria=" + categoriaConciliacion + ", descripcion=" + descripcion  + "]";
	//	}

	public CategoriaConciliacion getCategoriaConciliacion() {
		return categoriaConciliacion;
	}
	public void setCategoriaConciliacion(CategoriaConciliacion categoriaConciliacion) {
		this.categoriaConciliacion = categoriaConciliacion;
	}
	@Override
	public int compareTo(Conciliacion o) {
		return ((this.getDescripcion()).compareTo((o.getDescripcion())));
	}
	@Override
	public String toString() {
		return "Conciliacion [cuentaInfonavitFormatted=" + cuentaInfonavitFormatted + ", cuentasCovafFormatted=" + cuentasCovafFormatted 
				+ ", descripcion=" + descripcion  + "]" + ", arbolesBalanzaCovaf=" + arbolesBalanzaCovaf;
	}


}
