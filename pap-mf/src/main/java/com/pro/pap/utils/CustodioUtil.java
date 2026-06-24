package com.pro.pap.utils;

public class CustodioUtil {
	
	private static boolean envioCustodioOcupado = false;

	public static boolean isEnvioCustodioOcupado() {
		return envioCustodioOcupado;
	}

	public static void setEnvioCustodioOcupado(boolean envioCustodioOcupado) {
		CustodioUtil.envioCustodioOcupado = envioCustodioOcupado;
	} 
	
}
