package com.pro.pap.mercados.dao.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SqlUtils {

	/*
	 * Los filtros tienen cantidad de "rows" a mostrar e "indice" desde donde
	 * mostrar
	 */
	public static String filtro(Map<String, Object> filtro) {

		String[] palabrasReservadas = { "rows", "indice", "filtrar","totalFilas","order" };

		List<String> l = new ArrayList<String>(filtro.keySet());

		StringBuilder sb = new StringBuilder();

		sb.append(" WHERE    1=1   ");

		 
		Integer rows = (Integer) (filtro.containsKey("rows") ? filtro.get("rows") : 10);
		Integer desde = (Integer) (filtro.containsKey("indice")!=false ? filtro.get("indice") : 0);
		String  order = (String) (filtro.containsKey("order") ? filtro.get("order") : "");
		 
		


		 
			for (String key : l) {

				boolean guardar = true;
				for (String palabra : palabrasReservadas) {

					if (palabra.contentEquals(key)) {
						guardar = false;
						break;
					}
				}

				if (guardar) {
					sb.append(" AND ").append(key).append("  like '%").append(filtro.get(key)).append("%' ");

				}
			}
			
			
			
			

			//if (filtro.containsValue("filtrar")==true && filtro.containsValue("order") ==true ) {
				if((boolean) filtro.get("filtrar") == true) {
					sb.append("ORDER BY ").append(filtro.get("order")); 
					Integer from  = desde * rows;
					
					 
					 
					
					sb.append("  OFFSET ").append(from).append(" ROWS FETCH NEXT ").append(rows)
							.append(" ROWS ONLY");
				}
				
			//}

		 
		

		return sb.toString();

	}
	
	
	public static Integer calcularPaginas(Integer total,Integer rows) {
		   
		     Integer valuar  = total/rows;
		     Integer result  = ((int) Math.floor(valuar));
		     Integer t   = (result*rows >=total )?valuar-1:result;
  
			 return  (t<=0)?0:t;	   
	}
	
	
	public static String count (String s) {
		
		StringBuilder sb = new StringBuilder();
		sb.append("select count(*) from ( ").append(s).append(" ) as x ");
		
		return sb.toString();
		
	}

}
