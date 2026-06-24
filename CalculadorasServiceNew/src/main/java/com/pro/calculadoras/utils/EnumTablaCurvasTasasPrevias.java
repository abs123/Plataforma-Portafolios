package com.pro.calculadoras.utils;


public enum EnumTablaCurvasTasasPrevias {

	TASAS_PREVIAS_CETES("CETE's","Cetes",2),
	TASAS_PREVIAS_BONOS_DE_TASA_FIJA("Bonos de Tasa Fija (BONOS M)","Mbonos",2),
	TASAS_PREVIAS_REPORTOS_GUBERNAMENTALES(Constantes.Reportos_Gubernamentales,"Repo Gub",2), //Contiene 3 secciones
	TASAS_PREVIAS_PRLVS_Y_ABS(Constantes.PRLVyAB ,"PRLV y AB",1),			//Contiene 3 secciones
	TASAS_PREVIAS_REPORTOS_BANCARIOS(Constantes.ReportosBancarios,"Repo Ban",1),		//Contiene 3 secciones
	TASAS_PREVIAS_BONDES_D("Bondes D","Bondes D",1),
	TASAS_PREVIAS_IRS_TIIE("IRS TIIE","Irs TIIE",1),
	TASAS_PREVIAS_BASIS_SWAP("Basis Swap","Basis Swap",1),
	TASAS_PREVIAS_BBA_LIBOR("BBA Libor","BBA Libor",1),   //REVISAR NO LA ENCUENTRO
	TASAS_PREVIAS_TASAS_REALES_UDIBONOS("Tasas Reales (UDIBONO's)","Udibonos",2),
	TASAS_PREVIAS_TASAS_REALES_CBIC(Constantes.Tasas_Reales_CBIC,"CBIC",2),
	TASAS_PREVIAS_TASAS_REALES_PIC("Tasas Reales (PIC's)","PIC",2),
	TASAS_PREVIAS_PUNTOS_FORWARD("Puntos Forward","Puntos Forward",1),
	TASAS_PREVIAS_IRS_LIBOR_1Y_USD("IRS Libor 1Y USD","Irs Libor 1Y",1),
	TASAS_PREVIAS_IRS_LIBOR_3M_USD("IRS Libor 3m USD","Irs Libor 3m",1),
	TASAS_PREVIAS_IRS_LIBOR_6M_USD("IRS Libor 6m USD","Irs Libor 6m",1);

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
	EnumTablaCurvasTasasPrevias(String tabla, String curva,int saltosEncabezado  ) {
		this.tabla = tabla;
		this.curva = curva;
		this.saltosEncabezado = saltosEncabezado;
	}
	
	public static EnumTablaCurvasTasasPrevias getEnumArchivo(String tabla) {
		for (EnumTablaCurvasTasasPrevias enumTablaCurvasTasasPrevias : EnumTablaCurvasTasasPrevias.values()) {
			if(enumTablaCurvasTasasPrevias.getTabla().equals(tabla) )
				return enumTablaCurvasTasasPrevias;
		}
		return null;
	}
}
