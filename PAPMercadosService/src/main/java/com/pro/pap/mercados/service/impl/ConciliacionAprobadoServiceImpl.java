package com.pro.pap.mercados.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.sql.DataSource;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.BitacoraConciliacionDAO;
import com.pro.pap.mercados.entity.BitacoraConciliacion;
import com.pro.pap.mercados.service.AsientosInstitutoReglasService;
import com.pro.pap.mercados.service.ConciliacionAprobadoService;
import com.pro.pap.mercados.service.ConciliacionService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.service.util.Utils;
import com.pro.pap.mercados.vo.AsientosInstitutoReglasVO;
import com.pro.pap.mercados.vo.BitacoraConciliacionVO;
import com.pro.pap.mercados.vo.CategoriaConciliacion;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.mercados.vo.CuentaCovaf;

@Service
public class ConciliacionAprobadoServiceImpl implements ConciliacionAprobadoService{

	private static final Logger LOGGER = LoggerFactory.getLogger(ConciliacionAprobadoServiceImpl.class);

	@Autowired
	private ConciliacionService conciliacionService;

	@Autowired
	private AsientosInstitutoReglasService asientosInstitutoReglasService;
	
	@Autowired
	private BitacoraConciliacionDAO BitacoraConciliacionDAO;

	@Autowired
	private LoadProperties loadProperties;
	
 
	
	public final static boolean ALL_BORDERS = true;

	public final static HorizontalAlignment DEFAULT_ALIGN = null;
	public final static short DEFAULT_CELL_COLOR = 0;
	public final static short  DEFAULT_ROTATION = 0;
	public final static VerticalAlignment DEFAULT_VALIGN = null;
	public final static boolean FONT_BOLD = true;
	public final static boolean BORDERS = true;
	public final static boolean BORDER_DELGADO = true;
	public final static boolean FONT_NORMAL = false;
	public final static Short GRIS_CELL_COLOR = (short)22;
	public final static boolean NO_BORDERS = false;

	Enum GRANDE, PEQUENO;
	

	private void autoAdjustColsWitdth(Sheet sheet, int[] cols){
		for(int x=0; x<cols.length; x++){
			sheet.autoSizeColumn(cols[x]);
		}
	}

