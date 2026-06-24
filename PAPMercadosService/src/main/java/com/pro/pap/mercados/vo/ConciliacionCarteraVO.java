package com.pro.pap.mercados.vo;

import java.util.Date;

import org.apache.poi.hssf.util.HSSFColor;


public class ConciliacionCarteraVO  implements Comparable<ConciliacionCarteraVO>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String fondo;

	private String tipoInversion;

	private String tipoValor;

	private String emisora;

	private String serie;

	private String tipoMovimiento;
	
	private String concilFondo;

	private String concilTipoInversion;

	private String concilTipoValor;

	private String concilEmisora;

	private String concilSerie;
	
	private Double concilTitulos;

	private Date fechaArchivo;

	private Date fechaLiquidacion;

	private Double costo;

	private Double titulos;

	private Double titulosTotal;

	private Double papCompras;

	private Double papVentas;

	private String operacion;

	private String observacion;

	private short color = HSSFColor.HSSFColorPredefined.BLACK.getIndex();
	
	private short backGroundColor; // = HSSFColor.HSSFColorPredefined.YELLOW.getIndex();
	
	private String descripcionMovimentoCovaf;
	
	private String descripcionDerecho;
	
	private String observacionCustodioInternacional;
	
	public ConciliacionCarteraVO() {

	}
	
	public ConciliacionCarteraVO(String fondo, String tipoInversion, short color) {
		super();
		this.fondo = fondo;
		this.tipoInversion = tipoInversion;
		this.color = color;
	}
	
	public ConciliacionCarteraVO(String fondo, String tipoInversion, String tipoValor, String emisora, String serie) {
		super();
		this.fondo = fondo;
		this.tipoInversion = tipoInversion;
		this.tipoValor = tipoValor;
		this.emisora = emisora;
		this.serie = serie;
	}

	public short getColor() {
		return color;
	}

	public void setColor(short color) {
		this.color = color;
	}

	public String getOperacion() {
		return operacion;
	}

	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	public Double getTitulosTotal() {
		return titulosTotal;
	}

	public void setTitulosTotal(Double titulosTotal) {
		this.titulosTotal = titulosTotal;
	}

	public Double getPapCompras() {
		return papCompras;
	}

	public void setPapCompras(Double papCompras) {
		this.papCompras = papCompras;
	}

	public Double getPapVentas() {
		return papVentas;
	}

	public void setPapVentas(Double papVentas) {
		this.papVentas = papVentas;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}

	public String getTipoInversion() {
		return tipoInversion;
	}

	public void setTipoInversion(String tipoInversion) {
		this.tipoInversion = tipoInversion;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	public Double getTitulos() {
		return titulos;
	}

	public void setTitulos(Double titulos) {
		this.titulos = titulos;
	}

	public Date getFechaArchivo() {
		return fechaArchivo;
	}

	public void setFechaArchivo(Date fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public String getEmisora() {
		return emisora;
	}

	public void setEmisora(String emisora) {
		this.emisora = emisora;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Double getCosto() {
		return costo;
	}

	public void setCosto(Double costo) {
		this.costo = costo;
	}

	public String getConcilFondo() {
		return concilFondo;
	}

	public void setConcilFondo(String concilFondo) {
		this.concilFondo = concilFondo;
	}

	public String getConcilTipoInversion() {
		return concilTipoInversion;
	}

	public void setConcilTipoInversion(String concilTipoInversion) {
		this.concilTipoInversion = concilTipoInversion;
	}

	public String getConcilTipoValor() {
		return concilTipoValor;
	}

	public void setConcilTipoValor(String concilTipoValor) {
		this.concilTipoValor = concilTipoValor;
	}

	public String getConcilEmisora() {
		return concilEmisora;
	}

	public void setConcilEmisora(String concilEmisora) {
		this.concilEmisora = concilEmisora;
	}

	public String getConcilSerie() {
		return concilSerie;
	}

	public void setConcilSerie(String concilSerie) {
		this.concilSerie = concilSerie;
	}

	public Double getConcilTitulos() {
		return concilTitulos;
	}

	public void setConcilTitulos(Double concilTitulos) {
		this.concilTitulos = concilTitulos;
	}

	public short getBackGroundColor() {
		return backGroundColor;
	}

	public void setBackGroundColor(short backGroundColor) {
		this.backGroundColor = backGroundColor;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getDescripcionMovimentoCovaf() {
		return descripcionMovimentoCovaf;
	}

	public void setDescripcionMovimentoCovaf(String descripcionMovimentoCovaf) {
		this.descripcionMovimentoCovaf = descripcionMovimentoCovaf;
	}

	public String getDescripcionDerecho() {
		return descripcionDerecho;
	}

	public void setDescripcionDerecho(String descripcionDerecho) {
		this.descripcionDerecho = descripcionDerecho;
	}

	public String getObservacionCustodioInternacional() {
		return observacionCustodioInternacional;
	}

	public void setObservacionCustodioInternacional(String observacionCustodioInternacional) {
		this.observacionCustodioInternacional = observacionCustodioInternacional;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((fondo == null) ? 0 : fondo.hashCode());
		result = prime * result + ((tipoInversion == null) ? 0 : tipoInversion.hashCode());
		result = prime * result + ((tipoValor == null) ? 0 : tipoValor.hashCode());
		result = prime * result + ((emisora == null) ? 0 : emisora.hashCode());
		result = prime * result + ((serie == null) ? 0 : serie.hashCode());
		
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ConciliacionCarteraVO other = (ConciliacionCarteraVO) obj;
		if (fondo == null) {
			if (other.fondo != null)
				return false;
		} else if (!fondo.equals(other.fondo))
			return false;
		if (tipoInversion == null) {
			if (other.tipoInversion != null)
				return false;
		} else if (!tipoInversion.equals(other.tipoInversion))
			return false;
		if (tipoValor == null) {
			if (other.tipoValor != null)
				return false;
		} else if (!tipoValor.equals(other.tipoValor))
			return false;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		return true;
	}

	public boolean equalsDerechos(Object obj) {

		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ConciliacionCarteraVO other = (ConciliacionCarteraVO) obj;
		if (fondo == null) {
			if (other.fondo != null)
				return false;
		} else if (!fondo.equals(other.fondo))
			return false;
		if (emisora == null) {
			if (other.emisora != null)
				return false;
		} else if (!emisora.equals(other.emisora))
			return false;
		if (serie == null) {
			if (other.serie != null)
				return false;
		} else if (!serie.equals(other.serie))
			return false;
		return true;
	}
	
	public String getInversion(){
		String inversion = "";
		
		String tipoInver = null;
		String tipoInverConcil = null;
		if(this.getTipoInversion() == null){
			tipoInver = "";
		}else{
			tipoInver = this.getTipoInversion();
		}
		if(this.getConcilTipoInversion() == null){
			tipoInverConcil = "";
		}else{
			tipoInverConcil = this.getConcilTipoInversion();
		}
		
		if(tipoInver.equals(tipoInverConcil)){
			inversion = tipoInver;
		}else if(tipoInver.length()> tipoInverConcil.length()){
			inversion = tipoInver;
		}else if(tipoInver.length()< tipoInverConcil.length()){
			inversion = tipoInverConcil;
		}
		
		return inversion;
	}

	@Override
	public String toString() {
		String ser = "";
		if(serie != null ){
			if( serie.contains("-"))
				ser = serie.replace("-", "a");
			else
				ser = serie;
		}
		return fondo + "-" + tipoInversion + "-" + tipoValor + "-" + emisora + "-" + ser;
	}

	public String toStringCompare() {
		String ser = "";
		if(serie != null ){
			if( serie.contains("-"))
				ser = serie.replace("-", "a");
			else
				ser = serie;
		}
		return fondo + "-" + tipoInversion + "-" + tipoValor + "-" + emisora + "-" + ser + "-" + titulos;
	}

	@Override
	public int compareTo(ConciliacionCarteraVO o) {
		return this.toString().compareTo(o.toString());
	}
	
}
