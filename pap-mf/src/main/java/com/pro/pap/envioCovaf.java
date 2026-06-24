package com.pro.pap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class envioCovaf {

	private final static Logger LOGGER = LoggerFactory.getLogger(envioCovaf.class);

	public static void main (String [] args){
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("US"));
		NumberFormat percentFormatter = NumberFormat.getPercentInstance(new Locale("US"));
		NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		layoutFormatter.setGroupingUsed(false);


		SimpleDateFormat dateFormatterCust = new SimpleDateFormat("ddMMyy");
		SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat dateFormatterY = new SimpleDateFormat("yyyyMMdd");
		priceFormatter.setMaximumFractionDigits(8);
		layoutFormatter.setMaximumFractionDigits(2);

		envioCovaf e = new envioCovaf();
		Double n = 1 * Math.pow(10, 2);
		LOGGER.info(e.formatNumber(-3.430000,3,6)); 
		LOGGER.info(e.formatNumber(-100.1294d, 6, 2));
		LOGGER.info(e.formatNumber(100.1294d, 6, 2));
		LOGGER.info(e.formatNumber(100L, 12));
		LOGGER.info(e.formatString("FooBar", 20) + ".");
		LOGGER.info(e.formatDate(new Date(), "yyyyMMdd"));
		
		
		
	}
	
	/**
	 * Este procedimiento tomará todas las operaciones en status CUSTODIO o LIQUIDADA y las formateará para envío a Covaf. 
	 * Se cuenta con la implementación del módulo 1 de Covaf para Operaciones en Directo y Reportos a un día.
	 * 
	 * PENDIENTE - Generar la implementación de Módulo 1 para acciones Propias (Aportación inicial, compras y ventas), Reportos a plazo y préstamo de valores
	 * PENDIENTE - Generar una clase superior a esta para Poder generar envíos a Otros sistemas
	 * PENDIENTE - Será utíl poder parametrizar la fecha de operacion de los registros a enviar??? 
	 * 
	 */
	
	public String generaASCII( Connection conn, int idPortafolio, String rutaArchivo){
		return generaASCII(conn, idPortafolio,rutaArchivo,"",false);
	}
	
	public String generaASCII( Connection conn, int idPortafolio, String rutaArchivo, String newcvePortafolio, boolean cambiaPortafolio){
//		LOGGER.info("---+++");
		String covafRecord="";
		try{
		String sql = "select p.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
				+ "m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS "
				+ "from PortafolioMovimiento m, portafolio p, PortafolioContrapartes c, PAPParametrosSistema ps "
				+ "where ps.Id = 1 and m.cvePortafolio = p.cvePortafolio and c.IDCRIMS = m.Contraparte and m.FechaOperacion = ps.FechaSistema and p.id = ? and status = 'CUSTODIO'  and c.cveportafolio = p.cveportafolio order by idcrims";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idPortafolio);
			ResultSet rs = ps.executeQuery();
			String idModulo ="01";
			String TipoSociedad = "SI ";
			String CveFondo = "";
			String Emisora ="";
			String Serie = "";
			String TipoValor = "";
			String Cupon= "";
			String Isin = "";
			String TipoTrans = "";
			String TipoInv = "";
			String Consec = "";
			String Titulos = "";
			String MontoLimpio = "";
			String MontoSucio = "";
			String Interes = "";
			String Tasa = "";
			String TipoTasa = "";
			String TasaReferencia = "";
			String FechaVtoReporto = "        ";
			String FechaLiq = "";
			String Comision = "";
			String Impuesto = "";
			String Intermediario = "";
			String Hora = "";
			String FormaPremio = " ";
			String MontoPremio = "000000000";
			String PctAforo = "000000";
			String Pais = "MX ";
			String NumContrato = "            ";
			String Recompra = "00000";
			String Suscripcion = "00000";
			
			//String cvePizarra = 
			while (rs.next()){
				if (cambiaPortafolio){
					CveFondo = formatString(newcvePortafolio,10);
				}else{
					CveFondo = formatString(rs.getString("cvePortafolio"),10);
				}
				Emisora = formatString(rs.getString("Emisora"),10);
				Serie = formatString(rs.getString("Serie"),10);
				TipoValor = formatString(rs.getString("TipoValor"),4);
				Cupon = "0000";
				Isin = "               ";
				Consec = formatNumber(rs.getLong("IDCrims"),14);
				Titulos = formatNumber(rs.getLong("Titulos"),15);
				MontoLimpio = formatNumber(rs.getDouble("monto"),18,2);
				MontoSucio = formatNumber(rs.getDouble("montoSucio"),18,2);
				//Interes = formatNumber(rs.getDouble("montoSucio")-rs.getDouble("monto"),16,2);
				Interes = formatNumber(0d,16,2);
				Tasa = formatNumber(0d,3,6);
				TipoTasa = " ";
				TasaReferencia = "     ";
				FechaLiq = formatDate(rs.getDate("FechaLiquidacion"),"yyyyMMdd");
				Comision = formatNumber(rs.getDouble("Comision"),6,2);
				Impuesto = formatNumber(rs.getDouble("Impuesto"),5,2);
				Intermediario = formatString(rs.getString("cveCovaf"),10);
				Hora="00:00:00";
				FechaVtoReporto = "        ";
				if (rs.getString("TipoMovimiento").equals("CD")){
					idModulo = "01";
					TipoTrans ="C";
					TipoInv = "D";
				}
				if (rs.getString("TipoMovimiento").equals("VD")){
					idModulo = "01";
					TipoTrans ="V";
					TipoInv = "D";
				}
				if (rs.getString("TipoMovimiento").equals("CR")){
					idModulo = "01";
					TipoTrans ="C";
					TipoInv = "R";
					FechaVtoReporto = formatDate(rs.getDate("FechaVencimiento"),"yyyyMMdd");
					Tasa = formatNumber(rs.getDouble("Tasa"),3,6);
				}
				covafRecord += idModulo+TipoSociedad+CveFondo+Emisora+Serie+TipoValor+Cupon+Isin+TipoTrans+TipoInv+Consec+Titulos+MontoLimpio+MontoSucio+Interes+Tasa+TipoTasa+TasaReferencia+FechaVtoReporto+FechaLiq+Comision+Impuesto+
						Intermediario+Hora+FormaPremio+MontoPremio+PctAforo+Pais+NumContrato+Recompra+Suscripcion+"\r\n";
				//LOGGER.info(covafRecord);
			}
		}catch(Exception e){
			LOGGER.error("", e);
		}
		return covafRecord;
		
	}
	
	private String formatNumber(Double num, int intDigits, int decimals){
		Double n = 1 * Math.pow(10, decimals);
		num *= n;
		NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		long numLong = Math.round(num);
		priceFormatter.setMaximumFractionDigits(0);
		priceFormatter.setGroupingUsed(false);
		String signo = "";
		if (numLong <0){
			numLong *= -1;
			signo="-";
			intDigits --;
		}
		String newNum = "0000000000000000000000000000000000000000000000000000000000000000" + priceFormatter.format(numLong);
		newNum =signo + newNum.substring(newNum.length()-(intDigits + decimals));
		
		return newNum;
	}
	
	private String formatNumber(Long num, int len){

		NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		priceFormatter.setMaximumFractionDigits(0);
		priceFormatter.setGroupingUsed(false);
		String newNum = "0000000000000000000000000000000000000000000000000000000000000000" + priceFormatter.format(num);
		return newNum.substring(newNum.length()-(len));
	}
	private String formatDate(Date fecha, String format){
		SimpleDateFormat dateFormatterY = new SimpleDateFormat(format);
		return dateFormatterY.format(fecha) ;
	}
	private String formatDate(java.sql.Date fecha, String format){
		Date d = new Date(fecha.getTime());
		return formatDate(d,format);
	}
	private String formatString (String str, int len){
		str +="                                                                                                            ";
		return str.substring(0,len);
	}
	
}
