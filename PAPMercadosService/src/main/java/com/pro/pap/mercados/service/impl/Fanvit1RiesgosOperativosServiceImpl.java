package com.pro.pap.mercados.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.Fanvit1RiesgosOperativosDAO;
import com.pro.pap.mercados.entity.Fanvit1RiesgosOperativos;
import com.pro.pap.mercados.service.Fanvit1RiesgosOperativosService;
import com.pro.pap.mercados.vo.Fanvit1RiesgosOperativosVO;

@Service
public class Fanvit1RiesgosOperativosServiceImpl implements Fanvit1RiesgosOperativosService {
	
	@Autowired
	private Fanvit1RiesgosOperativosDAO fanvit1RiesgosOperativosDAO;

	@Autowired
	private LoadProperties loadProperties;
	
	DateFormat df = new SimpleDateFormat("yyyy-MM-dd");

	@Override
	public List<Fanvit1RiesgosOperativosVO> buscar(Map<String, Object> parametros) {
		
		List<Fanvit1RiesgosOperativos> datos  = fanvit1RiesgosOperativosDAO.buscar(parametros);
		List<Fanvit1RiesgosOperativosVO> response = null;
		if(datos!=null && datos.size() >0){
			response = new ArrayList<Fanvit1RiesgosOperativosVO>();
			for (Fanvit1RiesgosOperativos arg0 : datos) {
				Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO =  new Fanvit1RiesgosOperativosVO();
				BeanUtils.copyProperties(arg0, fanvit1RiesgosOperativosVO);
				response.add(fanvit1RiesgosOperativosVO);
				
			}
		}
		
		return response;
	}
	
	@Override
	public List<Fanvit1RiesgosOperativosVO> getByRangoFecha(String fecha1,String fecha2){
    	List<Fanvit1RiesgosOperativos> datos  = fanvit1RiesgosOperativosDAO.getByRangoFecha(fecha1,fecha2);
		List<Fanvit1RiesgosOperativosVO> response = null;
		if(datos!=null && datos.size() >0){
			response = new ArrayList<Fanvit1RiesgosOperativosVO>();
			for (Fanvit1RiesgosOperativos arg0 : datos) {
				Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO =  new Fanvit1RiesgosOperativosVO();
				BeanUtils.copyProperties(arg0, fanvit1RiesgosOperativosVO);
				response.add(fanvit1RiesgosOperativosVO);
				
			}
		}
		
		return response;
    }
	
	@Override
	public Fanvit1RiesgosOperativosVO guardar(Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO){
		 
		Fanvit1RiesgosOperativos fanvit1RiesgosOperativos = new Fanvit1RiesgosOperativos();
		BeanUtils.copyProperties(fanvit1RiesgosOperativosVO, fanvit1RiesgosOperativos);
		
		Fanvit1RiesgosOperativos save = fanvit1RiesgosOperativosDAO.guardar(fanvit1RiesgosOperativos);
		
		fanvit1RiesgosOperativosVO.setIdFanvit1RiesgosOperativos(save.getIdFanvit1RiesgosOperativos());
		
		return fanvit1RiesgosOperativosVO ;
	}
	
	@Override
	public Integer contar(Map<String, Object> parametros){
		return fanvit1RiesgosOperativosDAO.contar(parametros);
		
	}
	
	@Override
	public byte[] generarExcel(List<Fanvit1RiesgosOperativosVO> listFibras) throws FileNotFoundException{
        
		String rutaTemplate = System.getenv("CATALINA_HOME") + File.separator +loadProperties.getProperty("rutas","rutaTemplateFanvit1OperacionRiesgos");
		
		InputStream is = new FileInputStream(rutaTemplate);
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
		Workbook workbook;
		try {
			workbook = new XSSFWorkbook(is);
			
			Sheet firstSheet =   workbook.getSheetAt(0);
			
			int contFila = 4;
			
			
			CellStyle newCellStyle = firstSheet.getRow(0).getCell(0).getCellStyle();
			
			
			for (Fanvit1RiesgosOperativosVO arg0 : listFibras) {
				Row row = firstSheet.createRow(contFila);
				
				
				
				Cell uno = row.createCell(1);
				uno.setCellValue(arg0.getIdFanvit1RiesgosOperativos());
				uno.setCellStyle(newCellStyle);
				
				Cell dos = row.createCell(2);
				dos.setCellValue(df.format(arg0.getFecha()));
				dos.setCellStyle(newCellStyle);
			
				
				Cell tres  = row.createCell(3);
				tres.setCellValue(arg0.getTipo());
				tres.setCellStyle(newCellStyle);
				
				Cell cuatro = row.createCell(4);
				cuatro.setCellValue(arg0.getEvento());
				cuatro.setCellStyle(newCellStyle);
				
				Cell sinco = row.createCell(5);
				sinco.setCellValue(arg0.getCausa());
				sinco.setCellStyle(newCellStyle);
				
				Cell seis = row.createCell(6);
				seis.setCellValue(arg0.getOrigen());
				seis.setCellStyle(newCellStyle);
				
				Cell siete = row.createCell(7);
				siete.setCellValue(arg0.getNdpdo());
				siete.setCellStyle(newCellStyle);
				
				Cell ocho = row.createCell(8);
				ocho.setCellValue(arg0.getGravedad());
				
				Cell nueve = row.createCell(9);
				nueve.setCellValue(arg0.getRefman());
				nueve.setCellStyle(newCellStyle);
				
				Cell diez = row.createCell(10);
				diez.setCellValue(arg0.getMitigantes());
				
				Cell once = row.createCell(11);
				once.setCellValue(arg0.getControles());
				once.setCellStyle(newCellStyle);
				
				Cell doce = row.createCell(12);
				doce.setCellValue(arg0.getSolucion());
				doce.setCellStyle(newCellStyle);
				
				Cell trece = row.createCell(13);
				trece.setCellValue(arg0.getResponsables());
				trece.setCellStyle(newCellStyle);
				
				Cell catorce = row.createCell(14);
				catorce.setCellValue(arg0.getConsecuencias());
				catorce.setCellStyle(newCellStyle);
				
				Cell quince = row.createCell(15);
				quince.setCellValue(arg0.getCosto());
				quince.setCellStyle(newCellStyle);
				
				Cell diesiseis = row.createCell(16);
				diesiseis.setCellValue(arg0.getPdmnf());
				diesiseis.setCellStyle(newCellStyle);
				
				Cell diesisiete = row.createCell(17);
				diesisiete.setCellValue(arg0.getRiesrep());
				diesisiete.setCellStyle(newCellStyle);
		        
				 contFila++;
				    row = null;
			}
			
			firstSheet.getRow(0).getCell(0).setCellValue("");
			
			workbook.write(baos);
			workbook.close();
			baos.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return baos.toByteArray();
		
	
	}
	


}
