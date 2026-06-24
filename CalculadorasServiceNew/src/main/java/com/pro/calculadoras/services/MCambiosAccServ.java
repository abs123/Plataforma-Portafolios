package com.pro.calculadoras.services;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.utils.Constantes;

@Service
public class MCambiosAccServ implements Runnable{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(MCambiosAccServ.class);
	
	private String data;
	
	@Autowired
	ArchivoService archivoService;
	
	@Autowired
	ArchivoService controlservice;
	
	@Autowired
	Util util;
	
	static {

		try {
			//PropertyConfigurator.configure("./log4j.properties");
		} catch (SecurityException e) {
			e.printStackTrace();
		} 
	}
	
	public MCambiosAccServ() {
		
	}
	
	public MCambiosAccServ(String data) {
		super();
		this.data = data;
	}
	
//	public static void main(String[] args){
//
//		MCambiosAccService mcas =  new MCambiosAccService();
//
//		String filePath = "C:\\Users\\Hugo\\Desktop\\archivos_valmer\\matrices_20160831\\M_Cambios_ACC_20160831.txt";
//
//		try {
//			LOGGER.info(mcas.leerArchivo(filePath, 1000));
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//
//	}
	
	public void gestionaInsert(String nombre, String tabla,	int columnas, String fecha, int ct_arch_cve,String extension) {
		String nombrelocal = "";
		boolean resultado = true;
		String nombreCorto =nombre.replace(util.getAAAAMMDD(), fecha);
		try {
			nombrelocal = util.getHOME_LOCAL() + fecha + File.separator	+ nombreCorto + File.separator + nombreCorto +"." + extension;
			MCambiosAccServ mcas =  new MCambiosAccServ();
			mcas.leerArchivo(nombrelocal, 1000);
		} catch (Exception e) {
			LOGGER.warn("Error : insertarDividendos", e);		
			resultado = false;
		}

	}	
	
