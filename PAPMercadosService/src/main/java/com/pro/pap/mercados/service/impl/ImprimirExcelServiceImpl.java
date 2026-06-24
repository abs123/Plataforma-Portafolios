package com.pro.pap.mercados.service.impl;




import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.service.ImprimirExcelService;
import com.pro.pap.mercados.vo.ConciliacionRenglon;



@Service
@Scope("prototype")
public class ImprimirExcelServiceImpl implements ImprimirExcelService{

	private static Logger LOGGER = LoggerFactory.getLogger(ImprimirExcelServiceImpl.class);



	StringBuilder writer = new StringBuilder();

	Pattern fecha  = Pattern.compile("^(?:(?:31(\\/|-|\\.)(?:0?[13578]|1[02]))\\1|(?:(?:29|30)(\\/|-|\\.)(?:0?[1,3-9]|1[0-2])\\2))(?:(?:1[6-9]|[2-9]\\d)?\\d{2})$|^(?:29(\\/|-|\\.)0?2\\3(?:(?:(?:1[6-9]|[2-9]\\d)?(?:0[48]|[2468][048]|[13579][26])|(?:(?:16|[2468][048]|[3579][26])00))))$|^(?:0?[1-9]|1\\d|2[0-8])(\\/|-|\\.)(?:(?:0?[1-9])|(?:1[0-2]))\\4(?:(?:1[6-9]|[2-9]\\d)?\\d{2})$",Pattern.CASE_INSENSITIVE);

	private boolean formatearFecha  = true;
	String formatoTo  = "yyyyMMdd";

	public void toJson(Workbook libro,int pagina) throws IOException {
		Workbook workbook;
		writer.setLength(0);
		writer = new StringBuilder(); 

		workbook = libro;

		Pattern patron = Pattern.compile("\"|\\[|\\]|\\n|\\“|\\”|\\t", Pattern.CASE_INSENSITIVE);
		Matcher filtro;

		Sheet sheet = workbook.getSheetAt(pagina);
		Iterator<Row> rows = sheet.rowIterator();
		int column = 0;
		writer.append("[");
		while (rows.hasNext()) {
			Row row = rows.next();
			int lastRow = row.getLastCellNum();
			writer.append("{");
			for (int x = 0; x < lastRow; x++) {
				Cell cell = row.getCell(x, MissingCellPolicy.RETURN_BLANK_AS_NULL);
				writer.append("\"column"+column+"\":");
				writer.append("\"");
				filtro = patron.matcher(cellType(cell));
				String dato = filtro.replaceAll(" ");
				writer.append(dato.trim());
				writer.append("\"");

				if(x+1 < lastRow)
					writer.append(",");

				column++;
			}
			writer.append("}");
			if(rows.hasNext())
				writer.append(",");
			column  = 0;
		}

		writer.append("]");

	}






