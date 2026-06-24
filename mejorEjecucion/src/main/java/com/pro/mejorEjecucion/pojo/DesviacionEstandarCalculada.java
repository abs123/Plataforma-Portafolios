package com.pro.mejorEjecucion.pojo;

import java.text.DecimalFormat;
import java.util.Locale;
import java.util.regex.Pattern;

public class DesviacionEstandarCalculada {
	
	  private Pattern notacionCientifica1 = Pattern.compile("[-+]?[0-9]*\\.?([0-9]+([eE][-+]?[0-9]+))?");
	  private  DecimalFormat num = new DecimalFormat("0.####################"); 
	private Integer  idPortafolioMovimiento;  
	private Integer idCrims;
	private String tipoMovimiento;
	private String tipoValor;
	private String emisora;
	private String serie;
/*	private String plAc;
	private String desvPl;
	private String promPl;*/
	private String psAc;
	private String desvPs;
	private String promPs;
	private String antPs;
	private String maxPs;
	private String minPS;
/*	private String maxPl;
	private String minPl;*/
	private double desvMult;
	private String fecha;
	private boolean fueraDeRango = false ;
	
	
	public String getTipoValor() {
		return tipoValor;
	}
	public void setTipoValor(String tipoValor) {
		if (notacionCientifica1.matcher(tipoValor).matches()) {

			double val = Double.parseDouble(tipoValor);
			Locale.setDefault(Locale.US);

			this.tipoValor = num.format(val);
			return;
		}

		this.tipoValor = tipoValor;
	}
	public String getEmisora() {
		return emisora;
	}
	public void setEmisora(String emisora) {
		if (notacionCientifica1.matcher(emisora).matches()) {

			double val = Double.parseDouble(emisora);
			Locale.setDefault(Locale.US);

			this.emisora = num.format(val);
			return;
		}

		this.emisora = emisora;

	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		if (notacionCientifica1.matcher(serie).matches()) {

			double val = Double.parseDouble(serie);
			Locale.setDefault(Locale.US);

			this.serie = num.format(val);
			return;
		}

		this.serie = serie;

	}
	/*public String getDesvPl() {
		return desvPl;
	}
	public void setDesvPl(String desvPl) {
		
		if (notacionCientifica1.matcher(desvPl).matches()) {

			double val = Double.parseDouble(desvPl);
			Locale.setDefault(Locale.US);

			this.desvPl = num.format(val);
			return;
		}

		this.desvPl = desvPl;

	}*/
	public String getDesvPs() {
		return desvPs;
	}
	public void setDesvPs(String desvPs) {
		
		if (notacionCientifica1.matcher(desvPs).matches()) {

			double val = Double.parseDouble(desvPs);
			Locale.setDefault(Locale.US);

			this.desvPs = num.format(val);
			return;
		}

		this.desvPs = desvPs;
		
	}
	public void setTipoMovimiento(String tipoMovimiento) {
		if (notacionCientifica1.matcher(tipoMovimiento).matches()) {

			double val = Double.parseDouble(tipoMovimiento);
			Locale.setDefault(Locale.US);

			this.tipoMovimiento = num.format(val);
			return;
		}

		this.tipoMovimiento = tipoMovimiento;
	}
/*	public void setPlAc(String plAc) {
		if (notacionCientifica1.matcher(plAc).matches()) {

			double val = Double.parseDouble(plAc);
			Locale.setDefault(Locale.US);

			this.plAc = num.format(val);
			return;
		}

		this.plAc = plAc;
	}
	public void setPromPl(String promPl) {
		if (notacionCientifica1.matcher(promPl).matches()) {

			double val = Double.parseDouble(promPl);
			Locale.setDefault(Locale.US);

			this.promPl = num.format(val);
			return;
		}

		this.promPl = promPl;
	}*/
	public void setPsAc(String psAc) {
		if (notacionCientifica1.matcher(psAc).matches()) {

			double val = Double.parseDouble(psAc);
			Locale.setDefault(Locale.US);

			this.psAc = num.format(val);
			return;
		}

		this.psAc = psAc;
	}
	
