package com.pro.base.service.impl;

import java.math.BigInteger;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpATTRS;
import com.pro.base.constantes.Constantes;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.service.FtpServiceBase;
import com.pro.base.vo.FuenteDatosVO;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.FileAttributes;
import net.schmizz.sshj.sftp.SFTPClient;
import net.schmizz.sshj.transport.verification.PromiscuousVerifier;

@Service("ftpServiceBase")
public class FtpServiceBaseImpl implements FtpServiceBase {
	
	private static int conexionesActivas = 0;

	private final static Logger LOGGER = LoggerFactory.getLogger(FtpServiceBaseImpl.class);
	
	@Autowired
	BitacoraActividadService bitacoraActividadesService;

	public  boolean existeArchivoSinAbrirConexion(String strRuta, String nombre, BigInteger origen,FuenteDatosVO fuenteDatosVO,SFTPClient c){
		LOGGER.info("ls strRuta =" + strRuta + " Nombre:" + nombre + " origen: " + origen + " idFuenteDatos  " +  fuenteDatosVO.getIdFuenteDatos());
		boolean existe = false; 
		FileAttributes attrs=null;

		LOGGER.info("ls strRuta =" + strRuta+  nombre);
		if(c != null){
			LOGGER.info("existe conexion " );
			try {
				attrs = c.stat(strRuta +  nombre);
			}catch(Exception e) {
				attrs = null;
			}

			if (attrs!= null ) {
				LOGGER.info("attrs" +  attrs.toString());
				existe = true; 
			}
		}else {
			LOGGER.info("no existe conexion " );
		}

		LOGGER.info("nombre:" + nombre + " resultado :" + existe);
		return existe;
	}

	

	//Ruta destino local 
	/**
	 * Descarga el archivo de origen a local
	 * @param origen
	 * @param destino
	 * @param origenFtp
	 * @return
	 * @throws BusinessException
	 */


