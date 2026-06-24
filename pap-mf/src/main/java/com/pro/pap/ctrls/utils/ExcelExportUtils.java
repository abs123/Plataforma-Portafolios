package com.pro.pap.ctrls.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.pro.pap.mercados.service.ws.operaciones.detalle.DetalleSaldoDTO;

@SuppressWarnings({ "unchecked", "rawtypes"})
public class ExcelExportUtils {

	private Short headerColor;

	public byte[] transformQuery2ExcelFile( Connection conn, String query, List<String> titles ) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			Workbook wb = new XSSFWorkbook();
			Sheet sheet = wb.createSheet("data");


			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			int rowIndex = 0;
			int colCount = rs.getMetaData().getColumnCount();

			Row row;
			for(String title : titles){
				row = sheet.createRow(rowIndex);
				Cell cell = row.createCell(0);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(title);
				rowIndex++;
			}			

			row = sheet.createRow(rowIndex);
			for(int col = 1; col <= colCount; col++){
				sheet.setColumnWidth(col-1, 4000);
				Cell cell = row.createCell(col-1);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(rs.getMetaData().getColumnLabel(col));
			}
			rowIndex++;

			while( rs.next() ) {
				row = sheet.createRow(rowIndex);				
				for(int col = 1; col <= colCount; col++){
					createCell4Object(row, col-1, rs.getObject(col), null);
				}
				rowIndex++;
			}

