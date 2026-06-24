package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csvreader.CsvReader;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCSVFileRecord;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopy;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopyOptions;
import com.microsoft.sqlserver.jdbc.SQLServerException;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.VectorAnaliticoMDService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.EnumArchivo;
import com.pro.calculadoras.utils.EnumTablaCurvasResumenMercado;
import com.pro.calculadoras.utils.EnumTablaCurvasTasasPrevias;

@Service
public class VectorAnaliticoMDServiceImpl implements VectorAnaliticoMDService {

	private final static Logger LOGGER = LoggerFactory.getLogger(VectorAnaliticoMDServiceImpl.class);

	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Autowired
	private Util util;

	private  String nombre="";
	boolean tablasExcel=false;
	int[] Fechas, Strings, Ignorar,Ints,Decimals;
	String[] Decimales;
	Scanner sc=null;
	String[] tmp;
	String arreglo[][]=null;
	int count=0;
	String line="";

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
	SimpleDateFormat sdf2 = new SimpleDateFormat("yyyyMMdd");

	public String[] crearInsert(String arreglo[][], String tabla, int columnas, String archivo, int claveArchivo, int[] Strings, 
			String[] Decimales, int[] Fechas, int[] Ignorar, int[] Ints, String TxtTipoBursatilidad, String fecha,
			int[]Decimals, int lineaDeInicio) throws FileNotFoundException{
		String aux=null;
		boolean instrumento = false;
		String cadenaInsertar=null;
		int col=columnas;
		int rowstemp=0;
		String temporal[]=null;
		int y=0;
		int x=0;
		int renglones=0;

		temporal = new String[arreglo.length - lineaDeInicio];
		renglones = arreglo.length;

		try{
			for( x=lineaDeInicio;x<renglones;x++){
				cadenaInsertar=util.getINSERT()+" "+tabla+" "+ util.getVALUES();		
				instrumento = false;
				for( y=0;y<col;y++){
					aux=arreglo[x][y];	
					if(BusquedaSecuencial(Strings, y) ){//Es  String ?
						if(y == 61 && (claveArchivo == Constantes.VECTOR_ANALITICO_MD_PIP || claveArchivo == Constantes.VECTOR_ANALITICO_24H_PIP) && !instrumento){
							aux = arreglo[x][1] + "_" + arreglo[x][2] + "_" + arreglo[x][3];
							instrumento = true;
							y--;
						}	
						if(aux == null || aux==" NA"|| aux.equals("NA") || aux.equals("-") || aux.equals(" ") || aux.equals("''")  || aux.equals("")){
							aux = "''";
						}else{
							aux = aux.trim();
							aux="'"+aux.replaceAll("'", "\'\'")+"'";	
						}

					}else{
						if(BusquedaSecuencial(Fechas, y)){//Es Fecha ?
							if(aux==null || aux==" NA"|| aux=="NA" || aux=="-" || aux==" " || aux=="''" || aux.contains("NA"))
								aux="NULL";
							else{
								aux=util.formatoFechaAAAAMMDD(aux);
							}	
						}else{
							if(BusquedaSecuencial(Ints, y)){//Es Int ?
								if(aux==null || aux==" NA"|| aux=="NA" || aux.equals("-") || aux==" " || aux=="''" || aux.contains("NA"))
									aux="NULL";
								else{
									if(!util.isNumericInt(aux))
										if(util.isNumericDecimal(aux)){
											String[] nums = aux.split("\\.");
											aux=nums[0];
										}	
										else	
											aux="NULL";
								}
							}else{
								if(BusquedaSecuencial(Decimals, y)){//Es  Decimal ?
									if(aux != null){
										aux = aux.replaceAll(",","");
										aux = aux.replaceAll("%", "");
										if(!tabla.equals("VectorDerivados") && !tabla.equals("BaseCorporativos"))
											aux = aux.replaceAll("-", "");
										aux = aux.replaceAll("Hist Insuficiente", "");									
										if(!util.isNumericDecimal(aux)){
											aux="NULL";
										}
									}else{
										aux="NULL";
									}
								}else{
									if(BusquedaSecuencial(Ignorar, y)){//Esta en ignorar ?
										continue;
									}
								}
							}
						}
					}
					if(y<col-1){
						aux+=",";
					}
					cadenaInsertar=cadenaInsertar+" "+aux;
				}
				LOGGER.debug("insert generado revision 1024 y 1025 -> "+ cadenaInsertar);
				if(tabla.equals("Rotacion") || tabla.equals("BaseBancaria") || tabla.equals("BaseCorporativos") 
						|| tabla.equals("BaseGubernamental") || tabla.endsWith("Flujos"))
					cadenaInsertar=cadenaInsertar+",CONVERT(date,'" + fecha +"',112));";
				else if(tabla.equals("VectorDerivados"))
					cadenaInsertar=cadenaInsertar+",'"+arreglo[x][3]+"_"+arreglo[x][4]+"_"+arreglo[x][5]+"_"+arreglo[x][14]+"');";  //Se agrega el campo de instrumento
				else if(tabla.equals("Matrices")){
					//Asignar campo "Tipo" para la tabla matrices dependiendo del archivo
					String tipo="";
					if(archivo.contentEquals(EnumArchivo.MV.getNombre()))
						tipo="Deuda";
					else if(archivo.contentEquals(EnumArchivo.MVR.getNombre()))
						tipo="Reportos";
					else if(archivo.contentEquals(EnumArchivo.M_CAMBIOS_ACC.getNombre()))
						tipo="Acciones";
					else if(archivo.contentEquals(EnumArchivo.MDER.getNombre()))
						tipo="Derivados Mexder";
					else if(archivo.contentEquals(EnumArchivo.MIND.getNombre()))
						tipo="Indices";

					//Formar cadena
					cadenaInsertar=cadenaInsertar+"'"+arreglo[x][2]+"_"+arreglo[x][3]+"_"+arreglo[x][4]+"','"+tipo+"');";  //Se agrega el campo de instrumento
				}else if(tabla.contains("Bursatilidad")){
					String[] tipo = TxtTipoBursatilidad.split(" ");
					cadenaInsertar=cadenaInsertar+",'"+tipo[1]+"',CONVERT(date,'" + fecha +"',112));";
				} else {
					if (claveArchivo == Constantes.VECTOR_ANALITICO || claveArchivo == Constantes.VECTOR_ANALITICO_24H ){
						cadenaInsertar+=",'" + arreglo[x][1] + "_" + arreglo[x][2] + "_" + arreglo[x][3] + "'";
						cadenaInsertar+=");";						
					}else {
						cadenaInsertar+=");";
					}
				}
				temporal[rowstemp++]=cadenaInsertar;
				if(x<=5) {
					LOGGER.debug("INSERT-----"+cadenaInsertar);
				}

				LOGGER.debug(cadenaInsertar);
			}
		}catch(Exception e){
			LOGGER.error("Error en crearInsert ",e);
		}
		return temporal;
	}
	public String[] crearInsert_1019(String arreglo[][], String tabla, int columnas, String archivo, int claveArchivo, int[] Strings, 
			String[] Decimales, int[] Fechas, int[] Ignorar, int[] Ints, String TxtTipoBursatilidad, String fecha,
			int[]Decimals, int lineaDeInicio) throws FileNotFoundException{
		LOGGER.info("--------------------------------------------------------------------------------------------- ENTRO AL NUEVO METODO");

		String aux=null;
		String cadenaInsertar=null;
		int col=columnas;
		int rowstemp=0;
		String temporal[]=null;
		int y=0;
		int x=0;
		int renglones=0;

		temporal = new String[arreglo.length - lineaDeInicio];
		renglones = arreglo.length;

		try{
			for( x=lineaDeInicio;x<renglones;x++){
				cadenaInsertar=util.getINSERT()+" "+tabla+" "+ util.getVALUES();		
				for( y=0;y<col;y++){
					aux=arreglo[x][y];	
					if(BusquedaSecuencial(Strings, y) ){//Es  String ?
						if(aux == null || aux==" NA"|| aux.equals("NA") || aux.equals("-") || aux.equals(" ") || aux.equals("''")  || aux.equals("")){
							aux = "''";
						}else{
							aux = aux.trim();
							aux="'"+aux.replaceAll("'", "\'\'")+"'";	
						}

					}else if(BusquedaSecuencial(Fechas, y)){//Es Fecha ?
						if(aux==null || aux==" NA"|| aux=="NA" || aux=="-" || aux==" " || aux=="''" || aux.contains("NA"))
							aux="NULL";
						else{
							LOGGER.info("--------------------------------------------------------------------------------------------- FORMATO[" + aux + "]");
							aux=util.formatoFechaAAAAMMDD(aux);
						}	
					}else if(BusquedaSecuencial(Ints, y)){//Es Int ?
						if(aux==null || aux==" NA"|| aux=="NA" || aux.equals("-") || aux==" " || aux=="''" || aux.contains("NA"))
							aux="NULL";
						else{
							if(!util.isNumericInt(aux))
								if(util.isNumericDecimal(aux)){
									String[] nums = aux.split("\\.");
									aux=nums[0];
								}	
								else	
									aux="NULL";
						}
					}else if(BusquedaSecuencial(Decimals, y)){//Es  Decimal ?
						if(aux != null){
							aux = aux.replaceAll(",","");
							aux = aux.replaceAll("%", "");
							aux = aux.replaceAll("-", "");
							aux = aux.replaceAll("Hist Insuficiente", "");									
							if(!util.isNumericDecimal(aux)){
								aux="NULL";
							}
						}else{
							aux="NULL";
						}
					}else if(BusquedaSecuencial(Ignorar, y)){//Esta en ignorar ?
						continue;

					}

					if(y<col-1){
						aux+=",";
					}
					cadenaInsertar=cadenaInsertar+" "+aux;
				}

				if (claveArchivo == Constantes.VECTOR_ANALITICO || claveArchivo == Constantes.VECTOR_ANALITICO_24H ){
					cadenaInsertar+=",'" + arreglo[x][1] + "_" + arreglo[x][2] + "_" + arreglo[x][3] + "'";
					cadenaInsertar+=");";						
				}else {
					cadenaInsertar+=");";
				}

				temporal[rowstemp++]=cadenaInsertar;

				if(x<=5) {
					LOGGER.info("CADENA GENERADA-----["+cadenaInsertar+"]");
				}

				LOGGER.debug(cadenaInsertar);
			}
		}catch(Exception e){
			LOGGER.error("Error en crearInsert ",e);
		}
		return temporal;
	}

