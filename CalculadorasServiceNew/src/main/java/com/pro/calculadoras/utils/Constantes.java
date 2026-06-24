package com.pro.calculadoras.utils;

/*
 * Clase que almacena las constantes del sistema
 * author MSF
 * version 1.0
 */
public final class Constantes {
    public static final int tamciclos=1000;

	
	//ESTADOS DE TRANSFERENCIA
	/*1	Carga exitosa  de archivo en la BD
	2	No pudo decargar archivo
	3	No pudo leer los registros del archivo
	4	No pudo insertar todos los registros del archivo
	5	Puede volver a insertar registros, ya que borra el historico*/
	
    public static final int EDOTRAN_NO_ACTIVO =0;
	public static final int EDOTRAN_CARGAEXITOSA =1;
	public static final int EDOTRAN_ARCHIVOSINDESCARGAR = 2;
	public static final int EDOTRAN_ARCHIVOSINLEERREGS= 3;
	public static final int EDOTRAN_ARCHIVOSININSERTTOT= 4;
	public static final int EDOTRAN_PUEDE_VOLVER_INSERTAR= 5;
	public static final int EDOTRAN_ARCHIVO_NO_ENCONTRADO= 6;
	public static final int EDOTRAN_ERROR_DE_LECTURA_ARCHIVO= 7;
	public static final int EDOTRAN_CARGA_PREVIA=8;
	public static final int EDOTRAN_CORREO_NO_ENCONTRADO = 9;
	public static final int EDOTRAN_DROPBOX_UPLUAD_OK =10;

	public static final int EDOTRAN_ARCHIVO_EXISTE_EN_RUTA_LOCAL = 14;
	public static final int EDOTRAN_ARCHIVO_NO_EXISTE_EN_RUTA_REMOTA = 15;
	public static final int EDOTRAN_EN_PROCESO = 16;
	public static final int EN_PROCESO_FINALIZO_OK = 19;
	public static final int EN_PROCESO_FINALIZO_CON_ERROR = 20;

	public static final int EDOTRAN_ERROR_EN_EJECUCION_THREAD = 17;
	public static final int ERROR_AL_INSERTAR = 18;
	public static final int EDOTRAN_ARCHIVO_NO_EXISTE_EN_RUTA_LOCAL = 18;

	public static final int PARSE_EXCEPTION = 21;
	public static final int ARRAY_INDEX_OUT_BOUNDS_EXCEPTION = 22;
	public static final int NULL_POINTER_EXCEPTION = 23;
	public static final int SQL_EXCEPTION = 24;
	
	public static final int EDOTRAN_FINALIZA_INCOMPLETO = 25;
	
	public static final int EDOTRAN_SIN_FECHA_PROCESAMIENTO = 26;
	
	//constantes para fondos
	public static final String FONDO = "FONDO";
	public static final String FANVIT24H = "FANVIT24H";
	
	public static final String INFO_VERIFICAARCHIVOCARGADO="El archivo y  ha sido cargado previamente exitosamente y no sera cargado ahora";

	public static final String[] layoutTasasPrevias=new String[]{"Instrumento","Plazos","Bid","Ask","Hoy","Ayer","Cambio","Fecha_Archivo","Curva"};
	public static final String[] layoutTasasPreviasNull=new String[]{"null","null","null","null","null","null","null","null","null"};
	
	//Clase_activo para archivo matrices
	public static String ERRORDESC = "";
	
	public static final String CLAE_ACTIVO_M_CAMBOS_ACC = "Acciones";
	public static final String CLAE_ACTIVO_M_DER = "Derivados Mexder";
	public static final String CLAE_ACTIVO_M_IND = "Indices";
	public static final String CLAE_ACTIVO_M_DERAUX = "_Mexder";
	public static final String CLAE_ACTIVO_M_NOTAS_EF = "Notas_Ef";
	
	//Constantes para borrado de tablas
	public  static final String DONTCARE = "DONTCARE";

	 //Constante  de  materices previas
	public  static final int  columnasTasasPrevias = 15;
	
	//Origen ftp
	public  static final int FTP_VALMER = 1;
	public  static final int FTP_COVAF = 2; 
	public  static final int FTP_DROPBOX = 3;
	public  static final int FTP_COVAF_TESO = 4;
	public  static final int FTP_PIP = 5;
	public  static final int FTP_CIF_TESO = 6;
	public  static final int FTP_PAD_MF = 7;
	
	//sftp proveedor
	public static final String SFTP_VALMER = "VALMER";
	public static final String SFTP_COVAF = "COVAF";
	public static final String SFTP_DROPBOX = "DROPBOX";
	public static final String SFTP_CIF = "CIF TESORERIA";
	public static final String SFTP_PIP = "PIP";
	public static final String SFTP_PAD_MF = "PAD_MF";
	public static final String SFTP_CUSTODIO = "CUSTODIO";

	//historico
	public  static final String MANTENER_HISTORICO = "NO";
	//resumen de mercado
	public  static final String Tasas_Reales_CBIC="Tasas Reales (CBIC's)";
	public  static final String Tabla_Tasas_Reales_CBIC="CBIC";	
	public  static final String Reportos_Gubernamentales="Reportos Gubernamentales";
	public  static final String PRLVyAB="PRLV's y AB's";
	public  static final String ReportosBancarios="Reportos Bancarios";
	public  static final String Curvas="Curvas";
	
