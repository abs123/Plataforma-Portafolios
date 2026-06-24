package com.pro.pad.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.Session;
import com.pro.base.constantes.Constantes;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.service.impl.FtpServiceBaseImpl;
import com.pro.base.vo.ArchivoPADVO;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.pad.service.FtpServicePAD;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.FileAttributes;
import net.schmizz.sshj.sftp.SFTPClient;

@Service
@Qualifier("ftpServiceBase")

public class FtpServicePADImpl  extends FtpServiceBaseImpl implements FtpServicePAD  {


	@Autowired
	private FuenteDatosService fuenteDatosService;


	private final static Logger LOGGER = LoggerFactory.getLogger(FtpServicePADImpl.class);

	/**
	 * Validar en el origen
	 * @param strRuta
	 * @param nombre
	 * @param origen
	 * @return
	 * @throws BusinessException
	 */
	
	
	@SuppressWarnings("unchecked")
	public  boolean existeArchivo(String strRuta, String nombre, BigInteger origen,FuenteDatosVO fuenteDatosVO){
		LOGGER.debug("ls strRuta =" + strRuta + " Nombre:" + nombre + " origen: " + origen + " idFuenteDatos  " +  fuenteDatosVO.getIdFuenteDatos());
		boolean existe = false; 
		SFTPClient c = null;
		SSHClient ssh = new SSHClient(); 
		FileAttributes attrs=null;

		try {
			c = super.conectarSSHClient(ssh,fuenteDatosVO);
			LOGGER.info("ls strRuta =" + strRuta+  nombre);
			if(c != null){
				LOGGER.info("existe conexion ");
				try {
					attrs = c.stat(strRuta +  nombre);
				}catch(Exception e) {
					attrs = null;
				}

				if (attrs!= null ) {
					LOGGER.info("attrs" +  attrs.toString());
					existe = true; 
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error:", e.toString());
		}finally{
			if(c!= null)
				this.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}



		LOGGER.debug("nombre:" + nombre + " resultado :" + existe);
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


	public synchronized boolean descargaArchivo(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO) throws BusinessException {
		LOGGER.info ("origen:" + origen+ " ,destino: " + destino+" ,fuenteDatosVO: " + fuenteDatosVO );
		boolean res = true;
		SFTPClient c = null;
		Channel channel = null;
		Session session = null;
		SSHClient sshClient = new SSHClient();
		try {
			c = this.conectarSSHClient(sshClient,fuenteDatosVO);
			c.get(origen, destino);
			this.desconectarSSHClient(sshClient, c, fuenteDatosVO);
		} catch (IOException e) {
			LOGGER.error(" error: " +origen + "--"+  destino);
			e.printStackTrace();
			Constantes.ERRORDESC="No se encontro el archivo en el SFTP";
			throw new BusinessException(18,"No se encontro el archivo en el SFTP, item con error "+origen +"--"+  destino ); 
		}finally {
			if (c!= null) {
				this.desconectarSSHClient(sshClient, c, fuenteDatosVO);
			}
		}
		return res;
	}

	


	public synchronized boolean subeArchivoDesdeOrigen(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO) {
		LOGGER.info("Entra rutaOrigen " +  origen  +  " ruta_destino:  " + destino  + " idOrigen  "+ origenFtp);
		boolean res = false;
		SFTPClient c = null;
		Channel channel = null;
		Session session = null;
		String localPath = origen;
		SSHClient ssh = new SSHClient(); 
		LOGGER.info("localPath =" + localPath);

		try {
			LOGGER.info("Ruta origen:" + localPath+ ", Ruta destino:" + destino);
			c = this.conectarSSHClient(ssh, fuenteDatosVO);
			FileAttributes  directorio  = null; 

			try {
				directorio= c.lstat(destino);
				LOGGER.info("exiete directorio" + directorio); 
			}catch(Exception e) {
				directorio = null; 
				c.mkdirs(destino);
				LOGGER.info("creo directorio" + directorio); 
			}
			

			c.put(localPath, destino);
			FileAttributes atributos =  c.lstat(destino);
			if (atributos!= null ) {
				res = true; 
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (c!= null)
				this.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}
		return res;

	}

	

	


	public boolean validarExistenciaPorConexionSFTPOrigen(List<ArchivoPADVO> lstArchivos, FuenteDatosVO fuenteDatosVO) {
		LOGGER.info("valida en origen existencia de archivos: " + fuenteDatosVO.getProveedor());

		SFTPClient c = null;
		SSHClient ssh = new SSHClient(); 
		FileAttributes attrs=null;

		try {
			c = this.conectarSSHClient(ssh,fuenteDatosVO);
			if(c != null){
				LOGGER.info("existe conexion ");
				for (ArchivoPADVO archivoVO :lstArchivos) {
					if (archivoVO.getFuenteDatosOrigen().getIdFuenteDatos()== fuenteDatosVO.getIdFuenteDatos()) {
						LOGGER.info("ls strRuta =" + archivoVO.getRutaOrigen()+  archivoVO.getNombreArchivoOrigen());

						try {
							attrs = c.stat(archivoVO.getRutaOrigen()+  archivoVO.getNombreArchivoOrigen());
						}catch(Exception e) {
							attrs = null;
						}

						if (attrs!= null ) {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + " existe." );
							archivoVO.setExisteOrigen(true);
						}else {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + "  NO existe." );
							archivoVO.setExisteOrigen(false);
						}

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("conexion a " + fuenteDatosVO.getProveedor() +" Error:", e.toString() );
		}finally{
			if(c!= null)
				this.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}
		return true;
	}

	public boolean validarExistenciaPorConexionSFTPDestino(List<ArchivoPADVO> lstArchivos, FuenteDatosVO fuenteDatosVO) {
		LOGGER.info("valida en origen existencia de archivos: " + fuenteDatosVO.getProveedor());

		SFTPClient c = null;
		SSHClient ssh = new SSHClient(); 
		FileAttributes attrs=null;

		try {
			c = this.conectarSSHClient(ssh,fuenteDatosVO);
			if(c != null){
				LOGGER.info("existe conexion ");
				for (ArchivoPADVO archivoVO :lstArchivos) {
					if (archivoVO.getFuenteDatosDestino().getIdFuenteDatos()== fuenteDatosVO.getIdFuenteDatos()) {
						LOGGER.info("ls strRuta =" + archivoVO.getRutaDestino()+  archivoVO.getNombreArchivoDestino());

						try {
							attrs = c.stat(archivoVO.getRutaDestino()+  archivoVO.getNombreArchivoDestino());
						}catch(Exception e) {
							attrs = null;
						}

						if (attrs!= null ) {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoDestino() + " existe." );
							archivoVO.setExisteOrigen(true);
						}else {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoDestino() + "  NO existe." );
							archivoVO.setExisteOrigen(false);
						}

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("conexion a " + fuenteDatosVO.getProveedor() +" Error:", e.toString() );
		}finally{
			if(c!= null)
				this.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}
		return true;
	}


	public boolean descargaArchivoPorConexionSFTP(List<ArchivoPADVO> lstArchivos, FuenteDatosVO fuenteDatosVO) {

		SFTPClient c = null;
		SSHClient sshClient = new SSHClient();
		try {
			c = this.conectarSSHClient(sshClient,fuenteDatosVO);
			if(c != null){
				LOGGER.info("existe conexion ");
				for (ArchivoPADVO archivoVO :lstArchivos) {
					if (archivoVO.getFuenteDatosDestino().getIdFuenteDatos()== fuenteDatosVO.getIdFuenteDatos()) {
						LOGGER.info ("origen:" + archivoVO.getRutaOrigen()+  archivoVO.getNombreArchivoOrigen() + " ,destino: " + archivoVO.getRutaLocal()+" ,origenFtp: " + fuenteDatosVO.getProveedor() );

						if (archivoVO.isExisteOrigen() && !archivoVO.isExisteDestino()) {
							try {
								c.get(archivoVO.getRutaOrigen()+  archivoVO.getNombreArchivoOrigen(), archivoVO.getRutaLocal());
								archivoVO.setDescargado(true);
								LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + " descargado." );
							} catch (IOException e) {
								archivoVO.setDescargado(false);
								LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + " no se descargo." );
							}
						}else if (archivoVO.isExisteDestino()) {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + "  Ya existe en destino no se descarga" );
							archivoVO.setDescargado(false);
						}else {
							LOGGER.info("nombre:" + archivoVO.getNombreArchivoOrigen() + "  no existe en origen no se descarga" );
							archivoVO.setDescargado(false);
						}

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("conexion a " + fuenteDatosVO.getProveedor() +" Error:", e.toString() );	
			throw new BusinessException(18,"No se encontro conecto a  SFTP " ); 			
		}finally {
			if (c!= null) {
				this.desconectarSSHClient(sshClient, c, fuenteDatosVO);
			}
		}
		return true;
	}


	public boolean subeArchivoLocalDestinoPorConexionSFTP(List<ArchivoPADVO> lstArchivos, FuenteDatosVO fuenteDatosVO) {
		SFTPClient c = null;
		SSHClient ssh = new SSHClient(); 

		try {
			c = this.conectarSSHClient(ssh, fuenteDatosVO);
			if(c != null){
				LOGGER.info("existe conexion ");
				for (ArchivoPADVO archivoVO :lstArchivos) {
					if (archivoVO.getFuenteDatosDestino().getIdFuenteDatos()== fuenteDatosVO.getIdFuenteDatos()) {
						LOGGER.info ("origen:" + archivoVO.getRutaLocal() + " , nombreDestino:" +  archivoVO.getNombreArchivoDestino()  + " ,destino: " + archivoVO.getRutaDestino()+" ,origenFtp: " + fuenteDatosVO.getProveedor() );
						if (this.existeArchivoLocal(archivoVO.getRutaLocal() , archivoVO.getNombreArchivoDestino())){
							try {
								c.mkdirs(archivoVO.getRutaDestino());
								c.put(archivoVO.getRutaLocal() + archivoVO.getNombreArchivoDestino(), archivoVO.getRutaDestino());
								FileAttributes atributos =  c.lstat(archivoVO.getRutaDestino()+archivoVO.getNombreArchivoDestino() );
								if (atributos!= null ) {
									archivoVO.setCargadoalDestino(true);
									LOGGER.info("nombre:" + archivoVO.getNombreArchivoDestino() + "  Se cargo al destino Exitosamente " );
								}else {
									archivoVO.setCargadoalDestino(false);
									LOGGER.error("el archivo " + archivoVO.getNombreArchivoDestino()  + " no se cargo correctamente al destino "+ archivoVO.getRutaDestino()  );
								}
							} catch (IOException e) {
								e.printStackTrace();
								LOGGER.error("el archivo " + archivoVO.getNombreArchivoDestino()  + " no se cargo correctamente al destino "+ archivoVO.getRutaDestino()  );
								archivoVO.setCargadoalDestino(false);
							}
						}else {
							LOGGER.error("el archivo " + archivoVO.getNombreArchivoDestino()  + " no se encuentra en la ruta local "+ archivoVO.getRutaLocal()  );
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("conexion a " + fuenteDatosVO.getProveedor() +" Error:", e.toString() );	
			throw new BusinessException(18,"No se encontro conecto a  SFTP " ); 		
		} finally {
			if (c!= null)
				this.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}
		return true;

	}

	private boolean existeArchivoLocal (String rutaLocal, String nombreDestino) {
		LOGGER.info("valida en ruta local a subir");
		boolean respuesta = false;
		if (rutaLocal != null && nombreDestino != null ) {
			File file1 = new File(rutaLocal + nombreDestino);
			if (file1.exists()) {
				respuesta = true; 
			}
		}
		return respuesta;
	}

	public void subeConciliacionPAD(Date fechaCalculada,String ruta, String nombre, FuenteDatosVO fuenteDatosVO) {


		LOGGER.info("subir Conciliacion a Repositorio fecha:" + fechaCalculada  +  " ,rutaDestino: " + ruta  + " , nombre: " + nombre);
		//se sube archivo a PAD
		File archivo = null;
		try {

			SimpleDateFormat sdfYYYY = new SimpleDateFormat("yyyy");
			SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
			SimpleDateFormat sdfDD = new SimpleDateFormat("dd");

			String nombreArchivo = nombre.replace("@@yyyy@@", sdfYYYY.format(fechaCalculada)).replace("@@mm@@", sdfMM.format(fechaCalculada)).replace("@@dd@@", sdfDD.format(fechaCalculada));
			String rutaOrigen  =  System.getProperty("java.io.tmpdir"); 
			if(rutaOrigen != null && !rutaOrigen.substring(rutaOrigen.length()-1).equalsIgnoreCase(File.separator)) {
				rutaOrigen += File.separator; 
			}

			String rutaDestino = ruta.replace("@@yyyy@@", sdfYYYY.format(fechaCalculada));

			LOGGER.info("RutaLocal: " + rutaOrigen + nombreArchivo + " rutaSFTP :" + rutaDestino);

			Integer validacion = 0; 

			while(validacion <= 10 ){
				validacion ++; 
				try{
					if(this.existeArchivoLocal(rutaOrigen,nombreArchivo)){
						if(this.subeArchivoDesdeOrigen(rutaOrigen+ nombreArchivo, rutaDestino, fuenteDatosVO.getIdFuenteDatos(), fuenteDatosVO)){
							LOGGER.info("Conciliacion validada en SFTP PAD " );
							break;
						}else {
							LOGGER.info("Conciliacion validada en SFTP PAD " );
						}
					}else {
						LOGGER.error("No existe Conciliacion en ruta Local intento " + validacion + " de 10. Espera a termino del hilo de 30 Segundos" );
						Thread.sleep(30000);
					}

				}catch(Exception e){
					LOGGER.error(e.getMessage());
				}
			}
			archivo =  new File(rutaOrigen+ nombreArchivo);
		}catch(Exception e) {
			LOGGER.error("proceso de carga a PAD fallo.");
			LOGGER.error(e.getMessage());
		}finally {

			if(archivo!= null ) 
				archivo.delete();
		}

	}

}