	public boolean crearInsert(String[][] arreglo, String tabla, String fecha, String nombreTablaExcel) {
		String temporal[]=null;
		temporal = new String[arreglo.length];
		String insertTableSQL=null;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");		
		boolean resultado =  true;
		String instrumento1="NA";
		String instrumento2="NA";
		String instrumento3="NA";
		String curva1="NA";
		String curva2="NA";
		String curva3="NA";
		try{
			insertTableSQL = "INSERT INTO " + tabla + "(Instrumento, Plazos, Bid , Ask, Hoy, Ayer, Cambio, Fecha_archivo, "
					+ "Curva) VALUES (?,?,?,?,?,?,?,?,?)";
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			if(nombreTablaExcel.equals(Constantes.Tabla_Tasas_Reales_CBIC)){
				for(int x=0;x<arreglo.length;x++){
					preparedStatement.setString(1,arreglo[x][0] != null ? arreglo[x][0].trim() : "NA"); // Instrumento
					preparedStatement.setString(2,arreglo[x][1] != null ? formateaPlazo(arreglo[x][1].trim()) : "0"); // Plazos
					preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal( arreglo[x][2]) : BigDecimal.ZERO); // Bid
					preparedStatement.setBigDecimal(4,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal( arreglo[x][3]) : BigDecimal.ZERO); // Ask
					preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal( arreglo[x][4]): 
						util.isNumericDecimal(arreglo[x][9]) ? new BigDecimal(arreglo[x][9]) : null); // Hoy
					preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal( arreglo[x][5]): 
						util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][10]) : null); // Ayer
					preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal( arreglo[x][6]): 
						util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]) : null); // Cambio ptos
					preparedStatement.setDate(8,new java.sql.Date(formatter.parse(fecha).getTime()));
					preparedStatement.setString(9,nombreTablaExcel); //Curva
					preparedStatement.execute();
				}
			}else{			
				if(nombreTablaExcel.equals("Repo Gub") 
						|| nombreTablaExcel.equals(Constantes.PRLVyAB) || nombreTablaExcel.equals("Repo Ban") ){

					if(nombreTablaExcel.equals("Repo Gub")) {
						curva1 = "Repo G1";
						curva2 = "Repo G2";
						curva3 = "Repo G3";
					}else{
						if(nombreTablaExcel.equals(Constantes.PRLVyAB)) {
							instrumento1 = "B1";
							instrumento2 = "B2";
							instrumento3 = "B3";
						}else{
							if(nombreTablaExcel.equals("Repo Ban")) {
								curva1 = "Repo B1";
								curva2 = "Repo B2";
								curva3 = "Repo B3";
							}
						}

					}
					for(int x=0;x<arreglo.length;x++){
						preparedStatement.setString(1,arreglo[x][0] != null ? arreglo[x][0].trim() : instrumento1); // Instrumento
						preparedStatement.setString(2,arreglo[x][1] != null ? formateaPlazo(arreglo[x][1].trim()) : "0"); // Plazos
						preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal( arreglo[x][2]) : BigDecimal.ZERO); // Bid
						preparedStatement.setBigDecimal(4,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal( arreglo[x][3]) : BigDecimal.ZERO); // Ask
						preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal( arreglo[x][4]): null); // Hoy
						preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal( arreglo[x][5]): null); // Ayer
						preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal( arreglo[x][6]): null); // Cambio ptos
						preparedStatement.setDate(8,new java.sql.Date(formatter.parse(fecha).getTime()));
						if(nombreTablaExcel.equals("Repo Gub") || nombreTablaExcel.equals("Repo Ban"))
							preparedStatement.setString(9,curva1); //Curva
						else
							preparedStatement.setString(9,nombreTablaExcel); //Curva
						preparedStatement.execute();
						preparedStatement.setString(1,arreglo[x][0] != null ? arreglo[x][0].trim() : instrumento2); // Instrumento
						preparedStatement.setString(2,arreglo[x][1] != null ? formateaPlazo(arreglo[x][1].trim()) : "0"); // Plazos
						preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal( arreglo[x][2]) : BigDecimal.ZERO); // Bid
						preparedStatement.setBigDecimal(4,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal( arreglo[x][3]) : BigDecimal.ZERO); // Ask
						preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][9])  ? new BigDecimal(arreglo[x][9]) : null); // Hoy
						preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][10]) ? new BigDecimal(arreglo[x][10]) : null); // Ayer
						preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][11]) ? new BigDecimal(arreglo[x][11]) : null); // Cambio ptos
						preparedStatement.setDate(8,new java.sql.Date(formatter.parse(fecha).getTime()));
						if(nombreTablaExcel.equals("Repo Gub") || nombreTablaExcel.equals("Repo Ban"))
							preparedStatement.setString(9,curva2); //Curva
						else
							preparedStatement.setString(9,nombreTablaExcel); //Curva
						preparedStatement.execute();
						preparedStatement.setString(1,arreglo[x][0] != null ? arreglo[x][0].trim() : instrumento3); // Instrumento
						preparedStatement.setString(2,arreglo[x][1] != null ? formateaPlazo(arreglo[x][1].trim()) : "0"); // Plazos
						preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal( arreglo[x][2]) : BigDecimal.ZERO); // Bid
						preparedStatement.setBigDecimal(4,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal( arreglo[x][3]) : BigDecimal.ZERO); // Ask
						preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][12]) ? new BigDecimal(arreglo[x][12]) : null); // Hoy
						preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][13]) ? new BigDecimal(arreglo[x][13]) : null); // Ayer
						preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][14]) ? new BigDecimal(arreglo[x][14]) : null); // Cambio ptos
						preparedStatement.setDate(8,new java.sql.Date(formatter.parse(fecha).getTime()));
						if(nombreTablaExcel.equals("Repo Gub") || nombreTablaExcel.equals("Repo Ban"))
							preparedStatement.setString(9,curva3); //Curva
						else
							preparedStatement.setString(9,nombreTablaExcel); //Curva
						preparedStatement.execute();
					}
				}else{
					for(int x=0;x<arreglo.length;x++){
						preparedStatement.setString(1,arreglo[x][0] != null ? arreglo[x][0].trim() : "NA"); // Instrumento
						preparedStatement.setString(2,arreglo[x][1] != null ? formateaPlazo(arreglo[x][1].trim()) : "0"); // Plazos
						preparedStatement.setBigDecimal(3,util.isNumericDecimal(arreglo[x][2]) ? new BigDecimal( arreglo[x][2]) : BigDecimal.ZERO); // Bid
						preparedStatement.setBigDecimal(4,util.isNumericDecimal(arreglo[x][3]) ? new BigDecimal( arreglo[x][3]) : BigDecimal.ZERO); // Ask
						preparedStatement.setBigDecimal(5,util.isNumericDecimal(arreglo[x][4]) ? new BigDecimal( arreglo[x][4]): null); // Hoy
						preparedStatement.setBigDecimal(6,util.isNumericDecimal(arreglo[x][5]) ? new BigDecimal( arreglo[x][5]): null); // Ayer
						preparedStatement.setBigDecimal(7,util.isNumericDecimal(arreglo[x][6]) ? new BigDecimal( arreglo[x][6]): null); // Cambio ptos
						preparedStatement.setDate(8,new java.sql.Date(formatter.parse(fecha).getTime()));
						preparedStatement.setString(9,nombreTablaExcel); //Curva
						preparedStatement.execute();
					}
				}
			}
		}catch(Exception e){
			LOGGER.warn("Error en crearInsert ",e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}
		return resultado;
	}	

	public synchronized void procesar_1019(ArchivoVO archivoVO) throws  Exception {

		LOGGER.info( "**** Iniciando lectura de archivo " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo() + " ****");

		this.escribeBulkFile_1019(archivoVO);
		this.ejecutaBulkFile_1019(archivoVO);
		this.CorrigeBulkadoEspaciosVectorAnalitico(archivoVO.getStrFechaArchivo());

	}	

	private void escribeBulkFile_1019(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal()+archivoVO.getNombreArchivo();

		LOGGER.info( "Escribiendo archivo en ruta local " + nombrelocal);
		FileInputStream inputStream = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		String tmp[]=null;

		try {			
			inputStream = new FileInputStream(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			sc = new Scanner(inputStream);
			StringBuilder sbs = null;
			int contador  = 0;

			do{
				contador  ++;
				tmp = sc.nextLine().replaceAll("%", "").split("\t");

				sbs = new StringBuilder();
				sbs.append(tmp[0]).append("\t"); //Fecha
				sbs.append(tmp[1]).append("\t"); // Tv
				sbs.append(tmp[2]!= null ?(tmp[2].length()==2 && tmp[2].contains("NA") ?" ": tmp[2]):" ").append("\t"); // Emisora
				sbs.append(tmp[3]).append("\t"); // Serie
				sbs.append(tmp[4]).append("\t"); // precio limpio
				sbs.append(tmp[5]).append("\t"); // precio sucio
				sbs.append(tmp[6]).append("\t"); // intereses
				sbs.append(tmp[7]).append("\t"); // cupon
				sbs.append(tmp[8]).append("\t"); // sobre tasa
				sbs.append(tmp[9]!= null ?(tmp[9].length()==2 && tmp[9].contains("NA") ?" ": tmp[9].trim()):" ").append("\t"); // nombre
				sbs.append(tmp[10]!= null ?(tmp[10].length()==2 && tmp[10].contains("NA") ?" ": tmp[10].trim()):" ").append("\t"); // sector
				sbs.append(tmp[11].replaceAll("NA", "")).append("\t"); // monto emitido
				sbs.append(tmp[12].replaceAll("NA", "")).append("\t"); // monto circulacio
				sbs.append(tmp[13].replaceAll("NA", "")).append("\t"); // fecha emicion
				sbs.append(tmp[14].replaceAll("NA", "")).append("\t"); // plazo emision
				sbs.append(tmp[15].replaceAll("NA", "")).append("\t"); // fehca vector
				sbs.append(tmp[16].replaceAll("NA", "")).append("\t"); // valor nominal
				sbs.append(tmp[17].replaceAll("NA", " ")).append("\t"); // moneda emision
				sbs.append(tmp[18]!= null ?(tmp[18].length()==2 && tmp[18].contains("NA") ?" ": tmp[18].trim()):" ").append("\t"); // subyasente
				sbs.append(tmp[19].replaceAll("NA", "")).append("\t"); // rend coloca
				sbs.append(tmp[20].replaceAll("NA", " ").replaceAll("-", " ")).append("\t"); // st colocacion
				sbs.append(tmp[21].replaceAll("NA", " ")).append("\t"); // frec cupon
				sbs.append(tmp[22].replaceAll("NA", " ").replaceAll("-", " ")).append("\t"); // tasa cupon
				sbs.append(tmp[23].replaceAll("NA", "0")).append("\t"); // dias trans cupon
				sbs.append(tmp[24].replaceAll("NA", " ")).append("\t"); // regla cupon
				sbs.append(tmp[25]).append("\t"); // cupon emision
				sbs.append(tmp[26]).append("\t"); // cupones por cobrar
				sbs.append(tmp[32]).append("\t"); // yield compra
				sbs.append(tmp[33]!= null ?(tmp[33].length()==1 && tmp[33].contains("-") ?"": tmp[33]):"").append("\t"); // yield venta
				sbs.append(tmp[36]!= null ?(tmp[36].length()==1 && tmp[36].contains("-") ?" ": tmp[36]):" ").append("\t"); // modys
				sbs.append(tmp[37]!= null ?(tmp[37].length()==1 && tmp[37].contains("-") ?" ": tmp[37]):" ").append("\t"); // snp
				sbs.append(tmp[38]!= null ?(tmp[38].length()==2 && tmp[38].contains("NA") ?" ": tmp[38]):" ").append("\t"); // bursatibilidad
				sbs.append(tmp[40]!= null ?(tmp[40].length()==1 && tmp[40].contains("-") ?"0": tmp[40]):"0").append("\t"); // cambio semanal
				sbs.append(tmp[41]!= null ?(tmp[41].length()==1 && tmp[41].contains("-") ?"0": tmp[41]):"0").append("\t"); // cambio semanal
				sbs.append(tmp[44]!= null ?(tmp[44].length()==2 && tmp[44].contains("NA") ?" ": tmp[44]):" ").append("\t"); // suspencion
				sbs.append(tmp[47]!= null ?(tmp[47].length()<3 && (tmp[47].contains("NA")||tmp[47].contains("-")) ?" ": tmp[47]):" ").append("\t"); // duracion
				sbs.append(tmp[48]!= null ?(tmp[48].length()==1 && tmp[48].contains("-") ?"": tmp[48]):"").append("\t"); // duracion monet
				sbs.append(tmp[49]!= null ?(tmp[49].length()<3 && (tmp[49].contains("NA")||tmp[49].contains("-")) ?" ": tmp[49]):" ").append("\t"); // convexidad
				sbs.append(tmp[52]!= null ?(tmp[52].length()==2 && tmp[52].contains("NA") ?"": tmp[52]):"").append("\t"); // valor nominal
				sbs.append(tmp[53]!= null ?(tmp[53].length()==1 && tmp[53].contains("-") ?" ": tmp[53]):" ").append("\t"); // fitch
				sbs.append(tmp[57]!= null ?(tmp[57].length()==1 && tmp[57].contains("-") ?"": tmp[57]):"").append("\t"); // duracion maculay
				sbs.append(tmp[58]!= null ?(tmp[58].length()<3 && (tmp[58].contains("NA")||tmp[58].contains("-")) ?" ": tmp[58]):" ").append("\t"); // tasa rendimiento
				sbs.append(tmp[59]!= null ?(tmp[59].length()==1 && tmp[59].contains("-") ?" ": tmp[59]):" ").append("\t"); // hr
				sbs.append(tmp[60]!= null ?(tmp[60].length()==2 && tmp[60].contains("NA") ?"0": tmp[60]):"0").append("\t"); // criterio basilea
				sbs.append(tmp[61]!= null ?(tmp[61].length()==2 && tmp[61].contains("NA") ?" ": tmp[61]):" ").append("\t"); // facil realizacion
				sbs.append(tmp[1] +"_"+ tmp[2]+"_" + tmp[3]).append("\t\n");  // instrumento
				outputStream.write(sbs.toString().getBytes());
				LOGGER.debug("contador:  " + contador + "-->" + sbs.toString());
			}while (sc.hasNextLine()) ;

		}catch(Exception e){
			LOGGER.error("Error al escribir archivo : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				outputStream.close();
				inputStream.close();
				LOGGER.info( "Terminio de escribir el archivo en " + nombrelocal);
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (sc != null) {
				sc.close();
			}
		}
		return;
	}

	public void ejecutaBulkFile_1019(ArchivoVO archivoVO) throws IOException, SQLServerException{

		LOGGER.info("Guardando datos en BD");

		String nombrelocal = archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo();

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal +"bulk");

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);

		fileRecord.addColumnMetadata(1, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(2, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(3, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(4, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(5, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(6, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(7, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(8, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(9, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(10, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(11, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(12, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(13, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(14, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(15, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(16, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(17, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(18, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(19, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(20, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(21, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(22, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(23, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(24, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(25, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(26, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(27, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(28, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(29, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(30, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(31, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(32, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(33, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(34, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(35, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(36, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(37, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(38, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(39, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(40, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(41, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(42, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(43, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(44, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(45, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(46, null, java.sql.Types.NVARCHAR, 255, 0);


		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(5000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("VectorAnaliticoMD" );
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();

		inputStream.close();

		File archivoLocal = new File(nombrelocal +"bulk");
		if (archivoLocal.exists()) {
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
				LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}

	}



	public synchronized void procesar_1020(ArchivoVO archivoVO) throws  Exception {

		LOGGER.info( "**** Iniciando lectura de archivo " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo() + " ****");

		this.escribeBulkFile_1020(archivoVO);
		this.ejecutaBulkFile_1020(archivoVO);
		this.CorrigeBulkadoEspaciosVectorAnalitico24H(archivoVO.getStrFechaArchivo());

	}	

	private void escribeBulkFile_1020(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal()+archivoVO.getNombreArchivo();

		LOGGER.info( "Escribiendo archivo en ruta local " + nombrelocal);
		FileInputStream inputStream = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		String tmp[]=null;

		try {			
			inputStream = new FileInputStream(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			sc = new Scanner(inputStream);
			StringBuilder sbs = null;

			do{
				tmp = sc.nextLine().replaceAll("%", "").split("\t");

				sbs = new StringBuilder();
				sbs.append(tmp[0]).append("\t"); //Fecha
				sbs.append(tmp[1]).append("\t"); // Tv
				sbs.append(tmp[2]!= null ?(tmp[2].length()==2 && tmp[2].contains("NA") ?" ": tmp[2]):" ").append("\t"); // Emisora
				sbs.append(tmp[3]).append("\t"); // Serie
				sbs.append(tmp[4]).append("\t"); // precio limpio
				sbs.append(tmp[5]).append("\t"); // precio sucio
				sbs.append(tmp[6]).append("\t"); // intereses
				sbs.append(tmp[7]).append("\t"); // cupon
				sbs.append(tmp[8]).append("\t"); // sobre tasa
				sbs.append(tmp[9]!= null ?(tmp[9].length()==2 && tmp[9].contains("NA") ?" ": tmp[9].trim()):" ").append("\t"); // nombre
				sbs.append(tmp[10]!= null ?(tmp[10].length()==2 && tmp[10].contains("NA") ?" ": tmp[10].trim()):" ").append("\t"); // sector
				sbs.append(tmp[11].replaceAll("NA", "")).append("\t"); // monto emitido
				sbs.append(tmp[12].replaceAll("NA", "")).append("\t"); // monto circulacio
				sbs.append(tmp[13].replaceAll("NA", "")).append("\t"); // fecha emicion
				sbs.append(tmp[14].replaceAll("NA", "")).append("\t"); // plazo emision
				sbs.append(tmp[15].replaceAll("NA", "")).append("\t"); // fehca vector
				sbs.append(tmp[16].replaceAll("NA", "")).append("\t"); // valor nominal
				sbs.append(tmp[17].replaceAll("NA", " ")).append("\t"); // moneda emision
				sbs.append(tmp[18]!= null ?(tmp[18].length()==2 && tmp[18].contains("NA") ?" ": tmp[18].trim()):" "  ).append("\t"); // subyasente
				sbs.append(tmp[19].replaceAll("NA", "")).append("\t"); // rend coloca
				sbs.append(tmp[20].replaceAll("NA", " ").replaceAll("-", " ")).append("\t"); // st colocacion
				sbs.append(tmp[21].replaceAll("NA", " ")).append("\t"); // frec cupon
				sbs.append(tmp[22].replaceAll("NA", " ").replaceAll("-", " ")).append("\t"); // tasa cupon
				sbs.append(tmp[23].replaceAll("NA", "0")).append("\t"); // dias trans cupon
				sbs.append(tmp[24].replaceAll("NA", " ")).append("\t"); // regla cupon
				sbs.append(tmp[25]).append("\t"); // cupon emision
				sbs.append(tmp[26]).append("\t"); // cupones por cobrar
				sbs.append(tmp[32]).append("\t"); // yield compra
				sbs.append(tmp[33]!= null ?(tmp[33].length()==1 && tmp[33].contains("-") ?"": tmp[33]):"").append("\t"); // yield venta
				sbs.append(tmp[36]!= null ?(tmp[36].length()==1 && tmp[36].contains("-") ?" ": tmp[36]):" ").append("\t"); // modys
				sbs.append(tmp[37]!= null ?(tmp[37].length()==1 && tmp[37].contains("-") ?" ": tmp[37]):" ").append("\t"); // snp
				sbs.append(tmp[38]!= null ?(tmp[38].length()==2 && tmp[38].contains("NA") ?" ": tmp[38]):" ").append("\t"); // bursatibilidad
				sbs.append(tmp[40]!= null ?(tmp[40].length()==1 && tmp[40].contains("-") ?"0": tmp[40]):"0").append("\t"); // cambio diario
				sbs.append(tmp[41]!= null ?(tmp[41].length()==1 && tmp[41].contains("-") ?"0": tmp[41]):"0").append("\t"); // cambio semanal
				sbs.append(tmp[44]!= null ?(tmp[44].length()==2 && tmp[44].contains("NA") ?" ": tmp[44]):" ").append("\t"); // suspencion
				sbs.append(tmp[47]!= null ?(tmp[47].length()<3 && (tmp[47].contains("NA")||tmp[47].contains("-")) ?"": tmp[47]):"").append("\t"); // duracion
				sbs.append(tmp[48]!= null ?(tmp[48].length()==1 && tmp[48].contains("-") ?"": tmp[48]):"").append("\t"); // duracion monet
				sbs.append(tmp[49]!= null ?(tmp[49].length()<3 && (tmp[49].contains("NA")||tmp[49].contains("-")) ?"": tmp[49]):"").append("\t"); // convexidad
				sbs.append(tmp[52]!= null ?(tmp[52].length()==2 && tmp[52].contains("NA") ?"": tmp[52]):"").append("\t"); // valor nominal
				sbs.append(tmp[53]!= null ?(tmp[53].length()==1 && tmp[53].contains("-") ?" ": tmp[53]):" ").append("\t"); // fitch
				sbs.append(tmp[57]!= null ?(tmp[57].length()==1 && tmp[57].contains("-") ?"": tmp[57]):"").append("\t"); // duracion maculay
				sbs.append(tmp[58]!= null ?(tmp[58].length()<3 && (tmp[58].contains("NA")||tmp[58].contains("-")) ?" ": tmp[58]):" ").append("\t"); // tasa rendimiento
				sbs.append(tmp[59]!= null ?(tmp[59].length()==1 && tmp[59].contains("-") ?" ": tmp[59]):" ").append("\t"); // hr
				sbs.append(tmp[60]!= null ?(tmp[60].length()==2 && tmp[60].contains("NA") ?"0": tmp[60]):"0").append("\t"); // criterio basilea
				sbs.append(tmp[61]!= null ?(tmp[61].length()==2 && tmp[61].contains("NA") ?" ": tmp[61]):" ").append("\t"); // facil realizacion
				sbs.append(tmp[1] +"_"+ tmp[2]+"_" + tmp[3]).append("\t\n");  // instrumento
				outputStream.write(sbs.toString().getBytes());

			}while (sc.hasNextLine()) ;

		}catch(Exception e){
			LOGGER.error("Error al escribir archivo : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				outputStream.close();
				inputStream.close();
				LOGGER.info( "Terminio de escribir el archivo en " + nombrelocal);
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (sc != null) {
				sc.close();
			}
		}
		return;
	}

	public void ejecutaBulkFile_1020(ArchivoVO archivoVO) throws IOException, SQLServerException{

		LOGGER.info("Guardando datos en BD");

		String nombrelocal = archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo();

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal +"bulk");

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);

		fileRecord.addColumnMetadata(1, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(2, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(3, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(4, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(5, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(6, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(7, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(8, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(9, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(10, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(11, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(12, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(13, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(14, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(15, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(16, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(17, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(18, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(19, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(20, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(21, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(22, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(23, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(24, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(25, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(26, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(27, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(28, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(29, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(30, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(31, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(32, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(33, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(34, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(35, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(36, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(37, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(38, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(39, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(40, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(41, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(42, null, java.sql.Types.DOUBLE, 38, 6);
		fileRecord.addColumnMetadata(43, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(44, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(45, null, java.sql.Types.INTEGER, 0, 0);
		fileRecord.addColumnMetadata(46, null, java.sql.Types.NVARCHAR, 255, 0);


		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(5000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("VectorAnalitico24H" );
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();

		inputStream.close();

		File archivoLocal = new File(nombrelocal +"bulk");
		if (archivoLocal.exists()) {
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
				LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}
	}

	private void escribeBulkFile_1021(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal()+archivoVO.getNombreArchivo();

		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Escribiendo archivo en ruta local " + nombrelocal);
		CsvReader archivoCSV = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;

		try {		
			archivoCSV = new CsvReader(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			StringBuilder sbs = null;

			boolean header = true;
			while (archivoCSV.readRecord()) {
				if(!header) {
					sbs = new StringBuilder();

					sbs.append(archivoCSV.get(0)).append("\t"); //Tipo_registro
					sbs.append(archivoCSV.get(1)).append("\t"); //Tipo_mercado
					sbs.append(archivoCSV.get(2)).append("\t"); //Fecha_archivo
					sbs.append(archivoCSV.get(3)).append("\t"); //Tv
					sbs.append(archivoCSV.get(4)).append("\t"); //Emisora
					sbs.append(archivoCSV.get(5)).append("\t"); //Serie
					sbs.append(archivoCSV.get(6)).append("\t"); //Precio_sucio
					sbs.append(archivoCSV.get(7)).append("\t"); //Precio_limpio
					sbs.append(archivoCSV.get(8)).append("\t"); //Intereses
					sbs.append(archivoCSV.get(9)).append("\t"); //Clave_proveedor
					sbs.append(archivoCSV.get(10)).append("\t"); //Tipo_envio
					sbs.append(archivoCSV.get(11)).append("\t"); //Dias_por_vencer
					sbs.append(archivoCSV.get(12)).append("\t"); //Tasa_descuento
					sbs.append(archivoCSV.get(13)).append("\t"); //Isin
					sbs.append(archivoCSV.get(14)).append("\t"); //Consecutivo
					sbs.append(archivoCSV.get(15)).append("\t"); //Precio_spot
					sbs.append(archivoCSV.get(16)).append("\t"); //Tasa_libre_riesgo
					sbs.append(archivoCSV.get(17)).append("\t"); //Delta
					sbs.append(archivoCSV.get(18)).append("\t"); //Tipo_cambio
					sbs.append(archivoCSV.get(19)).append("\t"); //Previo_swap_larga
					sbs.append(archivoCSV.get(20)).append("\t"); //Precio_swap_corta
					sbs.append(archivoCSV.get(3) +"_"+ archivoCSV.get(4) +"_" + archivoCSV.get(5) +"_" + archivoCSV.get(14)).append("\t\n");   //Instrumento
					outputStream.write(sbs.toString().getBytes());

				}else {	
					header = false ;
				}
			}


		}catch(Exception e){
			LOGGER.error("Error al escribir archivo : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				outputStream.close();
				archivoCSV.close();
				LOGGER.info( "Terminio de escribir el archivo en " + nombrelocal);
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (sc != null) {
				sc.close();
			}
		}
		return;
	}

	public void ejecutaBulkFile_1021(ArchivoVO archivoVO) throws IOException, SQLServerException{

		LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() + " entra a guardar en BD ");

		String nombrelocal = archivoVO.getRutaLocal() + archivoVO.getNombreArchivo();

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal +"bulk");

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);

		fileRecord.addColumnMetadata(1,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(2,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(3,null, java.sql.Types.DATE,100,0);
		fileRecord.addColumnMetadata(4,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(5,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(6,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(7,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(8,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(9,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(10,null, java.sql.Types.INTEGER,0,0);
		fileRecord.addColumnMetadata(11,null, java.sql.Types.INTEGER,0,0);
		fileRecord.addColumnMetadata(12,null, java.sql.Types.INTEGER,0,0);
		fileRecord.addColumnMetadata(13,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(14,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(15,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(16,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(17,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(18,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(19,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(20,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(21,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(22,null, java.sql.Types.NVARCHAR,255,0);

		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(5000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("VectorDerivados");
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();

		inputStream.close();

		File archivoLocal = new File(nombrelocal +"bulk");
		if (archivoLocal.exists()) {
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
				LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}
	}

	private List<String> obtenListaDatosPorCurvas1016XLSX(XSSFSheet sheet,EnumTablaCurvasResumenMercado enumTablaCurvasResumenMercado,ConciliacionRenglon t, ArchivoVO archivoVO) throws BusinessException {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		List<String> listaRetorno =  new ArrayList <>(); 

		String StrFecha =  formatter.format(archivoVO.getDateFechaArchivo());
		int numerofilaTabla  =  t.getNumeroRenglon()+enumTablaCurvasResumenMercado.getSaltosEncabezado()+1 ;
		int columnaInicial =  t.getNumeroColumna();
		String curva =  enumTablaCurvasResumenMercado.getCurva(); 
		StringBuilder sbs = null;

		try {
			// bucle de los datos de la tabla
			int contador  = 0; 
			for  (contador =numerofilaTabla; contador < sheet.getPhysicalNumberOfRows();contador ++  ) {
				XSSFRow row =  sheet.getRow(contador);
				//validar que la columna n este vacia
				LOGGER.info("--->" + row.getCell(columnaInicial));
				if (row.getCell(columnaInicial) == null ||row.getCell(columnaInicial).toString().equalsIgnoreCase(""))
					break; 
				//busca configuracion para la lista de stringBuilder
				switch (curva) {

				case "Cetes":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null? row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;

				case "Mbonos":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;

				case "Repo Gub":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo G1").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+5)!= null? row.getCell(columnaInicial+5).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+6)!= null? row.getCell(columnaInicial+6).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo G2").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}



					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+7)!= null? row.getCell(columnaInicial+7).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+8)!= null? row.getCell(columnaInicial+8).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+9)!= null? row.getCell(columnaInicial+9).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo G3").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					break;

				case "Repo Ban":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo B1").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+5)!= null? row.getCell(columnaInicial+5).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+6)!= null? row.getCell(columnaInicial+6).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo B2").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+7)!= null? row.getCell(columnaInicial+7).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+8)!= null? row.getCell(columnaInicial+8).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+9)!= null? row.getCell(columnaInicial+9).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append("Repo B3").append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;

				case "PRLV y AB":
					try {
						sbs = new StringBuilder();
						sbs.append("B1").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					try {
						sbs = new StringBuilder();
						sbs.append("B2").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+5)!= null? row.getCell(columnaInicial+5).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+6)!= null? row.getCell(columnaInicial+6).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}


					try {
						sbs = new StringBuilder();
						sbs.append("B3").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+7)!= null? row.getCell(columnaInicial+7).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+8)!= null? row.getCell(columnaInicial+8).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+9)!= null? row.getCell(columnaInicial+9).toString(): "").append("\t");//Cambio

						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;

				case "Tipo de Cambio":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;

				case "TIIE Banxico":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Puntos Forward":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Irs TIIE":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Basis Swap":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "UDI-Libor":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Cetes Directo":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0").append("\t");//Bid
						sbs.append("0").append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Udibonos":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "CBIC":
					try {
						LOGGER.info(row.getCell(columnaInicial).toString());
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask

						sbs.append(row.getCell(columnaInicial+2)!= null && row.getCell(columnaInicial+2).toString().length()>0? row.getCell(columnaInicial+2).toString(): row.getCell(columnaInicial+5).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null && row.getCell(columnaInicial+3).toString().length()>0? row.getCell(columnaInicial+3).toString(): row.getCell(columnaInicial+6).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null && row.getCell(columnaInicial+4).toString().length()>0? row.getCell(columnaInicial+4).toString(): row.getCell(columnaInicial+7).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;	

				case "PIC":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Irs Libor 1Y":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Irs Libor 6m":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}

					break;								

				case "Irs Libor 3m":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}
					break;							

				case "BBA Libor":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial)!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
						sbs.append("0" ).append("\t");//Bid
						sbs.append("0" ).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}
					break;							

				case "UMS":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append("0").append("\t");//Plazos
						sbs.append("0").append("\t");//Bid
						sbs.append("0").append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+1)!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+2)!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+3)!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());
					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}
					break;								

				case "UDI-TIIE":
					try {
						sbs = new StringBuilder();
						sbs.append("NA").append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
						sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());

					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}
					break;							

				case "Flotantes":
					try {
						sbs = new StringBuilder();
						sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
						sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
						sbs.append("0").append("\t");//Bid
						sbs.append("0").append("\t");//Ask
						sbs.append(row.getCell(columnaInicial+2)!= null ?  Double.parseDouble(row.getCell(columnaInicial+4).toString())== 0D? row.getCell(columnaInicial+2).toString():row.getCell(columnaInicial+3).toString() : "0").append("\t");//Hoy
						sbs.append(row.getCell(columnaInicial+3)!= null ? Double.parseDouble(row.getCell(columnaInicial+4).toString())== 0D? row.getCell(columnaInicial+3).toString():row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
						sbs.append(row.getCell(columnaInicial+4)!= null ? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
						sbs.append(StrFecha).append("\t");//Fecha_archivo
						sbs.append(curva).append("\t\n");//Curva
						listaRetorno.add(sbs.toString());

					}catch (Exception e) {
						e.getStackTrace();
						LOGGER.error(e.toString());
					}
					break;						
				}
			}
		}catch(Exception e){
			e.getStackTrace();
			LOGGER.error(e.toString());
			throw new BusinessException (null,400, "error al generar el bulkado");
		}

		return listaRetorno;
	}

	private List<String> obtenListaDatosPorCurvas1018(Sheet sheet,EnumTablaCurvasTasasPrevias enumTablaCurvasTasasPrevias,ConciliacionRenglon t, ArchivoVO archivoVO) throws BusinessException {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		List<String> listaRetorno =  new ArrayList <>(); 

		String StrFecha =  formatter.format(archivoVO.getDateFechaArchivo());
		int numerofilaTabla  =  t.getNumeroRenglon()+enumTablaCurvasTasasPrevias.getSaltosEncabezado()+1 ;
		int columnaInicial =  t.getNumeroColumna();
		String curva =  enumTablaCurvasTasasPrevias.getCurva(); 
		StringBuilder sbs = null;

		try {
			// bucle de los datos de la tabla
			int contador  = 0; 
			for  (contador =numerofilaTabla; contador < sheet.getPhysicalNumberOfRows();contador ++  ) {
				Row row =  sheet.getRow(contador);
				//validar que la columna n este vacia
				if (row.getCell(columnaInicial).toString().equalsIgnoreCase(""))
					break; 
				//busca configuracion para la lista de stringBuilder
				switch (curva) {

				case "Cetes":

					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null? row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Mbonos":

					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Repo Gub":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo G1").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());

					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+5).toString()!= null? row.getCell(columnaInicial+5).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+6).toString()!= null? row.getCell(columnaInicial+6).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo G2").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());

					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+7).toString()!= null? row.getCell(columnaInicial+7).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+8).toString()!= null? row.getCell(columnaInicial+8).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+9).toString()!= null? row.getCell(columnaInicial+9).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo G3").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Repo Ban":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo B1").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());

					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+5).toString()!= null? row.getCell(columnaInicial+5).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+6).toString()!= null? row.getCell(columnaInicial+6).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo B2").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());

					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+7).toString()!= null? row.getCell(columnaInicial+7).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+8).toString()!= null? row.getCell(columnaInicial+8).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+9).toString()!= null? row.getCell(columnaInicial+9).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append("Repo B3").append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "PRLV y AB":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Bondes D":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Irs TIIE":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "Basis Swap":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;	

				case "Udibonos":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;	

				case "CBIC":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid

					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null && row.getCell(columnaInicial+2).toString().length()>0? row.getCell(columnaInicial+2).toString(): row.getCell(columnaInicial+5).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null && row.getCell(columnaInicial+3).toString().length()>0? row.getCell(columnaInicial+3).toString(): row.getCell(columnaInicial+6).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null && row.getCell(columnaInicial+4).toString().length()>0? row.getCell(columnaInicial+4).toString(): row.getCell(columnaInicial+7).toString()).append("\t");//Cambio



					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;	

				case "PIC":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;	

				case "Puntos Forward":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;		

				case "Irs Libor 1Y":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "Irs Libor 6m":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "Irs Libor 3m":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;		






				case "Tipo de Cambio":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;

				case "TIIE Banxico":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								






				case "UDI-Libor":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "Cetes Directo":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0").append("\t");//Bid
					sbs.append("0").append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								









				case "BBA Libor":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()!= null ?row.getCell(columnaInicial).toString(): "0").append("\t");//Plazos
					sbs.append("0" ).append("\t");//Bid
					sbs.append("0" ).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "UMS":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append("0").append("\t");//Plazos
					sbs.append("0").append("\t");//Bid
					sbs.append("0").append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+1).toString()!= null? row.getCell(columnaInicial+1).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "UDI-TIIE":
					sbs = new StringBuilder();
					sbs.append("NA").append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Plazos
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Bid
					sbs.append(row.getCell(columnaInicial+2).toString()).append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+3).toString()).append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+4).toString()).append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+5).toString()).append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								

				case "Flotantes":
					sbs = new StringBuilder();
					sbs.append(row.getCell(columnaInicial).toString()).append("\t");//Instrumento
					sbs.append(row.getCell(columnaInicial+1).toString()).append("\t");//Plazos
					sbs.append("0").append("\t");//Bid
					sbs.append("0").append("\t");//Ask
					sbs.append(row.getCell(columnaInicial+2).toString()!= null? row.getCell(columnaInicial+2).toString(): "0").append("\t");//Hoy
					sbs.append(row.getCell(columnaInicial+3).toString()!= null? row.getCell(columnaInicial+3).toString(): "0").append("\t");//Ayer
					sbs.append(row.getCell(columnaInicial+4).toString()!= null? row.getCell(columnaInicial+4).toString(): "0").append("\t");//Cambio
					sbs.append(StrFecha).append("\t");//Fecha_archivo
					sbs.append(curva).append("\t\n");//Curva
					listaRetorno.add(sbs.toString());
					break;								
				}
			}
		}catch(Exception e){
			e.getStackTrace();
			LOGGER.error(e.toString());
			throw new BusinessException (null,400, "error al generar el bulkado");
		}

		return listaRetorno;
	}

	public void ejecutaBulkFile_1016(ArchivoVO archivoVO) throws IOException, SQLServerException{

		LOGGER.info(" idArchivo "+ archivoVO.getClaveArchivo() + " Guardando datos en BD");

		String nombrelocal = "";
		StringBuilder sb = new StringBuilder();
		sb.append(archivoVO.getRutaLocal());
		sb.append(archivoVO.getNombreArchivo());
		nombrelocal = sb.toString();

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal +"bulk");
		try {

			// Pass in input stream and set column information
			SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);

			fileRecord.addColumnMetadata(1,null, java.sql.Types.NVARCHAR,255,0);//Instrumento
			fileRecord.addColumnMetadata(2,null, java.sql.Types.NVARCHAR,255,0);//Plazos
			fileRecord.addColumnMetadata(3,null, java.sql.Types.DOUBLE,38,6);//Bid
			fileRecord.addColumnMetadata(4,null, java.sql.Types.DOUBLE,38,6);//Ask
			fileRecord.addColumnMetadata(5,null, java.sql.Types.DOUBLE,38,6);//Hoy
			fileRecord.addColumnMetadata(6,null, java.sql.Types.DOUBLE,38,6);//Ayer
			fileRecord.addColumnMetadata(7,null, java.sql.Types.DOUBLE,38,6);//Cambio
			fileRecord.addColumnMetadata(8,null, java.sql.Types.DATE,100,0);//Fecha_archivo
			fileRecord.addColumnMetadata(9,null, java.sql.Types.NVARCHAR,255,0);//Curva

			SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
			copyOptions.setBatchSize(5000);
			copyOptions.setBulkCopyTimeout(0);

			SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
			bulkCopy.setBulkCopyOptions(copyOptions);
			bulkCopy.setDestinationTableName("ResumenMercado" );
			bulkCopy.writeToServer(fileRecord);
			bulkCopy.close();


		}catch(SQLServerException e){
			LOGGER.error("Error Guardando datos en BD- " + e);
			LOGGER.error(e.getMessage());
			e.getStackTrace();
		} 
		inputStream.close();
		LOGGER.info ("termino insersion borra archivo bulkado:" + nombrelocal);
		File archivoLocal = new File(nombrelocal +"bulk");
		if (archivoLocal.exists()) {
			LOGGER.info("eliminar archivo bulk 1016: " + archivoLocal);
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
				LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}

	}

	private void escribeBulkFile_1018(ArchivoVO archivoVO) throws BusinessException {
		HSSFWorkbook wb=  null;
		FileOutputStream outputStream = null;
		List<String> registrosTabla  = null; 
		LOGGER.info(" hora Inico Temporal " + new Date());
		try {
			wb = new HSSFWorkbook(new FileInputStream(new File(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo())));
			if (wb != null) {
				Sheet sheet = wb.getSheetAt(0);
				outputStream = new FileOutputStream(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo() +"bulk"); 
				for (EnumTablaCurvasTasasPrevias enumTablaCurvasTasasPrevias : EnumTablaCurvasTasasPrevias.values()) {
					ConciliacionRenglon t = this.findRenglon(sheet, enumTablaCurvasTasasPrevias.getTabla());
					if(t != null) {
						LOGGER.info(enumTablaCurvasTasasPrevias.getTabla() + " --- "+ t.toString());
						registrosTabla = this.obtenListaDatosPorCurvas1018(sheet, enumTablaCurvasTasasPrevias, t,  archivoVO);
						for(String registro:registrosTabla) {
							outputStream.write(registro.getBytes());
						}
					}else
						LOGGER.info(enumTablaCurvasTasasPrevias.getTabla() + "--- no se encontro en el archivo.");
				}
			}
		}catch(Exception e) {
			e.getStackTrace();
		}finally {
			if (outputStream!= null)
				try {
					outputStream.close();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			if(wb !=null)
				try {
					wb.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			LOGGER.info(" hora fin Temporal " + new Date());
		}

	}

	public void ejecutaBulkFile_1018(ArchivoVO archivoVO) throws IOException, SQLServerException{

		LOGGER.info("Guardando datos en BD");

		String nombrelocal = "";
		StringBuilder sb = new StringBuilder();
		sb.append(archivoVO.getRutaLocal()).append("/");
		sb.append(archivoVO.getNombreArchivo());
		nombrelocal = sb.toString();

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal +"bulk");

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);

		fileRecord.addColumnMetadata(1,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(2,null, java.sql.Types.NVARCHAR,255,0);
		fileRecord.addColumnMetadata(3,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(4,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(5,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(6,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(7,null, java.sql.Types.DOUBLE,38,6);
		fileRecord.addColumnMetadata(8,null, java.sql.Types.DATE,100,0);
		fileRecord.addColumnMetadata(9,null, java.sql.Types.NVARCHAR,255,0);

		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(1000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("TasasPrevias" );
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();

		inputStream.close();

		File archivoLocal = new File(nombrelocal +"bulk");
		if (archivoLocal.exists()) {
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
				LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}
	}


	//TODO IETORK01
	public synchronized void procesar(ArchivoVO archivoVO, int LineaDeInicio, String TxtBursatilidadABuscar, ArchivoService archivoService) throws  Exception {
		tablasExcel=false; 

		String tabla="",extension;
		int columnas=0;
		String[][] arreglo = null;

		boolean resultadoInserts=false;
		boolean resultadoTot = true;
		Boolean vectorPIP = false;
		Boolean resultadoInsertPip = null;
		tabla= archivoVO.getNombreTabla();
		columnas= archivoVO.getColumnasNum();
		extension= archivoVO.getExtension();
		nombre = archivoVO.getRutaLocal() + archivoVO.getNombreArchivo();

		LOGGER.info( "**** Iniciando lectura de archivo " + nombre + " ****");
		//Condiciones por tipo de archivo
		if(extension.equalsIgnoreCase("xls")){
			/**
			 * XLS
			 */
			tablasExcel=true;
			List<String> listaTablas = new ArrayList<String>();
			List<String> listaColumnasTabla = new ArrayList<String>();

			if(nombre.contains("VectorAnalitico") ){

				vectorPIP = true;
				String[][] datosXLS = null;

				datosXLS = archivoService.lecturaXLS_CeldasVectores(nombre,2,archivoVO.getColumnasNum(),0);

				if(datosXLS != null)
					resultadoInsertPip = realizarInserts(datosXLS, archivoVO.getClaveArchivo(), archivoVO.getNombreTabla(), archivoVO.getColumnasNum(), archivoVO.getArchivoPadre().replace(util.getAAAAMMDD(), archivoVO.getStrFechaArchivo()),
							0, archivoVO.getStrFechaArchivo(), "", "", TxtBursatilidadABuscar);
				if(!resultadoInsertPip)
					resultadoTot = false;
			}

			if(nombre.contains("Tasas_Previas") || nombre.contains("TasasPrevias")){

				//Datos Excel
				//int RowInicio, int totalColumnas, int ColumnaInicio,String nombre
				listaTablas.add("1,4,2,CETE's,Cetes");
				listaTablas.add("1,5,2,Bonos de Tasa Fija (BONOS M),Mbonos");
				listaTablas.add("1,10,2,"+Constantes.Reportos_Gubernamentales+",Repo Gub"); //Contiene 3 secciones
				listaTablas.add("1,10,1,"+Constantes.PRLVyAB + ",PRLV y AB");			//Contiene 3 secciones
				listaTablas.add("1,10,1,"+Constantes.ReportosBancarios+",Repo Ban");		//Contiene 3 secciones
				listaTablas.add("1,4,1,Bondes D,Bondes D");
				listaTablas.add("1,6,1,IRS TIIE,Irs TIIE");
				listaTablas.add("1,6,1,Basis Swap,Basis Swap");
				listaTablas.add("1,4,1,BBA Libor,BBA Libor");
				listaTablas.add("12,5,2,Tasas Reales (UDIBONO's),Udibonos");
				listaTablas.add("12,8,2," + Constantes.Tasas_Reales_CBIC+",CBIC");	//Contiene 3 secciones ?
				listaTablas.add("12,5,2,Tasas Reales (PIC's),PIC");
				listaTablas.add("12,6,1,Puntos Forward,Puntos Forward");
				String rowIn="12";
				listaTablas.add(rowIn+",4,1,IRS Libor 1Y USD,Irs Libor 1Y");
				listaTablas.add(rowIn+",4,1,IRS Libor 3m USD,Irs Libor 3m");
				listaTablas.add(rowIn+",4,1,IRS Libor 6m USD,Irs Libor 6m");

				//Datos de columnas en tablas
				//Numero de columna(En sql), si la consulta regresa 3 campos se tiene que ir en que campos se va a insertar
				listaColumnasTabla.add("2,5,6,7");		//CETE's
				listaColumnasTabla.add("1,2,5,6,7");	//Bonos de Tasa Fija (BONOS M)
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//Reportos Gubernamentales
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//PRLV's y AB's
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//Reportos Bancarios
				listaColumnasTabla.add("2,6,5,7");		//Bondes D
				listaColumnasTabla.add("2,3,4,5,6,7");	//IRS TIIE
				listaColumnasTabla.add("2,3,4,5,6,7");	//Basis Swap
				listaColumnasTabla.add("2,5,6,7");		//BBA Libor
				listaColumnasTabla.add("1,2,5,6,7");	//Tasas Reales (UDIBONO's)
				listaColumnasTabla.add("1,2,5,6,7,10,11,12");	//Tasas Reales (CBIC's)
				listaColumnasTabla.add("1,2,5,6,7");	//Tasas Reales (PIC's)
				listaColumnasTabla.add("2,3,4,5,6,7");	//Puntos Forward
				listaColumnasTabla.add("1,5,6,7");//IRS Libor 1Y USD
				listaColumnasTabla.add("1,5,6,7");//IRS Libor 3m USD
				listaColumnasTabla.add("1,5,6,7");//IRS Libor 6m USD

			}
			if(nombre.contains("ResumenMercado") || nombre.contains("Resumen_de_Mercado")){
				//					archivoVO = null;

				/**
				 * Realizar este proceso
				 *
				 *	Datos de las celdas en el Excel
				 *	ColumnaInicio, TotalColumnas,ColumnasABrincar,nombreABusca
				 *
				 * 
				 **/
				listaTablas.add("1,4,2,CETE's,Cetes");
				listaTablas.add("1,5,2,Bonos de Tasa Fija (BONOS M),Mbonos");
				listaTablas.add("1,10,2,Reportos Gubernamentales,Repo Gub");
				listaTablas.add("1,10,1,PRLV's y AB's,PRLV y AB");
				listaTablas.add("1,10,1,Reportos Bancarios,Repo Ban");
				listaTablas.add("1,6,2,Tipos de Cambio,Tipo de Cambio");
				listaTablas.add("1,4,1,TIIE Banxico,TIIE Banxico");
				listaTablas.add("1,6,1,Puntos Forward,Puntos Forward");
				listaTablas.add("1,6,1,IRS TIIE,Irs TIIE");
				listaTablas.add("1,6,1,Basis Swap,Basis Swap");
				listaTablas.add("1,6,1,UDI-Libor,UDI-Libor");
				listaTablas.add("1,5,1,Directo_Cetes,Cetes Directo");
				listaTablas.add("12,5,2,Tasas Reales (UDIBONO's),Udibonos");
				listaTablas.add("12,8,2,Tasas Reales (CBIC's),CBIC");
				listaTablas.add("12,5,2,Tasas Reales (PIC's),PIC");
				listaTablas.add("12,4,2,IRS Libor 1Y USD,Irs Libor 1Y");
				listaTablas.add("12,4,1,IRS Libor 6m USD,Irs Libor 6m");
				listaTablas.add("12,4,1,IRS Libor 3m USD,Irs Libor 3m");
				listaTablas.add("12,4,1,BBA Libor,BBA Libor");
				listaTablas.add("12,4,1,Bonos Globales,UMS");
				listaTablas.add("12,6,1,UDI-TIIE,UDI-TIIE");
				listaTablas.add("12,5,1,Niveles Flotantes,Flotantes");

				/**
				 * Datos de columnas en tablas
				 * N�mero de columna(En sql), si la consulta regresa 3 campos se tiene que ir en que campos se va a insertar
				 * */
				listaColumnasTabla.add("2,5,6,7");		                //CETE's
				listaColumnasTabla.add("1,2,5,6,7");	                //Bonos de Tasa Fija (BONOS M)					
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//Reportos Gubernamentales
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//PRLV's y AB's
				listaColumnasTabla.add("2,5,6,7,10,11,12,13,14,15");	//Reportos Bancarios
				listaColumnasTabla.add("1,3,4,5,6,7"); 	//Tipos de Cambio
				listaColumnasTabla.add("1,5,6,7"); 	//TIIE Banxico
				listaColumnasTabla.add("2,3,4,5,6,7"); 	//Puntos Forward
				listaColumnasTabla.add("2,3,4,5,6,7"); 	//IRS TIIE
				listaColumnasTabla.add("2,3,4,5,6,7");//Basis Swap
				listaColumnasTabla.add("2,3,4,5,6,7"); 	//UDI-Libor
				listaColumnasTabla.add("1,2,6,5,7"); 	//Directo_Cete's
				listaColumnasTabla.add("1,2,5,6,7"); 	//TTasas Reales (UDIBONO's)
				listaColumnasTabla.add("1,2,5,6,7,10,11,12");	//Tasas Reales (CBIC's)
				listaColumnasTabla.add("1,2,5,6,7"); 	//Tasas Reales (PIC's)
				listaColumnasTabla.add("1,5,6,7");		//IRS Libor 1Y USD
				listaColumnasTabla.add("1,5,6,7");		//IRS Libor 6m USD
				listaColumnasTabla.add("1,5,6,7");		//IRS Libor 3m USD
				listaColumnasTabla.add("2,5,6,7");		//BBA Libor
				listaColumnasTabla.add("1,5,6,7");		//Bonos Globales
				listaColumnasTabla.add("2,3,4,5,6,7");	//UDI-TIIE
				listaColumnasTabla.add("1,2,6,5,7");	//Niveles flotantes
			}else{
				LOGGER.info(nombre+" No asignado");
			}

			/**
			 *	Columnas
			 *	Instrumento, Plazos, Bid, Ask, Hoy, Ayer, Cambio, Fecha_Archivo,Curva
			 **/					
			String[] valores=null;
			int cnt=0;
			for(int i = 0;i<listaTablas.size();i++){
				valores=listaTablas.get(i).split(",");
				LOGGER.info(" Procesar tabla ------------------------------------------ "+valores[3]);
				LOGGER.info(" Procesar tabla Excel ------------------------------------ "+valores[4]);

				if(nombre.contains("ResumenMercado") || nombre.contains("Resumen_de_Mercado")){
					arreglo=archivoService.lecturaXLS_ResumenMercado(nombre, Integer.parseInt(valores[0]),Integer.parseInt(valores[1]),Integer.parseInt(valores[2]),
							valores[3],listaColumnasTabla.get(cnt));
				}else{
					arreglo=archivoService.lecturaXLS_Celdas_PorNombre(nombre, Integer.parseInt(valores[0]),Integer.parseInt(valores[1]),Integer.parseInt(valores[2]),
							valores[3],listaColumnasTabla.get(cnt));
				}
				resultadoInserts = realizarInserts(arreglo, archivoVO.getClaveArchivo(), tabla, Integer.parseInt(valores[1]), archivoVO.getNombreArchivo(), LineaDeInicio,
						archivoVO.getStrFechaArchivo(),listaColumnasTabla.get(cnt),valores[4],TxtBursatilidadABuscar);
				if(resultadoInserts == false){
					resultadoTot = false;
				}
				cnt++;
			}

		}else if(extension.equalsIgnoreCase("txt") || extension.equalsIgnoreCase("val")){
			/**
			 * TXT
			 */
			tablasExcel=false;
			arreglo = archivoService.lecturaTXT(nombre, archivoVO.getClaveArchivo(), "	", archivoVO.getStrFechaArchivo());

		}else if(extension.equalsIgnoreCase("csv")){
			/**
			 * CSV
			 */
			try {
				if(nombre.toLowerCase().contains("bursatilidad")){
					arreglo = archivoService.lecturaCSV_PorNombre(nombre, archivoVO.getClaveArchivo(),archivoVO.getStrFechaArchivo(),TxtBursatilidadABuscar);
				}else{
					arreglo = archivoService.lecturaCSV(nombre, archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getColumnasNum());
					
				}
				LOGGER.info("Tam CSV File: "+arreglo.length);
			} catch (FileNotFoundException e1) {
				LOGGER.warn( "**** No se encontro el archivo: "+nombre+" ****");
			}
		}else{
			LOGGER.warn( "**** Formato: "+extension+" no disponible ****");
		}

		if(!tablasExcel && archivoVO.getClaveArchivo() != 1009){
			resultadoInserts = realizarInserts(arreglo, archivoVO.getClaveArchivo(), tabla, columnas, archivoVO.getNombreArchivo(), LineaDeInicio, archivoVO.getStrFechaArchivo(),"","",TxtBursatilidadABuscar);
		}
	}

	public boolean realizarInserts(String[][] arreglo, Integer cve_arch, String tabla, int columnas, String nombreArchivo,
			int LineaDeInicio, String fecha, String columnasXTablaTasasPrevias, String NombreTablaExcel,
			String TxtTipoBursatilidad) {
		boolean resultadoinsert= true;
		boolean resultadoinserttotal= true;
		String[] cadena=null; 

		try {		
			if(tabla.equals("Rotacion")){
				Strings=new int[]{0,8};
				Fechas=new int[]{1};
				Ints=new int[]{2,3,6,7};
				Decimals=new int[]{4,5};
				Decimales=null;
				Ignorar=null;
			}else if(tabla.equals("TasasPrevias") || tabla.equals("ResumenMercado") || tabla.equals("Tasas_Previas")){
				Fechas=null;
				Strings=null;
				Decimales=null;
				Ignorar=null;
				Ints=new int[]{3,4};
			}else if(tabla.equals("Matrices")){
				Fechas=new int[]{1,8};
				Strings=new int[]{2,3,4,5};
				Ignorar=new int[]{0,11};
				Decimals=new int[]{6,7,9,10};
				Decimales=null;
				Ints=null;
			}else if(tabla.equals("VectorDerivados")){
				Fechas=new int[]{2};
				Strings=new int[]{0,1,3,4,5,13,14};
				Ints=new int[]{9,10,11};
				Ignorar=null;
				Decimals=new int[]{6,7,8,12,15,16,17,18,19,20};
				Decimales=null;
			}else if(tabla.equals("VectorAnaliticoMD") ||tabla.equals("VectorAnalitico24H")){ 
				Fechas=new int[]{0,13,15}; 
				Strings=new int[]{1,2,3,9,10,17,18,21,24,36,37,38,44,53,59}; 
				Ints = new int[]{14,23,25,26,60,61}; 
				Decimals=new int[]{4,5,6,7,8,11,12,16,19,20,22,32,33,40,41,47,48,49,52,57,58}; 
				Ignorar=new int[]{27,28,29,30,31,34,35,39,42,43,45,46,50,51,54,55,56}; 
				Decimales=null;
			}else if(tabla.equals("BaseBancaria") || tabla.equals("BaseCorporativos")){
				Fechas=new int[]{12,13,22,23};				
				Strings=new int[]{0,1,2,3,4,15,16,17,18,19,20,32,33,38,39,40,41};				
				Decimals=new int[]{5,6,7,8,9,10,21,24,25,26,27,28,29,30,31};				
				Ints = new int[]{11,14,34,35,36,37};						
				Ignorar=new int[]{};
				Decimales=null;
			}else if(tabla.equals("BaseGubernamental")){
				Fechas=new int[]{10,11,20,21};				
				Strings=new int[]{0,1,2,3,4,13,14,15,16,17,18,30,31,36,37,38,39};				
				Ignorar=null;				
				Decimals=new int[]{5,6,7,8,22,23,24,25,26,27,29};				
				Decimales=null;				
				Ints = new int[]{9,12,19,28,32,33,34,35};				
			}else if(tabla.endsWith("BaseEurobonos")){
				Fechas=new int[]{0,10,11,17,18,35,36,37,38};					
				Strings=new int[]{1,2,3,4,5,6,12,13,14,15,16,19,26,27,28,29,30,31,33,34,39,40,41,42,43,43};					
				Ignorar=null;					
				Decimales=null;					
				Ints = new int[]{25,32,44,45,46};					
				Decimals=new int[]{7,8,9,20,21,22,23,24};					
			}else if(tabla.endsWith("Flujos")){
				Fechas=new int[]{1};			
				Strings=new int[]{0};			
				Ignorar=null;			
				Decimales=null;			
				Ints = new int[]{2,3};			
				Decimals=new int[]{4,5,6,7};			
			}else if(tabla.endsWith("Bursatilidad")){
				Fechas=null;
				Strings=new int[]{1,2};
				Ignorar=null;
				Decimales= null;
				Ints = new int[]{0,4};
				Decimals=new int[]{3,5,6,7,8};				
			}else if(tabla.equals("VectorAnaliticoMD_PIP") || tabla.equals("VectorAnalitico24H_PIP")){
				Fechas=new int[]{0,13,15,28,54,55};					
				Strings=new int[]{1,2,3,9,10,17,18,21,24,36,37,38,39,44,53,56,59,61,62,63,64}; //58					
				Decimals=new int[]{4,5,6,7,8,11,12,16,19,20,22,27,29,33,34,35,40,41,42,43,45,46,47,48,49,50,51,52,57,58,60};
				Ignorar=new int[]{30,31,32};
				Ints = new int[]{14,23,25,26};		
				Decimales=null;	
			}	

			if(tabla.equals("TasasPrevias") || tabla.equals("ResumenMercado") || tabla.equals("Tasas_Previas")){
				resultadoinsert=crearInsert(arreglo, tabla,fecha ,NombreTablaExcel);
				if(resultadoinsert == false){
					resultadoinserttotal = false;
				}
			}else if( (tabla.equals("BaseBancaria") || tabla.equals("BaseCorporativos") || tabla.equals("BaseGubernamental") )
					&& ( arreglo != null && arreglo[0][0].equalsIgnoreCase("Fecha") ) ){
				Set<String> fechas = null; 
				fechas  = this.getSetFechas(arreglo, fecha);
				String[][] arregloSinHeader = null;
				int[] saltar = new int[arreglo[1].length];
				if(tabla.equals("BaseGubernamental")){
					saltar[8] = 1;
					saltar[9] = 1;
				}
				arregloSinHeader = this.getArreglo(arreglo, saltar);
				LineaDeInicio = LineaDeInicio - 1;
				for(String fechaSet:fechas){
					Integer numeroRenglones = this.getNumeroFechas(arreglo, fechaSet);
					String[][] arreglos = this.getArreglos(arregloSinHeader, fechaSet, columnas, numeroRenglones);
					fecha = fechaSet;
					cadena = this.addArreglos(cadena, crearInsert(arreglos, tabla,columnas,nombreArchivo, cve_arch, Strings,Decimales, Fechas, Ignorar,Ints,TxtTipoBursatilidad,fecha,Decimals,LineaDeInicio));
				}
			}else{
				LOGGER.info("insertar en BD 1009" + arreglo.length);
				cadena = crearInsert(arreglo, tabla,columnas,nombreArchivo, cve_arch, Strings,Decimales, Fechas, Ignorar,Ints,TxtTipoBursatilidad,fecha,Decimals,LineaDeInicio);
				
				
				LOGGER.info(cadena.toString());
			}
			resultadoinsert = insert(cadena, tabla, cve_arch, nombreArchivo.replace(util.getAAAAMMDD(), fecha));

			if(resultadoinsert == false){
				resultadoinserttotal = false;
			}


		} catch (Exception e) {
			LOGGER.warn("Error en archivo : " + nombreArchivo.replace(util.getAAAAMMDD(), fecha), e);
			return false;
		}

		if(resultadoinsert && resultadoinserttotal)
			LOGGER.info( "**** Finalizo realizarInserts del archihvo : "+ nombreArchivo.replace(util.getAAAAMMDD(), fecha) + " ****");
		return resultadoinserttotal;
	}

	public boolean realizarInserts_1019(String[][] arreglo, Integer cve_arch, String tabla, int columnas, String nombreArchivo,
			int LineaDeInicio, String fecha) {
		boolean resultadoinsert= true;
		boolean resultadoinserttotal= true;
		String[] cadena=null; 

		try {		
			if(tabla.equals("VectorAnaliticoMD") ||tabla.equals("VectorAnalitico24H")){ 
				Fechas=new int[]{0,13,15}; 
				Strings=new int[]{1,2,3,9,10,17,18,21,24,36,37,38,44,53,59}; 
				Ints = new int[]{14,23,25,26,60,61}; 
				Decimals=new int[]{4,5,6,7,8,11,12,16,19,20,22,32,33,40,41,47,48,49,52,57,58}; 
				Ignorar=new int[]{27,28,29,30,31,34,35,39,42,43,45,46,50,51,54,55,56}; 
				Decimales=null;
			}


			LOGGER.info(arreglo.toString());
			cadena = crearInsert_1019(arreglo, tabla,columnas,nombreArchivo, cve_arch, Strings, Decimales, Fechas, Ignorar, Ints, "TxtTipoBursatilidad", fecha, Decimals, LineaDeInicio);
			LOGGER.info(cadena.toString());

			resultadoinsert = insert(cadena, tabla, cve_arch, nombreArchivo.replace(util.getAAAAMMDD(), fecha));

			if(resultadoinsert == false){
				resultadoinserttotal = false;
			}


		} catch (Exception e) {
			LOGGER.warn("Error en archivo : " + nombreArchivo.replace(util.getAAAAMMDD(), fecha), e);
			return false;
		}

		if(resultadoinsert && resultadoinserttotal)
			LOGGER.info( "**** Finalizo realizarInserts del archihvo : "+ nombreArchivo.replace(util.getAAAAMMDD(), fecha) + " ****");
		return resultadoinserttotal;
	}

	private Boolean insert(String[] cadena, String tabla, int cve_arch, String nombreArchivo){
		Boolean complete = true;
		Boolean resultado = true;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		Statement stmt;
		if (cadena!= null) 
			LOGGER.info("Se procesaran " +  cadena.length + " registros y almacenaran en la tabla " + tabla);
		int i = 1;
		try{
			stmt = dbConnection.createStatement();

			for(String datos:cadena){
				stmt.addBatch(datos);

				if(i % 5000 ==0 ||  i == cadena.length){
					stmt.executeBatch();
					LOGGER.info("Se procesaron " + i + " paquetes de registros del archivo " + nombreArchivo);
					stmt.clearBatch();	
					resultado = true;
				}	
				i++;
			}
		}catch (SQLException e) {
			resultado = false;
			LOGGER.warn( "ErrorBatch: " + nombreArchivo + " en la tabla  " + tabla + " con la instruccion " + cadena[i],  e);
		}finally {
			baseDatos.cerrarConexion();			
		}

		if(resultado == false)
			complete = false;


		return complete;
	}

	private Set<String> getSetFechas(String[][] arreglo, String fechaOrigen){
		Set<String> fechas = new HashSet<String>();

		if(arreglo[0][0] != null &&  arreglo[0][0].equalsIgnoreCase("Fecha")){
			for(int i= 0; i < arreglo.length; i++ ){
				if(i>1){
					try {
						fechas.add(sdf2.format(sdf.parse(arreglo[i][0])) );
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
			}
		}else{
			fechas.add(fechaOrigen);
		}
		return fechas;
	}

	private String[][] getArreglo(String[][] arreglo, int[] saltar){
		String[][] arregloR  = null;
		int x = 0;

		if(arreglo[0][0] != null &&  arreglo[0][0].equalsIgnoreCase("Fecha")){
			arregloR =  new String[arreglo.length - 1][arreglo[1].length];
			for(int i= 1; i < arreglo.length; i++ ){
				for(int j = 0; j < arreglo[i].length; j++ ){
					LOGGER.trace(" i = " + i + " j = "+ j);
					if( saltar[j] == 0){
						arregloR[i-1][x] = arreglo[i][j] ;
						x++;
					}else{
						LOGGER.trace("saltar columna numero " + " con valor " + arreglo[i][j] );
					}
				}
				x=0;
			}
		}else{
			arregloR = arreglo;
		}


		return arregloR;
	}

	private String[][] getArreglos(String[][] arreglo, String fechaOrigen, int numerColumnas, int numeroRenglones){
		String[][] arregloR  = null;
		Integer x = 0;

		arregloR =  new String[numeroRenglones][arreglo[0].length];
		for(int i= 0; i < arreglo.length;  i++){
			try {
				if( sdf2.format(sdf.parse(arreglo[i][0])).equals(fechaOrigen) ){
					for(int j = 1; j < arreglo[i].length; j++ ){
						LOGGER.trace(" i = " + i + " j = "+ j);
						arregloR[x][j-1] = arreglo[i][j] ;
					}
					x++;
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		return arregloR;
	}

	private Integer getNumeroFechas(String[][] arreglo, String fechaOrigen){
		Integer numeroFechas = 0;

		for(int i= 1; i < arreglo.length; i++ ){
			try {
				if( sdf2.format(sdf.parse(arreglo[i][0])).equals(fechaOrigen) ){
					numeroFechas++;
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return numeroFechas;
	}

	private String[] addArreglos(String[] arreglo, String[] arregloSum){
		if(arreglo == null)
			arreglo = new String[0];

		String[] arregloR  =  new String[arreglo.length + arregloSum.length];

		for(int i = 0; i < arreglo.length; i++ ){
			arregloR[i] = arreglo[i] ;
		}
		for(int i = 0; i < arregloSum.length; i++ ){
			arregloR[arreglo.length + i] = arregloSum[i] ;
		}
		return arregloR;
	}	

	private boolean BusquedaSecuencial(int vector[], int Elem){
		if(vector != null){
			for (int i = 0; i < vector.length; ++i){
				if (vector[i] == Elem){
					return true;
				}
			}
		}
		return false;
	}

	public boolean BusquedaSecuencial(String vector[], int Elem){
		if(vector != null){
			for (int i = 0; i < vector.length; ++i){
				if (vector[i].equals(Elem)){
					return true;
				}
			}
		}
		return false;
	}

	private String formateaPlazo(String valor){
		String resultado="";
		int numero;
		double d;
		if(util.isNumericDecimal(valor)){
			d = Double.parseDouble(valor);
			numero = (int) d;
			resultado = numero + "";
		}else{
			resultado = valor;	
		}
		return resultado;
	}

	public void readArrayXls(String[][] arreglo, int TotalColumnas){
		LOGGER.info("\n \n");
		LOGGER.info("Test Total arreglo: "+arreglo.length);
		for(int o=0;o<arreglo.length;o++){
			for(int a=0;a<TotalColumnas;a++){

				String valor = arreglo[o][a];
				if(valor!=null){
					if(valor.contains("."))
						valor=""+util.round(Double.parseDouble(valor), 2);
				}
			}
		}			
	}

	@Override
	public String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString, String tabla, int columnas,
			String nombreArchivo, int LineaDeInicio, int Clave, String fecha, String columnasXTablaTasasPrevias,
			String NombreTablaExcel, String TxtTipoBursatilidad, ArchivoService archivoService) throws FileNotFoundException  {
		boolean resultado = true;
		boolean resultadoTot = true;
		int renArch =0;
		int numbloques=0;
		FileInputStream inputStream = null;
		inputStream = new FileInputStream(nombre);
		sc = new Scanner(inputStream, "UTF-8"); 	
		final int LimiteInserts=Constantes.tamciclos;
		line= sc.nextLine();
		final int totalColumnas = line.split(SplitString).length;

		arreglo = new String[LimiteInserts][ totalColumnas];
		try {
			sc.close();
			inputStream.close();			
		} catch (IOException e1) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaTXT", e1);
		}
		inputStream = new FileInputStream(nombre);
		sc = new Scanner(inputStream, "UTF-8"); 	
		do{
			line = sc.nextLine();
			renArch++;
			tmp = line.split(SplitString);
			for (int x2 = 0; x2 < tmp.length; x2++) {
				try {
					arreglo[count][x2] = tmp[x2];
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			if (++count % LimiteInserts == 0) {// INSERTA UN BLOQUE
				LOGGER.trace("Procesando bloque No.. " + numbloques + " Tabla : " + tabla + " Archivo : " + nombre + " Fecha : " +  new Date()  );
				resultado = this.realizarInserts(arreglo, ct_arch_cve, tabla, columnas, nombreArchivo, LineaDeInicio, fecha, columnasXTablaTasasPrevias, 
						NombreTablaExcel, TxtTipoBursatilidad);
				arreglo = new String[LimiteInserts][ totalColumnas];	   	 					
				count = 0;
				++numbloques;
				if( resultado == false){
					resultadoTot = false;
				}    
			}

		}while (sc.hasNextLine());
		LOGGER.info("Renglones del archivo :  " + renArch );
		if(count > 0){
			LOGGER.info("Procesando bloque No.. " + numbloques  + " Tabla : " + tabla + " Archivo : " + nombre + " Fecha : " +  new Date()  );
			resultado = this.realizarInserts(arreglo, ct_arch_cve, tabla, columnas, nombreArchivo, LineaDeInicio, fecha, columnasXTablaTasasPrevias, 
					NombreTablaExcel, TxtTipoBursatilidad);
			if( resultado == false){
				resultadoTot = false;
			}
		}
		if(resultadoTot){
			cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, nombreArchivo.replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_CARGAEXITOSA);
		}else{
			archivoService.borraInfoActual(fecha, tabla, null);
			cestadoTransfer.actualizaTopEstadoTransfer(ct_arch_cve, fecha, nombreArchivo.replace(util.getAAAAMMDD(), fecha), Constantes.EDOTRAN_ARCHIVOSININSERTTOT);			
		}
		try {
			sc.close();
			inputStream.close();			
		} catch (IOException e1) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaTXT", e1);
		}
		return null;
	}

	@Override
	public void procesar_1021(ArchivoVO archivoVO) throws Exception {
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Iniciando lectura de archivo en " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo() );
		this.escribeBulkFile_1021(archivoVO);
		this.ejecutaBulkFile_1021(archivoVO);
	}
	@Override
	public void procesar_1016(ArchivoVO archivoVO) throws Exception {
		LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() + " Iniciando lectura de archivo " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo());

		this.escribeBulkFile_1016(archivoVO);
		this.ejecutaBulkFile_1016(archivoVO);

	}
	
	@Override
	public void procesar_1009(ArchivoVO archivoVO) throws Exception {
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Iniciando lectura de archivo en " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo() );
		this.escribeBulkFile_1009(archivoVO);
		this.ejecutaBulkFile_1009(archivoVO);
	}
	
	
	@Override
	public void procesar_1018(ArchivoVO archivoVO) throws Exception {
		LOGGER.info( "**** Iniciando lectura de archivo " + archivoVO.getRutaLocal() + archivoVO.getNombreArchivo() + " ****");

		this.escribeBulkFile_1018(archivoVO);
		this.ejecutaBulkFile_1018(archivoVO);

	}

	private void escribeBulkFile_1016 (ArchivoVO archivoVO ) {
		XSSFWorkbook wb=  null;
		FileOutputStream outputStream = null;
		List<String> registrosTabla  = null; 
		LOGGER.info( "idArchivo "+ archivoVO.getClaveArchivo() +" entra a escribir archivo bul con los siguientes datos, hora Inico Temporal " + new Date() + "  nombre local " +  archivoVO.getRutaLocal()+archivoVO.getNombreArchivo() +"bulk");
		try {
			wb = new XSSFWorkbook(new FileInputStream(new File(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo())));
			if (wb != null) {
				XSSFSheet sheet = wb.getSheetAt(0);
				outputStream = new FileOutputStream(archivoVO.getRutaLocal()+archivoVO.getNombreArchivo() +"bulk"); 
				for (EnumTablaCurvasResumenMercado enumTablaCurvasResumenMercado : EnumTablaCurvasResumenMercado.values()) {
					String nombreTabla  = enumTablaCurvasResumenMercado.getTabla().equalsIgnoreCase("Tasa de Fondeo (Banxico) Jornada del yyyyMMdd")? enumTablaCurvasResumenMercado.getTabla().replace("yyyyMMdd",archivoVO.getStrFechaArchivo().replace("-", "")):enumTablaCurvasResumenMercado.getTabla();	
					ConciliacionRenglon t = this.findRenglonXLSX(sheet, nombreTabla);
					if(t != null) {
						LOGGER.info(enumTablaCurvasResumenMercado.getTabla() + " "+ t.toString());
						registrosTabla = this.obtenListaDatosPorCurvas1016XLSX(sheet, enumTablaCurvasResumenMercado, t,  archivoVO);
						for(String registro:registrosTabla) {
							outputStream.write(registro.getBytes());
						}
					}else
						LOGGER.info(enumTablaCurvasResumenMercado.getTabla());
				}
			}
		}catch(Exception e) {
			e.getStackTrace();
		}finally {
			if (outputStream!= null)
				try {
					outputStream.close();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			if(wb !=null)
				try {
					wb.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}


	//buscar una palabra en una hoja y encontrar su ubicación	    
	private static ConciliacionRenglon findRenglon(Sheet sheet, String cellContent) {

		ConciliacionRenglon conciliacionRenglon = null;
		Iterator<Row> rows = sheet.rowIterator();
		while (rows.hasNext()) {
			Row row = rows.next();
			Iterator<Cell> cells = row.cellIterator();
			while (cells.hasNext()) {
				Cell cell = cells.next();
				if (cell.getCellType() == CellType.STRING && cellContent!=null) {
					if (cell.getStringCellValue().trim().contentEquals((cellContent))) {
						conciliacionRenglon  = new ConciliacionRenglon();
						conciliacionRenglon.setNumeroColumna(cell.getColumnIndex()); //cell position
						conciliacionRenglon.setNumeroRenglon(row.getRowNum()); // row position
						return conciliacionRenglon ;
					}
				}
			}
		}
		return null;
	}

	private static ConciliacionRenglon findRenglonXLSX(XSSFSheet sheet, String cellContent) {

		ConciliacionRenglon conciliacionRenglon = null;

		Iterator<Row> rowIterator = sheet.rowIterator();

		XSSFRow row = (XSSFRow) rowIterator.next();

		while (rowIterator.hasNext()) {
			row = (XSSFRow) rowIterator.next();
			Iterator<Cell> cells = row.cellIterator();
			while (cells.hasNext()) {
				XSSFCell cell = (XSSFCell) cells.next();
				if (cell.getCellType() == CellType.STRING && cellContent!=null) {
					if (cell.getStringCellValue().trim().contentEquals((cellContent))) {
						conciliacionRenglon  = new ConciliacionRenglon();
						conciliacionRenglon.setNumeroColumna(cell.getColumnIndex()); //cell position
						conciliacionRenglon.setNumeroRenglon(row.getRowNum()); // row position
						return conciliacionRenglon ;
					}
				}
			}
		}
		return null;
	}

	public boolean CorrigeBulkadoEspaciosVectorAnalitico(String fecha) {

		LOGGER.info(" ingresa  ");

		String insertTableSQL=null;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;	
		boolean resultado =  true;
		try{
			insertTableSQL = " update VectorAnaliticoMD set Emisora = ''  where Emisora =  ' '  and fecha_archivo = '"+ fecha +"' ; "+
					" update VectorAnaliticoMD set Subyacente = ''  where Subyacente =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Frec_cupon = ''  where Frec_cupon =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Moodys = ''  where Moodys =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set SnP = ''  where SnP =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Bursatilidad = ''  where Bursatilidad =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Suspension = ''  where Suspension =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Fitch = ''  where Fitch =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnaliticoMD set Hr = ''  where Hr =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+

				" update VectorAnaliticoMD set Nombre_completo = ''  where Nombre_completo =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
				" update VectorAnaliticoMD set Sector = ''  where Sector =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
				" update VectorAnaliticoMD set Moneda_emision = ''  where Moneda_emision =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
				" update VectorAnaliticoMD set Regla_cupon = ''  where Regla_cupon =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
				" update VectorAnaliticoMD set Facil_realizacion = ''  where Facil_realizacion =  ' '  and fecha_archivo = '"+ fecha +"'  ; ";

			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);

			preparedStatement.execute();

			LOGGER.info(" salio OK  ");

		}catch(Exception e){
			LOGGER.warn("Error en crearInsert ",e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}
		return resultado;
	}	

	public boolean CorrigeBulkadoEspaciosVectorAnalitico24H(String fecha) {

		LOGGER.info(" ingresa  ");

		String insertTableSQL=null;
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;	
		boolean resultado =  true;
		try{
			insertTableSQL = " update VectorAnalitico24H set emisora = ''  where emisora =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Nombre_completo = ''  where Nombre_completo =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Sector = ''  where       Sector =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Moneda_emision = ''  where       Moneda_emision =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Subyacente = ''  where       Subyacente =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Frec_cupon = ''  where       Frec_cupon =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Regla_cupon = ''  where       Regla_cupon =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Moodys = ''  where       Moodys =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set SnP = ''  where       SnP =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Bursatilidad = ''  where       Bursatilidad =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Suspension = ''  where       Suspension =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Fitch = ''  where       Fitch =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Hr = ''  where       Hr =  ' '  and fecha_archivo = '"+ fecha +"'  ; "+
					" update VectorAnalitico24H set Facil_realizacion = ''  where       Facil_realizacion =  ' '  and fecha_archivo = '"+ fecha +"'  ; ";

			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);

			preparedStatement.execute();

			LOGGER.info(" salio OK  ");

		}catch(Exception e){
			LOGGER.warn("Error en crearInsert ",e);
			resultado = false;
		}finally {
			baseDatos.cerrarConexion();
		}
		return resultado;
	}
	
	
	
	
	
	private void escribeBulkFile_1009(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal()+archivoVO.getNombreArchivo();

		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Escribiendo archivo en ruta local " + nombrelocal + " fecha archivo" + archivoVO.getDateFechaArchivo());
		CsvReader archivoCSV = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		
		
		

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
		LOGGER.info("formato de fecha; " +  sdf.format(archivoVO.getDateFechaArchivo()) );
		
		try {		
			archivoCSV = new CsvReader(nombrelocal);
			
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			StringBuilder sbs = null;
			
			String instrumento = "";
			
			while (archivoCSV.readRecord() ) {

				if(archivoVO.getNombreArchivo().contains("CALC_Flujos_CGE") &&  ( archivoCSV.get(2).equals("DIAS") || archivoCSV.get(0).equals("INSTRUMENTO") 
						|| archivoCSV.get(3).equals("PERIODO") || archivoCSV.get(4).equals("INTERES") || archivoCSV.get(5).equals("VALOR NOMINAL") 
						|| archivoCSV.get(6).equals("AMORTIZACION") || archivoCSV.get(7).equals("FLUJO")) ){
			
					}else {
					if (archivoCSV.get(0) != null && !archivoCSV.get(0).equals("") ) {
						instrumento = archivoCSV.get(0);
					}
					sbs = new StringBuilder();
					sbs.append(instrumento).append("\t"); // instrumento
					sbs.append(archivoCSV.get(1)).append("\t"); // fecha
					sbs.append(archivoCSV.get(2)).append("\t"); // dias
					sbs.append(archivoCSV.get(3)).append("\t"); // periodo
					sbs.append(archivoCSV.get(4)).append("\t"); // interes
					sbs.append(archivoCSV.get(5)).append("\t"); //valor_nominal
					sbs.append(archivoCSV.get(6)).append("\t"); //amortizacion
					sbs.append(archivoCSV.get(7)).append("\t"); //flujo
					sbs.append(sdf.format(archivoVO.getDateFechaArchivo())).append("\n"); //fecha_archivo
					
					outputStream.write(sbs.toString().getBytes());

					}
			}

		}catch(Exception e){
			LOGGER.error("Error al escribir archivo : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				outputStream.close();
				archivoCSV.close();
				LOGGER.info( "Terminio de escribir el archivo en " + nombrelocal);
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (sc != null) {
				sc.close();
			}
		}
		return;
	}
	
	
	
	
	public void ejecutaBulkFile_1009(ArchivoVO archivoVO) throws ClassNotFoundException, SQLException, IOException{

		LOGGER.info( archivoVO.getClaveArchivo()+ " Guardando datos en BD");

		String nombrelocal = archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() + "bulk";
		
		LOGGER.info("ruta local archivo a copiar " + nombrelocal);

		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="\t";
		String decode=null;

		InputStream inputStream = new FileInputStream(nombrelocal);
		

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);
			
			fileRecord.addColumnMetadata(1, null, java.sql.Types.VARCHAR, 255,0 ); //instrumento
			fileRecord.addColumnMetadata(2, null, java.sql.Types.DATE, 100, 0); // fecha
			fileRecord.addColumnMetadata(3, null, java.sql.Types.INTEGER, 4, 10); // dias
			fileRecord.addColumnMetadata(4, null, java.sql.Types.INTEGER, 4, 10); // periodo
			fileRecord.addColumnMetadata(5, null, java.sql.Types.DOUBLE, 38, 6); // interes
			fileRecord.addColumnMetadata(6, null, java.sql.Types.DOUBLE, 38, 6); //valor_nominal
			fileRecord.addColumnMetadata(7, null, java.sql.Types.DOUBLE, 38, 6); //amortizacion
			fileRecord.addColumnMetadata(8, null, java.sql.Types.DOUBLE, 38, 6); //flujo
			fileRecord.addColumnMetadata(9, null, java.sql.Types.DATE, 100, 0); //fecha_archivo

		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(5000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("Flujos" );
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();

		inputStream.close();

		File archivoLocal = new File(archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() + "bulk");
		LOGGER.info("ruta local del archivo a eliminar " + archivoLocal);
		
		if (archivoLocal.exists()) {
			try{
				archivoLocal.delete();
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ nombrelocal +"bulk");
			LOGGER.error(e.toString());
				e.getStackTrace();
			}   
		}
	}
	
	
	
	

	

}
