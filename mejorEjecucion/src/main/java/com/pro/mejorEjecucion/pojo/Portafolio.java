package com.pro.mejorEjecucion.pojo;

import java.text.DecimalFormat;
import java.util.Locale;
import java.util.regex.Pattern;

public class Portafolio {
	
		  private Pattern notacionCientifica1 = Pattern.compile("[-+]?[0-9]*\\.?([0-9]+([eE][-+]?[0-9]+))?");
		  private  DecimalFormat num = new DecimalFormat("0.####################"); 
		  
		 
	      
	  
	  	
		
		private Integer iDPort;
		private Integer idCrims;
		private String fechaBarrido;
		private String inversion;
		private String tipodeValor;
		private String emisora;
		private String serie;
		private String tTitulosOperados;
		private String costoTotalAdq;
		private String costoPromUnitAdq;
		private String interesAcumulado;
		private String valorRazonableUnit;
		private String valorRazonableTotal;
		private String resultadoporValuacion;
		private String prima;
		private String tasaPrima;
		private String fechaOperacion;
		private String plazo;
		private String fechaLiquidacion;
		private String contraparte;
		private String consecutivo;
		private String tasa;
		private String titulosEmision;
		private String diasPorVencer;
		private String codigoIdentificacion;
		private String titulosLiquidados;
		private String plazoCupon;
		private String precioSucio;

		
		
		
		
		
	






		public void setFechaBarrido(String fechaBarrido) {
			this.fechaBarrido = fechaBarrido;
		}






		public void setInversion(String inversion) {
		    
		    /*	this.inversion = String.valueOf(inversion.charAt(inversion.length() - 1));*/
			this.inversion  = inversion;
		  
		}






		public void setTipodeValor(String tipodeValor) {
			this.tipodeValor = tipodeValor;
		}