	private void crearData(Workbook wb, List<String> titles, String[] headers, List<Conciliacion> list, Long id, Date fecha ) throws Exception{

		Sheet sheet = wb.getSheet("Datos");

		this.escribeFecha(wb, sheet, 2, 6, fecha);

		int rowIndex = 8;

		Row rowEstilo = sheet.getRow(rowIndex-1);

		rowIndex = this.createTitles(wb, rowIndex, titles, sheet);
		rowIndex = this.createHeaders(wb, rowIndex, headers, sheet);
		rowIndex++;

		short rowColor = DEFAULT_CELL_COLOR;

		boolean firstIsPar = false;
		boolean encabezadoCreado = false;

		for(int xy = 0; xy < list.size(); xy++ ) {
			boolean alcanzoLimite = false;

			if( xy + 1 == list.size())
				alcanzoLimite = true;
			Conciliacion conciliacion = list.get(xy); 
			Conciliacion concilSig =  alcanzoLimite ?  list.get(xy) : list.get(xy + 1);
			LOGGER.debug("conciliacion[" + xy + "] = " + conciliacion);

			int grupoOrdenConcil = conciliacion.getCategoriaConciliacion().getGrupoOrden();
			int grupoOrdenConcilSig = concilSig.getCategoriaConciliacion().getGrupoOrden();

			if(firstIsPar){
				rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
			}else{
				rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
			}

			if( !encabezadoCreado && conciliacion.getCategoriaConciliacion().getCategoria().equalsIgnoreCase("COM ACTIVO")){
				encabezadoCreado = true;
				rowIndex += 1;
				this.createEncabezadoCuentaComplementaria(wb, rowIndex, sheet);
				rowIndex += 1;
				rowColor = DEFAULT_CELL_COLOR;
			}


			this.createRow(wb, rowIndex, sheet, conciliacion, rowColor);

			LOGGER.debug("CategoriaConciliacion=[" + conciliacion.getCategoriaConciliacion().getCategoria() + "] -- CategoriaConciliacionAnt=["+ concilSig.getCategoriaConciliacion().getCategoria() +"] linea=" + rowIndex + " xy = " + xy + "  list.size() - 1 = " + (list.size() - 1 ) );

			if( grupoOrdenConcil != grupoOrdenConcilSig || alcanzoLimite ){

				if (this.createSubTotal(wb, id, rowIndex, sheet, grupoOrdenConcil))
					rowIndex += 1;
				if (this.createTotal(wb, id, rowIndex, sheet, grupoOrdenConcil))
					rowIndex += 1;

				if(!alcanzoLimite){
					rowIndex += 2;
					this.crearEncabezadoSeccion(wb, rowIndex, sheet, rowEstilo, concilSig);

				}
			}

			rowIndex += 1;

		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8});

	}

	private void createRow(Workbook wb, int rowIndex, Sheet sheet, Conciliacion conciliacion, short rowColor){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);
		createCell4Object(wb, row, 1, conciliacion.getPortafolio(), rowColor, true);
		createCell4Object(wb, row, 2, conciliacion.getDescripcion(), rowColor, true);
		createCell4Object(wb, row, 3, conciliacion.getCuentaInfonavit(), rowColor, true);
		createCell4Object(wb, row, 4, conciliacion.getMontoInfonavit(), rowColor, true);
		createCell4Object(wb, row, 5, conciliacion.getCuentasCovafFormatted(), rowColor, true);
		createCell4Object(wb, row, 6, conciliacion.getMontoCovafTotal(), rowColor, true);
		createCell4Object(wb, row, 7, conciliacion.getMontoDif(), rowColor, true);

	}

	private void createEncabezadoCuentaComplementaria(Workbook wb, int rowIndex, Sheet sheet){

		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, "Cuenta complemetaria de Activo", DEFAULT_CELL_COLOR, HorizontalAlignment.CENTER , VerticalAlignment.CENTER, DEFAULT_ROTATION, FONT_NORMAL, ALL_BORDERS);
		writeCell4Object(wb, row, 2, "", row.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 3, "", row.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 4, "", row.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 5, "", row.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 6, "", row.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 7, "", row.getCell(1).getCellStyle() );
		sheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, 1, 7));

	}

	private boolean createTotal(Workbook wb, Long id, int rowIndex, Sheet sheet, int intGrupoOrden ) throws Exception {
		Conciliacion conciliacionTotal = null;
		String cuentas = "";

		boolean crear = false;
		String texto = "";
		switch(intGrupoOrden){
		case 1: //"ACTIVO":
			crear = true;
			cuentas = this.getCuentasByGrupoOrden(1); //"'11','12','15','19','24'";
			texto ="Total Activo";
			break;
		case 2: //"PASIVO":
			crear = true;
			cuentas = this.getCuentasByGrupoOrden(2); //"'22','23'";
			texto ="Total Pasivo";
			break;
		case 3: //"CAPITAL":
			crear = true;
			texto ="Total Capital";
			cuentas = this.getCuentasByGrupoOrden(3); //"'31'";
			break;
		case 4: //"CTAS RES INGRESOS":
			crear = false;
			break;
		case 5: //"CTAS RES EGRESOS":
			crear = true;
			texto ="Total de Egresos";
			cuentas = this.getCuentasByGrupoOrden(5); //"'51'";
			break;
		case 6: //"CTA RES INGRESOS":
			crear = true;
			texto ="Total de Ingresos";
			cuentas = this.getCuentasByGrupoOrden(4); //"'41','61'";
			cuentas = cuentas + "," + this.getCuentasByGrupoOrden(6); //"'41','61'";
			break;
		case 7: //"CTAS DE ORDEN":
			crear = true;
			texto ="Total Cuentas de Orden";
			cuentas = this.getCuentasByGrupoOrden(7); //"'81','82'";
			break;
		}

		if(crear){
			conciliacionTotal = this.getMontosByIdAndCuentas(id, cuentas);
			Double totalCovaf = conciliacionTotal.getMontoCovafTotal();
			if(intGrupoOrden == 1 || intGrupoOrden == 5 ){
				totalCovaf = totalCovaf * -1;
			}

			rowIndex += 1;
			Row row = sheet.createRow(rowIndex);
			createCell4Object(wb, row, 1, "", (short)0);
			createCell4Object(wb, row, 4, conciliacionTotal.getMontoInfonavit(),  DEFAULT_CELL_COLOR, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_BOLD, BORDERS, BORDER_DELGADO);
			createCell4Object(wb, row, 5, texto,                                  DEFAULT_CELL_COLOR, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_BOLD, BORDERS, BORDER_DELGADO);
			createCell4Object(wb, row, 6, totalCovaf,                             DEFAULT_CELL_COLOR, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_BOLD, BORDERS, BORDER_DELGADO);
			createCell4Object(wb, row, 7, conciliacionTotal.getMontoDif(),        DEFAULT_CELL_COLOR, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_BOLD, BORDERS, BORDER_DELGADO);

		}

		return crear;
	}

	private boolean createSubTotal( Workbook wb, Long id, int rowIndex, Sheet sheet, int intGrupoOrden ){
		Conciliacion conciliacionTotal = null;
		boolean crear = false;
		String cuentas = "";
		String texto = "";
		switch(intGrupoOrden){
		case 1: //"ACTIVO":
			crear = false;
			break;
		case 2: //"PASIVO":
			crear = false;
			break;
		case 3: //"CAPITAL":
			crear = false;
			break;
		case 4: //"CTAS RES INGRESOS":
			crear = true;
			cuentas = "'41'";
			texto = "Subtotal";
			break;
		case 5: //"CTAS RES EGRESOS":
			crear = false;
			break;
		case 6: //"CTA RES INGRESOS":
			crear = true;
			cuentas = "'61'";
			texto = "Subtotal";
			break;
		case 7: //"CTAS DE ORDEN":
			break;
		}

		if(crear){
			try {
				conciliacionTotal = this.getMontosByIdAndCuentas(id, cuentas);
			} catch (Exception e) {
				crear = false;
				LOGGER.error("", e);
			}

			rowIndex += 1;
			Row row = sheet.createRow(rowIndex);
			createCell4Object(wb, row, 1, "", (short)0);
			createCell4Object(wb, row, 4, conciliacionTotal.getMontoInfonavit(), DEFAULT_CELL_COLOR, true);
			createCell4Object(wb, row, 5, texto, DEFAULT_CELL_COLOR, true);
			createCell4Object(wb, row, 6, conciliacionTotal.getMontoCovafTotal(), DEFAULT_CELL_COLOR, true);
			createCell4Object(wb, row, 7, conciliacionTotal.getMontoDif(), DEFAULT_CELL_COLOR, true);
		}

		return crear;
	}


	private void crearEncabezadoSeccion(Workbook wb, int rowIndex, Sheet sheet, Row rowEstilo, Conciliacion concilSig){
		Row row = sheet.createRow(rowIndex);
		writeCell4Object(wb, row, 1, concilSig.getCategoriaConciliacion().getCategoria(), rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 2, "", rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 3, "", rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 4, "", rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 5, "", rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 6, "", rowEstilo.getCell(1).getCellStyle() );
		writeCell4Object(wb, row, 7, "", rowEstilo.getCell(1).getCellStyle() );
		sheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, 1, 7));
	}



	private Conciliacion getTotalByCategoria(Long id, String categoria) throws Exception{
		
		Conciliacion conciliacion = null;
		
		
		for(int z=1; z<9; z++ ) {
			switch(z){
			case 1: //"ACTIVO":
				conciliacion = new Conciliacion();
				Conciliacion totalActivo = this.getTotalByIdAndCategoria(id, "ACTIVO");
				totalActivo.getCategoriaConciliacion().setCategoria("ACTIVO");

				Conciliacion totalComActivo = this.getTotalByIdAndCategoria(id, "COM ACTIVO");
				conciliacion.setMontoInfonavit(totalActivo.getMontoInfonavit() - (totalComActivo.getMontoInfonavit() * -1));
				conciliacion.setMontoCovafTotal((totalActivo.getMontoCovafTotal() * -1) - (totalComActivo.getMontoCovafTotal() * -1));
				conciliacion.setMontoDif(conciliacion.getMontoInfonavit() - conciliacion.getMontoCovafTotal());
				break;
			case 2: //"PASIVO":
				conciliacion = new Conciliacion();
				Conciliacion totalPasivo = this.getTotalByIdAndCategoria(id, "ACTIVO");
				totalPasivo.getCategoriaConciliacion().setCategoria("PASIVO");
				conciliacion = totalPasivo;
				break;
			case 3: //"CAPITAL":
				conciliacion = new Conciliacion();
				Conciliacion totalCapital = this.getTotalByIdAndCategoria(id, "CAPITAL");
				totalCapital.getCategoriaConciliacion().setCategoria("CAPITAL");
				conciliacion = totalCapital;
				break;
			case 4: //"CTAS RES INGRESOS":
				conciliacion = new Conciliacion();
				Conciliacion totalCtasResIngresos = this.getTotalByIdAndCategoria(id, "CTAS RES INGRESOS");
				totalCtasResIngresos.getCategoriaConciliacion().setCategoria("CTAS RES INGRESOS");
				conciliacion = totalCtasResIngresos;
				break;
			case 5: //"CTAS RES EGRESOS":
				conciliacion = new Conciliacion();
				Conciliacion totalCtasResEgresos = this.getTotalByIdAndCategoria(id, "CTAS RES EGRESOS");
				totalCtasResEgresos.getCategoriaConciliacion().setCategoria("EGRESOS");
				totalCtasResEgresos.setMontoCovafTotal((totalCtasResEgresos.getMontoCovafTotal() * -1) );
				conciliacion = totalCtasResEgresos;
				break;
			case 6: //"CTA RES INGRESOS":
				conciliacion = new Conciliacion();
				Conciliacion totalCtaResIngresos = this.getTotalByIdAndCategoria(id, "CTA RES INGRESOS");
				totalCtaResIngresos.getCategoriaConciliacion().setCategoria("INGRESOS");

				Conciliacion totalCtasResIngresos2 = this.getTotalByIdAndCategoria(id, "CTAS RES INGRESOS");
				conciliacion.setMontoInfonavit(totalCtaResIngresos.getMontoInfonavit() + totalCtasResIngresos2.getMontoInfonavit() );
				conciliacion.setMontoCovafTotal(totalCtaResIngresos.getMontoCovafTotal() + totalCtasResIngresos2.getMontoCovafTotal() );
				conciliacion.setMontoDif(totalCtaResIngresos.getMontoInfonavit() + totalCtasResIngresos2.getMontoCovafTotal());
				break;
			case 7: //"CTAS DE ORDEN":
				conciliacion = new Conciliacion();
				Conciliacion totalCtasOrden = this.getTotalByIdAndCategoria(id, "CTAS DE ORDEN");
				totalCtasOrden.getCategoriaConciliacion().setCategoria("CTAS DE ORDEN");
				conciliacion = totalCtasOrden;
				break;
			}
		}

		

		String cuentas =  this.getCuentasByCategoria(categoria);
		conciliacion = this.getMontosByIdAndCuentas(id, cuentas);
		conciliacion.getCategoriaConciliacion().setCategoria(categoria);
		
		return conciliacion;

	}

	private Cell createCell4Object(Workbook wb, Row row, int col, Object obj, short fillColor){
		return createCell4Object(wb, row, col, obj, fillColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, NO_BORDERS);
	}

	private Cell createCell4Object(Workbook wb, Row row, int col, Object obj, short fillColor, boolean delgado){
		LOGGER.debug("obj = " + obj);
		return createCell4Object(wb, row, col, obj, fillColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, delgado);
	}

	private Cell createCell4Object(Workbook wb, Row row, int col, Object obj, short fillColor, HorizontalAlignment align ,VerticalAlignment verticalAlign, Short rotation, boolean bold, boolean borders){
		//		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.createCell(col);
		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();

		this.setValue(wb, cell, cellStyle, obj);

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

		if(bold){
			font.setBold(true);
			cellStyle.setFont(font);
		}

		if(borders){
			cellStyle.setBorderBottom(BorderStyle.THICK);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderLeft(BorderStyle.THICK);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderRight(BorderStyle.THICK);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderTop(BorderStyle.THICK);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		cell.setCellStyle(cellStyle);

		return cell;
	}

	private Cell writeCell4Object(Workbook wb, Row row, int col, Object obj, CellStyle cellStyle ){
		//		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.getCell(col);
		if(cell == null){
			row.createCell(col);
			cell = row.getCell(col);
		}
		cell.setCellStyle(cellStyle);

		this.setValue(wb, cell, cellStyle, obj);

		return cell;
	}

	private Cell createCell4Object(Workbook wb, Row row, int col, Object obj, short fillColor, HorizontalAlignment  align ,VerticalAlignment  verticalAlign, Short rotation, boolean bold, boolean borders, boolean delgado ){

		LOGGER.debug("obj = " + obj);

		Cell cell = row.createCell(col);
		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();

		this.setValue(wb, cell, cellStyle, obj);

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

		if(bold){
			font.setBold(true);
			cellStyle.setFont(font);
		}

		if(borders && !delgado){
			cellStyle.setBorderBottom(BorderStyle.THICK);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderLeft(BorderStyle.THICK);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderRight(BorderStyle.THICK);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderTop(BorderStyle.THICK);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		if(borders && delgado){
			cellStyle.setBorderBottom(BorderStyle.THIN);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderLeft(BorderStyle.THIN);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderRight(BorderStyle.THIN);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderTop(BorderStyle.THIN);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		cell.setCellStyle(cellStyle);

		return cell;
	}

	private int createHeaders(Workbook wb, int rowIndex, String[] headers, Sheet sheet){

		Row row = sheet.createRow(rowIndex);
		for(int col = 0; col < headers.length; col++){
			LOGGER.info("headers[" + col + "] = " + headers[col]);
			if(headers[col]!= null && !headers[col].equals(""))
				createCell4Object(wb, row, col, headers[col], GRIS_CELL_COLOR, true);
		}

		return rowIndex;
	}

	private int createTitles(Workbook wb, int rowIndex, List<String> titles, Sheet sheet){

		for(String title : titles){
			LOGGER.info("title = " + title);
			Row row = sheet.createRow(rowIndex);
			String[] celdas = title.split("\\|");
			if(celdas != null && celdas.length > 0)
				for(int i=0; i<celdas.length; i++){
					if(celdas[i] != null && !celdas[i].equals(""))
						createCell4Object(wb, row, i, celdas[i], DEFAULT_CELL_COLOR, false);
				}
			rowIndex++;
		}
		return rowIndex;
	}

	private void escribeFecha(Workbook wb, Sheet sheetMapeo, int fila, int columna, Date fecha){
		SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy ", new Locale("es", "ES"));
		Row row = sheetMapeo.getRow(fila);
		writeCell4Object(wb, row, columna, dateFormat.format(fecha));
	}

	private void setValue(Workbook wb, Cell cell, CellStyle cellStyle, Object obj){

		if(obj instanceof String){
			cell.setCellValue((String) obj);
			cell.setCellType(CellType.STRING);
		}else if(obj instanceof BigDecimal){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0.00;\\-#,##0.00"));
			cell.setCellValue( ((BigDecimal) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Integer){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0.00;\\-#,##0.00"));
			cell.setCellValue( ((Integer) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Long){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0.00;\\-#,##0.00"));
			cell.setCellValue( ((Long) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Float){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0.00;\\-#,##0.00"));
			cell.setCellValue( ((Float) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Double){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0.00;\\-#,##0.00"));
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

	

	private Cell writeCell4Object(Workbook wb, Row row, int col, Object obj){

		//		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.getCell(col);

		if(cell != null){
			CellStyle cellStyle = cell.getCellStyle();

			this.setValue(wb, cell, cellStyle, obj);

			cell.setCellStyle(cellStyle);
		}
		return cell;
	}
	
	
	public List<BitacoraConciliacionVO> getAllBitacoraConciliacion() throws Exception{
		Connection conn = null;
		List<BitacoraConciliacionVO> listBitacora = new ArrayList<BitacoraConciliacionVO>();

		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();

			String sql = "select id, fechaConciliacion, fechaAprobacion, diferencial, username, descripcion, clave_portafolio "
					+ " from bitacoraConciliacion where status='AUTH' order by fechaConciliacion desc";

			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				BitacoraConciliacionVO bitacora = new BitacoraConciliacionVO();
				bitacora.setId(rs.getLong("id"));
				bitacora.setFechaConciliacion(rs.getDate("fechaConciliacion"));
				bitacora.setFechaAprobacion(rs.getDate("fechaAprobacion"));
				bitacora.setDif(rs.getDouble("diferencial"));
				bitacora.setUserName(rs.getString("username"));
				bitacora.setDescripcion(rs.getString("descripcion"));
				bitacora.setDescripcion(rs.getString("descripcion"));
				bitacora.setClavePortafolio(rs.getString("clave_portafolio"));
				
				listBitacora.add(bitacora);
			}

			ps.close();

		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return listBitacora;
	}

	public BitacoraConciliacionVO getBitacoraConciliacion(Long id) throws Exception{
		Connection conn = null;

		BitacoraConciliacionVO bitacora = null;

		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();

			String sql = "select id, fechaConciliacion, fechaAprobacion, diferencial, username, descripcion, clave_portafolio "
					+ " from bitacoraConciliacion where id = " + id.longValue();

			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			if( rs.next() ) {
				bitacora = new BitacoraConciliacionVO();
				bitacora.setId(rs.getLong("id"));
				bitacora.setFechaConciliacion(rs.getDate("fechaConciliacion"));
				bitacora.setFechaAprobacion(rs.getDate("fechaAprobacion"));
				bitacora.setDif(rs.getDouble("diferencial"));
				bitacora.setUserName(rs.getString("username"));
				bitacora.setDescripcion(rs.getString("descripcion"));
				bitacora.setClavePortafolio(rs.getString("clave_portafolio"));
			}

			ps.close();

		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return bitacora;
	}

	public List<Conciliacion> getConciliacionDetalle(long id) throws Exception{
		Connection conn = null;
		List<Conciliacion> listConciliacion = new ArrayList<Conciliacion>();

		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();
			
			String sql = "select bd.*, c.grupoOrden, left(cuentaInfonavit,4) mayorf from bitacoraConciliacionDetalle bd inner join categoriasConciliacion c on left(bd.cuentaInfonavit,4)=mayorf where bd.idConciliacion=" + id + " order by c.grupoOrden, bd.id";
			
			ps = conn.prepareStatement(sql);
			ResultSet rsInfona = ps.executeQuery();
			
			String lastAccInf = "";
			Conciliacion con = null;
			while( rsInfona.next() ) {
				
				String currAccInf = rsInfona.getString("cuentaInfonavit");
				if(lastAccInf.equals(currAccInf)){
					con.setCuentasCovafCsv(con.getCuentasCovafCsv() + ", " +rsInfona.getString("cuentaCovaf"));
				}else{
					con = new Conciliacion();
					con.setPortafolio(rsInfona.getString("portafolio"));
					con.setDescripcion(rsInfona.getString("descripcion"));
					con.setCuentaInfonavit(currAccInf);
					con.setMontoInfonavit(rsInfona.getDouble("montoInfonavit"));
					con.getCategoriaConciliacion().setMayorF(rsInfona.getString("mayorf"));
					con.getCategoriaConciliacion().setCategoria(rsInfona.getString("categoria"));
					con.getCategoriaConciliacion().setReglaOper(rsInfona.getString("reglaOper"));
					con.getCategoriaConciliacion().setGrupoOrden(rsInfona.getInt("grupoOrden"));
					con.setCuentasCovafCsv(rsInfona.getString("cuentaCovaf"));
					con.setMontoCovafTotal(rsInfona.getDouble("montoCovaf"));
					con.getMontoDif();
					listConciliacion.add(con);
					lastAccInf = currAccInf;
				}
				
			}
			
			conciliacionService.addTotales(listConciliacion);

			ps.close();

		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return listConciliacion;
	}

	public List<CuentaCovaf> getCuentasCovafConciliacionDetalle(long id, String cuentaInfonavit) throws Exception{
		Connection conn = null;
		List<CuentaCovaf> cuentasCovaf = new ArrayList<CuentaCovaf>();

		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			PreparedStatement ps;
			conn = ds.getConnection();

			String sql = "select cuentaCovaf,montoCovaf from bitacoraConciliacionDetalle "
					+ " where idConciliacion=" + id + " and cuentaInfonavit='" + cuentaInfonavit + "' order by cuentaCovaf";

			ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				CuentaCovaf cuenta = new CuentaCovaf();
				cuenta.setCuentaCovaf(rs.getString("cuentaCovaf"));
				cuenta.setMontoCovaf(rs.getDouble("montoCovaf"));
				cuentasCovaf.add(cuenta);
			}

			ps.close();

		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return cuentasCovaf;
	}

	public byte[] exportConciliacion2Excel(BitacoraConciliacionVO bitacora) throws Exception{
		Connection conn = null;	

		byte[] xlsfile = null;
		try{
			
			List<String> titles = new ArrayList<String>(); 

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			StringBuilder sb = new StringBuilder();
			sb.append(" SELECT bd.portafolio, bd.categoria, bd.descripcion, bd.cuentaInfonavit, bd.montoInfonavit, bd.cuentaCovaf, bd.montoCovaf, \n" );
			sb.append(" cc.reglaOper, cc.grupoOrden \n"); 
			sb.append(" FROM bitacoraConciliacionDetalle bd \n");
			sb.append(" JOIN categoriasConciliacion cc ON  cc.mayorf = SUBSTRING ( bd.cuentaInfonavit ,1 , 4 ) \n"); 
			sb.append(" where bd.idConciliacion=" + bitacora.getId().longValue());
			sb.append(" ORDER BY cc.ordenReporte, bd.cuentaInfonavit " );

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			List<Conciliacion> lista = new ArrayList<Conciliacion>();

			while( rs.next() ) {
				Conciliacion conciliacion = new Conciliacion();
				conciliacion.setCategoriaConciliacion(new CategoriaConciliacion());

				conciliacion.setPortafolio(rs.getString("portafolio"));
				conciliacion.getCategoriaConciliacion().setCategoria(rs.getString("categoria"));
				conciliacion.setDescripcion(rs.getString("descripcion"));
				conciliacion.setCuentaInfonavit(rs.getString("cuentaInfonavit"));
				conciliacion.setMontoInfonavit(rs.getDouble("montoInfonavit"));
				conciliacion.setCuentasCovafCsv(rs.getString("cuentaCovaf"));
				conciliacion.setMontoCovafTotal(rs.getDouble("montoCovaf"));
				conciliacion.getCategoriaConciliacion().setReglaOper(rs.getString("reglaOper"));
				conciliacion.getCategoriaConciliacion().setGrupoOrden(rs.getInt("grupoOrden"));
				conciliacion.getMontoDif();
				lista.add(conciliacion);
			}

//			List<Conciliacion> listTotales = conciliacionService.getTotalesList(bitacora.getId());

			xlsfile = this.transformListConciliacion2ExcelFile(titles, 
					new String[]{"Portafolio","Categoria","Descripcion","Cuenta Infonavit","Monto Infonavit","Cuentas Covaf","Monto Covaf","Dif","Total Infonavit","Total Covaf","Dif Total"},  
					lista, null, bitacora.getId());

		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return xlsfile;
	}	




	public Conciliacion getMontosByIdAndCuentas(Long id, String  cuentas) throws Exception{
		Connection conn = null;	

		Conciliacion conciliacion = new Conciliacion();
		try{

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();
			Double montoInfonavit = 0d;
			Double montoCovaf = 0d;
			Double diferencia = 0d;

			StringBuilder sb = new StringBuilder();
			sb.append("      SELECT * FROM ( ");
			sb.append(" SELECT bd.portafolio, bd.categoria, bd.descripcion, bd.cuentaInfonavit, bd.montoInfonavit, bd.cuentaCovaf, bd.montoCovaf,  ");
			sb.append(" cc.reglaOper,  SUBSTRING ( bd.cuentaInfonavit ,1 , 4 )  as cta, cc.grupoOrden ");
			sb.append(" FROM bitacoraConciliacionDetalle bd  ");
			sb.append(" JOIN categoriasConciliacion cc ON  cc.mayorf = SUBSTRING ( bd.cuentaInfonavit ,1 , 4 )  ");
			sb.append(" where bd.idConciliacion = " + id);
			sb.append(" ) AS c  ");
			sb.append(" where SUBSTRING ( c.cta, 1,2  ) in (" + cuentas + ")  ");

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				conciliacion.setCategoriaConciliacion(new CategoriaConciliacion());

				String reglaOperacion = rs.getString("reglaOper");
				String categoria = rs.getString("categoria");
//				if(rs.getInt("cta") == 2416) //complemento activo
				if(categoria.equals("COM ACTIVO")) //complemento activo
					reglaOperacion = "++";
				
				int mult1 = reglaOperacion.charAt(0)=='+' ? 1 : -1;
				int mult2 = reglaOperacion.charAt(1)=='+' ? 1 : -1;

				LOGGER.debug( "" );
				LOGGER.debug( "*********************************************************************" );
				LOGGER.debug("cta = " + rs.getInt("cta") );
				LOGGER.debug( Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit )  + " * " + mult1 + " + " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ) + " * " + mult2 + " ");
				LOGGER.debug( "*********************************************************************" );
				LOGGER.debug("suma montoInfonavit = " + Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit ));
				LOGGER.debug("cta = " + rs.getInt("cta") );
				LOGGER.debug("(" + Utils.getValueFormat("###,###,###,###,##0.00", rs.getDouble("montoInfonavit") ) + ")*(" + mult1 + ")=" + 
						          Utils.getValueFormat("###,###,###,###,##0.00", (rs.getDouble("montoInfonavit") * mult1 )));
				
				montoInfonavit = montoInfonavit + (rs.getDouble("montoInfonavit") * mult1);
				
				LOGGER.debug("suma montoCovaf = " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ));
				LOGGER.debug("cta = " + rs.getInt("cta") );
				LOGGER.debug("(" + Utils.getValueFormat("###,###,###,###,##0.00", rs.getDouble("montoCovaf") ) + ")*(" + mult2 + ")=" + 
								  Utils.getValueFormat("###,###,###,###,##0.00", (rs.getDouble("montoCovaf") * mult2 )));
				
				montoCovaf = montoCovaf + (rs.getDouble("montoCovaf") * mult2);

				LOGGER.debug( "---------------------------------------------------------------------" );
				LOGGER.debug( "suma montoInfonavit = " + Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit ));
				LOGGER.debug( "suma montoCovaf = " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ));
				LOGGER.debug( "" );
				
				conciliacion.setMontoInfonavit(rs.getDouble("montoInfonavit"));
				conciliacion.setMontoCovafTotal(rs.getDouble("montoCovaf"));
				conciliacion.getCategoriaConciliacion().setReglaOper(reglaOperacion);
				conciliacion.getCategoriaConciliacion().setGrupoOrden(rs.getInt("grupoOrden"));
				diferencia = diferencia + conciliacion.getMontoDif();
			}
			conciliacion.setMontoInfonavit(montoInfonavit);
			conciliacion.setMontoCovafTotal(montoCovaf);
			conciliacion.setMontoDif(diferencia);
			conciliacion.getCategoriaConciliacion().setReglaOper(null);

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return conciliacion;
	}

	@Override
	public Conciliacion getTotalByIdAndCategoria(Long id, String  categoria) throws Exception{
		Connection conn = null;	

		Conciliacion conciliacion = new Conciliacion();
		try{

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();
			Double montoInfonavit = 0d;
			Double montoCovaf = 0d;
			Double diferencia = 0d;

			StringBuilder sb = new StringBuilder();
			sb.append("      SELECT * FROM ( ");
			sb.append(" SELECT bd.portafolio, bd.categoria, bd.descripcion, bd.cuentaInfonavit, bd.montoInfonavit, bd.cuentaCovaf, bd.montoCovaf,  ");
			sb.append(" cc.reglaOper,  SUBSTRING ( bd.cuentaInfonavit ,1 , 4 )  as cta, cc.grupoOrden ");
			sb.append(" FROM bitacoraConciliacionDetalle bd  ");
			sb.append(" JOIN categoriasConciliacion cc ON  cc.mayorf = SUBSTRING ( bd.cuentaInfonavit ,1 , 4 )  ");
			sb.append(" where bd.idConciliacion = " + id);
			sb.append(" ) AS c  ");
			sb.append(" where cc.categoria = '" + categoria + "'");

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				conciliacion.setCategoriaConciliacion(new CategoriaConciliacion());

				String reglaOperacion = rs.getString("reglaOper");
				
				int mult1 = reglaOperacion.charAt(0)=='+' ? 1 : -1;
				int mult2 = reglaOperacion.charAt(1)=='+' ? 1 : -1;

				LOGGER.debug( "" );
				LOGGER.debug( "*********************************************************************" );
				LOGGER.info("cta = " + rs.getInt("cta") );
				LOGGER.info( Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit )  + " * " + mult1 + " + " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ) + " * " + mult2 + " ");
				LOGGER.debug( "*********************************************************************" );
				LOGGER.debug("suma montoInfonavit = " + Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit ));
				LOGGER.debug("cta = " + rs.getInt("cta") );
				LOGGER.debug("(" + Utils.getValueFormat("###,###,###,###,##0.00", rs.getDouble("montoInfonavit") ) + ")*(" + mult1 + ")=" + 
						          Utils.getValueFormat("###,###,###,###,##0.00", (rs.getDouble("montoInfonavit") * mult1 )));
				
				montoInfonavit = montoInfonavit + (rs.getDouble("montoInfonavit") * mult1);
				
				LOGGER.debug("suma montoCovaf = " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ));
				LOGGER.debug("cta = " + rs.getInt("cta") );
				LOGGER.debug("(" + Utils.getValueFormat("###,###,###,###,##0.00", rs.getDouble("montoCovaf") ) + ")*(" + mult2 + ")=" + 
								  Utils.getValueFormat("###,###,###,###,##0.00", (rs.getDouble("montoCovaf") * mult2 )));
				
				montoCovaf = montoCovaf + (rs.getDouble("montoCovaf") * mult2);

				LOGGER.debug( "---------------------------------------------------------------------" );
				LOGGER.debug( "suma montoInfonavit = " + Utils.getValueFormat("###,###,###,###,##0.00", montoInfonavit ));
				LOGGER.debug( "suma montoCovaf = " + Utils.getValueFormat("###,###,###,###,##0.00", montoCovaf ));
				LOGGER.debug( "" );
				
				conciliacion.setMontoInfonavit(rs.getDouble("montoInfonavit"));
				conciliacion.setMontoCovafTotal(rs.getDouble("montoCovaf"));
				conciliacion.getCategoriaConciliacion().setReglaOper(reglaOperacion);
				conciliacion.getCategoriaConciliacion().setGrupoOrden(rs.getInt("grupoOrden"));
				diferencia = diferencia + conciliacion.getMontoDif();
			}
			conciliacion.setMontoInfonavit(montoInfonavit);
			conciliacion.setMontoCovafTotal(montoCovaf);
			conciliacion.setMontoDif(diferencia);
			conciliacion.getCategoriaConciliacion().setReglaOper(null);

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return conciliacion;
	}

	@Override
	public String getCuentasByCategoria(String categoria) throws Exception{
		Connection conn = null;	
		String resultado = "";

		try{

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			StringBuilder sb = new StringBuilder();
			sb.append(" SELECT DISTINCT ( SUBSTRING ( cc.mayorf ,1 , 2 ) ) as cuenta ");
			sb.append(" FROM categoriasConciliacion cc   ");
			sb.append(" WHERE cc.categoria = '" + categoria + "'");

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				resultado = resultado + "'" + rs.getString("cuenta") + "'," ;
			}
			
			if(resultado != null && !resultado.equals("") && resultado.length() > 2)
				resultado = resultado.substring(0, resultado.length()-1);

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return resultado;
	}
	@Override
	public String getCuentasByGrupoOrden(int idGrupoOrden) throws Exception{
		Connection conn = null;	
		String resultado = "";

		try{

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			StringBuilder sb = new StringBuilder();
			sb.append(" SELECT DISTINCT ( SUBSTRING ( cc.mayorf ,1 , 2 ) ) as cuenta ");
			sb.append(" FROM categoriasConciliacion cc   ");
			sb.append(" WHERE cc.grupoOrden = " + idGrupoOrden);

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				resultado = resultado + "'" + rs.getString("cuenta") + "'," ;
			}
			
			if(resultado != null && !resultado.equals("") && resultado.length() > 2)
				resultado = resultado.substring(0, resultado.length()-1);

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return resultado;
	}




	public Date getFechaById(Long id){
		Connection conn = null;	

		Date fecha = null;
		try{

			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			StringBuilder sb = new StringBuilder();
			sb.append(" SELECT fechaConciliacion ");
			sb.append(" FROM bitacoraConciliacion b  ");
			sb.append(" where id =  " + id);

			PreparedStatement ps = conn.prepareStatement(sb.toString());
			ResultSet rs = ps.executeQuery();

			while( rs.next() ) {
				fecha = rs.getDate("fechaConciliacion");
			}

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}

		}

		return fecha;
	}


	public Integer getlevetClasif(Conciliacion con){
		Integer val;
		switch(con.getCategoriaConciliacion().getCategoria()){
		case "ACTIVO":
			val = 1;
			break;
		case "PASIVO":
			val = 2;
			break;
		case "CAPITAL":
			val = 3;
			break;
		case "CTAS RES INGRESOS":
			val = 4;
			break;
		case "CTAS RES EGRESOS":
			val = 5;
			break;
		case "CTA RES INGRESOS":
			val = 6;
			break;
		case "CTAS DE ORDEN":
			val = 7;
			break;
		default:
			val = 99;
		}
		return val;
	}
	
	public byte[] transformListConciliacion2ExcelFile(List<String> titles, String[] headers, 
			List<Conciliacion> listDatos, List<Conciliacion> listTotales, Long id) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			ClassLoader classLoader = this.getClass().getClassLoader();

			Date fecha = this.getFechaById(id);
			LOGGER.info("rutaPlantillaConciliacion = " + loadProperties.getProperty("rutas","rutaPlantillaConciliacion"));
			LOGGER.info("-----------" + classLoader.getResource("/").getPath());
			File myFile = new File(classLoader.getResource("/").getPath() + loadProperties.getProperty("rutas", "rutaPlantillaConciliacion") );

			FileInputStream fis = new FileInputStream(myFile);

			Workbook wb = new XSSFWorkbook(fis);

			String[] headersData = {"", "Portafolio", "Categoria", "Cuenta Infonavit", "Monto Infonavit", "Cuentas Covaf", "Monto Covaf", "Diferencia"};

			this.crearMapeo(wb, fecha);
			this.crearData(wb, titles, headersData, listDatos, id, fecha);
			this.crearTotales(wb, id, fecha);

			wb.write(baos);
			wb.close();
			 
			return baos.toByteArray();
		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}

	}
	
	private void crearMapeo(Workbook wb, Date fecha){

		Sheet sheetMapeo = wb.getSheet("Mapeo de Cuentas");

		this.escribeFecha(wb, sheetMapeo, 2, 3, fecha);

		int rowIndex = 8;
		int colSumary = 1;

		Short rowColor = DEFAULT_CELL_COLOR;

		List<AsientosInstitutoReglasVO>  lista = asientosInstitutoReglasService.buscarAll();

		for(AsientosInstitutoReglasVO asientosInstitutoReglasVO:lista){
			Row row = sheetMapeo.createRow(rowIndex);
			rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;

			createCell4Object(wb, row, colSumary , asientosInstitutoReglasVO.getCuentaINFONAVITG(), rowColor);
			createCell4Object(wb, row, colSumary + 1, asientosInstitutoReglasVO.getOpcnF(), rowColor);
			createCell4Object(wb, row, colSumary + 2, asientosInstitutoReglasVO.getCuentaCOVAFG(), rowColor);
			createCell4Object(wb, row, colSumary + 3, asientosInstitutoReglasVO.getMvto(), rowColor);
			rowIndex++;
		}

	}

	private void crearTotales(Workbook wb, Long id, Date fecha) throws Exception{

		
		try {
			Sheet sheetTotales = wb.getSheet("Totales");
			FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();

			int rowIndex = 8;

			this.escribeFecha(wb, sheetTotales, 3, 5, fecha);

			Conciliacion totalActivo = new Conciliacion();
			Conciliacion totalPasivo = new Conciliacion();
			Conciliacion totalCapital = new Conciliacion();
			Conciliacion totalEgresos = new Conciliacion();
			Conciliacion totalIngresos = new Conciliacion();
			Conciliacion concil = new Conciliacion(); 
			String cuentas = "";

			for(int z=1; z<9; z++ ) {
				switch(z){
				case 1: //"ACTIVO":
					cuentas =  this.getCuentasByGrupoOrden(1); //"'11','12','15','19','24'";
					totalActivo = this.getMontosByIdAndCuentas(id, cuentas);
					totalActivo.getCategoriaConciliacion().setCategoria("ACTIVO");
					//				totalActivo.getCategoriaConciliacion().setReglaOper(ConciliacionService.getNaturalezaCuentaOperacion(concil.getCategoriaConciliacion().getGrupoOrden()));
					break;
				case 2: //"PASIVO":
					cuentas = this.getCuentasByGrupoOrden(2); //"'22','23'";
					totalPasivo = this.getMontosByIdAndCuentas(id, cuentas);
					totalPasivo.getCategoriaConciliacion().setCategoria("PASIVO");
					//				totalActivo.getCategoriaConciliacion().setReglaOper(ConciliacionService.getNaturalezaCuentaOperacion(concil.getCategoriaConciliacion().getGrupoOrden()));
					break;
				case 3: //"CAPITAL":
					cuentas = this.getCuentasByGrupoOrden(3); //"'31'";
					totalCapital = this.getMontosByIdAndCuentas(id, cuentas);
					totalCapital.getCategoriaConciliacion().setCategoria("CAPITAL");
					break;
				case 4: //"CTAS RES INGRESOS":
					break;
				case 5: //"CTAS RES EGRESOS":
					cuentas = this.getCuentasByGrupoOrden(5); //"'51'";
					concil = this.getMontosByIdAndCuentas(id, cuentas);
					totalEgresos.setCategoriaConciliacion(concil.getCategoriaConciliacion());
					totalEgresos.getCategoriaConciliacion().setCategoria("EGRESOS");
					totalEgresos.setMontoInfonavit( concil.getMontoInfonavit());
					totalEgresos.setMontoCovafTotal(concil.getMontoCovafTotal());
					totalEgresos.getCategoriaConciliacion().setReglaOper("++");
					break;
				case 6: //"CTA RES INGRESOS":
					cuentas = this.getCuentasByGrupoOrden(4); //"'41','61'";
					cuentas = cuentas + "," + this.getCuentasByGrupoOrden(6); //"'41','61'";
					concil = this.getMontosByIdAndCuentas(id, cuentas);
					totalIngresos.setCategoriaConciliacion(concil.getCategoriaConciliacion());
					totalIngresos.getCategoriaConciliacion().setCategoria("INGRESOS");
					totalIngresos.setMontoInfonavit( concil.getMontoInfonavit());
					totalIngresos.setMontoCovafTotal(concil.getMontoCovafTotal());
					if(concil.getCategoriaConciliacion().getGrupoOrden() != null)
						totalIngresos.getCategoriaConciliacion().setReglaOper(conciliacionService.getNaturalezaCuentaOperacion(concil.getCategoriaConciliacion().getGrupoOrden()));
					else
						totalIngresos.getCategoriaConciliacion().setReglaOper("++");
					break;
				case 7: //"CTAS DE ORDEN":
					break;
				}
			}

			int colSumary = 3;

			//ACTIVO
			rowIndex = 8;
			Row rowSumary = sheetTotales.getRow(rowIndex);
			writeCell4Object(wb, rowSumary, colSumary, totalActivo.getCategoriaConciliacion().getCategoria() );
			writeCell4Object(wb, rowSumary, colSumary + 1, totalActivo.getMontoInfonavit() );
			writeCell4Object(wb, rowSumary, colSumary + 2, totalActivo.getMontoCovafTotal() * -1 );
			writeCell4Object(wb, rowSumary, colSumary + 3, totalActivo.getMontoDifr() );

			//PASIVO
			rowIndex = 10;
			rowSumary = sheetTotales.getRow(rowIndex);
			writeCell4Object(wb, rowSumary, colSumary, totalPasivo.getCategoriaConciliacion().getCategoria() );
			writeCell4Object(wb, rowSumary, colSumary + 1, totalPasivo.getMontoInfonavit() );
			writeCell4Object(wb, rowSumary, colSumary + 2, totalPasivo.getMontoCovafTotal() );
			writeCell4Object(wb, rowSumary, colSumary + 3, totalPasivo.getMontoDifr() );

			//CAPITAL
			rowIndex = 12;
			rowSumary = sheetTotales.getRow(rowIndex);
			writeCell4Object(wb, rowSumary, colSumary, totalCapital.getCategoriaConciliacion().getCategoria() );
			writeCell4Object(wb, rowSumary, colSumary + 1, totalCapital.getMontoInfonavit() );
			writeCell4Object(wb, rowSumary, colSumary + 2, totalCapital.getMontoCovafTotal() );
			writeCell4Object(wb, rowSumary, colSumary + 3, totalCapital.getMontoDifr() );



			//INGRESOS
			rowIndex = 20;
			rowSumary = sheetTotales.getRow(rowIndex); // sheetTotales.getRow(rowIndex);
			writeCell4Object(wb, rowSumary, colSumary, totalIngresos.getCategoriaConciliacion().getCategoria() );
			writeCell4Object(wb, rowSumary, colSumary + 1, totalIngresos.getMontoInfonavit() );
			writeCell4Object(wb, rowSumary, colSumary + 2, totalIngresos.getMontoCovafTotal() );
			writeCell4Object(wb, rowSumary, colSumary + 3, totalIngresos.getMontoDif() );

			//EGRESOS
			rowIndex = 21;
			rowSumary = sheetTotales.getRow(rowIndex); // sheetTotales.getRow(rowIndex);
			writeCell4Object(wb, rowSumary, colSumary, totalEgresos.getCategoriaConciliacion().getCategoria() );
			writeCell4Object(wb, rowSumary, colSumary + 1, totalEgresos.getMontoInfonavit() );
			writeCell4Object(wb, rowSumary, colSumary + 2, totalEgresos.getMontoCovafTotal() * -1 );
			writeCell4Object(wb, rowSumary, colSumary + 3, totalEgresos.getMontoDif() );

			//UTILIDAD (PERDIDA) EJERCICIO
			rowIndex = 13;
			rowSumary = sheetTotales.getRow(rowIndex);
			evaluator.evaluateFormulaCell
			(rowSumary.getCell(colSumary + 1));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 2));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 3));

			//TOTAL DE CAPITAL
			rowIndex = 14;
			rowSumary = sheetTotales.getRow(rowIndex);
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 1));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 2));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 3));

			//PASIVO Y CAPITAL
			rowIndex = 16;
			rowSumary = sheetTotales.getRow(rowIndex);
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 1));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 2));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 3));

			//DIFERENCIA
			rowIndex = 17;
			rowSumary = sheetTotales.getRow(rowIndex);
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 1));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 2));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 3));

			//UTILIDAD (PERDIDA) EJERCICIO
			rowIndex = 22;
			rowSumary = sheetTotales.getRow(rowIndex);
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 1));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 2));
			evaluator.evaluateFormulaCell(rowSumary.getCell(colSumary + 3));
			
			
		}catch(Exception e ){
			LOGGER.info("error" + e);
		}
	
		

	}
	
	
	
	public List<BitacoraConciliacionVO> obtenerConciliacionFC(Date fechaConciliacion) {
		List<BitacoraConciliacionVO> listaConciliacionVO = null;
		LOGGER.info("Entro service:"   + fechaConciliacion);
		try {
			List<BitacoraConciliacion> listaObtenerConciliacion = null;

			listaObtenerConciliacion = BitacoraConciliacionDAO.obtenerListaConciliacion(fechaConciliacion);


			LOGGER.info("Entro: " + listaObtenerConciliacion.size());

			if (listaObtenerConciliacion != null) {
				listaConciliacionVO = new ArrayList<BitacoraConciliacionVO>();

				for (BitacoraConciliacion bitacoraConciliacion : listaObtenerConciliacion) {
					
					BitacoraConciliacionVO bitacoraConciliacionVO = new BitacoraConciliacionVO();
					BeanUtils.copyProperties(bitacoraConciliacion, bitacoraConciliacionVO);
					listaConciliacionVO.add(bitacoraConciliacionVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaConciliacionVO;

	}

	
	
	
	public List<BitacoraConciliacionVO> obtenerConciliacionFA(Date fechaAprobacion) {
		List<BitacoraConciliacionVO> listaConciliacionVO = null;
		LOGGER.info("Entro service:"   + fechaAprobacion);
		try {
			List<BitacoraConciliacion> listaObtenerConciliacion = null;

			listaObtenerConciliacion = BitacoraConciliacionDAO.obtenerListaConciliacionFA(fechaAprobacion);


			LOGGER.info("Entro: " + listaObtenerConciliacion.size());

			if (listaObtenerConciliacion != null) {
				listaConciliacionVO = new ArrayList<BitacoraConciliacionVO>();

				for (BitacoraConciliacion bitacoraConciliacion : listaObtenerConciliacion) {
					
					BitacoraConciliacionVO bitacoraConciliacionVO = new BitacoraConciliacionVO();
					BeanUtils.copyProperties(bitacoraConciliacion, bitacoraConciliacionVO);
					listaConciliacionVO.add(bitacoraConciliacionVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaConciliacionVO;

	}


}

