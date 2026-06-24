package com.pro.pap.mercados.service;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Vector;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.SftpException;
import com.pro.pap.mercados.vo.FileToCopyCredentialsVO;
 

public interface BasicSftpService {
	
	ChannelSftp getSftpChannel(FileToCopyCredentialsVO sftpserver) throws JSchException;

	InputStream getFileFromSftp(String path, String fileName) throws SftpException, JSchException;

	void uploadFile(File file, String fileName) throws FileNotFoundException, SftpException;

	void close();

	Vector listarDatosDeFolder(String folderPath);

}