			wb.write(baos);
			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}
	
	   
	public byte[] saldoOperadoFormatter(String[] headers,List datos,Date fecha) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		Workbook wb = new XSSFWorkbook();
		Locale locale  = new Locale("es", "MX");
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yy", locale);
		try {
			
			String contrato = "";
			
			
			
			Sheet sheet = wb.createSheet("data");
			
			int rowIndex = 0;
			
			List<DetalleSaldoDTO> detalle  = datos;
			
			for( DetalleSaldoDTO arg0 : detalle) {
				if(arg0.getContrato()!=null) {
					contrato = arg0.getContrato();
					break;
				}
			}
			
			
			
			Row row;
			
			row = sheet.createRow(rowIndex++);
			
			row.createCell(0).setCellValue("Contrato");
			row.createCell(1).setCellValue(contrato);
			
			row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue("Fecha");
			row.createCell(1).setCellValue(dateFormat.format(fecha));
			
			
			row = sheet.createRow(rowIndex++);
			row = sheet.createRow(rowIndex++);
			int headersCol = 0;
			for(String title : headers){
				Cell cell = row.createCell(headersCol++);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(title);
				 
			}
			row = sheet.createRow(rowIndex++);
			
			
			for (DetalleSaldoDTO det : detalle) {
				
				boolean continuar = true;
				
				if(det.getContraparte() == null && det.getTipoValor() == null && det.getEmisora() == null && det.getOperacion() == null 
						&& det.getSerie() == null && det.getRazon()== null && det.getImporte() == null) {
					  continuar = false;
				}

				if(continuar == true) {
					Cell cell = row.createCell(0);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getContraparte()));
	
					cell = row.createCell(1);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getTipoValor()));
	
					cell = row.createCell(2);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getEmisora()));
	
					cell = row.createCell(3);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getOperacion()));
	
					cell = row.createCell(4);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getSerie()));
	
					cell = row.createCell(5);
					cell.setCellType(CellType.NUMERIC);
					cell.setCellValue(det.getRazon()!= null ? det.getRazon() : 0);
					
					cell = row.createCell(6);
					cell.setCellType(CellType.NUMERIC);
					cell.setCellValue(det.getImporte()!= null ? det.getImporte() : 0);
					
					cell = row.createCell(7);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getDescripcion()));
					
					
					cell = row.createCell(8);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(notNullPointerEx(det.getCargoAbono()));
					
					
					row = sheet.createRow(rowIndex++);
				}
				
				continuar = true;

			}
			
			sheet.autoSizeColumn(0);
			sheet.autoSizeColumn(1);
			sheet.autoSizeColumn(2);
			sheet.autoSizeColumn(3);
			sheet.autoSizeColumn(4);
			sheet.autoSizeColumn(5);
			sheet.autoSizeColumn(6);
			sheet.autoSizeColumn(7);
			sheet.autoSizeColumn(8);
			
			wb.write(baos);
			wb.close();
			
			return baos.toByteArray();
			
		}catch(Exception e) {
			return null;
		}
		
		
	 
		

		
	 
		
		
		
	}
	
	public String notNullPointerEx(Object arg0) {
		if(arg0!=null) {
			if(arg0  instanceof Double) {
				DecimalFormat df = new DecimalFormat("#,##0.00");
				return df.format(arg0);
			}
			return  arg0.toString();
		}else {
			return "";
		}
	}

	public byte[] transformListOfObject2ExcelFile(List<String> titles, String[] headers, String[] propNames, List list) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			Workbook wb = new XSSFWorkbook();
			Sheet sheet = wb.createSheet("data");

			int rowIndex = 0;
			int colCountHeaders = headers.length;
			int colCount = propNames.length;

			Row row;
			for(String title : titles){
				row = sheet.createRow(rowIndex);
				Cell cell = row.createCell(0);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(title);
				rowIndex++;
			}			

			row = sheet.createRow(rowIndex);
			for(int col = 0; col < colCountHeaders; col++){
				sheet.setColumnWidth(col, 4000);
				Cell cell = row.createCell(col);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(headers[col]);
			}
			rowIndex++;

			for(Object obj : list ) {
				row = sheet.createRow(rowIndex);
				for(int col = 0; col < colCount; col++){
					Class kls = obj.getClass();
					Class noparams[] = {};
					String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
					Method method = kls.getDeclaredMethod(camel, noparams);
					Object value = method.invoke(obj, null);
					createCell4Object(row, col, value, extractCellFillColor(obj));
				}
				rowIndex++;
			}

			wb.write(baos);
			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}


	public byte[] transformListOfObject2ExcelFile(List<String> titles, String[] headers, String[] propNames, List list, String[] format) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			Workbook wb = new XSSFWorkbook();
			Sheet sheet = wb.createSheet("data");

			int rowIndex = 0;
			int colCountHeaders = 0;
			int colCount = propNames.length;

			Row row;
			for(String title : titles){
				row = sheet.createRow(rowIndex);
				Cell cell = row.createCell(0);
				cell.setCellType(CellType.STRING);
				cell.setCellValue(title);
				rowIndex++;
			}		

			if(headers != null && headers.length > 0){
				colCountHeaders = headers.length;
				row = sheet.createRow(rowIndex);
				for(int col = 0; col < colCountHeaders; col++){
					sheet.setColumnWidth(col, 4000);
					Cell cell = row.createCell(col);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(headers[col]);

					CellStyle cellStyle = wb.createCellStyle();
					if(headerColor != null){
						cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						cellStyle.setFillForegroundColor(headerColor);
					}

					cell.setCellStyle(cellStyle);
				}
				rowIndex++;
			}

			if(list != null && list.size()>0)
				for(Object obj : list ) {
					row = sheet.createRow(rowIndex);
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						createCell4Object(row, col, value, null, format[col]);
					}
					rowIndex++;
				}

			wb.write(baos);
			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}


	public byte[] transformListOfObject2ExcelFile(String[] headers, String[] propNames, String[] format, List lista1, String libro1, List lista2, String libro2 ) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet(libro1);
			Sheet sheet2 = wb.createSheet(libro2);

			int rowIndex = 0;
			int rowIndex2 = 0;
			int colCountHeaders = 0;
			int colCount = propNames.length;

			Row row1;
			Row row2;		

			if(headers != null && headers.length > 0){
				colCountHeaders = headers.length;
				row1 = sheet1.createRow(rowIndex);
				row2 = sheet2.createRow(rowIndex);
				for(int col = 0; col < colCountHeaders; col++){
					sheet1.setColumnWidth(col, 4000);
					sheet2.setColumnWidth(col, 4000);
					
					Cell cell = row1.createCell(col);
					Cell cell2 = row2.createCell(col);
					
					cell.setCellType(CellType.STRING);
					cell.setCellValue(headers[col]);

					cell2.setCellType(CellType.STRING);
					cell2.setCellValue(headers[col]);

					CellStyle cellStyle = wb.createCellStyle();
					if(headerColor != null){
						cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						cellStyle.setFillForegroundColor(headerColor);
					}

					cell.setCellStyle(cellStyle);
					cell2.setCellStyle(cellStyle);
				}
				rowIndex++;
				rowIndex2++;
			}

			if(lista1 != null && lista1.size()>0)
				for(Object obj : lista1 ) {
					row1 = sheet1.createRow(rowIndex);
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						
						createCell4Object(row1, col, value, null, format[col]);
					}
					rowIndex++;
				}
			
			if(lista2 != null && lista2.size()>0)
				for(Object obj : lista2 ) {
					row2 = sheet2.createRow(rowIndex2);
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						
						createCell4Object(row2, col, value, null, format[col]);
					}
					rowIndex2++;
				}

			wb.write(baos);
			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}


	public byte[] transformListOfObject2ExcelFile(Workbook wb, String[] headers, String[] propNames, String[] format, List list, String libro) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try{
			Sheet sheet = wb.createSheet(libro);

			int rowIndex = 0;
			int colCountHeaders = 0;
			int colCount = propNames.length;

			Row row;	

			if(headers != null && headers.length > 0){
				colCountHeaders = headers.length;
				row = sheet.createRow(rowIndex);
				for(int col = 0; col < colCountHeaders; col++){
					sheet.setColumnWidth(col, 4000);
					Cell cell = row.createCell(col);
					cell.setCellType(CellType.STRING);
					cell.setCellValue(headers[col]);

					CellStyle cellStyle = wb.createCellStyle();
					if(headerColor != null){
						cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						cellStyle.setFillForegroundColor(headerColor);
					}

					cell.setCellStyle(cellStyle);
				}
				rowIndex++;
			}

			if(list != null && list.size()>0)
				for(Object obj : list ) {
					row = sheet.createRow(rowIndex);
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						createCell4Object(row, col, value, null, format[col]);
					}
					rowIndex++;
				}

			wb.write(baos);
