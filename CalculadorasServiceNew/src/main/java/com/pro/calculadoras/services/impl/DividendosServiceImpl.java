package com.pro.calculadoras.services.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.utils.Util;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.DividendosService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.utils.Constantes;

@Service
public class DividendosServiceImpl implements DividendosService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DividendosServiceImpl.class);

	
	@Autowired
	Util util;
	
	@Autowired
	private EstadoTransferService cestadoTransfer;

	@Override
	public void insertarDividendos(ArchivoVO archivoVO, ArchivoService archivoService) {
		// TODO Auto-generated method stub
		String nombrelocal = "";
		boolean resultado = true;
		String nombreCorto =archivoVO.getNombreArchivo();
		try {
			nombrelocal = util.getHOME_LOCAL() + archivoVO.getStrFechaArchivo() + File.separator	+ nombreCorto;
			resultado = insertaTablaDividendos(nombrelocal,archivoVO.getNombreTabla(), archivoVO.getColumnasNum(), archivoVO.getClaveArchivo(),nombreCorto,archivoVO.getStrFechaArchivo());
		} catch (Exception e) {
			LOGGER.warn( "Error : insertarDividendos", e);
			resultado = false;
		}
		if(resultado == true){
			cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), nombreCorto, Constantes.EDOTRAN_CARGAEXITOSA);
			
		}else{
			archivoService.borraInfoActual(archivoVO.getStrFechaArchivo(), archivoVO.getNombreTabla(), null);
			cestadoTransfer.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), nombreCorto, Constantes.EDOTRAN_ARCHIVOSININSERTTOT);
		}
//		controlservice.getClose();
	}

	public boolean insertaTablaDividendos(String nombrearchLoc, String tabla, int columnas, int ct_arch_cve,
			String archnomreal, String fecha) throws FileNotFoundException {
		// TODO Auto-generated method stub
		String aux = null;
		String cadenaInsertar = null;
		int col = columnas;
		//int pos = 0;
		boolean resultado = true;
		Connection dbConnection;
		FileInputStream inputStream = null;
		Scanner sc = null;
		String tmp[]=null;
		String line ="";
		BaseDeDatos baseDatos =  new BaseDeDatos();
		Statement stmt;
		try {	
		dbConnection = baseDatos.getConnection();
		stmt = dbConnection.createStatement();
		inputStream = new FileInputStream(nombrearchLoc);
	    sc = new Scanner(inputStream, "UTF-8");
	     do {
	    	line = sc.nextLine();
	    	tmp = line.split(",");
				cadenaInsertar = util.getINSERT() + tabla + " " + util.getVALUES();
				for (int y = 0; y < col; y++) {
					aux = tmp[y];
					if (aux.equals("") || aux.length() == 0) {
						aux = null;
					}
					if (y == 0) {
						aux = "'" + aux + "'";
					}

					if (y < col - 1) {
						aux += ", ";
					}
					aux = aux.replace("%", "");
					cadenaInsertar = cadenaInsertar + " " + aux;
				}
				cadenaInsertar = cadenaInsertar + ",CONVERT(date,'" + fecha +"',112));";
				stmt.addBatch(cadenaInsertar);
		}while (sc.hasNextLine());
		stmt.executeBatch();
		stmt.clearBatch();
		} catch (ArrayIndexOutOfBoundsException e) {
			resultado = false;
		} catch (NullPointerException e) {
			resultado = false;
		} catch (Exception e) {
			resultado = false;
		}finally {
		   baseDatos.cerrarConexion();
		    if (inputStream != null) {
		        try {
					inputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    }
		    if (sc != null) {
		        sc.close();
		    }
//		     controlservice.getClose();
		}
		return resultado;
	}

}
