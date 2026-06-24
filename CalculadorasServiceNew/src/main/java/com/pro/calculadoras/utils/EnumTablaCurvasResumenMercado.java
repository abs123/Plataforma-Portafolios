package com.pro.calculadoras.utils;


public enum EnumTablaCurvasResumenMercado {
	RESUMEN_MERCADO_CETES("CETE's","Cetes",2),
	RESUMEN_MERCADO_BONOS_DE_TASA_FIJA("Bonos de Tasa Fija (BONOS M)","Mbonos",2),
	RESUMEN_MERCADO_REPORTOS_GUBERNAMENTALES("Reportos Gubernamentales","Repo Gub",2),
	RESUMEN_MERCADO_PRLVSYABS("PRLV's y AB's","PRLV y AB",1),
	RESUMEN_MERCADO_REPORTES_BANCARIOS("Reportos Bancarios","Repo Ban",1),
	RESUMEN_MERCADO_TIPOS_DE_CAMBIO("Tipos de Cambio","Tipo de Cambio",2),
	RESUMEN_MERCADO_TIIE_BANXICO("TIIE Banxico","TIIE Banxico",1),
	RESUMEN_MERCADO_PUNTOS_FORWARD("Puntos Forward","Puntos Forward",1),
	RESUMEN_MERCADO_IRS_TIIE("IRS TIIE","Irs TIIE",1),
	RESUMEN_MERCADO_BASIS_SWAP("Basis Swap","Basis Swap",1),
	RESUMEN_MERCADO_UDI_LIBOR("UDI-Libor","UDI-Libor",1),
	RESUMEN_MERCADO_DIRECTO_CETES("Directo_Cetes","Cetes Directo",1),
	RESUMEN_MERCADO_TASAS_REALES_UDIBONOS("Tasas Reales (UDIBONO's)","Udibonos",2),
	RESUMEN_MERCADO_TASAS_REALES_CBIC("Tasas Reales (CBIC's)","CBIC",2),
	RESUMEN_MERCADO_TASAS_REALES_PIC("Tasas Reales (PIC's)","PIC",2),
	RESUMEN_MERCADO_IRS_LIBOR_1Y_USD("IRS Libor 1Y USD","Irs Libor 1Y",2),
	RESUMEN_MERCADO_IRS_LIBOR_6M_USD("IRS Libor 6m USD","Irs Libor 6m",1),
	RESUMEN_MERCADO_IRS("IRS Libor 3m USD","Irs Libor 3m",1),
	RESUMEN_MERCADO_BBA_LIBOR("BBA Libor","BBA Libor",1),
	RESUMEN_MERCADO_BONOS_GLOBALES("Bonos Globales","UMS",1),
	RESUMEN_MERCADO_UDI_TIIE("UDI-TIIE","UDI-TIIE",1),
	RESUMEN_MERCADO_NIVELESFLOTANTES("Niveles Flotantes","Flotantes",1);

	private final String tabla;
	private final String curva;
	private final int saltosEncabezado;

	public String getTabla() {
		return tabla;
	}
	public String getCurva() {
		return curva;
	}

	public int getSaltosEncabezado() {
		return saltosEncabezado;
	}
	EnumTablaCurvasResumenMercado(String tabla, String curva,int saltosEncabezado  ) {
		this.tabla = tabla;
		this.curva = curva;
		this.saltosEncabezado = saltosEncabezado;
	}
	
	public static EnumTablaCurvasResumenMercado getEnumArchivo(String tabla) {
		for (EnumTablaCurvasResumenMercado enumTablaCurvas : EnumTablaCurvasResumenMercado.values()) {
			if(enumTablaCurvas.getTabla().equals(tabla) )
				return enumTablaCurvas;
		}
		return null;
	}
}
