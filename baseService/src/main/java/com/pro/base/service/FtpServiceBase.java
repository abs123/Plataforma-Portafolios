package com.pro.base.service;

import java.io.IOException;
import java.math.BigInteger;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.Session;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.FuenteDatosVO;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;


public interface FtpServiceBase {


	public boolean existeArchivoSinAbrirConexion(String strRuta, String nombre, BigInteger origen,FuenteDatosVO fuenteDatosVO,SFTPClient c);

	public boolean descargaArchivoSinAbrirConexion(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO,SFTPClient c)throws BusinessException, IOException;

	public boolean subeArchivoDesdeOrigenSinAbrirConexionChannel(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO) throws BusinessException;

	public SFTPClient conectarSSHClient(SSHClient sshClient,FuenteDatosVO fuenteDatosVO) throws IOException;

	public void desconectarSSHClient(SSHClient sshClient, SFTPClient sftpClient,FuenteDatosVO fuenteDatosVO);
	
	public void desconectar(ChannelSftp c, Session session, Channel channel);
	
	public ChannelSftp conectar(Session session, Channel channel, FuenteDatosVO fuenteDatosVO);
	
	public boolean subeArchivoDesdeOrigenSinAbrirConexion(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO,SFTPClient c) throws BusinessException ;

}