	public synchronized boolean descargaArchivoSinAbrirConexion(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO,SFTPClient c)throws BusinessException {
		LOGGER.info ("origen:" + origen+ " ,destino: " + destino+" ,origenFtp: " + origenFtp );
		boolean res = false;
		try {
			if (c!= null) {
				c.get(origen, destino);
				res = true;
			}else{
				LOGGER.error("No existe conexion para " + fuenteDatosVO.getProveedor());
			}
		} catch (Exception e) {
			LOGGER.info(" error( " +origen + "--"+  destino + ") :" + e.getMessage());
			e.printStackTrace();
			Constantes.ERRORDESC="No se encontro el archivo en el SFTP";
			throw new BusinessException(18,"No se encontro el archivo en el SFTP, item con error "+origen +"--"+  destino ); 
		}
		return res;
	}


	
	public synchronized boolean subeArchivoDesdeOrigenSinAbrirConexionChannel(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO) throws BusinessException {
		LOGGER.info("Entra rutaOrigen " +  origen  +  " ruta_destino:  " + destino  + " idOrigen  "+ origenFtp);
		boolean res = false;
		String localPath = origen;
		//SSHClient ssh = new SSHClient(); 
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;
		
		
		LOGGER.info("localPath =" + localPath);
		if (c== null) {

			try {
				LOGGER.info("Ruta origen:" + localPath);
				LOGGER.info("Ruta destino:" + destino);
				c = this.conectar(session,channel, fuenteDatosVO);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}	
		if (c!= null) {
			try {	
				c.mkdir(destino);

				c.put(localPath, destino);
				SftpATTRS atributos =  c.lstat(destino);
				if (atributos!= null ) {
					res = true; 
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				LOGGER.error("Error: " + e.getMessage() );
			} 
		}
		return res;

	}
	
	/**
	 * Metodo conectar SSHClient
	 * @param sshClient
	 * @param fuenteDatosVO
	 * @return
	 */
	public synchronized SFTPClient  conectarSSHClient (SSHClient sshClient,FuenteDatosVO fuenteDatosVO)  {

		SFTPClient sftpClient = null;
		try {
			LOGGER.info("*** intentando Conectar a " + fuenteDatosVO.getProveedor() +" *** -" + fuenteDatosVO.getHost() );
			sshClient.addHostKeyVerifier(new PromiscuousVerifier());
			sshClient.connect(fuenteDatosVO.getHost(),fuenteDatosVO.getPuerto());
			sshClient.authPassword(fuenteDatosVO.getUsuario(), fuenteDatosVO.getPassword());
			sftpClient = sshClient.newSFTPClient();
			 
			LOGGER.info("*** Conectado a " + fuenteDatosVO.getProveedor() +" *** -" + fuenteDatosVO.getHost() );
		} catch (Exception e) {
			LOGGER.error("Error al conectar a SFTP: " + e.getMessage() );
			e.printStackTrace();
			
		}

		return sftpClient;
	}
	
	
	
	/**
	 * METODO DE CONEXION com.jcraft.jsch.ChannelSftp
	 */
	@Override
	public ChannelSftp conectar(Session session, Channel channel, FuenteDatosVO fuenteDatosVO) {
		LOGGER.info("entra a conectar host " +  fuenteDatosVO.getHost() + " puerto " + fuenteDatosVO.getPuerto() + " usuario " + fuenteDatosVO.getUsuario());
		JSch jsch = new JSch();
		ChannelSftp c = null;
		try {
			
			
			session = jsch.getSession(fuenteDatosVO.getUsuario(), fuenteDatosVO.getHost(),fuenteDatosVO.getPuerto());

			conexionesActivas ++;
			LOGGER.info("Conexiones Activas = " +  conexionesActivas);

			session.setPassword(fuenteDatosVO.getPassword());

			Properties config = new Properties();
			session = jsch.getSession(fuenteDatosVO.getUsuario(), fuenteDatosVO.getHost(),fuenteDatosVO.getPuerto());

			session.setPassword(fuenteDatosVO.getPassword());

			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			session.connect(0);
			channel = session.openChannel("sftp");
			channel.connect(0);
			c = (ChannelSftp) channel;
			LOGGER.info(" Conectado a " + fuenteDatosVO.getProveedor() +" *** -" + fuenteDatosVO.getHost() );
		} catch(JSchException je){
			je.printStackTrace();
			LOGGER.error("Error: JSchException no me puede conectar ", je);
		}catch (Exception ex) {
			ex.printStackTrace();
			LOGGER.error("Error: Exception ", ex);
		}
		return c;
	}
	
	
	

	/**
	 * Metodo desconectar SSHClient
	 * @param sshClient
	 * @param sftpClient
	 * @param fuenteDatosVO
	 */
	public void desconectarSSHClient(SSHClient sshClient, SFTPClient sftpClient,FuenteDatosVO fuenteDatosVO){
		try {

			if (sftpClient != null) {
				sftpClient.close();
				sshClient.disconnect();
				
				LOGGER.info("*** Desconectado de: " +  (fuenteDatosVO != null ? fuenteDatosVO.getProveedor(): " proveedor vacio") +" *** " );
			}
		} catch  (Exception e)  {
			
			e.printStackTrace();
			LOGGER.error("Error al desconectar SFTP: " + e.getMessage() );
		}
		finally {
			
		}
	}
	
	/**
	 * Metodo desconectar ChannelSftp
	 */
	@Override
	public void desconectar(ChannelSftp c, Session session, Channel channel) {
		if (c != null && c.isConnected() ) {
			c.exit();
		}
		if (channel != null && channel.isConnected() ) {
			channel.disconnect();
		}
		if (session != null && session.isConnected()) {
			session.disconnect();
		}	
		conexionesActivas--;
		LOGGER.info("Conexiones Activas = " +  conexionesActivas);
	}
	

	

	/**
	 * Metodo subir archivo sshj
	 * @param origen
	 * @param destino
	 * @param origenFtp
	 * @param fuenteDatosVO
	 * @param c
	 * @return
	 * @throws BusinessException
	 */
	public synchronized boolean subeArchivoDesdeOrigenSinAbrirConexion(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO,SFTPClient c) throws BusinessException {
		LOGGER.info("Entra rutaOrigen " +  origen  +  " ruta_destino:  " + destino  + " idOrigen  "+ origenFtp);
		boolean res = false;
		String localPath = origen;
		SSHClient ssh = new SSHClient(); 
		LOGGER.info("localPath =" + localPath);
		if (c== null) {

			try {
				LOGGER.info("Ruta origen:" + localPath);
				LOGGER.info("Ruta destino:" + destino);
				c = this.conectarSSHClient(ssh, fuenteDatosVO);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}	
		if (c!= null) {
			try {	
				c.mkdirs(destino);

				c.put(localPath, destino);
				FileAttributes atributos =  c.lstat(destino);
				if (atributos!= null ) {
					res = true; 
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				LOGGER.error("Error: " + e.getMessage() );
			} 
		}
		return res;

	}


}