		public void setEmisora(String emisora) {
			this.emisora = emisora;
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






		public void settTitulosOperados(String tTitulosOperados) {
			if (notacionCientifica1.matcher(tTitulosOperados).matches()) {

				double val = Double.parseDouble(tTitulosOperados);
				Locale.setDefault(Locale.US);

				this.tTitulosOperados = num.format(val);
				return;
			}

			this.tTitulosOperados = tTitulosOperados;
		}






		public void setCostoTotalAdq(String costoTotalAdq) {
			if (notacionCientifica1.matcher(costoTotalAdq).matches()) {

				double val = Double.parseDouble(costoTotalAdq);
				Locale.setDefault(Locale.US);

				this.costoTotalAdq = num.format(val);
				return;
			}
			
			this.costoTotalAdq = costoTotalAdq;
		}






		public void setCostoPromUnitAdq(String costoPromUnitAdq) {
			if (notacionCientifica1.matcher(costoPromUnitAdq).matches()) {

				double val = Double.parseDouble(costoPromUnitAdq);
				Locale.setDefault(Locale.US);

				this.costoPromUnitAdq = num.format(val);
				return;
			}
			
			this.costoPromUnitAdq = costoPromUnitAdq;
		}






		public void setInteresAcumulado(String interesAcumulado) {
			
			if (notacionCientifica1.matcher(interesAcumulado).matches()) {

				double val = Double.parseDouble(interesAcumulado);
				Locale.setDefault(Locale.US);

				this.interesAcumulado = num.format(val);
				return;
			}
			
			this.interesAcumulado = interesAcumulado;
		}






		public void setValorRazonableUnit(String valorRazonableUnit) {
			
			if (notacionCientifica1.matcher(valorRazonableUnit).matches()) {

				double val = Double.parseDouble(valorRazonableUnit);
				Locale.setDefault(Locale.US);

				this.valorRazonableUnit = num.format(val);
				return;
			}
			this.valorRazonableUnit = valorRazonableUnit;
		}






		public void setValorRazonableTotal(String valorRazonableTotal) {
			if (notacionCientifica1.matcher(valorRazonableTotal).matches()) {

				double val = Double.parseDouble(valorRazonableTotal);
				Locale.setDefault(Locale.US);

				this.valorRazonableTotal = num.format(val);
				return;
			}
			this.valorRazonableTotal = valorRazonableTotal;
		}






		public void setResultadoporValuacion(String resultadoporValuacion) {
			if (notacionCientifica1.matcher(resultadoporValuacion).matches()) {

				double val = Double.parseDouble(resultadoporValuacion);
				Locale.setDefault(Locale.US);

				this.resultadoporValuacion = num.format(val);
				return;
			}
			this.resultadoporValuacion = resultadoporValuacion;
		}






		public void setPrima(String prima) {
			if (notacionCientifica1.matcher(prima).matches()) {

				double val = Double.parseDouble(prima);
				Locale.setDefault(Locale.US);

				this.prima = num.format(val);
				return;
			}
			this.prima = prima;
		}






		public void setTasaPrima(String tasaPrima) {
			if (notacionCientifica1.matcher(tasaPrima).matches()) {

				double val = Double.parseDouble(tasaPrima);
				Locale.setDefault(Locale.US);

				this.tasaPrima = num.format(val);
				return;
			}
			this.tasaPrima = tasaPrima;
		}






		public void setFechaOperacion(String fechaOperacion) {

			this.fechaOperacion = fechaOperacion;
		}






		public void setPlazo(String plazo) {
			if (notacionCientifica1.matcher(plazo).matches()) {

				double val = Double.parseDouble(plazo);
				Locale.setDefault(Locale.US);

				this.plazo = num.format(val);
				return;
			}
			this.plazo = plazo;
		}






		public void setFechaLiquidacion(String fechaLiquidacion) {
			
			this.fechaLiquidacion = fechaLiquidacion;
		}






		public void setContraparte(String contraparte) {
			this.contraparte = contraparte;
		}






		public void setConsecutivo(String consecutivo) {
			if (notacionCientifica1.matcher(consecutivo).matches()) {

				double val = Double.parseDouble(consecutivo);
				Locale.setDefault(Locale.US);

				this.consecutivo = num.format(val);
				return;
			}
			this.consecutivo = consecutivo;
		}






		public void setTasa(String tasa) {
			if (notacionCientifica1.matcher(tasa).matches()) {

				double val = Double.parseDouble(tasa);
				Locale.setDefault(Locale.US);

				this.tasa = num.format(val);
				return;
			}
			this.tasa = tasa;
		}






		public void setTitulosEmision(String titulosEmision) {
			if (notacionCientifica1.matcher(titulosEmision).matches()) {

				double val = Double.parseDouble(titulosEmision);
				Locale.setDefault(Locale.US);

				this.titulosEmision = num.format(val);
				return;
			}
			this.titulosEmision = titulosEmision;
		}






		public void setDiasPorVencer(String diasPorVencer) {
			if (notacionCientifica1.matcher(diasPorVencer).matches()) {

				double val = Double.parseDouble(diasPorVencer);
				Locale.setDefault(Locale.US);

				this.diasPorVencer = num.format(val);
				return;
			}
			this.diasPorVencer = diasPorVencer;
		}






		public void setCodigoIdentificacion(String codigoIdentificacion) {
			if (notacionCientifica1.matcher(codigoIdentificacion).matches()) {

				double val = Double.parseDouble(codigoIdentificacion);
				Locale.setDefault(Locale.US);

				this.codigoIdentificacion = num.format(val);
				return;
			}
			this.codigoIdentificacion = codigoIdentificacion;
		}






		public void setTitulosLiquidados(String titulosLiquidados) {
			if (notacionCientifica1.matcher(titulosLiquidados).matches()) {

				double val = Double.parseDouble(titulosLiquidados);
				Locale.setDefault(Locale.US);

				this.titulosLiquidados = num.format(val);
				return;
			}
			this.titulosLiquidados = titulosLiquidados;
		}






		public void setPlazoCupon(String plazoCupon) {
			if (notacionCientifica1.matcher(plazoCupon).matches()) {

				double val = Double.parseDouble(plazoCupon);
				Locale.setDefault(Locale.US);

				this.plazoCupon = num.format(val);
				return;
			}
			this.plazoCupon = plazoCupon;
		}


		




		/*public Pattern getNotacionCientifica1() {
			return notacionCientifica1;
		}






		public DecimalFormat getNum() {
			return num;
		}
*/





	





		public String getFechaBarrido() {
			return fechaBarrido;
		}






		public String getInversion() {
			return inversion;
		}






		public String getTipodeValor() {
			return tipodeValor;
		}






		public String getEmisora() {
			return emisora;
		}






		public String getSerie() {
			return serie;
		}






		public String gettTitulosOperados() {
			return tTitulosOperados;
		}






		public String getCostoTotalAdq() {
			return costoTotalAdq;
		}






		public String getCostoPromUnitAdq() {
			return costoPromUnitAdq;
		}






		public String getInteresAcumulado() {
			return interesAcumulado;
		}






		public String getValorRazonableUnit() {
			return valorRazonableUnit;
		}






		public String getValorRazonableTotal() {
			return valorRazonableTotal;
		}






		public String getResultadoporValuacion() {
			return resultadoporValuacion;
		}






		public String getPrima() {
			return prima;
		}






		public String getTasaPrima() {
			return tasaPrima;
		}






		public String getFechaOperacion() {
			return fechaOperacion;
		}






		public String getPlazo() {
			return plazo;
		}






		public String getFechaLiquidacion() {
			return fechaLiquidacion;
		}






		public String getContraparte() {
			return contraparte;
		}






		public String getConsecutivo() {
			return consecutivo;
		}






		public String getTasa() {
			return tasa;
		}






		public String getTitulosEmision() {
			return titulosEmision;
		}






		public String getDiasPorVencer() {
			return diasPorVencer;
		}






		public String getCodigoIdentificacion() {
			return codigoIdentificacion;
		}






		public String getTitulosLiquidados() {
			return titulosLiquidados;
		}






		public String getPlazoCupon() {
			return plazoCupon;
		}






		public String getPrecioSucio() {
			return precioSucio;
		}






		public void setPrecioSucio(String precioSucio) {
			if (notacionCientifica1.matcher(precioSucio).matches()) {

				double val = Double.parseDouble(precioSucio);
				Locale.setDefault(Locale.US);

				this.precioSucio = num.format(val);
				return;
			}
			
			this.precioSucio = precioSucio;
		}












		public Integer getiDPort() {
			return iDPort;
		}






		public void setiDPort(Integer iDPort) {
			this.iDPort = iDPort;
		}






		public Integer getIdCrims() {
			return idCrims;
		}






		public void setIdCrims(Integer idCrims) {
			this.idCrims = idCrims;
		}






		@Override
		public String toString() {
			return "" + iDPort + "|" + fechaBarrido
					+ "|" + inversion + "|" + tipodeValor + "|" + emisora + "|"
					+ serie + "|" + tTitulosOperados + "|" + costoTotalAdq
					+ "|" + costoPromUnitAdq + "|" + interesAcumulado
					+ "|" + valorRazonableUnit + "|" + valorRazonableTotal
					+ "|" + resultadoporValuacion + "| " + prima + "|" + tasaPrima
					+ "|" + fechaOperacion + "|" + plazo + "|" + fechaLiquidacion
					+ "|" + contraparte + "|" + consecutivo + "|" + tasa
					+ "|" + titulosEmision + "|" + diasPorVencer + "|"
					+ codigoIdentificacion + "|" + titulosLiquidados + "|" + plazoCupon
					+ "";
		}
		
		



}
