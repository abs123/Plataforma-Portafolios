package com.pro.calculadoras.services;

import java.io.InputStream;

import com.dropbox.core.v2.DbxClientV2;

public interface DropboxService {
	
	public DbxClientV2 getClientConextion();
	
	public boolean uploadFile(DbxClientV2 client, String destino, InputStream file);
	
	public InputStream downloadFile(DbxClientV2 client, String path);
	
	public InputStream downloadFile(String path);
	
	public InputStream downloadFile(String path, String nombre);
	
	InputStream downloadZipFile(String path, String destPath);
	
	public boolean validaExisteEnOrigen(String rutaOrigen , String nombre);
}
