package com.pro.calculadoras.services.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.DbxException;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.ListFolderResult;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.WriteMode;
import com.dropbox.core.v2.users.FullAccount;
import com.pro.base.utils.Util;
import com.pro.calculadoras.services.DropboxService;

@Service
public class DropboxServiceImpl implements DropboxService {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DropboxServiceImpl.class);

	@Autowired
	Util util;

	public DbxClientV2 getClientConextion() {
		// TODO Auto-generated method stub
		final String configStr = util.getDROPBOX_CONFIG();
		final String token = util.getDROPBOX_TOKEN();
	
		 DbxRequestConfig config = DbxRequestConfig.newBuilder(configStr).build();
         return new DbxClientV2(config, token);
	}

	public boolean uploadFile(DbxClientV2 client, String destino, InputStream file) {
		// TODO Auto-generated method stub
		try {
    	 	LOGGER.info("Intentando subir el archivo " + destino);
    	 	if(client == null)
    	 		client = getClientConextion();
			client.files().uploadBuilder(destino).withMode(WriteMode.OVERWRITE).uploadAndFinish(file);
			LOGGER.info("Se copio existosamente el archivo en la ruta " + destino + "");
			return true;
		} catch (Exception e) {
			StringWriter errors = new StringWriter();
			LOGGER.error("Ocurrio un ewrror al subir el archivo a Dropbox..", e);				
			return false;
		}
	}

	public InputStream downloadFile(DbxClientV2 client, String path) {
		InputStream is = null;
		OutputStream bos = new ByteArrayOutputStream();	
		byte[] byteArray = null;
				
		try{
			if(client != null){
				try{
					LOGGER.info("Intentando descargar el archivo " + path + " de la cuenta de Dropbox");
					client.files().downloadBuilder(path).download(bos);
					byteArray = ((ByteArrayOutputStream) bos).toByteArray();
					is = new ByteArrayInputStream(byteArray);	  
				}catch(DbxException dbe){
					StringWriter errors = new StringWriter();
					LOGGER.error("Ocurrio un error al tratar de descargar el archivo \n" + path + " en Dropbox..");			
					dbe.printStackTrace(new PrintWriter(errors));
					LOGGER.error(errors.toString());		
				}finally{				
		        	bos.close();
		        	if(is != null)
		        		is.close();		
				}
			}else{
				LOGGER.error("Ocurrio un error al obtener el usuario de Dropbox..");	
			}		
		}catch (IOException e){
			StringWriter errors = new StringWriter();
			LOGGER.error("Ocurrio un error al tratar de obtener el archivo especificado");			
			e.printStackTrace(new PrintWriter(errors));
			LOGGER.error(errors.toString());		
		}
		return is;
	}
	
	public InputStream downloadFile(String path){
		InputStream is = null;
		OutputStream bos = new ByteArrayOutputStream();	
		byte[] byteArray = null;
		DbxClientV2 client = this.getClientConextion();
		
				
		try{
			if(client != null){
				try{
					// Get current account info
					FullAccount account = client.users().getCurrentAccount();
					LOGGER.info(account.getName().getDisplayName());
					
					LOGGER.info("Intentando descargar el archivo " + path + " de la cuenta de Dropbox");
					
					DbxDownloader<FileMetadata> downloader = client.files().download(path);
					LOGGER.info("..............." + downloader);
					
					downloader.download(bos);
		            byteArray = ((ByteArrayOutputStream) bos).toByteArray();
					
					is =  new ByteArrayInputStream(byteArray);
				}catch(DbxException dbe){
					LOGGER.error("Ocurrio un error al tratar de descargar el archivo en Dropbox..", dbe);	
					is  =  null; 
				}finally{				
		        	bos.close();
		        	if(is != null)
		        		is.close();		
				}
			}else{
				LOGGER.error("Ocurrio un error al obtener el usuario de Dropbox..");	
			}		
		}catch (IOException e){
			LOGGER.error("Ocurrio un error al tratar de obtener el archivo especificado", e);			
			is = null;				
		}
		return is;
	}
	
	public InputStream downloadFile(String path, String nombre){
		InputStream is = null;
		OutputStream bos = new ByteArrayOutputStream();	
		byte[] byteArray = null;
		DbxClientV2 client = this.getClientConextion();
		
				
		try{
			if(client != null){
				try {
					FullAccount account = client.users().getCurrentAccount();
					LOGGER.info("Intentando descargar el archivo " + path + " de la cuenta "+ account.getName().getDisplayName() +"  de Dropbox");
					
					ListFolderResult  resultado  = client.files().listFolderBuilder(path ).withRecursive(true).start();
					while (true) {
						for (Metadata metadata : resultado.getEntries()) {
							if (metadata instanceof FileMetadata) {
								String PathLower = metadata.getPathLower();
								
								if (PathLower.equalsIgnoreCase(path +  nombre)) { // nota: dropbox todas sus rutas son minusculas! y no distinge entre mayusculas y minusculas

									LOGGER.info("ARCHIVO Encontrado!!! " + path +  nombre  + "  metadatos:  " + metadata.toString() );
									DbxDownloader<FileMetadata> downloader = client.files().download(metadata.getPathDisplay());
									LOGGER.info("..............." + downloader);
									
									downloader.download(bos);
						            byteArray = ((ByteArrayOutputStream) bos).toByteArray();
									
									is =  new ByteArrayInputStream(byteArray);
									break;
								}
							}
						}
						if (!resultado.getHasMore()) {
							break;
						}
	
						resultado = client.files().listFolderContinue(resultado.getCursor());
					}	
				}catch(DbxException dbe){
					LOGGER.error("Ocurrio un error al tratar de descargar el archivo en Dropbox..", dbe);	
					is  =  null; 
				}finally{				
		        	bos.close();
		        	if(is != null)
		        		is.close();		
				}
			}else{
				LOGGER.error("Ocurrio un error al obtener el usuario de Dropbox..");	
			}		
		}catch (IOException e){
			LOGGER.error("Ocurrio un error al tratar de obtener el archivo especificado", e);			
			is = null;				
		}
		return is;
	}
	
	
	
	public boolean validaExisteEnOrigen(String rutaOrigen , String nombre){
		DbxClientV2 client = this.getClientConextion();
		boolean respuesta =  false; 

		try{
			if(client != null){
				FullAccount account = client.users().getCurrentAccount();
				LOGGER.info("Buscando el archivo " + rutaOrigen + " de la cuenta "+ account.getName().getDisplayName() +"  de Dropbox");

				ListFolderResult  resultado  = client.files().listFolderBuilder(rutaOrigen ).withRecursive(true).start();
				while (true) {
					for (Metadata metadata : resultado.getEntries()) {
						if (metadata instanceof FileMetadata) {
								String PathLower = metadata.getPathLower();
								
								if (PathLower.equalsIgnoreCase(rutaOrigen +  nombre)) { // nota: dropbox todas sus rutas son minusculas! y no distinge entre mayusculas y minusculas

								LOGGER.info("ARCHIVO Encontrado!!! " + rutaOrigen +  nombre + " metadatos del archivo" + metadata.toString()  );
								respuesta= true; 
								break; 
							}
						}
					}
					if (!resultado.getHasMore()) {
						break;
					}

					resultado = client.files().listFolderContinue(resultado.getCursor());
				}
			}
		} catch (Exception e) {
			LOGGER.error("Error al validar que el archivo exista en la rutaOrigen");
			respuesta=  false; 
		}
		return respuesta; 
	}
	
	public InputStream downloadZipFile(String path, String destPath){
		InputStream is = null;
		OutputStream bos = new ByteArrayOutputStream();	
		byte[] byteArray = null;
		DbxClientV2 client = this.getClientConextion();
				
		try{
			if(client != null){
				try{
					LOGGER.info("Intentando descargar el archivo " + path + " de la cuenta de Dropbox");
					FileMetadata metadata = client.files().downloadBuilder(path).download(bos);
	
					byteArray = ((ByteArrayOutputStream) bos).toByteArray();
					is = new ByteArrayInputStream(byteArray);
					
					try {
					OutputStream fileLocal2 = new FileOutputStream(destPath);
					
					if(is != null){		
						byte[] buffer = new byte[1024];
						int len;
						while ((len = is.read(buffer)) > -1 ) {
							fileLocal2.write(buffer, 0, len);
						}
						
						fileLocal2.close();
					}
						
				} catch (Exception e) {
					LOGGER.error("Error get dropbox file ", e);
				}
										
//					Utilities.unzipFile(is, destPath);
				}catch(DbxException dbe){
					LOGGER.error("Ocurrio un error al tratar de descargar el archivo en Dropbox..", dbe);			
				}finally{				
		        	bos.close();
		        	if(is != null)
		        		is.close();		
				}
			}else{
				LOGGER.error("Ocurrio un error al obtener el usuario de Dropbox..");	
			}		
		}catch (IOException e){
			LOGGER.error("Ocurrio un error al tratar de obtener el archivo especificado", e);			
			is = null;				
		}
		return is;
	}
}