	public void setPromPs(String promPs) {
		if (notacionCientifica1.matcher(promPs).matches()) {

			double val = Double.parseDouble(promPs);
			Locale.setDefault(Locale.US);

			this.promPs = num.format(val);
			return;
		}

		this.promPs = promPs;
	}
	public void setMaxPs() {
		
		Double promPs = Double.parseDouble(getAntPs());
		Double desVPs = Double.parseDouble(getDesvPs()) * getDesvMult();
		Double resul = promPs + desVPs;
		String maxPs = Double.toString(resul);
		if (notacionCientifica1.matcher(maxPs).matches()) {

			double val = Double.parseDouble(maxPs);
			Locale.setDefault(Locale.US);

			this.maxPs = num.format(val);
			return;
		}

		this.maxPs = maxPs;
	}
	public void setMinPS() {
		Double promPs = Double.parseDouble(getAntPs());
		Double desVPs = Double.parseDouble(getDesvPs()) * getDesvMult();
		Double resul = promPs - desVPs;
		String minPS = Double.toString(resul);
		if (notacionCientifica1.matcher(minPS).matches()) {

			double val = Double.parseDouble(minPS);
			Locale.setDefault(Locale.US);

			this.minPS = num.format(val);
			return;
		}

		this.minPS = minPS;
	}
	/*public void setMaxPl() {
		
		Double promPl = Double.parseDouble(getPromPl());
		Double desVPl = Double.parseDouble(getDesvPl()) * getDesvMult();
		Double resul = promPl + desVPl;
		String maxPl = Double.toString(resul);
		if (notacionCientifica1.matcher(maxPl).matches()) {

			double val = Double.parseDouble(maxPl);
			Locale.setDefault(Locale.US);

			this.maxPl = num.format(val);
			return;
		}
		

		this.maxPl = maxPl;
	}
	public void setMinPl() {
		Double promPl = Double.parseDouble(getPromPl());
		Double desVPl = Double.parseDouble(getDesvPl()) * getDesvMult();
		Double resul = promPl - desVPl;
		String minPl = Double.toString(resul);
		if (notacionCientifica1.matcher(minPl).matches()) {

			double val = Double.parseDouble(minPl);
			Locale.setDefault(Locale.US);

			this.minPl = num.format(val);
			return;
		}

		this.minPl = minPl;
	}*/
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
/*	public String getPlAc() {
		return plAc;
	}*/
/*	public String getPromPl() {
		return promPl;
	}*/
	public String getPsAc() {
		return psAc;
	}
	public String getPromPs() {
		return promPs;
	}
	
	
	public String getMaxPs() {
		return maxPs;
	}
	public String getMinPS() {
		return minPS;
	}
/*	public String getMaxPl() {
		return maxPl;
	}
	public String getMinPl() {
		return minPl;
	}*/
	
	
	
	
	
	public double getDesvMult() {
		return desvMult;
	}
	public String getAntPs() {
		return antPs;
	}
	public void setAntPs(String antPs) {
		
		if (notacionCientifica1.matcher(antPs).matches()) {

			double val = Double.parseDouble(antPs);
			Locale.setDefault(Locale.US);

			this.antPs = num.format(val);
			return;
		}

		this.antPs = antPs;
		
	}
	public void setDesvMult(double desvMult) {
		this.desvMult = desvMult;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public boolean isFueraDeRango() {
		return fueraDeRango;
	}
	public void setFueraDeRango(boolean fueraDeRango) {
		this.fueraDeRango = fueraDeRango;
	}
	public Integer getIdPortafolioMovimiento() {
		return idPortafolioMovimiento;
	}
	public void setIdPortafolioMovimiento(Integer idPortafolioMovimiento) {
		this.idPortafolioMovimiento = idPortafolioMovimiento;
	}
	public Integer getIdCrims() {
		return idCrims;
	}
	public void setIdCrims(Integer idCrims) {
		this.idCrims = idCrims;
	}

	
	

	
	
	
	
	

}
