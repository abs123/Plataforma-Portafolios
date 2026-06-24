package com.pro.mejorEjecucion.serviceImpl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.service.ExcelService;



@Service
public class ExcelServiceImpl implements ExcelService {

	@Autowired
	private LoadProperties loadProperties;
	
	@Override
	public byte[] generarExcel(List<DesviacionEstandarCalculada> listDesviacion) throws IOException{
		String rutaTemplate = System.getenv("CATALINA_HOME") + File.separator +loadProperties.getProperty("config","config.template");
		
		InputStream is = new FileInputStream(rutaTemplate);
		
		Workbook workbook = new XSSFWorkbook(is);
		
		Sheet firstSheet =   workbook.getSheetAt(0);
		
		int contFila = 3;

		
		for (DesviacionEstandarCalculada desviacion : listDesviacion) {
			//boolean fueraDRangoPl =  fueraDeRango(desviacion.getPsAc(),desviacion.getMaxPs(),desviacion.getMinPS());
//			boolean fueraDRangoPs =  fueraDeRango(desviacion.getDesvPs(),desviacion.getDesvMult());
			boolean fueraDRangoPs = fueraDeRango(desviacion.getPsAc(),desviacion.getMaxPs(),desviacion.getMinPS());
			firstSheet.getRow(1).getCell(1).setCellValue(desviacion.getFecha());
			Row row = firstSheet.createRow(contFila);
			row.createCell(0).setCellValue(desviacion.getTipoMovimiento());
		    row.createCell(1).setCellValue(desviacion.getTipoValor());
		    row.createCell(2).setCellValue(desviacion.getEmisora());
		    row.createCell(3).setCellValue(desviacion.getSerie());
	/*	    row.createCell(4).setCellValue(desviacion.getPlAc());
		    row.createCell(5).setCellValue(desviacion.getPromPl());
		    row.createCell(6).setCellValue(desviacion.getMaxPl());
		    row.createCell(7).setCellValue(desviacion.getMinPl());
		    row.createCell(8).setCellValue( Double.parseDouble(desviacion.getDesvPl())* desviacion.getDesvMult());
		    row.createCell(9).setCellValue("");*/

/*		    row.createCell(11).setCellValue(desviacion.getPromPs());*/
		    row.createCell(4).setCellValue(desviacion.getPromPs());
		    row.createCell(5).setCellValue(desviacion.getAntPs());
		    row.createCell(6).setCellValue(desviacion.getDesvMult());
		    row.createCell(7).setCellValue(desviacion.getDesvPs());
		    row.createCell(8).setCellValue(desviacion.getMinPS());
		    row.createCell(9).setCellValue(desviacion.getPsAc());
		    row.createCell(10).setCellValue(desviacion.getMaxPs());

		    row.createCell(11);
		    
		   
		    
		    
		    if(/*fueraDRangoPl ||*/ fueraDRangoPs){
		    	row.getCell(0).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(1).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(2).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(3).setCellStyle(createBorderedStyle(workbook,false,true));
		    	/*row.getCell(4).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(5).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(6).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(7).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(8).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(9).setCellStyle(createBorderedStyle(workbook,false));*/
		    	row.getCell(4).setCellStyle(createBorderedStyle(workbook,false,true));
		    	/*row.getCell(11).setCellStyle(createBorderedStyle(workbook,false));*/
		    	row.getCell(5).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(6).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(7).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(8).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(9).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(10).setCellStyle(createBorderedStyle(workbook,false,true));
		    	row.getCell(11).setCellStyle(createBorderedStyle(workbook,false,true));
		    	
		    }else{
		    	
		    	row.getCell(0).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(1).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(2).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(3).setCellStyle(createBorderedStyle(workbook,false,false));
		    	/*row.getCell(4).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(5).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(6).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(7).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(8).setCellStyle(createBorderedStyle(workbook,false));
		    	row.getCell(9).setCellStyle(createBorderedStyle(workbook,false));*/
		    	row.getCell(4).setCellStyle(createBorderedStyle(workbook,false,false));
		    	/*row.getCell(11).setCellStyle(createBorderedStyle(workbook,false));*/
		    	row.getCell(5).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(6).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(7).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(8).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(9).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(10).setCellStyle(createBorderedStyle(workbook,false,false));
		    	row.getCell(11).setCellStyle(createBorderedStyle(workbook,false,false));
		    	
		    	
		    }
		    
		  /*  if(fueraDRangoPl){
		    	row.getCell(4).setCellStyle(createBorderedStyle(workbook,true));
		    	row.getCell(9).setCellValue("FUERA DE RANGO");
		    }*/
		    
		   
		    if(fueraDRangoPs){
		    	 //con true le cambiamos el color ala letra
		    	//row.getCell(8).setCellStyle(createBorderedStyle(workbook,true));
		    	row.getCell(11).setCellValue("FUERA DE RANGO");
		    }
		    
		    
		   
		    contFila++;
		    row = null;
		}
		
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		workbook.write(baos);
		workbook.close();
		baos.close();
		
		return baos.toByteArray();
		
	
		
	}
	
	
	public boolean fueraDeRango(String precioSucioAc,String maxPresioSucio,String minPrecioSucio){
		   boolean fueraDeRango  = true;
		    if( Double.parseDouble(precioSucioAc) >  Double.parseDouble(minPrecioSucio) && 	Double.parseDouble(precioSucioAc) < Double.parseDouble(maxPresioSucio)){
		    	return fueraDeRango = false;
		    }
		     
		   return fueraDeRango;
	}
	
//	public boolean fueraDeRango(String precioSucio,double desvMult){
//		   boolean fueraDeRango  = false;
//		    if( Double.parseDouble(precioSucio) >  desvMult	){
//		    	return fueraDeRango = true;
//		    }
//		     
//		   return fueraDeRango;
//	}
	
	private static CellStyle createBorderedStyle(Workbook wb ,boolean error,boolean fueraRango) {
		CellStyle style = wb.createCellStyle();
		Font font = wb.createFont();
		
		if(fueraRango){
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			
			if(error){
				font.setColor(IndexedColors.RED.getIndex());
			}else{
				font.setColor(IndexedColors.WHITE.getIndex());
			}
			
		}else{
			
			style.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
		}
		
		style.setAlignment(HorizontalAlignment.CENTER);

		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		
		
		style.setFont(font);
		return style;
    }

}
