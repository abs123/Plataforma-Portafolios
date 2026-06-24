package com.pro.pap;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class cargaArchivoIngresos {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(cargaArchivoIngresos.class);

	public String print(Connection conn, int id, boolean isFirst,String fechaIni,String fechaFin){

		
		try{

			String query = "select ic.id,ic.descripcion,ic.numparentid, isnull(im1.monto,0) monto, isnull(im1.cantidad,0) "
					+ "cantidad,isnull(im2.monto,0) monto2,isnull(im2.cantidad,0) cantidad2, isnull(im1.monto,0)-isnull(im2.monto,0) montodif, "
					+ "isnull(im1.cantidad,0)-isnull(im2.cantidad,0) cantidaddif "
					+ "from ( select ic1.id,ic1.Descripcion, "
				/*	+ "case "
					+ "when nivel2=0 then convert(varchar(10),nivel1 ) "
					+ "when nivel3=0 then convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  ) "
					+ "when nivel4=0 then convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  )+ '-' + convert(varchar(10),nivel3  ) "
					+ "else convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  ) + '-' + convert(varchar(10),nivel3  ) + '-' + convert(varchar(10),nivel4  ) "
					+ "end as miId, "*/
					+ "case "
					+ "when nivel2=0 then 0 "
					+ "when nivel3=0 then (select id from ingresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=0 and ic2.nivel3=0 and ic2.nivel4=0) "
					+ "when nivel4=0 then (select id from ingresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=ic1.nivel2 and ic2.nivel3=0 and ic2.nivel4=0) "
					+ "else (select id from ingresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=ic1.nivel2 and ic2.nivel3=ic1.nivel3 and ic2.nivel4=0) "
					+ "end as numparentid "
					+ "from IngresosCatalogo ic1) ic left outer join "
					+ "(select * from ingresosmonto where fecha = '"+fechaIni+"') im1 on ic.id=im1.ingresoId "
					+ "left outer join (select * from ingresosmonto where fecha = '"+fechaFin+"') im2 on ic.id=im2.ingresoId "
					+ "where  ic.numparentid =? order by numparentid, ic.id";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			String tree="";
			if (isFirst){
				tree="{\n";
			}
			//LOGGER.info("Nodo " + id);
			boolean firstNode = true;
			while (rs.next()){
				if (!firstNode||!isFirst){
					tree+=",";
				}
				if (firstNode){
					tree+="rows:[";
				}
				tree+="{ id:'"+rs.getInt("id") + "', data:[\"" + rs.getString("Descripcion") + "\",\"" + rs.getDouble("monto")+ "\",\"" + rs.getDouble("cantidad")+ "\",\"" + rs.getDouble("monto2")+ "\",\"" + rs.getDouble("cantidad2")+ "\",\"" + rs.getDouble("montodif")+ "\",\"" + rs.getDouble("cantidaddif") + "\"]\n" + print(conn,rs.getInt("id"),false,fechaIni,fechaFin)+"}";
				firstNode = false;
			}
			rs.close();
			ps.close();
			if (!firstNode){
				tree+="]";
			}
			if (isFirst){
				tree+="\n}";
			}
			return tree;
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}
	
	public int load (Connection conn, String filename){
		HSSFWorkbook workbook=null;
		HSSFSheet sheet = null;
		int exito=0;
		try {
        	List<List<HSSFCell>>cellGrid = new ArrayList<List<HSSFCell>>();
            FileInputStream myInput = new FileInputStream(filename);
            POIFSFileSystem myFileSystem = new POIFSFileSystem(myInput);
            HSSFWorkbook myWorkBook = new HSSFWorkbook(myFileSystem);
            HSSFSheet mySheet = myWorkBook.getSheetAt(0);
            Iterator<?> rowIter = mySheet.rowIterator();
            int currRow = 0;
            
            while (rowIter.hasNext()) {
                HSSFRow myRow = (HSSFRow) rowIter.next();
                Iterator<?> cellIter = myRow.cellIterator();
                List<HSSFCell> cellRowList = new ArrayList<HSSFCell>();
                int currCell = 0;
                Date fecha=null;
                int Nivel1=0;
                int Nivel2 = 0;
                int Nivel3=0;
                int Nivel4 = 0;
                Double monto = 0d;
                Double Cantidad = 0d;
                boolean notInsert = true;
                fecha=null;
                Nivel1=0;
                Nivel2 = 0;
                Nivel3=0;
                Nivel4 = 0;
                monto = 0d;
                Cantidad = 0d;
                notInsert=true;
                while (cellIter.hasNext()) {
                		
	                    HSSFCell myCell = (HSSFCell) cellIter.next();
	                    if (currRow==1){
	                    	if(currCell==6){
	                    		fecha = myCell.getDateCellValue();
	                    		String query = "";
	    	                	query = "delete from ingresosmonto where fecha = ?";
	    	                	PreparedStatement ps = conn.prepareStatement(query);
	    	                	ps = conn.prepareStatement(query);
	    	                	ps.setDate(1, new java.sql.Date(fecha.getTime() ));
	    	                	ps.execute();
	    	                	ps.close();

	                    	}
	                    }
	                	if (currRow >= 3 && currRow < 106){
	                		notInsert=false;
	                		switch (currCell){
	                		case 0: //Compra o Venta
	                			fecha = myCell.getDateCellValue();
	                			break;
	                		case 1: //Compra o Venta
	                			Nivel1 = new Double(myCell.getNumericCellValue()).intValue() ;
	                			break;
			        		case 2: //Compra o Venta
			        			Nivel2 = new Double(myCell.getNumericCellValue()).intValue() ;
			        			break;
				    		case 3: //Compra o Venta
				    			Nivel3 = new Double(myCell.getNumericCellValue()).intValue() ;
				    			break;
							case 4: //Compra o Venta
								Nivel4 = new Double(myCell.getNumericCellValue()).intValue() ;
								break;
							case 6: //Compra o Venta
								monto = myCell.getNumericCellValue();
								break;
							case 7: //Compra o Venta
								Cantidad= myCell.getNumericCellValue();
								break;
		                	}
	                	}else{
	                		notInsert=true;
	                	}
	                	currCell++;
                }
	                	
                cellGrid.add(cellRowList);
                currRow ++;
                if (!notInsert){
                	try{
	                	LOGGER.info(fecha + "-"+ Nivel1 + "-" + Nivel2 + "-" + Nivel3 + "-" + Nivel4 + "-" + monto + "-" + Cantidad);
	                	String query = "select id from ingresoscatalogo where nivel1=? and nivel2=? and nivel3=? and nivel4=?";
	                	PreparedStatement ps = conn.prepareStatement(query);
	                	ps.setInt(1, Nivel1);
	                	ps.setInt(2, Nivel2);
	                	ps.setInt(3, Nivel3);
	                	ps.setInt(4, Nivel4);
	                	ResultSet rs = ps.executeQuery();
	                	int id =0;
	                	if (rs.next()){
	                		id = rs.getInt("id");
	                	}
	                	rs.close();
	                	ps.close();
	                	query = "insert into ingresosmonto (fecha,ingresoid,monto,cantidad) values (?,?,?,?)";
	                	ps = conn.prepareStatement(query);
	                	ps.setDate(1, new java.sql.Date(fecha.getTime() ));
	                	ps.setInt(2, id);
	                	ps.setDouble(3, monto);
	                	ps.setDouble(4, Cantidad);
	                	ps.execute();
	                	ps.close();
	                	exito++;
                	}catch(Exception e){
                		LOGGER.error("", e);
                	}
                }
                //Inserta a base
            }
            
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return exito;
	}
	
}
