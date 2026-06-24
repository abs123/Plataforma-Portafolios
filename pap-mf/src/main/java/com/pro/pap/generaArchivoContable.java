package com.pro.pap;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class switchCustodio
 */
@WebServlet("/generaArchivoContable")
public class generaArchivoContable extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(eventosServlet.class);
	private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public generaArchivoContable() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection conn=null;
		try {
			
			HttpSession session = request.getSession();
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       	
		    String FecIni = request.getParameter("fechaIni");
			String FecFin = request.getParameter("fechaFin");
			NumberFormat currencyFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			currencyFormatter.setMaximumFractionDigits(2);
			currencyFormatter.setMinimumFractionDigits(2);
			SimpleDateFormat df = new SimpleDateFormat("ddMMyyyy");
			HSSFWorkbook workbook=null;
			HSSFSheet sheet = null;
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Calendar start = Calendar.getInstance();
			start.setTime(sdf.parse(FecIni));

			Calendar end = Calendar.getInstance();
			end.setTime(sdf.parse(FecFin));
			FileOutputStream out=null ;
			workbook = new HSSFWorkbook();
			sheet = workbook.createSheet("PolizasLibros");
			sheet = workbook.createSheet("Bancos");
			
			while( !start.after(end)){
			    Date targetDay = start.getTime();
			    // 
	            PreparedStatement ps = conn.prepareStatement("select * from PortafolioMovimiento pm where fechaoperacion =? and tipomovimiento ='CR'");
	            ps.setDate(1, new java.sql.Date(start.getTimeInMillis()) );
	            ResultSet rs = ps.executeQuery();
				int excelRow=0;
				sheet = workbook.getSheet("PolizasLibros");
	            while (rs.next()){
	            	Date fechaOperacion = rs.getDate("fechaOperacion");
	            	Date fechaVencimiento = rs.getDate("fechaVencimiento");
	            	Calendar cal = Calendar.getInstance();
	            	cal.setTime(fechaOperacion);
	            	int monthOperacion = cal.get(Calendar.MONTH);
	            	cal.setTime(fechaVencimiento);
	            	int monthVencimiento = cal.get(Calendar.MONTH);
	            	
	            	if (monthVencimiento == monthOperacion) { //llama las rutinas de mismo Mes Operacion Libros
	            		LOGGER.info("MMLICO" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));
	            		excelRow = MmLiCo(sheet,excelRow,rs,df);
	            	}else{   //llama las rutinas de Distinto Mes Operacion Libros
	            		LOGGER.info("DMLICO" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));
	            		excelRow= DmLiCo(sheet,excelRow,rs,df);
	            		
	            	}
	            }
	            rs.close();
	            ps.close();
	            //Fecha Vencimiento -1
	            ps = conn.prepareStatement("select * from PortafolioMovimiento pm where fechavencimiento =? and tipomovimiento ='CR'");
	            Date diaPago = new Date(start.getTimeInMillis());
	            diaPago=dates.addDay(diaPago, 1);
	            
	            ps.setDate(1, new java.sql.Date(diaPago.getTime()) );
	            rs = ps.executeQuery();
	            while (rs.next()){
	            	Date fechaOperacion = rs.getDate("fechaOperacion");
	            	Date fechaVencimiento = rs.getDate("fechaVencimiento");
	            	Calendar cal = Calendar.getInstance();
	            	cal.setTime(diaPago);
	            	int monthOperacion = cal.get(Calendar.MONTH);
	            	cal.setTime(fechaVencimiento);
	            	int monthVencimiento = cal.get(Calendar.MONTH);
	            	if (monthVencimiento == monthOperacion) { //llama las rutinas de mismo Mes Vencimeintos Libros
	            		excelRow = MmLiIn(sheet,excelRow,rs,df);
	            		LOGGER.info("MMLIIN" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}else{  //llama las rutinas de DistintoMes Mes Vencimientos Libros
	            		excelRow= DmLiIn1(sheet,excelRow,rs,df);
	            		excelRow = DmLiIn2(sheet,excelRow,rs,df);
	            		LOGGER.info("DMLIIN" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}
	            }

	            ps = conn.prepareStatement("select * from PortafolioMovimiento pm where fechavencimiento =? and tipomovimiento ='CR'");
	            ps.setDate(1, new java.sql.Date(start.getTimeInMillis()) );
	            rs = ps.executeQuery();
	            while (rs.next()){
	            	Date fechaOperacion = rs.getDate("fechaOperacion");
	            	Date fechaVencimiento = rs.getDate("fechaVencimiento");
	            	Calendar cal = Calendar.getInstance();
	            	cal.setTime(fechaOperacion);
	            	int monthOperacion = cal.get(Calendar.MONTH);
	            	cal.setTime(fechaVencimiento);
	            	int monthVencimiento = cal.get(Calendar.MONTH);
	            	if (monthVencimiento == monthOperacion) { //llama las rutinas de mismo Mes Vencimeintos Libros
	            		LOGGER.info("MMLIVE" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            		excelRow = MmLiVe(sheet,excelRow,rs,df);
	            	}else{  //llama las rutinas de DistintoMes Mes Vencimientos Libros
	            		excelRow = DmLiVe(sheet,excelRow,rs,df);
	            		LOGGER.info("DMLIVE" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}
	        
	            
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

		    	/**
		    	 * Solo poner pólizas de Bancos de aqui en adelante
		    	 * 
		    	 */
		    	
				sheet = workbook.getSheet("Bancos");
	            ps = conn.prepareStatement("select * from PortafolioMovimiento pm where fechaoperacion =? and tipomovimiento ='CR'");
	            ps.setDate(1, new java.sql.Date(start.getTimeInMillis()) );
	            rs = ps.executeQuery();

				excelRow=0;
	            while (rs.next()){
	            	Date fechaOperacion = rs.getDate("fechaOperacion");
	            	Date fechaVencimiento = rs.getDate("fechaVencimiento");
	            	Calendar cal = Calendar.getInstance();
	            	cal.setTime(fechaOperacion);
	            	int monthOperacion = cal.get(Calendar.MONTH);
	            	cal.setTime(fechaVencimiento);
	            	int monthVencimiento = cal.get(Calendar.MONTH);
	            	if (monthVencimiento == monthOperacion) { //llama las rutinas de mismo Mes FechaOperacion Bancos
	            		excelRow = MmBaCo(sheet,excelRow,rs,df);
	            		LOGGER.info("MMBACO" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}else{   //llama las rutinas de distinto Mes Operacion Bancos
	            		excelRow = DmBaCo(sheet,excelRow,rs,df);
	            		LOGGER.info("DMBACO" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}
	            }
	            rs.close();
	            ps.close();
	            ps = conn.prepareStatement("select * from PortafolioMovimiento pm where fechavencimiento=? and tipomovimiento ='CR'");
	            ps.setDate(1, new java.sql.Date(start.getTimeInMillis()) );
	            rs = ps.executeQuery();
	            while (rs.next()){
	            	Date fechaOperacion = rs.getDate("fechaOperacion");
	            	Date fechaVencimiento = rs.getDate("fechaVencimiento");
	            	Calendar cal = Calendar.getInstance();
	            	cal.setTime(fechaOperacion);
	            	int monthOperacion = cal.get(Calendar.MONTH);
	            	cal.setTime(fechaVencimiento);
	            	int monthVencimiento = cal.get(Calendar.MONTH);
	            	if (monthVencimiento == monthOperacion) { //llama las rutinas de mismo Mes Vencimientos Bancos
	            		excelRow = MmBaVe(sheet,excelRow,rs,df);
	            		LOGGER.info("MMBAVE" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}else{ //llama las rutinas de distinto Mes FechaVencimiento Bancos
	            		excelRow = DmBaVe(sheet,excelRow,rs,df);
	            		LOGGER.info("DMBAVE" +"--"+ rs.getString("id")+"--"+rs.getString("tipovalor") + "--"+rs.getString("Emisora") +"--"+ rs.getString("Serie"));

	            	}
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
		    	
		    	
			    start.add(Calendar.DATE, 1);
			}
			
	    		    	

	    	
	    	
	    	
	    	response.setContentType("text/msexcel");
	    	response.setHeader("Content-Disposition", "attachment; filename=polizas"+FecIni+"-"+FecFin+".xls");
	    	response.setHeader("Cache-Control", "no cache");
	    	OutputStream outwb = response.getOutputStream();
	    	 
	    	
	    	
	    	workbook.write(outwb);
	    	outwb.flush();
	    	outwb.close();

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
	}
	
	
	private int MmLiCo(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR090221501");
		cell = row.createCell(8);
		cell.setCellValue("VR090221501");
		//workbook.write(out);
		
		//Registros Detalle
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010002");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1102019201");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");
		return excelRow;

	}
	
	private int MmLiIn(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		Date mes = lastDayMonth(rs.getDate("fechaOperacion"));
		Date mes1 = firstDayMonth(rs.getDate("fechaOperacion"));
		LOGGER.info("", getDifferenceDays(mes1,mes));
		LOGGER.info("", getDifferenceDays(rs.getDate("fechaOperacion"),rs.getDate("fechaVencimiento")));
		
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR090221501");
		cell = row.createCell(8);
		cell.setCellValue("VR090221501");
		//workbook.write(out);
		//Registros Detalle
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010004");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio")-rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("4105010100");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio")-rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");
		return excelRow;
	}

	private int MmLiVe(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaVencimiento")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaVencimiento")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		cell = row.createCell(8);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1102019202");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010003");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010004");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio")-rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");

		
		return excelRow;
	}
	
	private int MmBaCo(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);

		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("BA");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		cell = row.createCell(8);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010001");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010002");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");

		
		return excelRow;
	}
	
	private int MmBaVe(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaLiquidacion")));
		cell = row.createCell(2);
		cell.setCellValue("BA");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaLiquidacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		cell = row.createCell(8);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010003");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010001");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");

		return excelRow;
	}
	
	private int DmLiCo(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR090221501");
		cell = row.createCell(8);
		cell.setCellValue("VR090221501");
		//workbook.write(out);
		//Registros Detalle
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010002");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1102019201");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		return excelRow;
	}
	
	private int DmLiIn1(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		Double interes = rs.getDouble("montosucio")-rs.getDouble("monto");
		int Dias = getDifferenceDays(rs.getDate("fechaOperacion"),rs.getDate("fechaVencimiento"));
		Double InteresDia = interes / Dias;
		int DiasMes = getDifferenceDays(rs.getDate("fechaOperacion"),lastDayMonth(rs.getDate("fechaOperacion"))) + 1;
		Double Intereses =DiasMes * InteresDia;
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR090221501");
		cell = row.createCell(8);
		cell.setCellValue("VR090221501");
		//workbook.write(out);
		//Registros Detalle
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010004");
		cell = row.createCell(3);
		cell.setCellValue(Intereses);
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("4105010100");
		cell = row.createCell(3);
		cell.setCellValue(Intereses);
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		return excelRow;
	}

	private int DmLiIn2(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Double interes = rs.getDouble("montosucio")-rs.getDouble("monto");
		int Dias = getDifferenceDays(rs.getDate("fechaOperacion"),rs.getDate("fechaVencimiento"));
		Double InteresDia = interes / Dias;
		int DiasMes = getDifferenceDays(firstDayMonth(rs.getDate("fechaVencimiento")),  rs.getDate("fechaVencimiento"));
		Double Intereses =DiasMes * InteresDia;

		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR090221501");
		cell = row.createCell(8);
		cell.setCellValue("VR090221501");
		//workbook.write(out);
		//Registros Detalle
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010004");
		cell = row.createCell(3);
		cell.setCellValue(Intereses);
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("4105010100");
		cell = row.createCell(3);
		cell.setCellValue(Intereses);
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VI0902201501");

		return excelRow;
	}

	private int DmLiVe(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaVencimiento")));
		cell = row.createCell(2);
		cell.setCellValue("IV");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaVencimiento")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		cell = row.createCell(8);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1102019202");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010003");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010004");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("montosucio")-rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("VR30012015BIS");

		return excelRow;
	}

	private int DmBaCo(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(2);
		cell.setCellValue("BA");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaOperacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		cell = row.createCell(8);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010001");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010002");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");

		return excelRow;
	}

	private int DmBaVe(HSSFSheet sheet, int excelRow, ResultSet rs, SimpleDateFormat df) throws Exception{
		//Registro de Cabecera
		Row row = sheet.createRow(excelRow++);
		Cell cell = row.createCell(0);
		cell.setCellValue(1);
		cell = row.createCell(1);
		cell.setCellValue(df.format(rs.getDate("fechaLiquidacion")));
		cell = row.createCell(2);
		cell.setCellValue("BA");
		cell = row.createCell(3);
		cell.setCellValue("INFO");
		cell = row.createCell(4);
		cell.setCellValue(df.format(rs.getDate("fechaLiquidacion")));
		cell = row.createCell(5);
		cell.setCellValue("02");
		cell = row.createCell(6);
		cell.setCellValue("MXN");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		cell = row.createCell(8);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(40);
		cell = row.createCell(2);
		cell.setCellValue("1201010003");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");
		
		row = sheet.createRow(excelRow++);
		cell = row.createCell(0);
		cell.setCellValue(2);
		cell = row.createCell(1);
		cell.setCellValue(50);
		cell = row.createCell(2);
		cell.setCellValue("1201010001");
		cell = row.createCell(3);
		cell.setCellValue(rs.getDouble("monto"));
		cell = row.createCell(4);
		cell.setCellValue(33);
		cell = row.createCell(5);
		cell.setCellValue("");
		cell = row.createCell(6);
		cell.setCellValue("B330510200");
		cell = row.createCell(7);
		cell.setCellValue("RECEPCIÓN VAL01");

		return excelRow;
	}

	public int getDifferenceDays(Date d1, Date d2) {
		int daysdiff=0;
		long diff = d2.getTime() - d1.getTime();
		long diffDays = diff / (24 * 60 * 60 * 1000);
		 daysdiff = (int) diffDays;
		return daysdiff;
		 }

	public Date lastDayMonth (Date d){
		 Date today = d;  
        Calendar calendar = Calendar.getInstance();  
        calendar.setTime(today);  
        calendar.add(Calendar.MONTH, 1);  
        calendar.set(Calendar.DAY_OF_MONTH, 1);  
        calendar.add(Calendar.DATE, -1);  
        Date lastDayOfMonth = calendar.getTime(); 
        DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");  
        LOGGER.info("Today            : " + sdf.format(today));  
        LOGGER.info("Last Day of Month: " + sdf.format(lastDayOfMonth));  
        return  lastDayOfMonth;  
	}

	public Date firstDayMonth (Date d){
		 Date today = d;  
       Calendar calendar = Calendar.getInstance();  
       calendar.setTime(today);  
       calendar.set(Calendar.DAY_OF_MONTH, 1);  
       Date lastDayOfMonth = calendar.getTime(); 
       DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");  
       LOGGER.info("Today            : " + sdf.format(today));  
       LOGGER.info("First Day of Month: " + sdf.format(lastDayOfMonth));  
       return  lastDayOfMonth;  
	}


}
