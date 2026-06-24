
package com.pro.pap.mercados.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.util.CopyRow;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
public class ConciliacionCovafToExcelImpl{

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionCovafToExcelImpl.class);

	public final static boolean ALL_BORDERS = true;

	public final  HorizontalAlignment DEFAULT_ALIGN = null;
	public final static Short DEFAULT_CELL_COLOR = 0;
	public final static Short DEFAULT_ROTATION = null;
	public final static VerticalAlignment DEFAULT_VALIGN = null;
	public final static boolean FONT_BOLD = true;
	public final static boolean BORDERS = true;
	public final static boolean BORDER_DELGADO = true;
	public final static BorderStyle FONT_NORMAL = null;
	public final static Short GRIS_CELL_COLOR = (short)22;
	public final static boolean NO_BORDERS = false;

	@Autowired
	private LoadProperties loadProperties;

	public byte[] crearConciliacion( 
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno,
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,			
			List<ConciliacionCarteraVO> movimietosPositionTeso_4, List<ConciliacionCarteraVO> movimientosPAI_4,
			Map<String, String> mapaParametros) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			LOGGER.info("plantillaConciliacionCarteras = " + loadProperties.getProperty("rutas", "plantillaConciliacionCovaf") + " ruta: " + loadProperties.getRuta());

			File myFile = new File(loadProperties.getRuta() + loadProperties.getProperty("rutas", "plantillaConciliacionCovaf") );
			FileInputStream fis = new FileInputStream(myFile);

			HSSFWorkbook wb = new HSSFWorkbook(fis);

			if(mapaParametros != null && !mapaParametros.isEmpty() )
				this.crearResumen(wb, mapaParametros, fechaTe, "resumen");

			if(concil1 != null && !concil1.isEmpty() )
				this.crearConciliacion(wb, concil1, fechaTe, fechaTeMenosUno, "1 covaf vs covaf");

			if(concil2 != null && !concil2.isEmpty() )
				this.crearConciliacion(wb, concil2, fechaTe, fechaTeMenosUno, "2 covaf vs crims");

			if(concil3 != null && !concil3.isEmpty() )
				this.crearConciliacionTres(wb, concil3, fechaTe, fechaTeMenosUno, "3 cust vs covaf liq");

			if(concil4 != null && !concil4.isEmpty() )
				this.crearConciliacionTres(wb, concil4, fechaTe, fechaTeMenosUno, "4 infoteso");

			if(carteraCovafTeMenosUnoDesagrupado_1 != null && !carteraCovafTeMenosUnoDesagrupado_1.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTeMenosUnoDesagrupado_1, fechaTe, "1 cart covaf t-1");

			if(derechosCustodioTe_1 != null && !derechosCustodioTe_1.isEmpty() )
				this.crearConciliacionDatos(wb, derechosCustodioTe_1, fechaTe, "1 covaf aplicacion der t");

			if(movimieCovafTeMenosUno_1 != null && !movimieCovafTeMenosUno_1.isEmpty() )
				this.crearConciliacionDatos(wb, movimieCovafTeMenosUno_1, fechaTe, "1 mov covaf  t-1");

			if(movimientosPlataformTeDesagrupado_1 != null && !movimientosPlataformTeDesagrupado_1.isEmpty() )
				this.crearConciliacionDatos(wb, movimientosPlataformTeDesagrupado_1, fechaTe, "1 mov pap t");

			if(carteraCovafTe_1 != null && !carteraCovafTe_1.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTe_1, fechaTe, "1 cart covaf t");

			if(carteraCovafTe_2 != null && !carteraCovafTe_2.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTe_2, fechaTe, "2 cart covaf t");

			if(movimieCovafTeMenosUno_2 != null && !movimieCovafTeMenosUno_2.isEmpty() )
				this.crearConciliacionDatos(wb, movimieCovafTeMenosUno_2, fechaTe, "2 mov covaf t");

			if(positionCovafTeMasUno_2 != null && !positionCovafTeMasUno_2.isEmpty() )
				this.crearConciliacionDatos(wb, positionCovafTeMasUno_2, fechaTe, "2 position covaf t");

			if(carteraLiquidadaCustodioTe_3 != null && !carteraLiquidadaCustodioTe_3.isEmpty() )
				this.crearConciliacionDatos(wb, carteraLiquidadaCustodioTe_3, fechaTe, "3 cartera liq custodio t");

			if(carteraLiquidadaCovafTe_3 != null && !carteraLiquidadaCovafTe_3.isEmpty() )
				this.crearConciliacionDatos(wb, carteraLiquidadaCovafTe_3, fechaTe, "3 cartera liq covaf t");

			if(movimietosPositionTeso_4 != null && !movimietosPositionTeso_4.isEmpty() )
				this.crearConciliacionDatos(wb, movimietosPositionTeso_4, fechaTe, "4 mov position");

			if(movimientosPAI_4 != null && !movimientosPAI_4.isEmpty() )
				this.crearConciliacionDatos(wb, movimientosPAI_4, fechaTe, "4 mov pai");

			wb.write(baos);
			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}

	}


	private void crearResumen(HSSFWorkbook wb,  Map<String, String> mapaParametros, Date fechaOperacion, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 2, 3, fechaOperacion);

		int rowIndex = 8;

		Row row = null;
		String generoError1 = mapaParametros.get("concilUnoTieneError");
		String generoError2 = mapaParametros.get("concilDosTieneError");
		String generoError3 = mapaParametros.get("concilTresTieneError");
		String generoError4 = mapaParametros.get("concilCuatroTieneError");

		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError1);

		rowIndex += 1;
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError2);

		rowIndex += 1;
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError3);

		rowIndex += 1;
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError4);

	}



	private void crearConciliacion(HSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaTe, Date fechaTeMenosUno, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 15, fechaTe);

		if(hoja.equals("1 covaf vs covaf"))
			this.escribeFecha(wb, sheet, 7, 6, fechaTeMenosUno);
		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		HSSFCellStyle cellStyle = null;
		CellStyle cellStyleNormal = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;


		for(int xy = 0; xy < list.size(); xy++ ) {
			try{
				LOGGER.debug("hoja " +  hoja +  " , registro: " + xy);
				ConciliacionCarteraVO conciliacionSiguiente = list.get(xy);
				ConciliacionCarteraVO conciliacion = list.get(xy);
				if( (xy + 1) <  list.size())
					conciliacionSiguiente = list.get(xy + 1);
	
				if(firstIsPar){
					rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
					if(conciliacion.getBackGroundColor() != (short)0)
						rowColor = conciliacion.getBackGroundColor();
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL,true , true, conciliacion.getColor());
				}else{
					rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
					if(conciliacion.getBackGroundColor() != (short)0)
						rowColor = conciliacion.getBackGroundColor();
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
				}
	
				cellStyleNormal = this.createCellStyle(wb,HSSFColor.HSSFColorPredefined.WHITE.getIndex(), DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, conciliacion.getColor(), 
						null, 
						null, null, BorderStyle.NONE, BorderStyle.NONE);
	
	
				this.createRowConcilUno(wb, rowIndex, sheet, conciliacion, cellStyle, cellStyleNormal);
	
				rowIndex += 1;
	
				String fondo = conciliacion.getFondo()  == null ? "" : conciliacion.getFondo();
				String concilFondo = conciliacion.getConcilFondo()  == null ? "" : conciliacion.getConcilFondo();
				String fondoSig = conciliacionSiguiente.getFondo()  == null ? "" : conciliacionSiguiente.getFondo();
				String concilFondoSig = conciliacionSiguiente.getConcilFondo()  == null ? "" : conciliacionSiguiente.getConcilFondo();
				String fondoActual = "";
				String fondoSiguiente = "";
	
	
				if(conciliacion != null ){
	
					if(fondo.equals(concilFondo) ){
						if(fondo.length() > concilFondo.length())
							fondoActual = fondo;
						else
							fondoActual = concilFondo;
					}else{
						fondoActual = fondo + concilFondo;
					}
	
					if(fondoSig.equals(concilFondoSig) ){
						if(fondoSig.length() > concilFondoSig.length())
							fondoSiguiente = fondoSig;
						else
							fondoSiguiente = concilFondoSig;
					}else{
						fondoSiguiente = fondoSig + concilFondoSig;
					}
	
					if(!fondoActual.startsWith("NO HAY") && !fondoActual.equals(fondoSiguiente) ){
						CopyRow.copyRow(wb, sheet, 7, rowIndex);
						rowIndex += 1;
						CopyRow.copyRow(wb, sheet, 8, rowIndex);
						rowIndex += 1;
					}
				}
			}catch(Exception e){
				e.getStackTrace();
				LOGGER.error(e.getMessage());
			}
		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,13,14,15,16,17,18,19});
		

	}


	private void crearConciliacionTres(HSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaOperacion, Date fechaTeMenosUno, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 10, fechaOperacion);

		if(hoja.equals("4 covaf vs cus (der)"))
			this.escribeFecha(wb, sheet, 6, 6, fechaTeMenosUno);

		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		CellStyle cellStyle = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;;

		for(int xy = 0; xy < list.size(); xy++ ) {
			LOGGER.debug("Hoja : " +  hoja + " , registro: " +  xy);
			try {
				ConciliacionCarteraVO conciliacion = list.get(xy);
	
				if(firstIsPar){
					rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
					if(conciliacion.getBackGroundColor() != (short)0)
						rowColor = conciliacion.getBackGroundColor();
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
				}else{
					rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
					if(conciliacion.getBackGroundColor() != (short)0)
						rowColor = conciliacion.getBackGroundColor();
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
				}
	
	
				this.createRowConcilTres(wb, rowIndex, sheet, conciliacion, cellStyle);
	
				rowIndex += 1;
			}catch (Exception e){
				e.getStackTrace();
				LOGGER.error(e.getMessage());
			}

		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19});

	}


	private void crearConciliacionDatos(HSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaOperacion, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 6, fechaOperacion);

		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		HSSFCellStyle cellStyle = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;;

		for(int xy = 0; xy < list.size(); xy++ ) {
			LOGGER.debug("Hoja: " + hoja +  " ,Registro: " + xy);
			try {
				ConciliacionCarteraVO conciliacion = list.get(xy);
	
				if(firstIsPar){
					rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
				}else{
					rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
					cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
				}
	
				this.crearRowConciliacionDatos(wb, rowIndex, sheet, conciliacion, cellStyle);
	
				rowIndex += 1;
			}catch (Exception e){
				e.getStackTrace();
				LOGGER.error(e.getMessage());
			}
		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17});

	}

	private void createRowConcilUno(HSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle, CellStyle cellStyleNormal){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 cellStyle);
		createCell4Object(wb, row, 7, conciliacion.getPapCompras(), 			 cellStyle);
		createCell4Object(wb, row, 8, conciliacion.getPapVentas(), 				 cellStyle);
		createCell4Object(wb, row, 9, conciliacion.getDescripcionMovimentoCovaf(), 		 cellStyle);
		createCell4Object(wb, row, 10, conciliacion.getDescripcionDerecho(), 		 cellStyle);
		createCell4Object(wb, row, 11, conciliacion.getTitulosTotal(), 			 cellStyle);

		createCell4Object(wb, row, 12, "", 			 cellStyleNormal);

		createCell4Object(wb, row, 13, conciliacion.getConcilFondo(), 			 cellStyle);
		createCell4Object(wb, row, 14, conciliacion.getConcilTipoInversion(), 	 cellStyle);
		createCell4Object(wb, row, 15, conciliacion.getConcilTipoValor(), 		 cellStyle);
		createCell4Object(wb, row, 16, conciliacion.getConcilEmisora(), 		 cellStyle);
		createCell4Object(wb, row, 17, conciliacion.getConcilSerie(), 			 cellStyle);
		createCell4Object(wb, row, 18, conciliacion.getConcilTitulos(), 		 cellStyle);
		createCell4Object(wb, row, 19, conciliacion.getObservacion(), 		     cellStyle);

	}

	private void createRowConcilTres(HSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 cellStyle);

		createCell4Object(wb, row, 7, conciliacion.getConcilFondo(), 			 cellStyle);
		createCell4Object(wb, row, 8, conciliacion.getConcilTipoInversion(), 	 cellStyle);
		createCell4Object(wb, row, 9, conciliacion.getConcilTipoValor(), 		 cellStyle);
		createCell4Object(wb, row, 10, conciliacion.getConcilEmisora(), 		 cellStyle);
		createCell4Object(wb, row, 11, conciliacion.getConcilSerie(), 			 cellStyle);
		createCell4Object(wb, row, 12, conciliacion.getConcilTitulos(), 		 cellStyle);
		createCell4Object(wb, row, 13, conciliacion.getObservacion(),	 		 cellStyle);

	}

	private void crearRowConciliacionDatos(HSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 cellStyle);
		if(conciliacion.getOperacion() != null && !conciliacion.getOperacion().equals(""))
			createCell4Object(wb, row, 7, conciliacion.getOperacion(), 			 cellStyle);

	}

	private Cell createCell4Object(HSSFWorkbook wb, Row row, int col, Object obj, CellStyle cellStyle ){

		LOGGER.debug("obj = " + obj);

		Cell cell = row.createCell(col);

		this.setValue(wb, cell, cellStyle, obj);

		cell.setCellStyle(cellStyle);

		return cell;
	}

	private  HSSFCellStyle createCellStyle(HSSFWorkbook wb, short fillColor, HorizontalAlignment align ,VerticalAlignment verticalAlign, Short rotation, BorderStyle bold, boolean borders, boolean delgado, short color ){

		HSSFCellStyle hSSFCellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setColor(color);

		hSSFCellStyle.setFont(font);

		if(fillColor > 0){
			hSSFCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			hSSFCellStyle.setFillForegroundColor(fillColor);
		}

		if(rotation != null){
			hSSFCellStyle.setRotation(rotation);
		}

		if(align != null){
			hSSFCellStyle.setAlignment(align);
		}

		if(verticalAlign != null){
			hSSFCellStyle.setVerticalAlignment(verticalAlign);
		}

		if(bold != null ){
			font.setBold(true);
			hSSFCellStyle.setFont(font);
		}


		if(borders && !delgado){
			hSSFCellStyle.setBorderBottom(BorderStyle.THICK);
			hSSFCellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderLeft(BorderStyle.THICK);
			hSSFCellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderRight(BorderStyle.THICK);
			hSSFCellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderTop(BorderStyle.THICK);
			hSSFCellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		if(borders && delgado){
			hSSFCellStyle.setBorderBottom(BorderStyle.THIN);
			hSSFCellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderLeft(BorderStyle.THIN);
			hSSFCellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderRight(BorderStyle.THIN);
			hSSFCellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			hSSFCellStyle.setBorderTop(BorderStyle.THIN);
			hSSFCellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		return hSSFCellStyle;
	}

	private CellStyle createCellStyle(Workbook wb, short fillColor, HorizontalAlignment align ,VerticalAlignment verticalAlign, Short rotation, 
			Short fontColor, Boolean boldWeight,
			BorderStyle borderLeft, BorderStyle borderRight, BorderStyle none, BorderStyle none2
			){

		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		if(fontColor != null)
			font.setColor(fontColor);

		if(fillColor > 0){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cellStyle.setFillForegroundColor(fillColor);
		}

		if(rotation != null){
			cellStyle.setRotation(rotation);
		}

		if(align != null){
			cellStyle.setAlignment(align);
		}

		if(verticalAlign != null){
			cellStyle.setVerticalAlignment(verticalAlign);
		}

		if(boldWeight != null)
			font.setBold(boldWeight); 

		cellStyle.setFont(font);

		if(boldWeight != null)
			cellStyle.setBorderLeft(borderLeft);

		if(boldWeight != null)
			cellStyle.setBorderRight(borderRight);

		if(boldWeight != null)
			cellStyle.setBorderBottom(none);

		if(boldWeight != null)
			cellStyle.setBorderTop(none2);


		return cellStyle;
	}

	private void escribeFecha(HSSFWorkbook wb, Sheet sheetMapeo, int fila, int columna, Date fecha){
		SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy ", new Locale("es", "ES"));
		Row row = sheetMapeo.getRow(fila);
		writeCell4Object(wb, row, columna, dateFormat.format(fecha));
	}

	private void setValue(HSSFWorkbook wb, Cell cell, CellStyle cellStyle, Object obj){

		if(obj instanceof String){
			cell.setCellValue((String) obj);
			cell.setCellType(CellType.STRING);
			cell.setCellType(CellType.STRING);
		}else if(obj instanceof BigDecimal){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((BigDecimal) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Integer){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Integer) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Long){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Long) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Float){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Float) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Double){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Double) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof java.sql.Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
			cell.setCellValue( new Date(((java.sql.Date) obj).getTime()) );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Boolean){
			cell.setCellValue( ((Boolean) obj).booleanValue() );
			cell.setCellType(CellType.BOOLEAN);
		}else{
			cell.setCellType(CellType.BLANK);
		}

	}

	private Cell writeCell4Object(HSSFWorkbook wb, Row row, int col, Object obj){

		Cell cell = row.getCell(col);

		if(cell != null){
			CellStyle cellStyle = cell.getCellStyle();

			this.setValue(wb, cell, cellStyle, obj);

			cell.setCellStyle(cellStyle);
		}
		return cell;
	}

	private void autoAdjustColsWitdth(Sheet sheet, int[] cols){
		for(int x=0; x<cols.length; x++){
			sheet.autoSizeColumn(cols[x]);
		}
	}



}
