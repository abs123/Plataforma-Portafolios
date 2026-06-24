package com.pro.calculadoras.utils;


public enum EnumArchivo {
	
	CURVAS(1,"curvas_AAAAMMDD"),
    BASE_BANCARIA(1000, "BaseBancaria_AAAAMMDD"),
	BASE_CORPORATIVA(1001, "BaseCorporativa_AAAAMMDD"),
	CARACTERISTICAS_EUROBONOS(1002, "caracteristicas_eurobonos_AAAAMMDD"),
	BASE_GUBERNAMENTAL(1003, "BaseGubernamental_AAAAMMDD"),
	BURSATILIDAD_CIRCULACION_HA(1004, "bursatilidad_circulacion_ha_AAAAMMDD"),
	DURACION_SOBRE_TASAS(1005, "Duracion_y_sobretasas_corpfijos_AAAAMMDD"),
	FONDO_CARTERA(1006, "FSSSSS_Cartera_Datos-Reporto_AAAAMMDD"),
	CONCENTRADO_BROKERS(1007, "Concentrado_Brokers_AAAAMMDD"),
	DIVIDENDOS(1008, "Dividendos_AAAAMMDD"),
	CALC_FLUJOS_CGE(1009, "CALC_Flujos_CGE_AAAAMMDD"),
	M_CAMBIOS_ACC(1010, "M_Cambios_ACC_AAAAMMDD"),
	MDER(1011, "Mder_AAAAMMDD"),
	MIND(1012, "MInd_AAAAMMDD"),
	MV(1013, "MVAAAAMMDD"),
	MVR(1014, "Mvr_valmer_AAAAMMDD"),
	FONDO_PRECIO_CARGA(1015, "FSSSSSPrecioCargaAAAAMMDD"),
	RESUMEN_MERCADO(1016, "Resumen_de_Mercado_AAAAMMDD"),
	ROTACION_SI(1017, "rotacion_siAAAAMMDD"),
	TASAS_PREVIAS(1018, "Tasas_Previas_AAAAMMDD"),
	VECTOR_ANALITICO(1019, "VectorAnaliticoAAAAMMDDMD"),
	VECTOR_ANALITICO_24H(1020, "VectorAnaliticoAAAAMMDD24h"),
	VD_PRO(1021, "VDAAAAMMDDPRO"),
	MATRIX_NOTAS_EF(1022, "Matriz_Notas_EF_AAAAMMDD"),
	MATRIX_NOTAS(1023, "MATRIX_NOTAS_AAAAMMDD"),
	CARGA_DERECHOS_APLICADOS(1024, "derechosAplicados_Fsssss_AAAAMMDD"),
	VECTOR_ANALITICO_MD_PIP(1025, "VectorAnaliticoAAAAMMDDMD"),
	VECTOR_ANALITICO_24H_PIP(1026, "VectorAnaliticoAAAAMMDD24H"),
	MOVIMIENTOS_COVAF(1033, "FSSSSSMovimientosAAAAMMDD"),
	POSITION_COVAF(1036, "FANVIT"),
	VECTOR_HISTORICO(4096,"Hist_Vector");
	
	private final int clave;
	private final String nombre;
	
	EnumArchivo(int clave, String nombre){
		this.clave = clave;
		this.nombre = nombre;
	}
	
	public int getClave() {
		return clave;
	}

	public String getNombre() {
		return nombre;
	}
	
	public static EnumArchivo getEnumArchivo(int clave) {
		for (EnumArchivo enumArchivo : EnumArchivo.values()) {
			if(enumArchivo.getClave() == clave )
				return enumArchivo;
		}
		return null;
	}
	
}