//			wb.close();

			return baos.toByteArray();
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}

	}


	public byte[] transformListOfObject2TxtFile(String[] propNames, String[] format, List list, boolean saltarLinea){
		byte[] respuesta = null;
		ByteArrayOutputStream f = new ByteArrayOutputStream();
		Locale locale  = new Locale("es", "MX");
		DecimalFormat df = (DecimalFormat)NumberFormat.getNumberInstance(locale);
		StringBuilder sb = new StringBuilder("");
		SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yy", locale);

		try {
			int colCount = propNames.length;

			if(list != null && list.size()>0)
				for(Object obj : list ) {
					for(int col = 0; col < colCount; col++){
						Class kls = obj.getClass();
						Class noparams[] = {};
						String camel = "get" + propNames[col].substring(0, 1).toUpperCase() + propNames[col].substring(1, propNames[col].length());
						Method method = kls.getDeclaredMethod(camel, noparams);
						Object value = method.invoke(obj, null);
						if(value == null){
							sb.append("").append(";");
						}else if(value instanceof String){
							sb.append(value).append(";");
						}else if(value instanceof Date){
							sdf.applyPattern(format[col]);
							sb.append(sdf.format(value)).append(";");
						}else if(value instanceof Number){
							df.applyPattern(format[col]);
							sb.append(df.format(value)).append(";");
						}
					}
					if(saltarLinea)
						sb.append("\n");
				}
			byte buf[] = sb.toString().getBytes();
			f.write(buf);
			respuesta = f.toByteArray(); 
		}catch(Exception e){
			e.printStackTrace();
		}
		return respuesta;
	}

	private Short extractCellFillColor(Object obj){
		Short color = null;
		try{
			Class kls = obj.getClass();
			Class noparams[] = {};
			Method method = kls.getDeclaredMethod("getExpColor", noparams);
			Object value = method.invoke(obj, null);
			color = (Short) value;
		}catch(Exception e){
			color = null;
		}

		return color;
	}

	private Cell createCell4Object(Row row, int col, Object obj, Short fillColor){
		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.createCell(col);
		CellStyle cellStyle = wb.createCellStyle();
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
		}else if(obj instanceof Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
			cell.setCellValue( (Date)obj );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Boolean){
			cell.setCellValue( ((Boolean) obj).booleanValue() );
			cell.setCellType(CellType.BOOLEAN);
		}else{
			cell.setCellType(CellType.BLANK);
		}

		if(fillColor != null){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cellStyle.setFillForegroundColor(fillColor.shortValue());
		}

		cell.setCellStyle(cellStyle);

		return cell;
	}

	private Cell createCell4Object(Row row, int col, Object obj, Short fillColor, String format){
		Workbook wb = row.getSheet().getWorkbook();

		Cell cell = row.createCell(col);
		CellStyle cellStyle = wb.createCellStyle();
		if(obj instanceof String){
			cell.setCellValue((String) obj);
			cell.setCellType(CellType.STRING);
		}else if(obj instanceof BigDecimal){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((BigDecimal) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Integer){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Integer) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Long){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Long) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Float){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Float) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Double){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( ((Double) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof java.sql.Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( new Date(((java.sql.Date) obj).getTime()) );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat(format));
			cell.setCellValue( (Date)obj );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Boolean){
			cell.setCellValue( ((Boolean) obj).booleanValue() );
			cell.setCellType(CellType.BOOLEAN);
		}else{
			cell.setCellType(CellType.BLANK);
		}

		if(fillColor != null){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cellStyle.setFillForegroundColor(fillColor.shortValue());
		}

		cell.setCellStyle(cellStyle);

		return cell;
	}

	public Short getHeaderColor() {
		return headerColor;
	}

	public void setHeaderColor(Short headerColor) {
		this.headerColor = headerColor;
	}



}

