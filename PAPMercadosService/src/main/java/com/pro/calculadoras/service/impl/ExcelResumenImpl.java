package com.pro.calculadoras.service.impl;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.sql.DataSource;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.calculadoras.service.ExcelResumenService;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.entity.AliasQuery;
import com.pro.pap.mercados.service.AliasQueryService;

@Service
public class ExcelResumenImpl implements ExcelResumenService {

	private final static Logger LOGGER = LoggerFactory.getLogger(ExcelResumenImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;
	
	@Autowired
	private AliasQueryService aliasQueryService;

	@Autowired
	private LoadProperties loadProperties;
	
	private String BA = "INSERT INTO LISTAS_BA "
			+ "(num_doc, div, clase, fecha_doc, fecha_conta, usuario, ct, importe_ml, texto, referencia, ceBe, cuenta,do_comp,compensa) "
			+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?);";

	private String IND = "INSERT INTO LISTAS_INDIVIDUALES "
			+ "(num_doc, div, clase, fecha_doc, fecha_conta, usuario, ct, importe_ml, texto, referencia, ceBe, cuenta,do_comp,compensa) "
			+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?);";

	private String CONTA = "INSERT INTO CUENTAS_CONTABLES "
			+ "(cuenta_contable, nombre_banco, denominacion, cuenta_bancaria, periodicidad_carga, carga, clasificacion,situacion_cuenta, subclasificacion, criterio_validacion,filtro) "
			+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?);";

	String TRUNCATELISTAS = "Truncate table LISTAS_INDIVIDUALES ";
	String TRUNCATE_BA = "Truncate table LISTAS_BA ";
	String TRUNCATECONTABLES = "Truncate table CUENTAS_CONTABLES";	

	@Override
	public Boolean listasIndividuales(InputStream partidas, Date fecha)  {
		LOGGER.info("ENTRA LISTAS");

		boolean exito = false;
		BufferedReader br = new BufferedReader(new InputStreamReader(partidas));
		String line;
		SimpleDateFormat dfH = new SimpleDateFormat("dd.MM.yyyy");
		int cont33 = 0;
		int count = 0;
		int batchSize = 2000;
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		try{
			dbConnection = dataSource.getConnection();
			preparedStatement = dbConnection.prepareStatement(TRUNCATELISTAS);
			if (partidas != null) {
				preparedStatement.execute();
				dbConnection.close();
				preparedStatement.close();
			}

			dbConnection = dataSource.getConnection();
			preparedStatement = dbConnection.prepareStatement(IND);

			while ((line = br.readLine()) != null) {
				cont33++;
				String[] spl = line.split("\\t");
				if( spl != null && spl.length > 16 && spl[4].equals("33")){ 

					preparedStatement.setString(1, spl[3]);
					preparedStatement.setString(2, spl[4]);
					preparedStatement.setString(3, spl[5]);
					preparedStatement.setDate(4, new java.sql.Date( dfH.parse(spl[7]).getTime()));
					preparedStatement.setDate(5, new java.sql.Date( dfH.parse(spl[9]).getTime()));
					preparedStatement.setString(6, spl[10]);
					preparedStatement.setString(7, spl[11]);
					preparedStatement.setDouble(8, spl[12] != null ? Double.valueOf(spl[12].replace(",", "")) : 0 );
					preparedStatement.setString(9, spl[14]);
					preparedStatement.setString(10, spl[15]);
					preparedStatement.setString(11, spl[17]);
					preparedStatement.setString(12, spl[18]);
					preparedStatement.setString(13, ( spl.length > 19 && spl[19] != null ) ? (spl[12].replace(",", "")) : "" );
					preparedStatement.setDate(14, ( spl.length > 20 && spl[20] != null ) ? new java.sql.Date( dfH.parse(spl[20]).getTime()) : null);
					preparedStatement.addBatch();

					count++;
				}

				if (count % batchSize == 0) {
					LOGGER.info("EJECUTANDO BATCH CONTADOR LISTAS......" + count + " cont33 ->" + cont33);
					preparedStatement.executeBatch();
					preparedStatement.clearBatch();
					dbConnection.close();
					preparedStatement.close();
					dbConnection = dataSource.getConnection();
					preparedStatement = dbConnection.prepareStatement(IND);
					count = 0;
				}
			}

			exito = true;
			LOGGER.info("TERMINO INSERT LISTAS INDIVIDUALES :" + exito);
			LOGGER.info("Lectura excel exitosa Individuales :" + partidas + " registros :" + cont33);

			
		} catch (Exception e) {
			LOGGER.info("--Exception--" + e);

			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", dfH.format(fecha));
			mapaParametros.put("tipoLista", "Listas Individuales");
			mapaParametros.put("msg", "con error");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();
			
		} finally{
			try{
				LOGGER.info("EJECUTANDO BATCH FINAL ......" + count + " cont33 ->" + cont33);
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
				dbConnection.close();
				preparedStatement.close();
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return exito;

	}	
	@Override
	public Boolean listaBa(InputStream documentos, Date fecha) {
		LOGGER.info("ENTRA BA");

		boolean exito = false;
		BufferedReader br = new BufferedReader(new InputStreamReader(documentos));
		String line;
		SimpleDateFormat dfH = new SimpleDateFormat("dd.MM.yyyy");
		int cont33 = 0;
		int count = 0;
		int batchSize = 2000;
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;

		try{
			dbConnection = dataSource.getConnection();
			preparedStatement = dbConnection.prepareStatement(TRUNCATE_BA);
			if (documentos != null) {
				preparedStatement.execute();
				dbConnection.close();
				preparedStatement.close();
			}

			dbConnection = dataSource.getConnection();
			preparedStatement = dbConnection.prepareStatement(BA);

			while ((line = br.readLine()) != null) {
				cont33++;
				String[] spl = line.split("\\t");
				if( spl != null && spl.length > 4 && spl[4].equals("33")){ 

					preparedStatement.setString(1, spl[3]);
					preparedStatement.setString(2, spl[4]);
					preparedStatement.setString(3, spl[5]);
					preparedStatement.setDate(4, new java.sql.Date( dfH.parse(spl[7]).getTime()));
					preparedStatement.setDate(5, new java.sql.Date( dfH.parse(spl[9]).getTime()));
					preparedStatement.setString(6, spl[10]);
					preparedStatement.setString(7, spl[11]);
					preparedStatement.setDouble(8, spl[12] != null ? Double.valueOf(spl[12].replace(",", "")) : 0 );
					preparedStatement.setString(9, spl[14]);
					preparedStatement.setString(10, spl[15]);
					preparedStatement.setString(11, spl[17]);
					preparedStatement.setString(12, spl[18]);
					preparedStatement.setString(13, spl[19]);
					preparedStatement.setDate(14, new java.sql.Date( dfH.parse(spl[20]).getTime()));
					preparedStatement.addBatch();

				}

				if (++count % batchSize == 0) {
					LOGGER.info("EJECUTANDO BATCH CONTADOR ......" + count + " cont33 ->" + cont33);
					preparedStatement.executeBatch();
					preparedStatement.clearBatch();
					dbConnection.close();
					preparedStatement.close();
					dbConnection = dataSource.getConnection();
					preparedStatement = dbConnection.prepareStatement(BA);
					count = 0;
				}
			}

			exito = true;
			LOGGER.info("INSERT LISTAS BA......" + exito);
			LOGGER.info("Lectura excel Ba registros " + cont33);

		} catch (Exception e) {
			LOGGER.info("--Exception--" + e);

			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", dfH.format(fecha));
			mapaParametros.put("tipoLista", "Listas BA");
			mapaParametros.put("msg", "con error");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();
		} finally{
			try{
				LOGGER.info("EJECUTANDO BATCH FINAL ......" + count + " cont33 ->" + cont33);
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
				dbConnection.close();
				preparedStatement.close();
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return exito;

	}


	@Override
	public Boolean cuentasContablesExcel(InputStream contable ) {
		Workbook wb = null;
		boolean exito = false;

		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

		try {

			dbConnection = dataSource.getConnection();
			preparedStatement = dbConnection.prepareStatement(TRUNCATECONTABLES);
			if (contable != null) {
				preparedStatement.execute();
				dbConnection.close();
				LOGGER.info("TRUNCATE CUENTAS CONTABLES....");
			}

			Row hssfRow;
			wb = WorkbookFactory.create(contable);
			String name = "Papel de trabajo (2)";
			Sheet hssfSheet = wb.getSheet(name);
			int rows = hssfSheet.getLastRowNum();
			int cont33 = 0;
			int count = 0;
			int batchSize = 100;
			dbConnection = dataSource.getConnection();
			LOGGER.info("INSERT CUENTAS CONTABLES...");
			preparedStatement = dbConnection.prepareStatement(CONTA);
			for (int r = 90; r < rows; r++) {
				hssfRow = hssfSheet.getRow(r);

				if (hssfRow != null) {
					cont33++;
					preparedStatement.setString(1, detectarDatos(hssfRow.getCell(0)));
					preparedStatement.setString(2, detectarDatos(hssfRow.getCell(1)));
					preparedStatement.setString(3, detectarDatos(hssfRow.getCell(2)));
					preparedStatement.setString(4, detectarDatos(hssfRow.getCell(3)));
					preparedStatement.setString(5, detectarDatos(hssfRow.getCell(4)));
					preparedStatement.setString(6, detectarDatos(hssfRow.getCell(5)));
					preparedStatement.setString(7, detectarDatos(hssfRow.getCell(6)));
					preparedStatement.setString(8, detectarDatos(hssfRow.getCell(7)));
					preparedStatement.setString(9, detectarDatos(hssfRow.getCell(8)));
					Double criterioV = !detectarDats(hssfRow.getCell(9)).contentEquals("")
							? Double.parseDouble((detectarDatos(hssfRow.getCell(9))))
									: 0.0;
							preparedStatement.setInt(10, criterioV.intValue());
							preparedStatement.setString(11, detectarDatos(hssfRow.getCell(10)));
							preparedStatement.addBatch();
				}
				if (hssfRow.getCell(0) == null) {
					break;
				}
			}
			if (count % batchSize == 0) {
				preparedStatement.executeBatch();
				preparedStatement.clearBatch();
				count = 0;
			}
			preparedStatement.executeBatch();
			wb.close();
			dbConnection.close();
			exito = true;
			LOGGER.info("Lectura excel cuentas registros" + cont33);


			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", sdf.format(new Date()));
			mapaParametros.put("tipoLista", "Cuentas Contables");
			mapaParametros.put("msg", "correctamente");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();
		} catch (Exception e) {
			LOGGER.info("Falla archivo" + e.toString());
			

			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", sdf.format(new Date()));
			mapaParametros.put("tipoLista", "Cuentas Contables");
			mapaParametros.put("msg", "con error");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();

		}
		return exito;

	}

	private String detectarDatos(Cell celda) {
		if (celda == null) {
			return null;
		}else if(celda.getCachedFormulaResultType() == CellType.BLANK){
			return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.BOOLEAN){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.ERROR){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.FORMULA){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.NUMERIC){
    		String val = Double.toString(celda.getNumericCellValue());
			return val;
    	}else if(celda.getCachedFormulaResultType() == CellType.STRING){
    		return celda.getStringCellValue();
    	}else {
    		return "";
    	}
	}

	private String detectarDats(Cell celda) {
		if (celda == null) {
			return null;
		}else if(celda.getCachedFormulaResultType() == CellType.BLANK){
			return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.BOOLEAN){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.ERROR){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.FORMULA){
    		return "";
    	}else if(celda.getCachedFormulaResultType() == CellType.NUMERIC){
    		String val = Double.toString(celda.getNumericCellValue());
			return val;
    	}else if(celda.getCachedFormulaResultType() == CellType.STRING){
    		return celda.getStringCellValue();
    	}else {
    		return "";
    	}
	}

	public InputStream resumenListasIndividuales(String fecha, String fecha1, String desc, String requiredDate, Boolean compensar)
			throws SQLException, FileNotFoundException, IOException, InvalidFormatException, ParseException,
			JSchException, SftpException {

		AliasQuery query_resumen_1 = aliasQueryService.findByAlias("RESUMEN_LIBROS_BANCOS");
		AliasQuery query_resumen_2 = aliasQueryService.findByAlias("RESUMEN_DIAS");
		AliasQuery query_lista_1 = aliasQueryService.findByAlias("RESUMEN_LISTA_UNO");
		AliasQuery query_lista_2 = aliasQueryService.findByAlias("RESUMEN_LISTA_DOS");
		AliasQuery query_lista_3 = aliasQueryService.findByAlias("RESUMEN_LISTA_TRES");
		AliasQuery query_lista_4 = aliasQueryService.findByAlias("RESUMEN_LISTA_CUATRO");

		String cadena = compensar ? " where td.bcomp is null " : "";
		query_resumen_2.setQuery(query_resumen_2.getQuery().replace(":cadena:", cadena));
		
		String cadena2 = compensar ? " where td.bcomp is null " : "";
		query_resumen_1.setQuery(query_resumen_1.getQuery().replace(":cadena:", cadena2));
		
		FileInputStream fis = null;
		Workbook wb = null;

		String ruta_lista = loadProperties.getProperty("resumen", "ruta.resumen");
		
		fis = new FileInputStream(ruta_lista);

		LOGGER.info("--RUTA-----"+fis);

		wb = WorkbookFactory.create(fis);
		Row row;
		Sheet sh = wb.getSheet("Resumen 2");
		Sheet sh1 = wb.getSheet("Resumen 1");
		Sheet sh2 = wb.getSheet("Listas 1");
		Sheet sh3 = wb.getSheet("Listas 2");
		Sheet sh4 = wb.getSheet("Listas 3");
		Sheet sh5 = wb.getSheet("Listas 4");
		Sheet sh6 = wb.getSheet("COMENTARIOS");

		int noOfRows = sh.getLastRowNum();
		LOGGER.info(Integer.toString(noOfRows));

		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		dbConnection = dataSource.getConnection();
		
		preparedStatement = dbConnection.prepareStatement(query_resumen_2.getQuery());
		preparedStatement.setString(1, fecha);
		ResultSet rs = preparedStatement.executeQuery();

		preparedStatement = dbConnection.prepareStatement(query_resumen_1.getQuery());
		preparedStatement.setString(1, fecha);
		ResultSet rs1 = preparedStatement.executeQuery();

		preparedStatement = dbConnection.prepareStatement(query_lista_1.getQuery());
		preparedStatement.setString(1, fecha1);
		ResultSet rs2 = preparedStatement.executeQuery();

		preparedStatement = dbConnection.prepareStatement(query_lista_2.getQuery());
		preparedStatement.setString(1, fecha1);
		ResultSet rs3 = preparedStatement.executeQuery();

		preparedStatement = dbConnection.prepareStatement(query_lista_3.getQuery());
		preparedStatement.setString(1, fecha1);
		ResultSet rs4 = preparedStatement.executeQuery();

		preparedStatement = dbConnection.prepareStatement(query_lista_4.getQuery());
		preparedStatement.setString(1, fecha1);
		ResultSet rs5 = preparedStatement.executeQuery();

		LOGGER.info("PROCESANDO RESUMEN CONCILIACION BANCARIA " + fecha);
		LOGGER.info("-------------------------------------------------");


		int r = 4;
		int r1 = 4;
		int r2 = 4;
		int r3 = 4;
		int r4 = 4;
		int r5 = 4;

		CellStyle styleCtrlTxt = sh.getRow(0).getCell(10).getCellStyle();
		CellStyle styleCtrlNum = sh.getRow(0).getCell(11).getCellStyle();
		CellStyle styleClasifTxt = sh.getRow(1).getCell(10).getCellStyle();
		CellStyle styleClasifNum = sh.getRow(1).getCell(11).getCellStyle();
		CellStyle styleSubTxt = sh.getRow(2).getCell(10).getCellStyle();
		CellStyle styleSubNum = sh.getRow(2).getCell(11).getCellStyle();
		CellStyle styleTotalTxt = sh.getRow(3).getCell(10).getCellStyle();
		CellStyle styleTotalNum = sh.getRow(3).getCell(11).getCellStyle();
		CellStyle styleCtrlTxt2 = sh.getRow(4).getCell(10).getCellStyle();
		CellStyle styleCtrlNum2 = sh.getRow(4).getCell(11).getCellStyle();

		CellStyle styleCtrlInt = sh.getRow(0).getCell(13).getCellStyle();
		CellStyle styleClasifInt = sh.getRow(1).getCell(13).getCellStyle();
		CellStyle styleSubInt = sh.getRow(2).getCell(13).getCellStyle();
		CellStyle styleTotalInt = sh.getRow(3).getCell(13).getCellStyle();
		CellStyle styleCtrlInt2 = sh.getRow(4).getCell(13).getCellStyle();

		CellStyle styleRed = sh.getRow(1).getCell(12).getCellStyle();
		CellStyle styleFecha = sh.getRow(2).getCell(12).getCellStyle();
		//CellStyle styleEnc1 = sh.getRow(5).getCell(1).getCellStyle();

		row = sh6.createRow(1);
		Cell resumen1 = row.createCell(0);
		resumen1.setCellValue(fecha);

		row = sh6.createRow(3);
		Cell resumen2 = row.createCell(0);
		resumen2.setCellValue(fecha1);

		row = sh6.createRow(5);
		Cell res = row.createCell(0);
		res.setCellValue(desc);

		int rowCtrl = 0;
		int rowClasif = 0;
		int rowCtrlSum = 0;
		int rowClasifSum = 0;

		int rowCtrlSum2 = 0;
		int rowClasifSum2 = 0;
		int rowCtrl1 = 0;
		int rowClasif1 = 0;

		//int rowCtrlL1 = 0;
		//int rowCtrlL2 = 0;

		int count = 0;
		int count1 = 0;
		int count2 = 0;
		int count3 = 0;
		int count4 = 0;
		int count5 = 0;

		String controlAnt = "";
		String clasificacionAnt = "";

		String controlAnt1 = "";
		String clasificacionAnt1 = "";

		double ctrlSumDia0 = 0;
		double clasifSumDia0 = 0;
		double totalSumDia0 = 0;

		double ctrlSumDia0Num = 0;
		double clasifSumDia0Num = 0;
		double totalSumDia0Num = 0;

		double ctrlSumDia1 = 0;
		double clasifSumDia1 = 0;
		double totalSumDia1 = 0;

		double ctrlSumDia1Num = 0;
		double clasifSumDia1Num = 0;
		double totalSumDia1Num = 0;

		double ctrlSumDia7 = 0;
		double clasifSumDia7 = 0;
		double totalSumDia7 = 0;

		double ctrlSumDia7Num = 0;
		double clasifSumDia7Num = 0;
		double totalSumDia7Num = 0;

		double ctrlSumTotal = 0;
		double clasifSumTotal = 0;
		double totalSumTotal = 0;
		LOGGER.info("-------");
		double ctrlSumDTotalNum = 0;
		double clasifSumDiaTotalNum = 0;
		double totalSumDiaTotalNum = 0;

		double ctrlSumBanco = 0;
		double clasifSumBanco = 0;
		double sumBancoTotal = 0;

		double ctrlSumBancoNum = 0;
		double clasifSumBancoNum = 0;
		double sumBancoTotalNum = 0;

		double ctrlSumLibro = 0;
		double clasifSumLibro = 0;
		double sumLibroTotal = 0;

		double ctrlSumLibroNum = 0;
		double clasifSumLibroNum = 0;
		double sumLibroTotalNum = 0;

		double ctrlSumTotal1 = 0;
		double clasifSumTotal1 = 0;
		double totalSumTotal1 = 0;

		double ctrlSumTotal1Num = 0;
		double clasifSumTotal1Num = 0;
		double totalSumTotal1Num = 0;

		long tInicio = System.currentTimeMillis();
		LOGGER.info("PROCESANDO RESUMEN 1 " + fecha+" --- ");
		while (rs.next()) {

			String control = rs.getString("control");
			String clasificacion = rs.getString("clasificacion");

			if (clasificacion != null && !clasificacion.equals(clasificacionAnt)) {

				if (count > 0) {
					r++;
					rowClasifSum = r;
				}

			}


			if (!control.equals(controlAnt)) {

				if (count > 0) {
					row = sh.createRow(rowCtrl);
					Cell cellCtrl = row.createCell(0);
					cellCtrl.setCellValue(controlAnt);
					cellCtrl.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia0 = row.createCell(1);
					cellSumCtrlDia0.setCellValue(" ");
					cellSumCtrlDia0.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia0Num = row.createCell(2);
					cellSumCtrlDia0Num.setCellValue(" ");
					cellSumCtrlDia0Num.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia1 = row.createCell(3);
					cellSumCtrlDia1.setCellValue(" ");
					cellSumCtrlDia1.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia1Num = row.createCell(4);
					cellSumCtrlDia1Num.setCellValue(" ");
					cellSumCtrlDia1Num.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia7 = row.createCell(5);
					cellSumCtrlDia7.setCellValue(" ");
					cellSumCtrlDia7.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlDia7Num = row.createCell(6);
					cellSumCtrlDia7Num.setCellValue(" ");
					cellSumCtrlDia7Num.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlTotal = row.createCell(7);
					cellSumCtrlTotal.setCellValue(" ");
					cellSumCtrlTotal.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlTotalNum = row.createCell(8);
					cellSumCtrlTotalNum.setCellValue(" ");
					cellSumCtrlTotalNum.setCellStyle(styleCtrlTxt);

					r++;
					rowCtrlSum = r;

					row = sh.createRow(rowCtrlSum);
					cellCtrl = row.createCell(0);
					cellCtrl.setCellValue("Total "+controlAnt);
					cellCtrl.setCellStyle(styleCtrlTxt2);

					cellSumCtrlDia0 = row.createCell(1);
					cellSumCtrlDia0.setCellValue(ctrlSumDia0);
					cellSumCtrlDia0.setCellStyle(styleCtrlNum2);

					cellSumCtrlDia0Num = row.createCell(2);
					cellSumCtrlDia0Num.setCellValue(ctrlSumDia0Num);
					cellSumCtrlDia0Num.setCellStyle(styleCtrlInt2);

					cellSumCtrlDia1 = row.createCell(3);
					cellSumCtrlDia1.setCellValue(ctrlSumDia1);
					cellSumCtrlDia1.setCellStyle(styleCtrlNum2);

					cellSumCtrlDia1Num = row.createCell(4);
					cellSumCtrlDia1Num.setCellValue(ctrlSumDia1Num);
					cellSumCtrlDia1Num.setCellStyle(styleCtrlInt2);

					cellSumCtrlDia7 = row.createCell(5);
					cellSumCtrlDia7.setCellValue(ctrlSumDia7);
					cellSumCtrlDia7.setCellStyle(styleCtrlNum2);

					cellSumCtrlDia7Num = row.createCell(6);
					cellSumCtrlDia7Num.setCellValue(ctrlSumDia7Num);
					cellSumCtrlDia7Num.setCellStyle(styleCtrlInt2);

					cellSumCtrlTotal = row.createCell(7);
					cellSumCtrlTotal.setCellValue(ctrlSumTotal);
					cellSumCtrlTotal.setCellStyle(styleCtrlNum2);

					cellSumCtrlTotalNum = row.createCell(8);
					cellSumCtrlTotalNum.setCellValue(ctrlSumDTotalNum);
					cellSumCtrlTotalNum.setCellStyle(styleCtrlInt2);

					ctrlSumDia0 = 0;
					ctrlSumDia0Num = 0;
					ctrlSumDia1 = 0;
					ctrlSumDia1Num = 0;
					ctrlSumDia7 = 0;
					ctrlSumDia7Num = 0;
					ctrlSumTotal = 0;
					ctrlSumDTotalNum = 0;

				}

				r++;
				rowCtrl = r;

			}

			if (!clasificacion.equals(clasificacionAnt)) {

				if (count > 0) {
					row = sh.createRow(rowClasif);
					Cell cellClasif = row.createCell(0);
					cellClasif.setCellValue(clasificacionAnt);
					cellClasif.setCellStyle(styleClasifTxt);

					Cell cellSumDia0 = row.createCell(1);
					cellSumDia0.setCellValue(" ");
					cellSumDia0.setCellStyle(styleClasifTxt);

					Cell cellSumDia0Num = row.createCell(2);
					cellSumDia0Num.setCellValue(" ");
					cellSumDia0Num.setCellStyle(styleClasifTxt);

					Cell cellSumDia1 = row.createCell(3);
					cellSumDia1.setCellValue(" ");
					cellSumDia1.setCellStyle(styleClasifTxt);

					Cell cellSumDia1Num = row.createCell(4);
					cellSumDia1Num.setCellValue(" ");
					cellSumDia1Num.setCellStyle(styleClasifTxt);

					Cell cellSumDia7 = row.createCell(5);
					cellSumDia7.setCellValue(" ");
					cellSumDia7.setCellStyle(styleClasifTxt);

					Cell cellSumDia7Num = row.createCell(6);
					cellSumDia7Num.setCellValue(" ");
					cellSumDia7Num.setCellStyle(styleClasifTxt);

					Cell cellSumTotal = row.createCell(7);
					cellSumTotal.setCellValue(" ");
					cellSumTotal.setCellStyle(styleClasifTxt);

					Cell cellSumTotalNum = row.createCell(8);
					cellSumTotalNum.setCellValue(" ");
					cellSumTotalNum.setCellStyle(styleClasifTxt);


					row = sh.createRow(rowClasifSum);
					cellClasif = row.createCell(0);
					cellClasif.setCellValue("Total "+clasificacionAnt);
					cellClasif.setCellStyle(styleClasifTxt);

					cellSumDia0 = row.createCell(1);
					cellSumDia0.setCellValue(clasifSumDia0);
					cellSumDia0.setCellStyle(styleClasifNum);

					cellSumDia0Num = row.createCell(2);
					cellSumDia0Num.setCellValue(clasifSumDia0Num);
					cellSumDia0Num.setCellStyle(styleClasifInt);

					cellSumDia1 = row.createCell(3);
					cellSumDia1.setCellValue(clasifSumDia1);
					cellSumDia1.setCellStyle(styleClasifNum);

					cellSumDia1Num = row.createCell(4);
					cellSumDia1Num.setCellValue(clasifSumDia1Num);
					cellSumDia1Num.setCellStyle(styleClasifInt);

					cellSumDia7 = row.createCell(5);
					cellSumDia7.setCellValue(clasifSumDia7);
					cellSumDia7.setCellStyle(styleClasifNum);

					cellSumDia7Num = row.createCell(6);
					cellSumDia7Num.setCellValue(clasifSumDia7Num);
					cellSumDia7Num.setCellStyle(styleClasifInt);

					cellSumTotal = row.createCell(7);
					cellSumTotal.setCellValue(clasifSumTotal);
					cellSumTotal.setCellStyle(styleClasifNum);

					cellSumTotalNum = row.createCell(8);
					cellSumTotalNum.setCellValue(clasifSumDiaTotalNum);
					cellSumTotalNum.setCellStyle(styleClasifInt);					

					clasifSumDia0Num = 0;
					clasifSumDia0 = 0;
					clasifSumDia1 = 0;
					clasifSumDia1Num = 0;
					clasifSumDia7 = 0;
					clasifSumDia7Num = 0;
					clasifSumTotal = 0;
					clasifSumDiaTotalNum = 0;

				}

				r++;
				rowClasif = r;
			}

			r++;
			row = sh.createRow(r);
			LOGGER.info("primis-"+r);

			Cell cellSub = row.createCell(0);
			cellSub.setCellValue(rs.getString("subclasificacion"));
			cellSub.setCellStyle(styleSubTxt);
			LOGGER.info(rs.getString("subclasificacion"));
			double delDia = rs.getDouble("del_dia");
			Cell cellDia0 = row.createCell(1);
			cellDia0.setCellValue(delDia);
			cellDia0.setCellStyle(styleSubNum);
			clasifSumDia0 += delDia;
			ctrlSumDia0 += delDia;
			totalSumDia0 += delDia;

			double n0 = rs.getDouble("n0");
			Cell cellN0 = row.createCell(2);
			cellN0.setCellValue(n0);
			cellN0.setCellStyle(styleSubInt);
			ctrlSumDia0Num += n0;
			clasifSumDia0Num += n0;
			totalSumDia0Num += n0;

			double unoSiete = rs.getDouble("uno_7");
			Cell cellUno7 = row.createCell(3);
			cellUno7.setCellValue(unoSiete);
			cellUno7.setCellStyle(styleSubNum);
			ctrlSumDia1 += unoSiete;
			clasifSumDia1 += unoSiete;
			totalSumDia1 += unoSiete;

			double n1 = rs.getDouble("n1");
			Cell cellN1 = row.createCell(4);
			cellN1.setCellValue(n1);
			cellN1.setCellStyle(styleSubInt);
			ctrlSumDia1Num += n1;
			clasifSumDia1Num += n1;
			totalSumDia1Num += n1;

			double masSiete = rs.getDouble("mas_7");
			Cell cellmasSiete = row.createCell(5);
			cellmasSiete.setCellValue(masSiete);
			cellmasSiete.setCellStyle(styleSubNum);
			ctrlSumDia7 += masSiete;
			clasifSumDia7 += masSiete;
			totalSumDia7 += masSiete;

			double n2 = rs.getDouble("n2");
			Cell celln2 = row.createCell(6);
			celln2.setCellValue(n2);
			celln2.setCellStyle(styleSubInt);
			ctrlSumDia7Num += n2;
			clasifSumDia7Num += n2;
			totalSumDia7Num += n2;

			double totalImporte = rs.getDouble("total_importe");
			Cell totalIMP = row.createCell(7);
			totalIMP.setCellValue(totalImporte);
			totalIMP.setCellStyle(styleSubNum);
			ctrlSumTotal += totalImporte;
			clasifSumTotal += totalImporte;
			totalSumTotal += totalImporte;
			LOGGER.info(rs.getString("subclasificacion"));
			double totalNum3 = rs.getDouble("total_n3");
			Cell totalN3 = row.createCell(8);
			totalN3.setCellValue(totalNum3);
			totalN3.setCellStyle(styleSubInt);
			ctrlSumDTotalNum += totalNum3;
			clasifSumDiaTotalNum += totalNum3;
			totalSumDiaTotalNum += totalNum3;
			LOGGER.info("" + rs.getDouble("total_n3"));

			controlAnt = control;
			clasificacionAnt = clasificacion;
			count++;

		}

		row = sh.createRow(rowCtrl);
		Cell cellCtrl = row.createCell(0);
		cellCtrl.setCellValue(controlAnt);
		cellCtrl.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia0 = row.createCell(1);
		cellSumCtrlDia0.setCellValue(" ");
		cellSumCtrlDia0.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia0Num = row.createCell(2);
		cellSumCtrlDia0Num.setCellValue(" ");
		cellSumCtrlDia0Num.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia1 = row.createCell(3);
		cellSumCtrlDia1.setCellValue(" ");
		cellSumCtrlDia1.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia1Num = row.createCell(4);
		cellSumCtrlDia1Num.setCellValue(" ");
		cellSumCtrlDia1Num.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia7 = row.createCell(5);
		cellSumCtrlDia7.setCellValue(" ");
		cellSumCtrlDia7.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlDia7Num = row.createCell(6);
		cellSumCtrlDia7Num.setCellValue(" ");
		cellSumCtrlDia7Num.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlTotal = row.createCell(7);
		cellSumCtrlTotal.setCellValue(" ");
		cellSumCtrlTotal.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlTotalNum = row.createCell(8);
		cellSumCtrlTotalNum.setCellValue(" ");
		cellSumCtrlTotalNum.setCellStyle(styleCtrlTxt);

		row = sh.createRow(rowClasif);
		Cell cellClasif = row.createCell(0);
		cellClasif.setCellValue(clasificacionAnt);
		cellClasif.setCellStyle(styleClasifTxt);

		Cell cellSumDia0 = row.createCell(1);
		cellSumDia0.setCellValue(" ");
		cellSumDia0.setCellStyle(styleClasifTxt);

		Cell cellSumDia0Num = row.createCell(2);
		cellSumDia0Num.setCellValue(" ");
		cellSumDia0Num.setCellStyle(styleClasifTxt);

		Cell cellSumDia1 = row.createCell(3);
		cellSumDia1.setCellValue(" ");
		cellSumDia1.setCellStyle(styleClasifTxt);

		Cell cellSumDia1Num = row.createCell(4);
		cellSumDia1Num.setCellValue(" ");
		cellSumDia1Num.setCellStyle(styleClasifTxt);

		Cell cellSumDia7 = row.createCell(5);
		cellSumDia7.setCellValue(" ");
		cellSumDia7.setCellStyle(styleClasifTxt);

		Cell cellSumDia7Num = row.createCell(6);
		cellSumDia7Num.setCellValue(" ");
		cellSumDia7Num.setCellStyle(styleClasifTxt);

		Cell cellSumTotal = row.createCell(7);
		cellSumTotal.setCellValue(" ");
		cellSumTotal.setCellStyle(styleClasifTxt);

		Cell cellSumTotalNum = row.createCell(8);
		cellSumTotalNum.setCellValue(" ");
		cellSumTotalNum.setCellStyle(styleClasifTxt);

		r++;
		row = sh.createRow(r);
		cellClasif = row.createCell(0);
		cellClasif.setCellValue("Total "+clasificacionAnt);
		cellClasif.setCellStyle(styleClasifTxt);

		cellSumDia0 = row.createCell(1);
		cellSumDia0.setCellValue(clasifSumDia0);
		cellSumDia0.setCellStyle(styleClasifNum);

		cellSumDia0Num = row.createCell(2);
		cellSumDia0Num.setCellValue(clasifSumDia0Num);
		cellSumDia0Num.setCellStyle(styleClasifInt);

		cellSumDia1 = row.createCell(3);
		cellSumDia1.setCellValue(clasifSumDia1);
		cellSumDia1.setCellStyle(styleClasifNum);

		cellSumDia1Num = row.createCell(4);
		cellSumDia1Num.setCellValue(clasifSumDia1Num);
		cellSumDia1Num.setCellStyle(styleClasifInt);

		cellSumDia7 = row.createCell(5);
		cellSumDia7.setCellValue(clasifSumDia7);
		cellSumDia7.setCellStyle(styleClasifNum);

		cellSumDia7Num = row.createCell(6);
		cellSumDia7Num.setCellValue(clasifSumDia7Num);
		cellSumDia7Num.setCellStyle(styleClasifInt);

		cellSumTotal = row.createCell(7);
		cellSumTotal.setCellValue(clasifSumTotal);
		cellSumTotal.setCellStyle(styleClasifNum);

		cellSumTotalNum = row.createCell(8);
		cellSumTotalNum.setCellValue(clasifSumDiaTotalNum);
		cellSumTotalNum.setCellStyle(styleClasifInt);

		r++;
		row = sh.createRow(r);
		cellCtrl = row.createCell(0);
		cellCtrl.setCellValue("Total "+controlAnt);
		cellCtrl.setCellStyle(styleCtrlTxt);

		cellSumCtrlDia0 = row.createCell(1);
		cellSumCtrlDia0.setCellValue(ctrlSumDia0);
		cellSumCtrlDia0.setCellStyle(styleCtrlNum);

		cellSumCtrlDia0Num = row.createCell(2);
		cellSumCtrlDia0Num.setCellValue(ctrlSumDia0Num);
		cellSumCtrlDia0Num.setCellStyle(styleCtrlInt);

		cellSumCtrlDia1 = row.createCell(3);
		cellSumCtrlDia1.setCellValue(ctrlSumDia1);
		cellSumCtrlDia1.setCellStyle(styleCtrlNum);

		cellSumCtrlDia1Num = row.createCell(4);
		cellSumCtrlDia1Num.setCellValue(ctrlSumDia1Num);
		cellSumCtrlDia1Num.setCellStyle(styleCtrlInt);

		cellSumCtrlDia7 = row.createCell(5);
		cellSumCtrlDia7.setCellValue(ctrlSumDia7);
		cellSumCtrlDia7.setCellStyle(styleCtrlNum);

		cellSumCtrlDia7Num = row.createCell(6);
		cellSumCtrlDia7Num.setCellValue(ctrlSumDia7Num);
		cellSumCtrlDia7Num.setCellStyle(styleCtrlInt);

		cellSumCtrlTotal = row.createCell(7);
		cellSumCtrlTotal.setCellValue(ctrlSumTotal);
		cellSumCtrlTotal.setCellStyle(styleCtrlNum);

		cellSumCtrlTotalNum = row.createCell(8);
		cellSumCtrlTotalNum.setCellValue(ctrlSumDTotalNum);
		cellSumCtrlTotalNum.setCellStyle(styleCtrlInt);

		r++;
		row = sh.createRow(r++);
		Cell cellTotalTxt = row.createCell(0);
		cellTotalTxt.setCellValue("Total General");
		cellTotalTxt.setCellStyle(styleTotalTxt);

		Cell cellTotalDia0 = row.createCell(1);
		cellTotalDia0.setCellValue(totalSumDia0);
		cellTotalDia0.setCellStyle(styleTotalNum);

		Cell cellTotalDia0Num = row.createCell(2);
		cellTotalDia0Num.setCellValue(totalSumDia0Num);
		cellTotalDia0Num.setCellStyle(styleTotalInt);

		Cell cellTotalDia1 = row.createCell(3);
		cellTotalDia1.setCellValue(totalSumDia1);
		cellTotalDia1.setCellStyle(styleTotalNum);

		Cell cellTotalDia1Num = row.createCell(4);
		cellTotalDia1Num.setCellValue(totalSumDia1Num);
		cellTotalDia1Num.setCellStyle(styleTotalInt);

		Cell cellTotalDia7 = row.createCell(5);
		cellTotalDia7.setCellValue(totalSumDia7);
		cellTotalDia7.setCellStyle(styleTotalNum);

		Cell cellTotalDia7Num = row.createCell(6);
		cellTotalDia7Num.setCellValue(totalSumDia7Num);
		cellTotalDia7Num.setCellStyle(styleTotalInt);

		Cell cellTotal = row.createCell(7);
		cellTotal.setCellValue(totalSumTotal);
		cellTotal.setCellStyle(styleTotalNum);

		Cell cellTotalNum = row.createCell(8);
		cellTotalNum.setCellValue(totalSumDiaTotalNum);
		cellTotalNum.setCellStyle(styleTotalInt);
		LOGGER.info("Finalizo RESUMEN 1 " + fecha);
		LOGGER.info("----------------------------");
		LOGGER.info("Inicio RESUMEN 2 " + fecha);
		while (rs1.next()) {

			String control1 = rs1.getString("control");
			String clasificacion1 = rs1.getString("clasificacion");

			if (!clasificacion1.equals(clasificacionAnt1)) {

				if (count1> 0) {
					r1++;
					rowClasifSum2 = r1;
				}

			}
			if (!control1.equals(controlAnt1)) {

				if (count1 > 0) {
					row = sh1.createRow(rowCtrl1);
					Cell cellCtrl1 = row.createCell(0);
					cellCtrl1.setCellValue(controlAnt1);
					cellCtrl1.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlBanco = row.createCell(1);
					cellSumCtrlBanco.setCellValue(" ");
					cellSumCtrlBanco.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlBancoNum = row.createCell(2);
					cellSumCtrlBancoNum.setCellValue(" ");
					cellSumCtrlBancoNum.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlLibro = row.createCell(3);
					cellSumCtrlLibro.setCellValue(" ");
					cellSumCtrlLibro.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlLibroNum = row.createCell(4);
					cellSumCtrlLibroNum.setCellValue(" ");
					cellSumCtrlLibroNum.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlTotal1 = row.createCell(5);
					cellSumCtrlTotal1.setCellValue(" ");
					cellSumCtrlTotal1.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlTotal1Num = row.createCell(6);
					cellSumCtrlTotal1Num.setCellValue(" ");
					cellSumCtrlTotal1Num.setCellStyle(styleCtrlTxt);

					r1++;
					rowCtrlSum2= r1;

					row = sh1.createRow(rowCtrlSum2);
					cellCtrl1 = row.createCell(0);
					cellCtrl1.setCellValue("Total "+controlAnt1);
					cellCtrl1.setCellStyle(styleCtrlTxt);

					cellSumCtrlBanco = row.createCell(1);
					cellSumCtrlBanco.setCellValue(ctrlSumBanco);
					cellSumCtrlBanco.setCellStyle(styleCtrlNum);

					cellSumCtrlBancoNum = row.createCell(2);
					cellSumCtrlBancoNum.setCellValue(ctrlSumBancoNum);
					cellSumCtrlBancoNum.setCellStyle(styleCtrlInt);

					cellSumCtrlLibro = row.createCell(3);
					cellSumCtrlLibro.setCellValue(ctrlSumLibro);
					cellSumCtrlLibro.setCellStyle(styleCtrlNum);

					cellSumCtrlLibroNum = row.createCell(4);
					cellSumCtrlLibroNum.setCellValue(ctrlSumLibroNum);
					cellSumCtrlLibroNum.setCellStyle(styleCtrlInt);

					cellSumCtrlTotal1 = row.createCell(5);
					cellSumCtrlTotal1.setCellValue(ctrlSumTotal1);
					cellSumCtrlTotal1.setCellStyle(styleCtrlNum);

					cellSumCtrlTotal1Num = row.createCell(6);
					cellSumCtrlTotal1Num.setCellValue(ctrlSumTotal1Num);
					cellSumCtrlTotal1Num.setCellStyle(styleCtrlInt);


					ctrlSumBanco = 0;
					ctrlSumBancoNum = 0;
					ctrlSumLibro = 0;
					ctrlSumLibroNum = 0;
					ctrlSumTotal1 = 0;
					ctrlSumTotal1Num = 0;

					;

				}

				r1++;
				rowCtrl1 = r1;

			}

			if (!clasificacion1.equals(clasificacionAnt1)) {

				if (count1 > 0) {
					row = sh1.createRow(rowClasif1);
					Cell cellClasif1 = row.createCell(0);
					cellClasif1.setCellValue(clasificacionAnt1);
					cellClasif1.setCellStyle(styleClasifTxt);

					Cell cellSumBanco = row.createCell(1);
					cellSumBanco.setCellValue(" ");
					cellSumBanco.setCellStyle(styleClasifTxt);

					Cell cellBancoNum = row.createCell(2);
					cellBancoNum.setCellValue(" ");
					cellBancoNum.setCellStyle(styleClasifTxt);

					Cell cellSumLibro = row.createCell(3);
					cellSumLibro.setCellValue(" ");
					cellSumLibro.setCellStyle(styleClasifTxt);

					Cell cellSumLibroNum = row.createCell(4);
					cellSumLibroNum.setCellValue(" ");
					cellSumLibroNum.setCellStyle(styleClasifTxt);

					Cell cellSumTotal1 = row.createCell(5);
					cellSumTotal1.setCellValue(" ");
					cellSumTotal1.setCellStyle(styleClasifTxt);

					Cell cellSumTotal1Num = row.createCell(6);
					cellSumTotal1Num.setCellValue(" ");
					cellSumTotal1Num.setCellStyle(styleClasifTxt);


					row = sh1.createRow(rowClasifSum2);

					cellClasif1 = row.createCell(0);
					cellClasif1.setCellValue("Total "+clasificacionAnt1);
					cellClasif1.setCellStyle(styleClasifTxt);

					cellSumBanco = row.createCell(1);
					cellSumBanco.setCellValue(clasifSumBanco);
					cellSumBanco.setCellStyle(styleClasifNum);

					cellBancoNum = row.createCell(2);
					cellBancoNum.setCellValue(clasifSumBancoNum);
					cellBancoNum.setCellStyle(styleClasifInt);

					cellSumLibro = row.createCell(3);
					cellSumLibro.setCellValue(clasifSumLibro);
					cellSumLibro.setCellStyle(styleClasifNum);

					cellSumLibroNum = row.createCell(4);
					cellSumLibroNum.setCellValue(clasifSumLibroNum);
					cellSumLibroNum.setCellStyle(styleClasifInt);

					cellSumTotal1 = row.createCell(5);
					cellSumTotal1.setCellValue(clasifSumTotal1);
					cellSumTotal1.setCellStyle(styleClasifNum);

					cellSumTotal1Num = row.createCell(6);
					cellSumTotal1Num.setCellValue(clasifSumTotal1Num);
					cellSumTotal1Num.setCellStyle(styleClasifInt);

					clasifSumBanco = 0;
					clasifSumBancoNum = 0;
					clasifSumLibro = 0;
					clasifSumLibroNum = 0;
					clasifSumTotal1 = 0;
					clasifSumTotal1Num = 0;

				}

				r1++;
				rowClasif1 = r1;
			}

			r1++;
			row = sh1.createRow(r1);

			Cell cellSub1 = row.createCell(0);
			cellSub1.setCellValue(rs1.getString("subclasificacion"));
			cellSub1.setCellStyle(styleSubTxt);

			double banco = rs1.getDouble("Banco");
			Cell cellBanco = row.createCell(1);
			cellBanco.setCellValue(banco);
			cellBanco.setCellStyle(styleSubNum);
			clasifSumBanco += banco;
			ctrlSumBanco += banco;
			sumBancoTotal += banco;

			double n01 = rs1.getDouble("n0");
			Cell cellN01 = row.createCell(2);
			cellN01.setCellValue(n01);
			cellN01.setCellStyle(styleSubInt);
			ctrlSumBancoNum += n01;
			clasifSumBancoNum += n01;
			sumBancoTotalNum += n01;

			double libro = rs1.getDouble("Libro");
			Cell cellLibro = row.createCell(3);
			cellLibro.setCellValue(libro);
			cellLibro.setCellStyle(styleSubNum);
			ctrlSumLibro += libro;
			clasifSumLibro += libro;
			sumLibroTotal += libro;

			double n1L = rs1.getDouble("n1");
			Cell cellN1L = row.createCell(4);
			cellN1L.setCellValue(n1L);
			cellN1L.setCellStyle(styleSubInt);
			ctrlSumLibroNum += n1L;
			clasifSumLibroNum += n1L;
			sumLibroTotalNum += n1L;

			double totalImporte1 = rs1.getDouble("total_importe");
			Cell totalIMP1 = row.createCell(5);
			totalIMP1.setCellValue(totalImporte1);
			totalIMP1.setCellStyle(styleSubNum);
			ctrlSumTotal1 += totalImporte1;
			clasifSumTotal1 += totalImporte1;
			totalSumTotal1 += totalImporte1;

			double totalNum1 = rs1.getDouble("total_n3");
			Cell totalN1 = row.createCell(6);
			totalN1.setCellValue(totalNum1);
			totalN1.setCellStyle(styleSubInt);
			ctrlSumTotal1Num += totalNum1;
			clasifSumTotal1Num += totalNum1;
			totalSumTotal1Num += totalNum1;

			controlAnt1 = control1;
			clasificacionAnt1 = clasificacion1;
			count1++;

		}
		row = sh1.createRow(rowCtrl1);
		Cell cellCtrl1 = row.createCell(0);
		cellCtrl1.setCellValue(controlAnt1);
		cellCtrl1.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlBanco = row.createCell(1);
		cellSumCtrlBanco.setCellValue(" ");
		cellSumCtrlBanco.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlBancoNum = row.createCell(2);
		cellSumCtrlBancoNum.setCellValue(" ");
		cellSumCtrlBancoNum.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlLibro = row.createCell(3);
		cellSumCtrlLibro.setCellValue(" ");
		cellSumCtrlLibro.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlLibroNum = row.createCell(4);
		cellSumCtrlLibroNum.setCellValue(" ");
		cellSumCtrlLibroNum.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlTotal1 = row.createCell(5);
		cellSumCtrlTotal1.setCellValue(" ");
		cellSumCtrlTotal1.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlTotal1Num = row.createCell(6);
		cellSumCtrlTotal1Num.setCellValue(" ");
		cellSumCtrlTotal1Num.setCellStyle(styleCtrlTxt);

		row = sh1.createRow(rowClasif1);
		Cell cellClasif1 = row.createCell(0);
		cellClasif1.setCellValue(clasificacionAnt1);
		cellClasif1.setCellStyle(styleClasifTxt);

		Cell cellSumBanco = row.createCell(1);
		cellSumBanco.setCellValue(" ");
		cellSumBanco.setCellStyle(styleClasifTxt);

		Cell cellBancoNum = row.createCell(2);
		cellBancoNum.setCellValue(" ");
		cellBancoNum.setCellStyle(styleClasifTxt);

		Cell cellSumLibro = row.createCell(3);
		cellSumLibro.setCellValue(" ");
		cellSumLibro.setCellStyle(styleClasifTxt);

		Cell cellSumLibroNum = row.createCell(4);
		cellSumLibroNum.setCellValue(" ");
		cellSumLibroNum.setCellStyle(styleClasifTxt);

		Cell cellSumTotal1 = row.createCell(5);
		cellSumTotal1.setCellValue(" ");
		cellSumTotal1.setCellStyle(styleClasifTxt);

		Cell cellSumTotal1Num = row.createCell(6);
		cellSumTotal1Num.setCellValue(" ");
		cellSumTotal1Num.setCellStyle(styleClasifTxt);

		r1++;
		row = sh1.createRow(r1);
		cellClasif1 = row.createCell(0);
		cellClasif1.setCellValue("Total "+ clasificacionAnt1);
		cellClasif1.setCellStyle(styleClasifTxt);

		cellSumBanco = row.createCell(1);
		cellSumBanco.setCellValue(clasifSumBanco);
		cellSumBanco.setCellStyle(styleClasifNum);

		cellBancoNum = row.createCell(2);
		cellBancoNum.setCellValue(clasifSumBancoNum);
		cellBancoNum.setCellStyle(styleClasifInt);

		cellSumLibro = row.createCell(3);
		cellSumLibro.setCellValue(clasifSumLibro);
		cellSumLibro.setCellStyle(styleClasifNum);

		cellSumLibroNum = row.createCell(4);
		cellSumLibroNum.setCellValue(clasifSumLibroNum);
		cellSumLibroNum.setCellStyle(styleClasifInt);

		cellSumTotal1 = row.createCell(5);
		cellSumTotal1.setCellValue(clasifSumTotal1);
		cellSumTotal1.setCellStyle(styleClasifNum);

		cellSumTotal1Num = row.createCell(6);
		cellSumTotal1Num.setCellValue(clasifSumTotal1Num);
		cellSumTotal1Num.setCellStyle(styleClasifInt);

		r1++;

		row = sh1.createRow(r1);
		cellCtrl1 = row.createCell(0);
		cellCtrl1.setCellValue("Total "+controlAnt1);
		cellCtrl1.setCellStyle(styleCtrlTxt);

		cellSumCtrlBanco = row.createCell(1);
		cellSumCtrlBanco.setCellValue(ctrlSumBanco);
		cellSumCtrlBanco.setCellStyle(styleCtrlNum);

		cellSumCtrlBancoNum = row.createCell(2);
		cellSumCtrlBancoNum.setCellValue(ctrlSumBancoNum);
		cellSumCtrlBancoNum.setCellStyle(styleCtrlInt);

		cellSumCtrlLibro = row.createCell(3);
		cellSumCtrlLibro.setCellValue(ctrlSumLibro);
		cellSumCtrlLibro.setCellStyle(styleCtrlNum);

		cellSumCtrlLibroNum = row.createCell(4);
		cellSumCtrlLibroNum.setCellValue(ctrlSumLibroNum);
		cellSumCtrlLibroNum.setCellStyle(styleCtrlInt);

		cellSumCtrlTotal1 = row.createCell(5);
		cellSumCtrlTotal1.setCellValue(ctrlSumTotal1);
		cellSumCtrlTotal1.setCellStyle(styleCtrlNum);

		cellSumCtrlTotal1Num = row.createCell(6);
		cellSumCtrlTotal1Num.setCellValue(ctrlSumTotal1Num);
		cellSumCtrlTotal1Num.setCellStyle(styleCtrlInt);


		r1++;
		row = sh1.createRow(r1++);

		Cell cellTotalTxt1 = row.createCell(0);
		cellTotalTxt1.setCellValue("Total General");
		cellTotalTxt1.setCellStyle(styleTotalTxt);

		Cell cellTotalBanco = row.createCell(1);
		cellTotalBanco.setCellValue(sumBancoTotal);
		cellTotalBanco.setCellStyle(styleTotalNum);

		Cell cellTotalBancoNum = row.createCell(2);
		cellTotalBancoNum.setCellValue(sumBancoTotalNum);
		cellTotalBancoNum.setCellStyle(styleTotalInt);

		Cell cellTotalLibro = row.createCell(3);
		cellTotalLibro.setCellValue(sumLibroTotal);
		cellTotalLibro.setCellStyle(styleTotalNum);

		Cell cellTotalLibroNum = row.createCell(4);
		cellTotalLibroNum.setCellValue(sumLibroTotalNum);
		cellTotalLibroNum.setCellStyle(styleTotalInt);

		Cell cellTotal1 = row.createCell(5);
		cellTotal1.setCellValue(totalSumTotal1);
		cellTotal1.setCellStyle(styleTotalNum);

		Cell cellTotal1Num = row.createCell(6);
		cellTotal1Num.setCellValue(totalSumTotal1Num);
		cellTotal1Num.setCellStyle(styleTotalInt);

		LOGGER.info("Finalizo RESUMEN 2 " + fecha);
		LOGGER.info("----------------------------");
		LOGGER.info("Inicia lista 1 " + fecha+" --");
		while (rs2.next()) {

			if (count2 > 0) {

				Cell cellCuenta = row.createCell(0);
				cellCuenta.setCellStyle(styleSubTxt);

				Cell cellFechaOrigen = row.createCell(1);
				cellFechaOrigen.setCellStyle(styleFecha);

				Cell cellImporte = row.createCell(2);
				cellImporte.setCellStyle(styleSubNum);

				Cell cellConcepto = row.createCell(3);
				cellConcepto.setCellStyle(styleSubTxt);

				Cell cellFechaCompromiso = row.createCell(4);
				cellFechaCompromiso.setCellStyle(styleFecha);

			}
			r2++;
			row = sh2.createRow(r2);

			Cell cellCuenta = row.createCell(0);
			cellCuenta.setCellValue(rs2.getString("cuenta"));
			cellCuenta.setCellStyle(styleSubTxt);

			Cell cellFechaOrigen = row.createCell(1);
			cellFechaOrigen.setCellValue(rs2.getDate("fecha_doc"));
			cellFechaOrigen.setCellStyle(styleFecha);

			Cell cellImporte = row.createCell(2);
			cellImporte.setCellValue(rs2.getDouble("importe"));
			cellImporte.setCellStyle(styleSubNum);

			Cell cellConcepto = row.createCell(3);
			cellConcepto.setCellValue(rs2.getString("denominacion"));
			cellConcepto.setCellStyle(styleSubTxt);

			double dias = rs2.getDouble("dias");
			if (dias > 90) {
				Cell cellFechaCompromiso = row.createCell(4);
				cellFechaCompromiso.setCellValue(rs2.getDate("fecha_compromiso"));
				cellFechaCompromiso.setCellStyle(styleRed);
			} else {
				Cell cellFechaCompromiso = row.createCell(4);
				cellFechaCompromiso.setCellValue(rs2.getDate("fecha_compromiso"));
				cellFechaCompromiso.setCellStyle(styleFecha);
			}

		}
		LOGGER.info("Finalizo lista 1 " + fecha);
		LOGGER.info("----------------------------");
		LOGGER.info("Inicia lista 2 " + fecha);
		r2++;
		row = sh2.createRow(r2++);

		Cell cellCuenta = row.createCell(0);
		cellCuenta.setCellStyle(styleSubTxt);

		Cell cellFechaOrigen = row.createCell(1);
		cellFechaOrigen.setCellStyle(styleFecha);

		Cell cellImporte = row.createCell(2);
		cellImporte.setCellStyle(styleSubNum);

		Cell cellConcepto = row.createCell(3);
		cellConcepto.setCellStyle(styleSubTxt);

		Cell cellFechaCompromiso = row.createCell(4);
		cellFechaCompromiso.setCellStyle(styleFecha);

		LOGGER.info("Finalizo lista 2 " + fecha);
		LOGGER.info("----------------------------");
		LOGGER.info("Inicia lista 3 " + fecha);

		while (rs3.next()) {

			if (count3 > 0) {

				Cell cellCuenta1 = row.createCell(0);
				cellCuenta1.setCellStyle(styleSubTxt);

				Cell cellFechaOrigen1 = row.createCell(1);
				cellFechaOrigen1.setCellStyle(styleFecha);

				Cell cellImporte1 = row.createCell(2);
				cellImporte1.setCellStyle(styleSubNum);

				Cell cellConcepto1 = row.createCell(3);
				cellConcepto1.setCellStyle(styleSubTxt);

				Cell cellFechaCompromiso1 = row.createCell(4);
				cellFechaCompromiso1.setCellStyle(styleFecha);

			}
			r3++;
			row = sh3.createRow(r3);

			Cell cellCuenta1 = row.createCell(0);
			cellCuenta1.setCellValue(rs3.getString("cuenta_contable"));
			cellCuenta1.setCellStyle(styleSubTxt);

			Cell cellFechaOrigen1 = row.createCell(1);
			cellFechaOrigen1.setCellValue(rs3.getDate("fecha_doc"));
			cellFechaOrigen1.setCellStyle(styleFecha);

			Cell cellImporte1 = row.createCell(2);
			cellImporte1.setCellValue(rs3.getDouble("importe"));
			cellImporte1.setCellStyle(styleSubNum);

			Cell cellConcepto1 = row.createCell(3);
			cellConcepto1.setCellValue(rs3.getString("denominacion"));
			cellConcepto1.setCellStyle(styleSubTxt);

			double dias = rs3.getDouble("dias");
			if (dias > 90) {
				Cell cellFechaCompromiso1 = row.createCell(4);
				cellFechaCompromiso1.setCellValue(rs3.getDate("fecha_compromiso"));
				cellFechaCompromiso1.setCellStyle(styleRed);
			} else {
				Cell cellFechaCompromiso1 = row.createCell(4);
				cellFechaCompromiso1.setCellValue(rs3.getDate("fecha_compromiso"));
				cellFechaCompromiso1.setCellStyle(styleFecha);
			}

		}
		LOGGER.info("Finalizo lista 3 " + fecha);
		LOGGER.info("----------------------------");
		LOGGER.info("Inicia lista 4 " + fecha);

		r3++;
		row = sh3.createRow(r3);
		Cell cellCuenta1 = row.createCell(0);
		cellCuenta1.setCellStyle(styleSubTxt);

		Cell cellFechaOrigen1 = row.createCell(1);
		cellFechaOrigen1.setCellStyle(styleFecha);

		Cell cellImporte1 = row.createCell(2);
		cellImporte1.setCellStyle(styleSubNum);

		Cell cellConcepto1 = row.createCell(3);
		cellConcepto1.setCellStyle(styleSubTxt);

		Cell cellFechaCompromiso1 = row.createCell(4);
		cellFechaCompromiso1.setCellStyle(styleFecha);

		while (rs4.next()) {

			if (count4 > 0) {

				Cell cellCuenta2 = row.createCell(0);
				cellCuenta2.setCellStyle(styleSubTxt);

				Cell cellFechaOrigen2 = row.createCell(1);
				cellFechaOrigen2.setCellStyle(styleFecha);

				Cell cellImporte2 = row.createCell(2);
				cellImporte2.setCellStyle(styleSubNum);

				Cell cellConcepto2 = row.createCell(3);
				cellConcepto2.setCellStyle(styleSubTxt);

				Cell cellFechaCompromiso2 = row.createCell(4);
				cellFechaCompromiso2.setCellStyle(styleFecha);

			}
			r4++;
			row = sh4.createRow(r4);

			Cell cellCuenta2 = row.createCell(0);
			cellCuenta2.setCellValue(rs4.getString("cuenta_contable"));
			cellCuenta2.setCellStyle(styleSubTxt);

			Cell cellFechaOrigen2 = row.createCell(1);
			cellFechaOrigen2.setCellValue(rs4.getDate("fecha_doc"));
			cellFechaOrigen2.setCellStyle(styleFecha);

			Cell cellImporte2 = row.createCell(2);
			cellImporte2.setCellValue(rs4.getDouble("importe"));
			cellImporte2.setCellStyle(styleSubNum);

			Cell cellConcepto2 = row.createCell(3);
			cellConcepto2.setCellValue(rs4.getString("denominacion"));
			cellConcepto2.setCellStyle(styleSubTxt);

			double dias = rs4.getDouble("dias");
			if (dias > 90) {
				Cell cellFechaCompromiso2 = row.createCell(4);
				cellFechaCompromiso2.setCellValue(rs4.getDate("fecha_compromiso"));
				cellFechaCompromiso2.setCellStyle(styleRed);
			} else {
				Cell cellFechaCompromiso2 = row.createCell(4);
				cellFechaCompromiso2.setCellValue(rs4.getDate("fecha_compromiso"));
				cellFechaCompromiso2.setCellStyle(styleFecha);
			}

		}

		r4++;
		row = sh4.createRow(r4);

		Cell cellCuenta2 = row.createCell(0);
		cellCuenta2.setCellStyle(styleSubTxt);

		Cell cellFechaOrigen2 = row.createCell(1);
		cellFechaOrigen2.setCellStyle(styleFecha);

		Cell cellImporte2 = row.createCell(2);
		cellImporte2.setCellStyle(styleSubNum);

		Cell cellConcepto2 = row.createCell(3);
		cellConcepto2.setCellStyle(styleSubTxt);

		Cell cellFechaCompromiso2 = row.createCell(4);
		cellFechaCompromiso2.setCellStyle(styleFecha);
		LOGGER.info("Finalizo lista 4 " + fecha);
		LOGGER.info("----------------------------");

		while (rs5.next()) {

			if (count5 > 0) {

				Cell cellCuenta3 = row.createCell(0);
				cellCuenta3.setCellStyle(styleSubTxt);

				Cell cellFechaOrigen3 = row.createCell(1);
				cellFechaOrigen3.setCellStyle(styleFecha);

				Cell cellImporte3 = row.createCell(2);
				cellImporte3.setCellStyle(styleSubNum);

				Cell cellConcepto3 = row.createCell(3);
				cellConcepto3.setCellStyle(styleSubTxt);

				Cell cellFechaCompromiso3 = row.createCell(4);
				cellFechaCompromiso3.setCellStyle(styleFecha);

			}
			r5++;
			row = sh5.createRow(r5);

			Cell cellCuenta3 = row.createCell(0);
			cellCuenta3.setCellValue(rs5.getString("cuenta_contable"));
			cellCuenta3.setCellStyle(styleSubTxt);

			Cell cellFechaOrigen3 = row.createCell(1);
			cellFechaOrigen3.setCellValue(rs5.getDate("fecha_doc"));
			cellFechaOrigen3.setCellStyle(styleFecha);

			Cell cellImporte3 = row.createCell(2);
			cellImporte3.setCellValue(rs5.getDouble("importe"));
			cellImporte3.setCellStyle(styleSubNum);

			Cell cellConcepto3 = row.createCell(3);
			cellConcepto3.setCellValue(rs5.getString("denominacion"));
			cellConcepto3.setCellStyle(styleSubTxt);

			double dias = rs5.getDouble("dias");
			if (dias > 90) {
				Cell cellFechaCompromiso3 = row.createCell(4);
				cellFechaCompromiso3.setCellValue(rs5.getDate("fecha_compromiso"));
				cellFechaCompromiso3.setCellStyle(styleRed);
			} else {
				Cell cellFechaCompromiso3 = row.createCell(4);
				cellFechaCompromiso3.setCellValue(rs5.getDate("fecha_doc"));
				cellFechaCompromiso3.setCellStyle(styleFecha);
			}

		}

		r5++;
		row = sh5.createRow(r5);
		Cell cellCuenta3 = row.createCell(0);
		cellCuenta3.setCellStyle(styleSubTxt);

		Cell cellFechaOrigen3 = row.createCell(1);
		cellFechaOrigen3.setCellStyle(styleFecha);

		Cell cellImporte3 = row.createCell(2);
		cellImporte3.setCellStyle(styleSubNum);

		Cell cellConcepto3 = row.createCell(3);
		cellConcepto3.setCellStyle(styleSubTxt);

		Cell cellFechaCompromiso3 = row.createCell(4);
		cellFechaCompromiso3.setCellStyle(styleFecha);

		long tFinal = System.currentTimeMillis();
		long tDiferencia = tFinal - tInicio;

		double segundosTranscurridos = tDiferencia/1000.0;

		LOGGER.info("Finaliza Resumen Conciliacion Bancaria " + fecha +"---"+segundosTranscurridos);
		LOGGER.info("----Procesando a SFTP----");
		InputStream is = null;
		try {
			dbConnection.close();
			String fileName = requiredDate + "_" + loadProperties.getProperty("resumen", "file.name");
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			wb.write(bos);
			byte[] barray = bos.toByteArray();
			is = new ByteArrayInputStream(barray);
			copySftp(barray, fileName, fecha);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return is;
	}

	public InputStream resumenListasBA(String fecha, String f) throws SQLException, FileNotFoundException, IOException,
	InvalidFormatException, JSchException, SftpException {
		
		AliasQuery query_resumen_ba = aliasQueryService.findByAlias("RESUMEN_BA");
		String resumBa = "SELECT B.compensacion,\r\n" + 
				"       B.clasificacion,\r\n" + 
				"       B.subclasificacion,\r\n" + 
				"       sum(B.importe_ml) as  importe,sum(1) as numero\r\n" + 
				"FROM   (SELECT A.*,\r\n" + 
				"               ( CASE\r\n" + 
				"                   WHEN Datediff(day, A.fecha_conta, A.compensa) > 0 THEN  'Compensacion fecha posterior'\r\n" + 
				"                   WHEN Datediff(day, A.fecha_conta, A.compensa) = 0 THEN  'compensacion misma fecha'\r\n" + 
				"                   ELSE 'pendiente compensar'\r\n" + 
				"                 END ) AS compensacion\r\n" + 
				"        FROM   (SELECT *\r\n" + 
				"                FROM   listas_ba lb\r\n" + 
				"                       INNER JOIN cuentas_contables cc\r\n" + 
				"                               ON cc.cuenta_contable = lb.cuenta) as  A) as B\r\n" + 
				"WHERE  B.compensacion = 'compensacion fecha posterior'\r\n" + 
				"GROUP  BY B.compensacion,\r\n" + 
				"          B.clasificacion,\r\n" + 
				"          B.subclasificacion\r\n" + 
				"ORDER BY  B.compensacion,\r\n" + 
				"          B.clasificacion,\r\n" + 
				"          B.subclasificacion   ";



		FileInputStream fis = null;
		Workbook wb = null;


		String ruta_ba = loadProperties.getProperty("resumen", "ruta.resumen.ba");
		
		fis = new FileInputStream(ruta_ba);

		wb = WorkbookFactory.create(fis);
		Row row;

		Sheet sh = wb.getSheet("Resumen 1");
		int noOfRows = sh.getLastRowNum();
		LOGGER.info("" + noOfRows);

		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		dbConnection = dataSource.getConnection();
		preparedStatement = dbConnection.prepareStatement(query_resumen_ba.getQuery());
		ResultSet rsBa = preparedStatement.executeQuery();

		int ra = 3;
		LOGGER.info("Inicio Resumen Listas BA"+fecha);
		CellStyle styleCtrlTxt = sh.getRow(0).getCell(10).getCellStyle();
		CellStyle styleCtrlNum = sh.getRow(0).getCell(11).getCellStyle();
		CellStyle styleClasifTxt = sh.getRow(1).getCell(10).getCellStyle();
		CellStyle styleClasifNum = sh.getRow(1).getCell(11).getCellStyle();
		CellStyle styleSubTxt = sh.getRow(2).getCell(10).getCellStyle();
		CellStyle styleSubNum = sh.getRow(2).getCell(11).getCellStyle();
		CellStyle styleTotalTxt = sh.getRow(3).getCell(10).getCellStyle();
		CellStyle styleTotalNum = sh.getRow(3).getCell(11).getCellStyle();



		int rowCtrl = 0;
		int rowClasif = 0;

		int count = 0;

		String controlAnt = "";
		String clasificacionAnt = "";

		double ctrlImporte = 0;
		double clasifImporte = 0;
		double totalImporte = 0;

		double ctrlImporteNum = 0;
		double clasifImporteNum = 0;
		double totalImporteNum = 0;
		LOGGER.info("..en proceso");
		while (rsBa.next()) {

			String control = rsBa.getString("compensacion");
			String clasificacion = rsBa.getString("clasificacion");


			if (!control.equals(controlAnt)) {

				if (count > 0) {
					row = sh.createRow(rowCtrl);
					Cell cellCtrl = row.createCell(0);
					cellCtrl.setCellValue(controlAnt);
					cellCtrl.setCellStyle(styleCtrlTxt);

					Cell cellSumCtrlImporte = row.createCell(1);
					cellSumCtrlImporte.setCellValue(ctrlImporte);
					cellSumCtrlImporte.setCellStyle(styleCtrlNum);

					Cell cellSumCtrlImporteNum = row.createCell(2);
					cellSumCtrlImporteNum.setCellValue(ctrlImporteNum);
					cellSumCtrlImporteNum.setCellStyle(styleCtrlNum);

					ctrlImporte = 0;
					ctrlImporteNum = 0;

				}

				ra++;
				rowCtrl = ra;

			}

			if (!clasificacion.equals(clasificacionAnt)) {

				if (count > 0) {
					row = sh.createRow(rowClasif);
					Cell cellClasif = row.createCell(0);
					cellClasif.setCellValue(clasificacionAnt);
					cellClasif.setCellStyle(styleClasifTxt);

					Cell cellClasifImporte = row.createCell(1);
					cellClasifImporte.setCellValue(clasifImporte);
					cellClasifImporte.setCellStyle(styleClasifNum);

					Cell cellSumClasifNum = row.createCell(2);
					cellSumClasifNum.setCellValue(clasifImporteNum);
					cellSumClasifNum.setCellStyle(styleClasifNum);

					clasifImporte = 0;
					clasifImporteNum = 0;

				}
				ra++;
				rowClasif = ra;
			}

			ra++;
			row = sh.createRow(ra);

			Cell cellSub = row.createCell(0);
			cellSub.setCellValue(rsBa.getString("subclasificacion"));
			cellSub.setCellStyle(styleSubTxt);
			LOGGER.info(rsBa.getString("subclasificacion"));

			double importe = rsBa.getDouble("importe");
			Cell cell0 = row.createCell(1);
			cell0.setCellValue(importe);
			cell0.setCellStyle(styleSubNum);
			ctrlImporte += importe;
			clasifImporte += importe;
			totalImporte += importe;
			LOGGER.info(Double.toString(rsBa.getDouble("numero")));

			double num = rsBa.getDouble("numero");
			Cell cellNum = row.createCell(2);
			cellNum.setCellValue(num);
			cellNum.setCellStyle(styleSubNum);
			ctrlImporteNum += num;
			clasifImporteNum += num;
			totalImporteNum += num;
			LOGGER.info(Double.toString(rsBa.getDouble("numero")));
			controlAnt = control;
			clasificacionAnt = clasificacion;
			count++;
			LOGGER.info(Integer.toString(count));

		}

		row = sh.createRow(rowCtrl);
		Cell cellCtrl = row.createCell(0);
		cellCtrl.setCellValue(controlAnt);
		cellCtrl.setCellStyle(styleCtrlTxt);

		Cell cellSumCtrlImporte = row.createCell(1);
		cellSumCtrlImporte.setCellValue(ctrlImporte);
		cellSumCtrlImporte.setCellStyle(styleCtrlNum);

		Cell cellSumCtrlImporteNum = row.createCell(2);
		cellSumCtrlImporteNum.setCellValue(ctrlImporteNum);
		cellSumCtrlImporteNum.setCellStyle(styleCtrlNum);

		row = sh.createRow(rowClasif);
		Cell cellClasif = row.createCell(0);
		cellClasif.setCellValue(clasificacionAnt);
		cellClasif.setCellStyle(styleClasifTxt);

		Cell cellClasifImporte = row.createCell(1);
		cellClasifImporte.setCellValue(clasifImporte);
		cellClasifImporte.setCellStyle(styleClasifNum);

		Cell cellSumClasifNum = row.createCell(2);
		cellSumClasifNum.setCellValue(clasifImporteNum);
		cellSumClasifNum.setCellStyle(styleClasifNum);

		ra++;
		row = sh.createRow(ra++);
		Cell cellTotalTxt = row.createCell(0);
		cellTotalTxt.setCellValue("Total General");
		cellTotalTxt.setCellStyle(styleTotalTxt);

		Cell cellTotal = row.createCell(1);
		cellTotal.setCellValue(totalImporte);
		cellTotal.setCellStyle(styleTotalNum);

		Cell cellTotalNum = row.createCell(2);
		cellTotalNum.setCellValue(totalImporteNum);
		cellTotalNum.setCellStyle(styleTotalNum);

		dbConnection.close();
		InputStream is = null;
		try {
			LOGGER.info("Termino de Resumen Listas BA"+fecha);
			String fileName = f + "_" + loadProperties.getProperty("resumen", "file.nameBa");
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			wb.write(bos);
			byte[] barray = bos.toByteArray();
			is = new ByteArrayInputStream(barray);
			try {
				copySftp(barray, fileName, fecha);
			} catch (Exception e) {
				LOGGER.info("Error al inicio del  resumen"+e.getMessage());
			}
		} catch (IOException e) {
			LOGGER.info("Error de archivo"+e.getMessage());
		}

		return is;

	}

	private void copySftp(byte[] barray, String fileName, String fecha)
			throws JSchException, SftpException, IOException {
		String USER_SFTP = loadProperties.getProperty("resumen", "sftp.user");
		String HOST_SFTP = loadProperties.getProperty("resumen", "sftp.host");
		String PORT_SFTP = loadProperties.getProperty("resumen", "sftp.port");
		int PORT = Integer.parseInt(PORT_SFTP);
		
		String PASSW_SFTP = loadProperties.getProperty("resumen", "sftp.pasword");
		String SRC_PATH = loadProperties.getProperty("resumen", "sftp.path");
		
		
		if (fileName != null) {
			LOGGER.info("Intentando copiar el archivo a SFTP " + fecha);
			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");
			InputStream os = null;
			JSch ssh = new JSch();
			Session session = ssh.getSession(USER_SFTP, HOST_SFTP, PORT);
			session.setConfig(config);
			session.setPassword(PASSW_SFTP);
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			LOGGER.info("Credentials SFTP :"+"User:"+USER_SFTP+"-"+ HOST_SFTP+"-"+ PORT+"-"+"Pass:"+PASSW_SFTP);
			sftpChannel.cd(SRC_PATH);
			try {
				os = new ByteArrayInputStream(barray);
				sftpChannel.put(os, fileName, ChannelSftp.OVERWRITE);
				os.close();
				sftpChannel.exit();
				LOGGER.info("Se copio existosamente el archivo: " + fileName + ".");
			} catch (Exception e) {
				LOGGER.info("Error al copiar el archivo: " + fileName + "." + e.getMessage());
			}

			channel.disconnect();
			session.disconnect();

		}
	}

}