	//Tipos de archhivos (archivo padre ne la tabla ct_archivos)
	public static final String CALC_FLUJOS_CGE = "CALC_Flujos_CGE_AAAAMMDD";
	
	//proceso
	public static final int CURVAS = 1;
	public static final int CURVAS_PREVIO = 900;	
	public static final int BASE_BANCARIA = 1000;	
	public static final int BASE_CORPORATIVA = 1001;
	public static final int CARACTERISTICAS_EUROBONOS = 1002;
	public static final int BASE_GUBERNAMENTAL = 1003;
	public static final int BURSATILIDAD_CIRCULACION_HA = 1004;
	public static final int DURACION_SOBRE_TASAS = 1005;
	public static final int FONDO_CARTERA = 1006;	
	public static final int CONCENTRADO_BROKERS = 1007;
	public static final int DIVIDENDOS = 1008;
	public static final int CALC_FLUJOS = 1009;
	public static final int FONDO_PRECIO_CARGA = 1015;
	public static final int RESUMEN_MERCADO = 1016;
	public static final int ROTACION_SI = 1017;	
	public static final int TASAS_PREVIAS = 1018;
	public static final int PRECIO_CARFA_F24 = 1070;
	
	public static final int VECTOR_ANALITICO = 1019;
	public static final int VECTOR_ANALITICO_24H = 1020;
	public static final int VD_PRO = 1021;
	public static final int DERECHOS_APLICADOS = 1024;
	public static final int VECTOR_ANALITICO_MD_PIP = 1025;
	public static final int VECTOR_ANALITICO_24H_PIP = 1026;
	public static final int MOVIMIENTOS_COVAF = 1033;
	public static final int POSITION_COVAF = 1036;
	public static final int CARTERA_LIQUIDADA_COVAF = 1037;
	public static final int CARTERA_LIQUIDADA_CUSTODIO = 1040;
	public static final int DETALLE_BALANZA = 1043;
	public static final int CARTERA_TESORERIA = 1046;
	public static final int CARTERA_DATOS_REP = 1069;
	//Procesos de carga de matrices
	public static final int M_Cambios_ACC = 1010;
	public static final int MDER = 1011;	
	public static final int MIND = 1012;
	public static final int MV = 1013;
	public static final int MVR = 1014;
	public static final int MATRIX_NOTAS = 1023;

	 
	public static final int FANVIT_SECURITY =1048;
	public static final int FANVIT_SECURITY_CUST =1049;
	public static final int FANVIT_PUT_CALL =1050;
	public static final int FANVIT_SECURITY_RATING =1051;
	public static final int INFOTESO_POSITION =1052;
	public static final int INFOTESO_FUND =1053;
	public static final int FANVIT_POSITION =1054;
	public static final int FANVIT_FUND =1055;	
	public static final int[]LIST_SECURITY_CVE = new int[]{ FANVIT_SECURITY,FANVIT_SECURITY_CUST,FANVIT_PUT_CALL,FANVIT_SECURITY_RATING,INFOTESO_POSITION,INFOTESO_FUND,FANVIT_POSITION,FANVIT_FUND };

	public static final int GMAIL_INDEVAL =1071;	
	public static final int CUSTODIO_DERECHOS_APLICADOS =1076;
	public static final int PORTAFOLIOMOVIMIENTO =1102;

	public static final int ORIGEN_DROPBOPX = 3;
	public static final int ORIGEN_COVAF = 2;
	public static final int ORIGEN_COVAF_TESO = 4;
	public static final int ORIGEN_VALMER = 1;
	
	public static final String TABLA_MATRICES = "matrices";
	
	public static final String DESCRIPCION_ALERTA_ARCHIVO_SUBPROCESO_EXITO = "El fondo @@@@ para el proceso &&&& fue cargado exitosamente";
	public static final String DESCRIPCION_ALERTA_ARCHIVO_NO_EXISTE = "El archivo @@@@ para el proceso &&&& no existe";
	public static final String DESCRIPCION_ALERTA_SIN_DATOS = "No se reciben datos del fondo:  @@@@ para el proceso &&&& ";
	public static final String DESCRIPCION_ALERTA_ARCHIVO_EXITO = "El proceso @@@@ fue cargado Exitosamente";
	public static final String DESCRIPCION_ALERTA_ARCHIVO_INCOMPLETO = "EL proceso @@@@ se cargo parcialmente";
	public static final String DESCRIPCION_ALERTA_ARCHIVO_ERRONEO = "EL proceso @@@@ No se cargo";
	
	public static final String DESCRIPCION_ALERTA_ERROR_ORIGEN= "Error al consultar @@@@ para el proceso &&&& ";
	public static final String DESCRIPCION_ALERTA_SUBPROCESO_FALTANTES = "Proceso @@@@ no contiene a sus subprocesos";
	public static final String DESCRIPCION_ALERTA_ERROR_SUBPROCESO = "Error al procesar el archivo @@@@ para el proceso &&&&";
	
	public static final String DESCRIPCION_ALERTA_SIN_FECHA = "Error al procesar no se recibio fecha";
	public static final String DESCRIPCION_ALERTA_ERROR_COPIA = "Error al copiar la informacion de @@@@";
	public static final String NO_EXISTEN_OPERACIONES = "Error al copiar la informacion no existen operaciones";
}	