	public boolean insertaTablaPS(String nombrearchLoc, String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		boolean resultado = true;
		Date dateArchivo=null;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyyMMdd");	
		final int batchSize =Constantes.tamciclos;
		int count = 0;
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";

		try {			
			String insertTableSQL = "INSERT INTO Matrices (Fecha_archivo, Tv, Emisora , Serie, Isin, Precio_teorico, Precio_vector, Fecha_escenario, "
					+ " Escenario , Valor ,  Instrumento, Clase_activo )  VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";	      
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL);
			inputStream = new FileInputStream(nombrearchLoc);
			sc = new Scanner(inputStream, "UTF-8");
			do{
				line = sc.nextLine();
				tmp = line.split("\t");
				dateArchivo = formatter2.parse(tmp[1]);	
				preparedStatement.setDate(1,new java.sql.Date(dateArchivo.getTime())); //  Fecha_archivo date
				preparedStatement.setString(2,tmp[2]); // Tv varchar(255),
				preparedStatement.setString(3,tmp[3]); // Emisora varchar(255),
				preparedStatement.setString(4, tmp[4]); // Serie varchar(255),
				preparedStatement.setString(5,tmp[5]); // Isin varchar(255),	
				preparedStatement.setBigDecimal(6,tmp[6] != "" ? new BigDecimal(tmp[6]):null); // Precio_teorico decimal(38,6),				
				preparedStatement.setBigDecimal(7,tmp[7] != "" ? new BigDecimal(tmp[7]):null); // Precio_vector decimal(38,6),
				dateArchivo = formatter2.parse(tmp[8]);	
				preparedStatement.setDate(8,new java.sql.Date(dateArchivo.getTime())); // Fecha_escenario date,
				preparedStatement.setInt(9,tmp[9] != "" ? Integer.parseInt(tmp[9]):null); // Escenario int,
				preparedStatement.setBigDecimal(10,tmp[10] != "" ? new BigDecimal(tmp[10]):null); // Valor decimal(38,6),
				preparedStatement.setString(11,tmp[2] + "_" + tmp[3] + "_" + tmp[4]); // Instrumento varchar(255)  Tv_Emisora_Serie.
				preparedStatement.setString(12,Constantes.CLAE_ACTIVO_M_CAMBOS_ACC); // Clase_activo varchar(255)
				preparedStatement.addBatch();
				if (++count % batchSize == 0) {
					preparedStatement.executeBatch();
					preparedStatement.clearBatch(); //not sure if this is necessary
					LOGGER.trace("MCambiosAccService executeBatch  " + new Date() );
					count = 0;
				}
			}while (sc.hasNextLine()) ;
			preparedStatement.executeBatch();
			preparedStatement.clearBatch();
		} catch (ParseException e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn("Error : insertaTablaPS", e);
			resultado = false;
		}finally {
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (sc != null) {
				sc.close();
			}
			baseDatos.cerrarConexion();
		}
		return resultado;
	}	
	
	public boolean insertarBD(String data) throws FileNotFoundException {
		BaseDeDatos baseDatos = new BaseDeDatos ();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		boolean resultado = true;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyyMMdd");	
		String tmp[]=null;

		try {			
			StringBuilder insertTableSQL = new StringBuilder();
			insertTableSQL.append("INSERT INTO Matrices (Fecha_archivo, Tv, Emisora , Serie, Isin, Precio_teorico, ");
			insertTableSQL.append("Precio_vector, Fecha_escenario, Escenario , Valor ,  Instrumento, Clase_activo ) ");
			insertTableSQL.append("   VALUES (?,?,?,?,?,?,?,?,?,?,?,?)");;	      
			dbConnection = baseDatos.getConnection();
			preparedStatement = dbConnection.prepareStatement(insertTableSQL.toString());
			String[] lineas = data.split("\n");
			LOGGER.info(data, lineas.length);
			int i = 0;

			for(String line:lineas){
				i++;
				tmp = line.split("\t");

				preparedStatement.setDate(1,new java.sql.Date(formatter2.parse(tmp[1]).getTime())); //  Fecha_archivo date
				preparedStatement.setString(2,tmp[2]); // Tv varchar(255),
				preparedStatement.setString(3,tmp[3]); // Emisora varchar(255),
				preparedStatement.setString(4, tmp[4]); // Serie varchar(255),
				preparedStatement.setString(5,tmp[5]); // Isin varchar(255),	
				preparedStatement.setBigDecimal(6,tmp[6] != "" ? new BigDecimal(tmp[6]):null); // Precio_teorico decimal(38,6),				
				preparedStatement.setBigDecimal(7,tmp[7] != "" ? new BigDecimal(tmp[7]):null); // Precio_vector decimal(38,6),
				preparedStatement.setDate(8,new java.sql.Date(formatter2.parse(tmp[8]).getTime())); // Fecha_escenario date,
				preparedStatement.setInt(9,tmp[9] != "" ? Integer.parseInt(tmp[9]):null); // Escenario int,
				preparedStatement.setBigDecimal(10,tmp[10] != "" ? new BigDecimal(tmp[10]):null); // Valor decimal(38,6),
				preparedStatement.setString(11,tmp[2] + "_" + tmp[3] + "_" + tmp[4]); // Instrumento varchar(255)  Tv_Emisora_Serie.
				preparedStatement.setString(12,Constantes.CLAE_ACTIVO_M_CAMBOS_ACC); // Clase_activo varchar(255)
				preparedStatement.addBatch();

				if (i == 500) {
					preparedStatement.executeBatch();
					preparedStatement.clearBatch();
					i=0;
				}			
			} 
			if (i > 0) {
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
			}	
			resultado = true;
		} catch (ParseException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error("Error : insertaTablaPS", e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.error( "Error : insertaTablaPS", e);
			resultado = false;
		}
		catch (SQLException e) {
			LOGGER.error("Error : insertaTablaPS", e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.error("Error : insertaTablaPS", e);
			resultado = false;
		}finally{
			baseDatos.cerrarConexion();
		}
		return resultado;
	}

	public void run() {
		try {
			this.insertarBD(data);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	private int leerArchivo(String rutaFile, int bloque) throws IOException {
		ExecutorService executor = Executors.newFixedThreadPool(10);
		File file = new File(rutaFile);
		long start2 = System.nanoTime();
		BufferedReader br = new BufferedReader(new FileReader(file));
		int x = 0;
		int z = 1;
		StringBuilder sb = new StringBuilder();
		LOGGER.info(rutaFile, sb.length());
		for (String line; (line = br.readLine()) != null; ) {
			x++;
			z++;
			sb.append(line).append("\n");
			if ( z == bloque ){
				Runnable worker = new MCambiosAccServ(sb.toString());
				executor.execute(worker);
				z = 1;
				sb = new StringBuilder();
			}
		}
		if(sb.length() > 0){
			Runnable worker = new MCambiosAccServ(sb.toString());
			executor.execute(worker);
		}

		br.close();

		executor.shutdown();
		while (!executor.isTerminated()) {
		}

		long time2 = System.nanoTime() - start2;
		System.out.printf("Took %.3f seconds to read to a %d MB file, rate: %.1f MB/s%n",
				time2 / 1e9, file.length() >> 20, file.length() * 1000.0 / time2);
		return x;
	}

}
