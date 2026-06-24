package com.pro.pap.mercados.util;

import java.io.File;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FilesUtil {
	
	private final static Logger logger = LoggerFactory.getLogger(FilesUtil.class);
	
	public static void moveFile(String fileName, String sourceDir, String targetDir) throws Exception{
		try{		
			File file =new File(sourceDir + fileName);	
			if(file.renameTo(new File(targetDir + fileName))){
				logger.info("Se copio el archivo: " + sourceDir + fileName + " al directorio " + targetDir);
			}else{
				logger.error("No se pudo copiar el archivo: " + sourceDir + fileName);
				throw new Exception("No se pudo copiar el archivo: " + sourceDir + fileName);
			}    	    
		}catch(Exception e){
			logger.error("Error al copiar el archivo: " + sourceDir + fileName);
			throw e;
		}
	}
	
}
