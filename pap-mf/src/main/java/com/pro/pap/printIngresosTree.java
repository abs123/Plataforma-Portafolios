package com.pro.pap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class printIngresosTree {

	private final static Logger LOGGER = LoggerFactory.getLogger(printIngresosTree.class);
	
	public String print(Connection conn, int id, boolean isFirst,String fechaIni,String fechaFin){
		try{

			String query = "select ic.id,ic.descripcion,ic.numparentid, isnull(im1.monto,0) monto, isnull(im1.cantidad,0) "
					+ "cantidad,isnull(im2.monto,0) monto2,isnull(im2.cantidad,0) cantidad2, isnull(im2.monto,0)-isnull(im1.monto,0) montodif, "
					+ "isnull(im2.cantidad,0)-isnull(im1.cantidad,0) cantidaddif "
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
	
}
