package com.pro.pap;

import java.util.HashMap;

public class ComboProvider {
	
	private static HashMap<String, String> cCvePortafolio = null;
	private static HashMap<String, String> cTipoSociedad = null;
	private static HashMap<String, String> cOperacion = null;
	private static HashMap<String, String> cTipoCambio = null;
	private static HashMap<String, String> cTipoLiquidacion = null;
	private static HashMap<String, String> cCuentasMargen = null;
	private static HashMap<String, String> cStatus = null;
	private static HashMap<String, String> cTipoTransaccion = null;
	private static HashMap<String, String> cObetivo = null;
	private static HashMap<String, String> cTendencia = null;
	private static HashMap<String, String> cTipoEntrega = null;
	private static HashMap<String, String> cPosicion = null;
	private static HashMap<String, String> cSubyacente = null;
	
	public static HashMap<String, String> getcCvePortafolio(){
		if(cCvePortafolio==null){
		 cCvePortafolio = new HashMap<String,String>();
	     cCvePortafolio.put("FANVIT", "FANVIT");
	     cCvePortafolio.put("FANVIT1", "FANVIT1");
	     cCvePortafolio.put("FINVIT", "FINVIT");
		}
	     return cCvePortafolio;
	}
	
	public static HashMap<String, String> getSatus(){
		if(cStatus==null){
			cStatus = new HashMap<String,String>();
			cStatus.put("CONTRAPARTE", "CONTRAPARTE");
			cStatus.put("CONFIRMADA", "CONFIRMADA");
			cStatus.put("CUSTODIO", "CUSTODIO");
			cStatus.put("LIQUIDADA", "LIQUIDADA");
			cStatus.put("TRADING", "TRADING");
		}
		return cStatus;
	}
	
	public static HashMap<String,String> getcTipoSociedadAIM(){
		if(cTipoSociedad==null){
		 cTipoSociedad = new HashMap<String,String>();
	     cTipoSociedad.put("SI", "SI");
	     cTipoSociedad.put("FID", "FID");
		}
	     return cTipoSociedad;
	}
	
	public static HashMap<String,String> getcTipoSociedad(){
		if(cTipoSociedad==null){
		 cTipoSociedad = new HashMap<String,String>();
	     cTipoSociedad.put("SI", "SI");
	     cTipoSociedad.put("SIE", "SIE");
	     cTipoSociedad.put("FID", "FID");
		}
	     return cTipoSociedad;
	}
	
	
	public static HashMap<String, String> getcOperacion(){
		if(cOperacion==null){
		 cOperacion = new HashMap<String,String>();
	     cOperacion.put("C", "C");
	     cOperacion.put("V", "V");
	     cOperacion.put("P", "P");
	     cOperacion.put("O", "O");
		}
	     return cOperacion;
	} 
	
	public static HashMap<String, String> getcTipoCambio(){
		if(cTipoCambio==null){
			cTipoCambio = new HashMap<String,String>();
		    cTipoCambio.put("P", "P");
		    cTipoCambio.put("R", "R");
		}
	    return cTipoCambio;
	} 
	
	public static HashMap<String, String> getcTipoLiquidacion(){
		if(cTipoLiquidacion==null){
			cTipoLiquidacion = new HashMap<String,String>();
		    cTipoLiquidacion.put("E", "E");
		    cTipoLiquidacion.put("S", "S");
		}
	    return cTipoLiquidacion;
	}
	
	public static HashMap<String, String> getCCuentasMargen(){
		if(cCuentasMargen==null){
			cCuentasMargen = new HashMap<String,String>();
		    cCuentasMargen.put("AIM", "AIM");
		    cCuentasMargen.put("EAIM", "EAIM");
		}
	    return cCuentasMargen;
	}
	
	public static HashMap<String, String> getcPosicion(){
		if(cPosicion==null){
			cPosicion = new HashMap<String,String>();
			cPosicion.put("L", "L");
			cPosicion.put("C", "C");
		}
		return cPosicion;
	}
	
	public static HashMap<String,String> getcTipoTransaccion(){
		cTipoTransaccion = new HashMap<String,String>();
		cTipoTransaccion.put("APE", "APE");
		cTipoTransaccion.put("CIE", "CIE");
		cTipoTransaccion.put("VEN", "VEN");
		return cTipoTransaccion;
	}
	
	public static HashMap<String,String> getcObetivo(){
		if(cObetivo==null){
			cObetivo = new HashMap<String,String>();
			cObetivo.put("COB","COB");
			cObetivo.put("ESP","ESP");
		}
		return cObetivo;
	}
	
	public static HashMap<String,String> getcTendencia(){
		if(cTendencia==null){
			cTendencia = new HashMap<String,String>();
			cTendencia.put("BULL","BULL");
			cTendencia.put("BEAR","BEAR");
			cTendencia.put("MIXTO","MIXTO");
		}
		return cTendencia;
	}
	
	public static HashMap<String,String> getcTipoEntrega(){
		if(cTipoEntrega==null){
			cTipoEntrega = new HashMap<String,String>();
			cTipoEntrega.put("EFIS","EFIS");
			cTipoEntrega.put("EDIF","EDIF");
		}
		return cTipoEntrega;
	}
	
	public static HashMap<String,String> getcSubyacente(){
		if(cSubyacente==null){
			cSubyacente = new HashMap<String,String>();
			cSubyacente.put("TASNAC","TASNAC");
			cSubyacente.put("ACCINT","ACCINT");
			cSubyacente.put("ACCNAT","ACCNAC");
			cSubyacente.put("DIVISA","DIVISA");
			cSubyacente.put("INDINT","INDINT");
			cSubyacente.put("INDNAC","INDNAC");
			cSubyacente.put("TASINT","TASINT");
		}
		return cSubyacente;
	}
	

}
