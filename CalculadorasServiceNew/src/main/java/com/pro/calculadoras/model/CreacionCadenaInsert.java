package com.pro.calculadoras.model;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;

@Service
public class CreacionCadenaInsert {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(CreacionCadenaInsert.class);
	
	private String arreglo[][];
	@Autowired
	Util util;
	
	public boolean createCadena(String array[][],String tabla,String campos,String fecha) {
		BaseDeDatos baseDatos =  new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		arreglo=array;
		String arr[];
		String aux=null;
		arr=campos.split("/");
		String cadenaInsertar=null;
		Boolean resultado = true;
		int renglon = 0 ;
		Statement stmt;
		if(tabla.equals("RepoCorpAAA0") || tabla.equals("IrsCetes182")){
			renglon = 1;
		}
		
		try{
			stmt = dbConnection.createStatement();
			for(int x=renglon;x<arreglo.length;x++){	
				cadenaInsertar=util.getINSERT()+tabla+ " " + util.getVALUES();
				for(int y=0;y<arr.length;y++){
					aux=arreglo[x][y];
					if( arr[y].trim().equals("Nombre")  || arr[y].trim().equals("Tv") || arr[y].trim().equals("Emisora") || arr[y].trim().equals("Serie") 
							|| arr[y].trim().startsWith("Emisora") || arr[y].trim().startsWith("Tipo")){
						aux="'"+aux+"'";
				    }
					if(arr[y].startsWith("Nodo") || arr[y].trim().startsWith("Nodo")){
				    	if(aux.isEmpty() || aux.equals("") || aux.trim().length()==0){
				    		aux="0";
			    		}else{
			    			aux="1";
				    	}
			    	}
				    if(arr[y].startsWith("Dias") || arr[y].trim().equals("Plazo")){
			    		if(aux.isEmpty() || aux.equals("") || aux.trim().length()==0 || !util.isNumericInt(aux.trim())){
			    			aux="0";
			    		}
			    	}
			    	if(arr[y].startsWith("Tasa")){
				    		if(aux.isEmpty() || aux.equals("") || aux.trim().length()==0 || !util.isNumericDecimal(aux.trim())){
				    			aux="0";
				    		}
				    }
			    	if(arr[y].startsWith("Curva")){
			    		if(aux.isEmpty() || aux.equals("") || aux.trim().length()==0){
			    			aux="0";
			    		}
			    	}
			    	if(arr[y].startsWith("Punto")){
			    		if(aux.isEmpty() || aux.equals("") || aux.trim().length()==0){
			    			aux="0";
			    		}
			    	}
				    if(y<arr.length-1){
				    	aux+=", ";
			    	}
				    cadenaInsertar=cadenaInsertar+" "+aux;	
				}
				cadenaInsertar=cadenaInsertar+",CONVERT(date,'" + fecha +"',112));";
					stmt.addBatch(cadenaInsertar);
//					para pruebas de insersion	
//					LOGGER.info("valor a insertar: \n" + cadenaInsertar);
//					stmt.executeBatch();
//					stmt.clearBatch();		
		}
			stmt.executeBatch();
			stmt.clearBatch();
			
//			resultado = true;
//		}catch(ArrayIndexOutOfBoundsException e){
//			resultado = false;
//			LOGGER.log(Level.WARN, "Error CreacionCadenaInsert createCadena tabla : " + cadenaInsertar, e);
		}catch (SQLException e) {
			resultado = false;
			LOGGER.info("Error CreacionCadenaInsert createCadena tabla : " + cadenaInsertar, e);
		}finally{
	    	baseDatos.cerrarConexion();
			baseDatos = null;
	    }
		return resultado;
	}
}
