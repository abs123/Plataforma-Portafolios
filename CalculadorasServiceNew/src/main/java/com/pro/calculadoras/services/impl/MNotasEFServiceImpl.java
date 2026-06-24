package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.InsertaMatricesService;
import com.pro.calculadoras.services.MNotasEFService;
import com.pro.calculadoras.services.ParametrizaMatricesServiceCalcu;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.EnumArchivo;
import com.pro.calculadoras.utils.TXTBulkCopyImput;
import com.pro.calculadoras.vo.MatrizTipoValorVO;

@Service
public class MNotasEFServiceImpl implements MNotasEFService {

	private final static Logger LOGGER = LoggerFactory.getLogger(MNotasEFServiceImpl.class);
	
	@Autowired
	private ParametrizaMatricesServiceCalcu  parametrizaMatricesServiceCalcu;

	@Autowired
	private InsertaMatricesService insertaMatricesService;

	@Autowired
	private Util util;

	@Autowired
	private TXTBulkCopyImput txtBulkCopyImput;

	@Override
	public void procesa1011(ArchivoVO archivoVO) throws BusinessException{
		Long inicia = new Date().getTime();
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Inicio proceso : "+ archivoVO.getNombreArchivo()  + new Date(inicia));

		this.gestionaInsert1011(archivoVO);

		try {
			txtBulkCopyImput.saveBulkFile(archivoVO);
		} catch (SQLServerException e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
			throw new BusinessException (archivoVO,303, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo SQLServerException");
		} catch (IOException e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
			throw new BusinessException (archivoVO,304, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo IOException");
		}

		Long termina = new Date().getTime();
		Long total = (termina - inicia);
		LOGGER.info( "idArchivo"+ archivoVO.getClaveArchivo() + " Finalizo : "+ archivoVO.getNombreArchivo() + " me tarde " + total + " milisegundos " );
	}
	
	@Override
	public void procesaMatriz(ArchivoVO archivoVO) throws BusinessException{
		Long inicia = new Date().getTime();

		LOGGER.info("idArchivo " + archivoVO.getClaveArchivo() + " Inicio proceso matrices" );


		for (ArchivoVO archivoHijo : archivoVO.getListaArchivoVO()) {
			LOGGER.info("Archivo carga hijo: " + archivoHijo.toString());
			try {
				this.escribeBulkFile_1013(archivoHijo);
				txtBulkCopyImput.saveBulkFile(archivoHijo);
			}catch(BusinessException be){
				LOGGER.error(be.toString());
				be.printStackTrace();
				throw new BusinessException (archivoVO,304, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo BusinessException");
			} catch (SQLServerException e) {
				LOGGER.error(e.toString());
				e.printStackTrace();
				throw new BusinessException (archivoVO,305, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo SQLServerException");
			} catch (IOException e) {
				LOGGER.error(e.toString());
				e.printStackTrace();
				throw new BusinessException (archivoVO,306, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo IOException");
			}
			
			break;
			
		}

		try {
			TimeUnit.MINUTES.sleep(3);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		//Eliminar archivos hijos bulk
		for (ArchivoVO eliminar : archivoVO.getListaArchivoVO()) {
			
			txtBulkCopyImput.deleteBulkFile(eliminar);
			
		}

		Long termina = new Date().getTime();
		Long total = (termina - inicia);
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo()  + " Finalizo : "+ archivoVO.getNombreArchivo() + " me tarde " + total + " milisegundos " );
	}

	
	@Override
	public void procesaMVR(ArchivoVO  archivoVO) {
		Long inicia = new Date().getTime();
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + "inicio proceso");


		for (ArchivoVO archivoHijo : archivoVO.getListaArchivoVO()) {
			LOGGER.info("Archivo carga hijo: " + archivoHijo.toString());
			try {
				this.escribeBulkFile_1014(archivoHijo);
				txtBulkCopyImput.saveBulkFile(archivoHijo);
			}catch(BusinessException be){
				LOGGER.error(be.toString());
				be.printStackTrace();
				throw new BusinessException (archivoVO,304, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo BusinessException");
			} catch (SQLServerException e) {
				LOGGER.error(e.toString());
				e.printStackTrace();
				throw new BusinessException (archivoVO,305, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo SQLServerException");
			} catch (IOException e) {
				LOGGER.error(e.toString());
				e.printStackTrace();
				throw new BusinessException (archivoVO,306, "Error en el proceso del archivo" + archivoVO.getNombreArchivo() + " de tipo IOException");
			}
			
		}
		try {
			//Thread.sleep(120000);
			TimeUnit.MINUTES.sleep(3);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		//Eliminar archivos hijos bulk
		for (ArchivoVO eliminar : archivoVO.getListaArchivoVO()) {
			txtBulkCopyImput.deleteBulkFile(eliminar);
		}


		Long termina = new Date().getTime();
		Long total = (termina - inicia);
		LOGGER.info( "=>>>****Finalizo : "+ archivoVO.getNombreArchivo() + " ***  me tarde " + total + " milisegundos " );
	}

	public void gestionaInsert(String nombre, String tabla, int columnas, String fecha, int ct_arch_cve,
			String extension) {
		String nombrelocal = "";
		boolean resultado = true;
		String nombreCorto =nombre.replace("AAAAMMDD", fecha);
		try {
			nombrelocal = util.getHOME_LOCAL() + fecha + "/"	+ nombreCorto + "/"+ nombreCorto +"." + extension;
			resultado = insertaTablaPS(nombrelocal,tabla, columnas, ct_arch_cve,nombreCorto,fecha);
		} catch (Exception e) {
			LOGGER.warn( "Error : al procesar archivo de matriz notas", e);
			resultado = false;
		}


	}
	
	@Override
	public void gestionaInsert1011(ArchivoVO archivoVO) throws BusinessException {
		LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() + " entra a insertar");
		String nombrelocal = "";
		StringBuilder sb = new StringBuilder();

		sb.append(util.getHOME_LOCAL()).append(archivoVO.getStrFechaArchivo()).append("/");
		sb.append(archivoVO.getArchivoPadre()).append("/");
		sb.append(archivoVO.getNombreArchivo());
		nombrelocal = sb.toString().replace("AAAAMMDD", archivoVO.getStrFechaArchivo());
		
		LOGGER.info( "Escribiendo archivo en ruta local " + nombrelocal);
		FileInputStream inputStream = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		//String derivado = loadProperties.getProperty("tipovalor",archivoVO.getClaseActivo());
		LOGGER.info( "llendo por la matriz para el archivo tipo : " + archivoVO.getClaseActivo());

		List<MatrizTipoValorVO> metriz = parametrizaMatricesServiceCalcu.getMatrizPorTipo(archivoVO.getClaseActivo());
		LOGGER.info( "Escribiendo archivo en ruta local " + nombrelocal);

		String derivado = metriz.get(0).getTipoValor();
		LOGGER.info( "valor de la matris " + derivado);

		String[] arrayDerivado = derivado.split(",");
		List<String> al = Arrays.asList(arrayDerivado);

		try {			
			inputStream = new FileInputStream(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			sc = new Scanner(inputStream, "UTF-8");
			StringBuilder sbs = null;
			//int cont = 0;
			do{
				tmp = sc.nextLine().split("\t");
				if(al.contains(tmp[2])){
					sbs = new StringBuilder();
					sbs.append(tmp[1]).append("\t"); //Fecha
					sbs.append(tmp[2]).append("\t"); // Tv
					sbs.append(tmp[3]).append("\t"); // Emisora
					sbs.append(tmp[4]).append("\t"); // Serie
					sbs.append(tmp[5]).append("\t"); // Isin
					sbs.append(tmp[6]).append("\t"); // Precio_teorico
					sbs.append(tmp[7]).append("\t"); // Precio_Vector
					sbs.append(tmp[8]).append("\t"); // Fecha
					sbs.append(tmp[9]).append("\t"); // Ecenario
					sbs.append(tmp[10]).append("\t"); // Valor
					sbs.append(tmp[2] +"_"+ tmp[3]+"_" + tmp[4]).append("\t");
					sbs.append(archivoVO.getClaseActivo()).append("\t\n"); 
					outputStream.write(sbs.toString().getBytes());
				}
			}while (sc.hasNextLine()) ;

		}catch(FileNotFoundException fnf){
			throw new BusinessException(Constantes.EDOTRAN_ARCHIVO_NO_EXISTE_EN_RUTA_LOCAL, fnf.getMessage());
		}catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn("Error_insertaTablaPS	: Accediendo a información no cargada del archivo insertaTablaPS. line : ");
			throw new BusinessException(Constantes.ARRAY_INDEX_OUT_BOUNDS_EXCEPTION, e.getMessage());
		}catch (NullPointerException e) {
			LOGGER.warn("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
			throw new BusinessException(Constantes.NULL_POINTER_EXCEPTION, e.getMessage());
		}catch(BusinessException be){
			LOGGER.warn("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , be);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, be.getMessage());
		}catch(Exception e){
			LOGGER.warn("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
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



	@Override
	public void escribeBulkFile_1013(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal() + archivoVO.getNombreArchivo();
		
		LOGGER.info("idArchivo"+ archivoVO.getClaveArchivo() +  " Escribiendo archivo en ruta local " + nombrelocal);
		FileInputStream inputStream = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		
		//String derivado = loadProperties.getProperty("tipovalor",archivoVO.getClaseActivo());
		LOGGER.info( "llendo por la matriz para el archivo tipo : " + archivoVO.getClaseActivo());

		List<MatrizTipoValorVO> metriz = parametrizaMatricesServiceCalcu.getMatrizPorTipo(archivoVO.getClaseActivo());
		

		String deuda = metriz.get(0).getTipoValor();
		LOGGER.info( "valor de la matris " + deuda);
		//String deuda = loadProperties.getProperty("tipovalor",archivoVO.getClaseActivo());
		String[] arrayDeuda = deuda.split(",");
		List<String> al = Arrays.asList(arrayDeuda);

		try {			
			inputStream = new FileInputStream(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			sc = new Scanner(inputStream, "UTF-8");
			StringBuilder sbs = null;
			//int cont = 0;
			do{
				tmp = sc.nextLine().split("\t");
				if(al.contains(tmp[2])){
					sbs = new StringBuilder();
					sbs.append(tmp[1]).append("\t"); //Fecha
					sbs.append(tmp[2]).append("\t"); // Tv
					sbs.append(tmp[3]).append("\t"); // Emisora
					sbs.append(tmp[4]).append("\t"); // Serie
					sbs.append(tmp[5]).append("\t"); // Isin
					sbs.append(tmp[6]).append("\t"); // Precio_teorico
					sbs.append(tmp[7]).append("\t"); // Precio_Vector
					sbs.append(tmp[8]).append("\t"); // Fecha
					sbs.append(tmp[9]).append("\t"); // Ecenario
					sbs.append(tmp[10]).append("\t"); // Valor
					sbs.append(tmp[2] +"_"+ tmp[3]+"_" + tmp[4]).append("\t");
					sbs.append(archivoVO.getClaseActivo()).append("\t\n"); 
					outputStream.write(sbs.toString().getBytes());
				}
			}while (sc.hasNextLine()) ;

		}catch(BusinessException be){
			LOGGER.error("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , be);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, be.getMessage());
		}catch(Exception e){
			LOGGER.error("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				if(outputStream!=  null) 
					outputStream.close();
				if(inputStream!=  null)
					inputStream.close();
				LOGGER.info( "idArchivo "+ archivoVO.getClaveArchivo() + " Termino de escribir el archivo en ruta local " + nombrelocal);
			} catch (IOException e) {
				e.printStackTrace();
			}
			if (sc != null) {
				sc.close();
			}
		}
		return;
	}

	
	@Override
	public void escribeBulkFile_1014(ArchivoVO archivoVO) throws BusinessException {

		String nombrelocal = archivoVO.getRutaLocal() + archivoVO.getNombreArchivo();
		
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + "Escribiendo archivo en ruta local " + nombrelocal);
		FileInputStream inputStream = null;
		FileOutputStream outputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		//String deuda = loadProperties.getProperty("tipovalor",archivoVO.getClaseActivo());
		
		LOGGER.info( "llendo por la matriz para el archivo tipo : " + archivoVO.getClaseActivo());

		List<MatrizTipoValorVO> metriz = parametrizaMatricesServiceCalcu.getMatrizPorTipo(archivoVO.getClaseActivo());
		LOGGER.info( "Escribiendo archivo en ruta local " + nombrelocal);

		String deuda = metriz.get(0).getTipoValor();
		LOGGER.info( "valor de la matris " + deuda);

		
		String[] arrayDeuda = deuda.split(",");
		List<String> al = Arrays.asList(arrayDeuda);

		try {			
			inputStream = new FileInputStream(nombrelocal);
			outputStream = new FileOutputStream(nombrelocal+"bulk"); 
			sc = new Scanner(inputStream, "UTF-8");
			StringBuilder sbs = null;
			//int cont = 0;
			do{
				tmp = sc.nextLine().split("\t");
				if(al.contains(tmp[3])){
					sbs = new StringBuilder();
					sbs.append(tmp[1]).append("\t"); //Fecha
					sbs.append(tmp[2]).append("\t"); // Tv
					sbs.append(tmp[3]).append("\t"); // Emisora
					sbs.append(tmp[4]).append("\t"); // Serie
					sbs.append(tmp[5]).append("\t"); // Isin
					sbs.append(tmp[6]).append("\t"); // Precio_teorico
					sbs.append(tmp[7]).append("\t"); // Precio_Vector
					sbs.append(tmp[8]).append("\t"); // Fecha
					sbs.append(tmp[9]).append("\t"); // Ecenario
					sbs.append(tmp[10]).append("\t"); // Valor
					sbs.append(tmp[2] +"_"+ tmp[3]+"_" + tmp[4]).append("\t");
					sbs.append(archivoVO.getClaseActivo()).append("\t\n"); 
					outputStream.write(sbs.toString().getBytes());
				}
			}while (sc.hasNextLine()) ;

		}catch(BusinessException be){
			LOGGER.error("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , be);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, be.getMessage());
		}catch(Exception e){
			LOGGER.error("Error_insertaTablaPS	: La informacion ha llegado nula. insertaTablaPS. line : " , e);
			throw new BusinessException(Constantes.ERROR_AL_INSERTAR, e.getMessage());
		}
		finally {
			try {
				if(outputStream!=  null) 
					outputStream.close();
				if(inputStream!=  null)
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

	@Override
	public void gestionaInsertMATRIX_NOTAS_AAAAMMDD(String nombreCorto, String tabla, int columnas, String fecha,
			int ct_arch_cve, String extension, String[][] fechas, ArchivoVO archivoVO, ArchivoService archivoService) {
		String nombrelocal = "";

		nombrelocal = util.getHOME_LOCAL() + fecha + File.separator	+ nombreCorto + File.separator + nombreCorto +"." + extension;
		List<String[][]> listaDatos = this.readDatos(nombrelocal, fecha, fechas, ct_arch_cve, archivoService);

		if(listaDatos != null)
			this.generaThreads(listaDatos, ct_arch_cve, nombreCorto, fecha, archivoVO);

	}

	public boolean insertaTablaPS(String nombrearchLoc, String tabla, int columnas, int ct_arch_cve, String archnomreal,
			String fecha) throws FileNotFoundException {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		boolean resultado = true;
		Date dateArchivo=null;
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyyMMdd");	
		final int batchSize = Constantes.tamciclos;
		int count = 0;
		int paquete = 0;
		Util util = new Util();
		try {			
			String insertTableSQL = "INSERT INTO Matrices (Fecha_archivo, Tv, Emisora , Serie, Isin, "
					+ "Precio_teorico, Precio_vector, Fecha_escenario, Escenario , Valor ,  Instrumento, Clase_activo )  VALUES "
					+ "(?,?,?,?,?,?,?,?,?,?,?,?)";	      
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
				preparedStatement.setBigDecimal(6,util.isNumericDecimal(tmp[6]) ? new BigDecimal(tmp[6]):null); // Precio_teorico decimal(38,6),	
				preparedStatement.setBigDecimal(7,util.isNumericDecimal(tmp[7]) == true ? new BigDecimal(tmp[7]):null); // Precio_vector decimal(38,6),
				dateArchivo = formatter2.parse(tmp[8]);	
				preparedStatement.setDate(8,new java.sql.Date(dateArchivo.getTime())); // Fecha_escenario date,
				preparedStatement.setInt(9,util.isNumericInt(tmp[9])? Integer.parseInt(tmp[9]):null); // Escenario int,
				preparedStatement.setBigDecimal(10,util.isNumericDecimal(tmp[10]) ? new BigDecimal(tmp[10]):null); // Valor decimal(38,6),
				//preparedStatement.setString(11,tmp[11]); // Instrumento varchar(255),
				preparedStatement.setString(11,tmp[2] + "_" + tmp[3] + "_" + tmp[4]);
				preparedStatement.setString(12,Constantes.CLAE_ACTIVO_M_NOTAS_EF); // Clase_activo varchar(255)
				preparedStatement.addBatch();
				if (++count % batchSize == 0) {
					++paquete;
					preparedStatement.executeBatch();
					preparedStatement.clearBatch(); //not sure if this is necessary
					LOGGER.info("MNotasEFService paquete : " + paquete + " " + new Date() );
					count = 0;
				}
			}while (sc.hasNextLine()) ;
			preparedStatement.executeBatch();
			preparedStatement.clearBatch(); 
		} catch (ParseException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
			resultado = false;
		} 
		catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
			resultado = false;
		} catch (NullPointerException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
			resultado = false;
		}catch (SQLException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
			resultado = false;
		} 
		catch (Exception e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line , e);
			resultado = false;
		}finally {
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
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

	public String[][] getFechas(String nombrearchLoc) throws FileNotFoundException {
		// TODO Auto-generated method stub
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		int renArch =0;
		String arreglo[][] = new String[1000][2];
		int x = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		SimpleDateFormat formatter2 = new SimpleDateFormat("yyyyMMdd");	
		try {			


			inputStream = new FileInputStream(nombrearchLoc);
			sc = new Scanner(inputStream, "UTF-8");
			do{
				line = sc.nextLine();
				renArch++;
				tmp = line.split("\t");
				String fechaEscenario = formatter.format(formatter2.parse(tmp[8]));	
				arreglo[x][0] = fechaEscenario; // Fecha_escenario date,
				arreglo[x][1] =  tmp[9]; // Escenario int,
				x++;
			}while (sc.hasNextLine() && x < 1000) ;
			LOGGER.info("Renglones leidos del archivo " + nombrearchLoc + ":  " + renArch );

		} catch (ParseException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
		} catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
		} catch (NullPointerException e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line, e);
		}catch (Exception e) {
			LOGGER.warn( "Error : insertaTablaPS line : " + line , e);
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
		}
		return arreglo;
	}

	private List<String[][]> readDatos(String nombrelocal, String fecha, String[][] fechas, int ct_arch_cve, ArchivoService archivoService){

		List<String[][]> respuesta = null;

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");

			fecha = sdf2.format(sdf.parse(fecha));
			File myFile = new File(nombrelocal);
			XSSFWorkbook wb = new XSSFWorkbook (myFile);
			XSSFSheet sheet = wb.getSheetAt(0);

			Integer totalColumnas = archivoService.getNumeroColumnas(sheet, 0, 1);

			String[][] instrumentos = archivoService.lecturaXLSX(sheet, 0, 1, totalColumnas, 1) ;
			String[] instrumento = instrumentos[0] ;
			String[][] isins = archivoService.lecturaXLSX(sheet, 1, 2, totalColumnas, 1) ;
			String[] isin = isins[0] ;
			String[][] precioTeoricos = archivoService.lecturaXLSX(sheet, 502, 503, totalColumnas, 1) ;
			String[] precioTeorico = precioTeoricos[0] ;
			String[][] precioVectors = archivoService.lecturaXLSX(sheet, 503, 504, totalColumnas, 1) ;
			String[] precioVector = precioVectors[0] ;

			if(instrumento != null && instrumento.length > 0){
				respuesta = new ArrayList<String[][]>();
				for(int z = 0; z < instrumento.length ; z++){
					// columna que va a leer, de aqui se obtiene el valor
					int indexValor = z + 1;
					String[][] datos = archivoService.lecturaXLSXEspecific(sheet, fecha, 2, 502, indexValor, instrumento[z], isin[z], precioTeorico[z], precioVector[z], fechas, totalColumnas) ;
					respuesta.add(datos);
				}
			}

		} catch (FileNotFoundException e) {
			LOGGER.warn( "Error : No se encuentra el archivo " + nombrelocal + "\n", e);
			
			
		} catch (IOException e) {
			LOGGER.warn( "Error : Al procesar el archivo " + nombrelocal + "\n", e);
			
		} catch (Exception e) {
			LOGGER.warn( "Error : De ejecución del metodo MNotasEFServiceImpl.readDatos  " + nombrelocal + "\n", e);
			
		}
		return respuesta;
	}



	private void generaThreads(List<String [][]> listaDatos, int ct_arch_cve, String fecha, String nombreArchivo, ArchivoVO archivoVO){
		ExecutorService executor = Executors.newFixedThreadPool(5);
		LOGGER.info("Total de registros = " + listaDatos.size());
		for(String[][] datos:listaDatos){		
			//			InsertaMatricesService insertaMatricesService = (InsertaMatricesService) context.getBean(InsertaMatricesService.class);	
			insertaMatricesService.init(datos, archivoVO);
			LOGGER.debug("Se vann a ejecutar hilos cargando informacion de tam = " + datos.length);
			executor.execute(insertaMatricesService);			
		}
		executor.shutdown();
		while (!executor.isTerminated()) {
		}	
	}

	@Override
	public void crearNuevoArchivoMV1013(ArchivoVO archivoVO) throws BusinessException, IOException {
		// TODO Auto-generated method stub

	}


}
