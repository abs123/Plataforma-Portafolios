package com.pro.calculadoras.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.microsoft.sqlserver.jdbc.SQLServerBulkCSVFileRecord;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopy;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopyOptions;
import com.microsoft.sqlserver.jdbc.SQLServerException;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.BaseDeDatos;

@Service
public class TXTBulkCopyImput {
	private final static Logger LOGGER = LoggerFactory.getLogger(TXTBulkCopyImput.class);


	public void saveBulkFile(ArchivoVO archivoVO) throws IOException, SQLServerException{


		LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() + " entra a guardar en BD");
		
		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();

		String delimitor="	";
		String decode=null;

		InputStream inputStream = new FileInputStream(archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() +"bulk");

		// Pass in input stream and set column information
		SQLServerBulkCSVFileRecord fileRecord = new SQLServerBulkCSVFileRecord(inputStream, decode, delimitor, false);
		
		fileRecord.addColumnMetadata(1, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(2, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(3, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(4, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(5, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(6, null, java.sql.Types.DOUBLE, 38, 10);
		fileRecord.addColumnMetadata(7, null, java.sql.Types.DOUBLE, 38, 10);
		fileRecord.addColumnMetadata(8, null, java.sql.Types.DATE, 100, 0);
		fileRecord.addColumnMetadata(9, null, java.sql.Types.BIGINT, 11, 0);
		fileRecord.addColumnMetadata(10, null, java.sql.Types.DOUBLE, 38, 10);
		fileRecord.addColumnMetadata(11, null, java.sql.Types.NVARCHAR, 255, 0);
		fileRecord.addColumnMetadata(12, null, java.sql.Types.NVARCHAR, 255, 0);

		SQLServerBulkCopyOptions copyOptions = new SQLServerBulkCopyOptions();
		copyOptions.setBatchSize(5000);
		copyOptions.setBulkCopyTimeout(0);

		SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(dbConnection);
		bulkCopy.setBulkCopyOptions(copyOptions);
		bulkCopy.setDestinationTableName("dbo.Matrices" );
		bulkCopy.writeToServer(fileRecord);
		bulkCopy.close();
		
	}
	
//	public void deleteBulkFile(ArchivoVO archivoVO) throws IOException, SQLServerException{
//
//		LOGGER.info(" ---- Intentando borrar archivo --> " + archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() +"bulk");
//
//		File f =new File(archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() +"bulk");
//		if(f.isFile())
//			f.delete();
//	}
	
	
	public void deleteBulkFile(ArchivoVO archivoVO) throws BusinessException {
		LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() + " entra a eliminar eñ archivo bulk");

		String localFilePath = archivoVO.getRutaLocal()+ archivoVO.getNombreArchivo() +"bulk" ;

		LOGGER.info("ruta local archivo bulk : " + localFilePath);

		File archivoLocal = new File (localFilePath);
		
		if (archivoLocal.exists()) {
			try{
				LOGGER.info("existe directorio o archivo");
				archivoLocal.delete();
				
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ localFilePath);
				LOGGER.error(e.toString());
				e.getStackTrace();
			} 
		}else {
			LOGGER.error("no se encontro el archivo en la ruta local - "+ localFilePath);
		}
	}
	
}


