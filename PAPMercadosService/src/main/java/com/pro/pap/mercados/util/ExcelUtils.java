package com.pro.pap.mercados.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.ss.usermodel.Sheet;

public class ExcelUtils {
	
	private enum letters { A,B,C,D,E,F,G,H,I,J,K,L,M,N,O,P,Q,R,S,T,U,V,W,X,Y,Z }
	
	public static Date getDateCellValue(Sheet sheet, String cellRef, String format) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		String[] rc = splitCellRef(cellRef);
		int colNum = col2Num(rc[0]) ;
		int rowNum = row2Num(rc[1]) ;
		Row row = sheet.getRow(rowNum);
		Cell cell  = (Cell) row.getCell(colNum, MissingCellPolicy.RETURN_BLANK_AS_NULL);
		if(cell!=null){
			Object value = getCellValue(cell);
			try{
				if( value instanceof Double ){
					int temp = ((Double) value).intValue();
					try{
						return sdf.parse(temp + "");
					}catch(Exception e){
						return cell.getDateCellValue();
					}
				}else if( value instanceof String){
					return sdf.parse((String)value);
				}else{
					throw new Exception();
				}
			}catch(Exception e){
				throw new Exception("No se puede covertir el dato: " + value);
			}
		}
		
		return new Date();
	}
	
	public static Date getDateCellValue(Sheet sheet, String col, int row, String format) throws Exception{
		return getDateCellValue(sheet, col, row, new String[]{format});
	}
	
	public static Date getDateCellValue(Sheet sheet, String col, int row, String ... formats) throws Exception{
		SimpleDateFormat sdf;
		Row r = sheet.getRow(row - 1);
		Cell cell  = (Cell) r.getCell(col2Num(col), MissingCellPolicy.RETURN_BLANK_AS_NULL);
		if(cell!=null){
			Object value = getCellValue(cell);
			try{
				if( value instanceof Double ){
					int temp = ((Double) value).intValue();
					try{
						for(String format : formats){
							sdf = new SimpleDateFormat(format);
							try{
								return sdf.parse(temp + "");
							}catch(Exception e){}
						}
						throw new Exception();
					}catch(Exception e){
						return cell.getDateCellValue();
					}
				}else if( value instanceof String){
					for(String format : formats){
						sdf = new SimpleDateFormat(format);
						try{
							return sdf.parse((String)value);
						}catch(Exception e){}
					}
					throw new Exception();
				}else{
					throw new Exception();
				}
			}catch(Exception e){
				throw new Exception("No se puede covertir el dato: " + value);
			}
		}
		
		return new Date();
	}
	
	public static String getStringCellValue(Sheet sheet, String col, int row) throws Exception{
		try{
			Row r = sheet.getRow(row - 1);
			Cell cell  = (Cell) r.getCell(col2Num(col), MissingCellPolicy.RETURN_BLANK_AS_NULL);
			String str = getStringCellValue(cell);
			return str;
		}catch(Exception e){
			throw new Exception("Error al convertir el dato de la celda: " + col + row);
		}
	}
	
	public static String getStringCellValue(Cell cell){
		try{
			String str = null;
			if(cell != null){
				Object obj = getCellValue(cell);
				if(obj instanceof String){
					str = (String) obj;
				}else if(obj instanceof Double){
					double dob = ((Double)obj).doubleValue();
					int inte = ((Double)obj).intValue();
					
					if(dob - inte > 0){
						str = String.valueOf(dob);
					}else{
						str = String.valueOf(inte);
					}
				}else{
					str = String.valueOf(obj);
				}
				
				if(str.trim().isEmpty()){
					str = null;
				}
				
				return str;
			}else{
				return str;
			}
		}catch(Exception e){
			throw e;
		}
	}
	
	public static Double getDoubleCellValue(Sheet sheet, String col, int row){
		try{
			Row r = sheet.getRow(row - 1);
			Cell cell  = (Cell) r.getCell(col2Num(col), MissingCellPolicy.RETURN_BLANK_AS_NULL);
			Double num = getDoubleCellValue(cell);
			return num;
		}catch(Exception e){
			return Double.valueOf(0.0);
		}
	}
	
	public static Double getDoubleCellValue(Cell cell){
		try{
			if(cell != null){
				Object obj = getCellValue(cell);
				if(obj instanceof Double){
					return (Double) obj;
				}else{
					return Double.parseDouble(String.valueOf(obj));
				}
			}else{
				return Double.valueOf(0.0);
			}
		}catch(Exception e){
			throw e;
		}
	}
	
	public static Object getCellValue(Cell cell){
		Object  cellValue = "";
		

    	if(cell.getCellType() == CellType.BLANK){
    		cellValue = "";
    	}else if(cell.getCellType() == CellType.BOOLEAN){
    		cellValue = new Boolean(cell.getBooleanCellValue());
    	}else if(cell.getCellType() == CellType.ERROR){
    		cellValue = new Byte(cell.getErrorCellValue());
    	}else if(cell.getCellType() == CellType.FORMULA){
    		cellValue = cell.getCachedFormulaResultType();
    	}else if(cell.getCellType() == CellType.NUMERIC){
    		cellValue = new Double(cell.getNumericCellValue());
    	}else if(cell.getCellType() == CellType.STRING){
    		cellValue = cell.getStringCellValue();
    	}else {
    		cellValue = "";
    	}
		return cellValue;
	}
	
	public static int col2Num(String col) throws Exception{
		try{
			int sum = 0;
			int exp = 0;
			for(int i=col.length()-1; i>=0 ; i--){
				String letter = (col.charAt(i) + "").toUpperCase();
				sum += (letters.valueOf(letter).ordinal() + 1) * Math.pow(26, exp) ;
				exp++;
			}
			return sum - 1;
		}catch(Exception e){
			throw new Exception("No se puede convertir la columna: " + col);
		}
	}
	
	private static int row2Num(String row) throws Exception{
		try{
			int r = Integer.parseInt(row); 
			return r - 1;
		}catch(Exception e){
			throw new Exception("No se puede convertir la fila: " + row);
		}
	}
	
	private static String[] splitCellRef(String ref) throws Exception{
		Pattern p = Pattern.compile("([A-Z]+)(\\d+)");
		Matcher m = p.matcher(ref);
		String[] data = new String[2];

		if (m.find()) {
            data[0] = m.group(1);
            data[1] = m.group(2);
        } else {
            throw new Exception("La celda a la que se hace referencia es invalida");
        }
		
		return data;
	}
	
	public static Integer getNumberToColumnName(String cellName) {
		int number = 0;
		cellName = cellName.toUpperCase(); 
        for (int i = 0; i < cellName.length(); i++) {
            number = number * 26 + (cellName.charAt(i) - ('A' - 1));
        }
        return (number - 1);
	}
	
	public static String getColumnNameToNumber(int number) {
        StringBuilder sb = new StringBuilder();
        while (number-- > 0) {
            sb.append((char)('A' + (number % 26)));
            number /= 26;
        }
        return sb.reverse().toString();
    }
}