	public String cellType(Cell cell){

		if(cell == null){
			return "";
		}

		if(formatearFecha){
			//detecta fecha con patron de fecha en ingles
			Pattern fecha2  = Pattern.compile("(([\\d]{1,})([\\W](Jan|Mar|May|Jul|Sept|Sep|Nov|Feb|Apr|Jun|Aug|Oct|Dec)[\\W])([\\d]{1,}))|(((Jan|Mar|May|Jul|Sept|Sep|Nov|Feb|Apr|Jun|Aug|Oct|Dec)[\\W])([\\d]{1,})[\\W]([\\d]{1,}))|(([\\d]{1,})[\\W]([\\d]{1,})[\\W](Jan|Mar|May|Jul|Sept|Sep|Nov|Feb|Apr|Jun|Aug|Oct|Dec))",Pattern.CASE_INSENSITIVE);

			if(fecha2.matcher(cell.toString().trim()).matches()){
				SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy",Locale.ENGLISH);
				SimpleDateFormat formato2 = new SimpleDateFormat(formatoTo);
				try {
					Date date = formatter.parse(cell.toString().trim());	
					return formato2.format(date);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		if(cell.getCellType() == CellType.BOOLEAN){
			if(cell.getBooleanCellValue()){
				return "True";
			}else{
				return "False";
			}
		}else if(cell.getCellType() == CellType.FORMULA){ 	
			if(cell.getCachedFormulaResultType() == CellType.NUMERIC){
				return cell.getNumericCellValue()+"";
			}else if(cell.getCachedFormulaResultType() == CellType.STRING){
				return cell.getRichStringCellValue()+"";
			}
		}else if(cell.getCellType() == CellType.NUMERIC){
			Matcher notacionCientifica1 = Pattern.compile("[-+]?[0-9]*\\.?([0-9]+([eE][-+]?[0-9]+))?").matcher(cell.toString());
			DecimalFormat num = new DecimalFormat("0.######"); 
			if(notacionCientifica1.matches() ){
				double val = Double.parseDouble(cell.toString()); 
				Locale.setDefault(Locale.US); 
				return num.format(val); 
			}
			return num.format(cell.getNumericCellValue());

		}else if(cell.getCellType() == CellType.STRING){
			if(formatearFecha){
				if(fecha.matcher(cell.getRichStringCellValue().getString()).matches()){
					SimpleDateFormat formato = 
							new SimpleDateFormat("dd/MM/yyyy", new Locale("es","ES"));
					SimpleDateFormat formato2 = 
							new SimpleDateFormat(formatoTo, new Locale("es","ES"));
					Date fechaObtenida = null;
					try {
						fechaObtenida   = formato.parse(cell.getRichStringCellValue().getString());
					} catch (ParseException e) {
						e.printStackTrace();
					}
					return formato2.format(fechaObtenida);
				}
			}
			return cell.getRichStringCellValue().getString();
		}	
		return null;
	}


	public void resetStrings(){
		writer.setLength(0);
		writer = new StringBuilder(); 
	}


	@Override
	public StringBuilder ExcelToDocument(InputStream in,Integer type) throws IOException{
		int paginas  ;
		StringBuilder html = new StringBuilder();
		Workbook  workbook = null;

		resetStrings();



		try {
			workbook =   WorkbookFactory.create(in);
		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
		}

		paginas  = workbook.getNumberOfSheets();

		html.append("{");
		for(int i =0; i < paginas;i++){

			switch (type) {
			case 1:
				this.toJson(workbook,i);
				break;
			}

			html.append("\"pagina"+i+"\":");
			html.append(this.getDocument());
			if((i+1) < paginas)
				html.append(",");
		}
		html.append("}");

		in.close();
		return html;



	}


	@Override
	public String getDocument() {

		return writer.toString().trim();
	}






	@Override
	public void formatearFechas(boolean formatear,String formatoFecha) {
		this.formatearFecha = formatear;
		this.formatoTo  = formatoFecha;

	}






	@Override
	public void formatearFechas(boolean formatear) {
		// TODO Auto-generated method stub

	}



	//buscar una palabra en una hoja y encontrar su ubicación	    
	public static int[] findRow(Sheet sheet, String cellContent) {

		//position to fill
		int[] datos = new int[2]; 

		for (Row row : sheet) {

			for (Cell cell : row) {
				if (cell.getCellType() == CellType.STRING && cellContent!=null) {
					if (cell.getStringCellValue().trim().contentEquals((cellContent))) {
						datos [0] =row.getPhysicalNumberOfCells(); //cell position
						datos [1] =row.getRowNum(); // row position

						return datos ;

					}
				}
			}
		}

		return datos;
	}

	//buscar una palabra en una hoja y encontrar su ubicación	    
	public static int[] findRow(XSSFSheet sheet, String cellContent) {

		int[] datos = new int[2]; 

		Iterator<Row> rows = sheet.rowIterator();
		while (rows.hasNext()) {
			XSSFRow row = (XSSFRow) rows.next();
			Iterator<Cell> cells = row.cellIterator();
			while (cells.hasNext()) {
				XSSFCell cell = (XSSFCell) cells.next();
				if (cell.getCellType() == CellType.STRING && cellContent!=null) {
					if (cell.getStringCellValue().trim().contentEquals((cellContent))) {
						datos [0] =row.getPhysicalNumberOfCells(); //cell position
						datos [1] =row.getRowNum(); // row position
						return datos ;
					}
				}
			}
		}
		return datos;
	}

	//buscar una palabra en una hoja y encontrar su ubicación	    
	public static ConciliacionRenglon findRenglon(Sheet sheet, String cellContent) {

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

	//buscar una palabra en una hoja y encontrar su ubicación	    
	public static void findAndReplace(Sheet sheet, String cellContent, String cellReplacement) {
		
		 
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
						cell.setCellValue(cellReplacement);
						return  ;
					}
				}
			}
		}
		return ;
	}
	
}
