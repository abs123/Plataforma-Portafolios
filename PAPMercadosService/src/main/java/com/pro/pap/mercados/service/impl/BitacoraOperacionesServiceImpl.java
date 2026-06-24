package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.service.FtpServiceBase;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.ArchivosMejorEjecucionJPA;
import com.pro.pap.mercados.dao.BitacoraOperacionesDAO;
import com.pro.pap.mercados.dao.BitacoraOperacionesJPA;
import com.pro.pap.mercados.dao.ComentariosMejorEjecucionJPA;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.dao.impl.ConstantesMejorEjecucion;
import com.pro.pap.mercados.entity.ArchivoMejorEjecucion;
import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.ComentariosMejorEjecucion;
import com.pro.pap.mercados.service.BitacoraOperacionesService;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.FileAttributes;
import net.schmizz.sshj.sftp.SFTPClient;

@Service
public class BitacoraOperacionesServiceImpl implements BitacoraOperacionesService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesServiceImpl.class);

	@Autowired
	private BitacoraOperacionesDAO bitacoraOperacionesDAO;

	@Autowired
	private PortafolioMovimientoDAO portafolioMovimientoDAO;

	@Autowired
	private BitacoraOperacionesJPA bitacoraOperacionesJPA;

	@Autowired
	private ComentariosMejorEjecucionJPA comentariosMejorEjecucionJPA;

	@Autowired
	private FuenteDatosService fuenteDatosService;

	@Autowired
	private FtpServiceBase ftpServiceBase;

	@Autowired
	private ArchivosMejorEjecucionJPA archivosMejorEjecucionJPA;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	public BitacoraOperacionesVO obtenerOperacion(Long idOrdenCrims) {
		LOGGER.info("entro service consultar operacion:  " + idOrdenCrims);
		BitacoraOperacionesVO ordenVO = null;

		BitacoraOperaciones orden = bitacoraOperacionesDAO.obtenerOrden(idOrdenCrims);

		if (orden != null) {

			LOGGER.info("se encontro orden idOrdebCrims: " +  orden.getIdOrdenCrims());
			ordenVO = new BitacoraOperacionesVO();
			BeanUtils.copyProperties(orden, ordenVO);

			LOGGER.info("se encontro orden idOrdenCrims: " +  orden.getIdOrdenCrims());

			List<ComentariosMejorEjecucionVO> listaComentarioVO = this.obtenerListaComentarioMejorEjecucion(orden.getIdOrdenCrims());
			if (listaComentarioVO != null) {
				LOGGER.info("se encontro lista de comentarios para el id: " +  orden.getIdOrdenCrims());

				ordenVO.setListaComentariosMejorEjecucionVO(listaComentarioVO);
			}

			List<ArchivoMejorEjecucionVO> listaArchivosVO  =  this.obtenerListaArchivosMejorEjecucion(orden.getIdOrdenCrims());

			if (listaArchivosVO != null) {
				LOGGER.info("se encontro lista de archivos para el idOrdenCrims: " +  orden.getIdOrdenCrims());

				ordenVO.setListarchivoMejorEjecucionVO(listaArchivosVO);
			}
		}
		bitacoraActividadesService.insertaBitacoraActividadDespues(12, "bitacora_mejor_ejecucion", "Consulta detalle de operacion consulta");
		return ordenVO;

	}


	public boolean guardarComentario(ComentariosMejorEjecucionVO comentariosMejorEjecucionVO,Long idOrdenCrims ) {
		boolean registro = false;

		if (comentariosMejorEjecucionVO != null) {

			ComentariosMejorEjecucion comentario = new ComentariosMejorEjecucion();
			BeanUtils.copyProperties(comentariosMejorEjecucionVO,comentario);

			//Nuevo comentario
			if (comentariosMejorEjecucionVO.getIdComentario()== null) {
				comentariosMejorEjecucionJPA.save(comentario);
				registro = true;
			}

			

			//inserta bitacora
			BitacoraOperacionesVO bitacoraOperacionesVO = this.obtenerOperacion(idOrdenCrims);
			LOGGER.info("idEstatus: " + bitacoraOperacionesVO.getIdEstatus());
			BitacoraOperaciones bitacoraOperaciones =  new BitacoraOperaciones();
			bitacoraOperaciones.setIdOrdenCrims(idOrdenCrims);
			bitacoraOperaciones.setIdEstatus(bitacoraOperacionesVO.getIdEstatus());
			bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.SE_AGREGA_COMENTARIO);
			bitacoraOperaciones.setFechaEvento(comentariosMejorEjecucionVO.getFechaComentario());
			bitacoraOperaciones.setUsuario(comentariosMejorEjecucionVO.getUserName());
			bitacoraOperacionesJPA.save(bitacoraOperaciones);
		}

		return registro;

	}



	public long calcularTiempoComentario(Date fechaComentario) {

		Date fechaActual = new Date();
		
		//1er paso la fecha de cuando se recibe la operacion en bitacora 
		long inicioTime = fechaComentario.getTime();
		long actualTime = fechaActual.getTime();
		long diferencia = inicioTime - actualTime;
		LOGGER.info("tiempo de comentario: " + diferencia);
		return diferencia;
	}


	@Override
	public ArchivoMejorEjecucionVO cargaArhivoBitacoraMejorEjecucion(MultipartFile file, String username,
			BitacoraOperacionesVO bitacoraOperacionesVO,String nombreArchivo) {
		LOGGER.info("llego");
		Date fecha  = new Date(); 
		ArchivoMejorEjecucionVO archivoMejorEjecucionVO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_hhmmss");
		SimpleDateFormat sdfRuta = new SimpleDateFormat("yyyyMMdd");
		if (!file.isEmpty()) { //crea archivo en ruta temporal local
			ArchivoMejorEjecucionVO archivoRecidiboVO = bitacoraOperacionesVO.getArchivoMejorEjecucionVO();
			String rutaLocalTemporal = System.getProperty("java.io.tmpdir") ;
			rutaLocalTemporal =  rutaLocalTemporal.substring(rutaLocalTemporal.length()-1,rutaLocalTemporal.length()).equals(File.separator)  ? rutaLocalTemporal: rutaLocalTemporal + File.separator;
			String extension  = nombreArchivo.substring(nombreArchivo.indexOf(".")+1,nombreArchivo.length() );
			String nombre =  bitacoraOperacionesVO.getIdOrdenCrims()+ "_" + sdf.format(fecha);


			LOGGER.info("rutaLocal: " + rutaLocalTemporal +  nombre + "." + extension);
			LOGGER.info("" + extension + "   - "+ rutaLocalTemporal.substring(rutaLocalTemporal.length()-1,rutaLocalTemporal.length()));
			String destino  = "/bitacoraMandatarios/"+ bitacoraOperacionesVO.getIdOrdenCrims() ;
			LOGGER.info("destino: " + destino);		
			File archivoLocal = null; 
			SFTPClient c = null;
			FuenteDatosVO fuenteDatosVO = null;
			SSHClient ssh = new SSHClient();  
			boolean res = false;

			try {
				//se genera archivo
				archivoLocal = new File(rutaLocalTemporal +  nombre+ "." + extension);
				OutputStream os = new FileOutputStream(archivoLocal);
				os.write(file.getBytes());

				long tamanio = archivoLocal.length();


				fuenteDatosVO = fuenteDatosService.obtenerFuenteDatosxProveedor("PAD");
				LOGGER.info("Entra rutaOrigen " +  rutaLocalTemporal + nombre  +  " ruta_destino:  " + destino  + " PRoveedorOrigen  "+ fuenteDatosVO.getProveedor());

				//abre conexion a PAD
				c = ftpServiceBase.conectarSSHClient(ssh, fuenteDatosVO);

				c.mkdirs(destino);

				//sube archivo
				c.put(rutaLocalTemporal+nombre+ "." + extension, destino );
				FileAttributes atributos =  c.lstat(destino+"/"+nombre+ "." + extension);
				//valida que exista en destino
				if (atributos!= null ) {
					//inserta en BD
					ArchivoMejorEjecucion archivoMejorEjecucion = new ArchivoMejorEjecucion();

					archivoMejorEjecucion.setExtension(extension);
					archivoMejorEjecucion.setFechaCarga(fecha);
					archivoMejorEjecucion.setId(bitacoraOperacionesVO.getId());
					archivoMejorEjecucion.setRuta(destino);
					archivoMejorEjecucion.setNombreArchivo(nombre+ "." + extension);
					archivoMejorEjecucion.setTamanioArchivo((int)tamanio);
					archivoMejorEjecucion.setIdOrdenCrims(bitacoraOperacionesVO.getIdOrdenCrims());
					LOGGER.info("" + archivoMejorEjecucion);
					archivosMejorEjecucionJPA.save(archivoMejorEjecucion);

					//insertar en bitacora
					BitacoraOperaciones bitacoraOperaciones =  new BitacoraOperaciones();
					
					bitacoraOperaciones.setIdOrdenCrims(bitacoraOperacionesVO.getIdOrdenCrims());
					bitacoraOperaciones.setIdEstatus((byte)bitacoraOperacionesVO.getIdEstatus());
					bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.CARGA_ARCHIVO);
					bitacoraOperaciones.setFechaEvento(fecha);
					bitacoraOperaciones.setUsuario(username);
					bitacoraOperacionesJPA.save(bitacoraOperaciones);

					archivoMejorEjecucionVO = new ArchivoMejorEjecucionVO();
					BeanUtils.copyProperties(archivoMejorEjecucion, archivoMejorEjecucionVO);

				}

			} catch (IOException e) {
				LOGGER.error(e.getMessage());
				e.printStackTrace();
			}finally {
				if(archivoLocal!= null) {
					archivoLocal.delete();
				}
				if (c!= null)
					ftpServiceBase.desconectarSSHClient(ssh, c, fuenteDatosVO);
			}
		}
		return archivoMejorEjecucionVO;

	}


	@Override
	public List<ArchivoMejorEjecucionVO> obtenerListaArchivosMejorEjecucion(Long idOrdenCrims) {

		LOGGER.info("se encontro orden idOrdenCrims: " +  idOrdenCrims);
		List<ArchivoMejorEjecucionVO> listaArchivosVO  = null;
		List<ArchivoMejorEjecucion> listaArchivos  =  archivosMejorEjecucionJPA.findByIdOrdenCrims(idOrdenCrims);

		if (listaArchivos != null) {
			LOGGER.info("se encontro lista de archivos para el idOrdenCrims: " +  idOrdenCrims);

			listaArchivosVO  = new ArrayList<>();
			for (ArchivoMejorEjecucion archivoMejorEjecucion : listaArchivos) {
				ArchivoMejorEjecucionVO archivoMejorEjecucionVO  = new ArchivoMejorEjecucionVO();
				BeanUtils.copyProperties(archivoMejorEjecucion, archivoMejorEjecucionVO);
				listaArchivosVO.add(archivoMejorEjecucionVO);
			}
		}

		return listaArchivosVO;
	}


	@Override
	public List<ComentariosMejorEjecucionVO> obtenerListaComentarioMejorEjecucion(Long idOrdenCrims) {

		LOGGER.info("se encontro orden id : " +  idOrdenCrims);
		List<ComentariosMejorEjecucionVO> listaComentariosVO  = null;
		List<ComentariosMejorEjecucion> listaComentarios  =  comentariosMejorEjecucionJPA.findByIdOrdenCrims(idOrdenCrims);

		if (listaComentarios != null) {
			LOGGER.info("se encontro lista de comentarios para el idOrdenCrims: " +  idOrdenCrims);

			listaComentariosVO  = new ArrayList<>();
			for (ComentariosMejorEjecucion comentariosMejorEjecucion : listaComentarios) {
				ComentariosMejorEjecucionVO comentariosMejorEjecucionVO  = new ComentariosMejorEjecucionVO();
				BeanUtils.copyProperties(comentariosMejorEjecucion, comentariosMejorEjecucionVO);
				listaComentariosVO.add(comentariosMejorEjecucionVO);
			}
		}

		return listaComentariosVO;
	}


	@Override
	public String descargarArchivosZIP(BitacoraOperacionesVO bitacoraOperacionesVO, String username) {
		LOGGER.info("idOrdenCrims: " +  bitacoraOperacionesVO.getIdOrdenCrims() );
		//obtiene lista de archivos para idportafolioMovimientos
		String rutaTemporal = System.getProperty("java.io.tmpdir") ;
		String origen  = "/bitacoraMandatarios/"+ bitacoraOperacionesVO.getIdOrdenCrims() ;
		
		if(rutaTemporal != null && !rutaTemporal.substring(rutaTemporal.length()-1).equalsIgnoreCase(File.separator)) {
			rutaTemporal += File.separator; 
        }
		
		
		
		LOGGER.info( "origen:  " + origen + " destino:   " + rutaTemporal );
		SFTPClient c = null;
		FuenteDatosVO fuenteDatosVO = null;
		SSHClient ssh = new SSHClient();  

		try {
			fuenteDatosVO = fuenteDatosService.obtenerFuenteDatosxProveedor("PAD");
			//abre conexion a PAD
			c = ftpServiceBase.conectarSSHClient(ssh, fuenteDatosVO);
			//descarga carpeta a local
			ftpServiceBase.descargaArchivoSinAbrirConexion(origen, rutaTemporal, fuenteDatosVO.getIdFuenteDatos(), fuenteDatosVO, c);

		} catch (IOException e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}finally {

			if (c!= null)
				ftpServiceBase.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}

		//generar el archivo zip a partir del subdirectorio del PAD
		File dir = new File(  rutaTemporal + bitacoraOperacionesVO.getIdOrdenCrims());
		LOGGER.info("dir: " + dir);
		String nombreArchivo =  rutaTemporal + bitacoraOperacionesVO.getIdOrdenCrims() + ".zip";
		List<String> filesListInDir = new ArrayList<String>();

		try {
			File[] files = dir.listFiles();
			for(File file : files){
				if(file.isFile()) 
					filesListInDir.add(file.getAbsolutePath());
			}
			FileOutputStream fos = new FileOutputStream(nombreArchivo);
			ZipOutputStream zos = new ZipOutputStream(fos);
			for(String filePath : filesListInDir){
				LOGGER.info("se zipea archivo:" + filePath );
				ZipEntry ze = new ZipEntry(filePath.substring(dir.getAbsolutePath().length()+1, filePath.length()));
				zos.putNextEntry(ze);
				FileInputStream fis = new FileInputStream(filePath);
				byte[] buffer = new byte[1024];
				int len;
				while ((len = fis.read(buffer)) > 0) {
					zos.write(buffer, 0, len);
				}
				zos.closeEntry();
				fis.close();
			}
			zos.close();
			fos.close();

			//insertar en bitacora
			BitacoraOperaciones bitacoraOperaciones =  new BitacoraOperaciones();
			
			bitacoraOperaciones.setIdOrdenCrims(bitacoraOperacionesVO.getIdOrdenCrims());
			bitacoraOperaciones.setIdEstatus(bitacoraOperacionesVO.getIdEstatus());
			bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.DECARGA_ARCHIVO_ZIP);
			bitacoraOperaciones.setFechaEvento(new Date());
			bitacoraOperaciones.setUsuario(username);

			bitacoraOperacionesJPA.save(bitacoraOperaciones);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return rutaTemporal; 
	}


	@Override
	public String descargarArchivo(Long idOrdenCrims, String nombreArchivo, String username) {
		LOGGER.info("idOrdenCrims: " +  idOrdenCrims );
		//obtiene lista de archivos para idportafolioMovimientos
		String rutaTemporal = System.getProperty("java.io.tmpdir") ;
		String origen  = "/bitacoraMandatarios/"+idOrdenCrims + "/" +nombreArchivo ;
		
		if(rutaTemporal != null && !rutaTemporal.substring(rutaTemporal.length()-1).equalsIgnoreCase(File.separator)) {
			rutaTemporal += File.separator; 
        }
		
		LOGGER.info( "origen:  " + origen + " destino:   " + rutaTemporal );
		SFTPClient c = null;
		FuenteDatosVO fuenteDatosVO = null;
		SSHClient ssh = new SSHClient();  

		try {
			fuenteDatosVO = fuenteDatosService.obtenerFuenteDatosxProveedor("PAD");
			//abre conexion a PAD
			c = ftpServiceBase.conectarSSHClient(ssh, fuenteDatosVO);
			//descarga carpeta a local
			ftpServiceBase.descargaArchivoSinAbrirConexion(origen, rutaTemporal, fuenteDatosVO.getIdFuenteDatos(), fuenteDatosVO, c);

			//inserta bitacora
			BitacoraOperacionesVO bitacoraOperacionesVO = this.obtenerOperacion(idOrdenCrims);
			BitacoraOperaciones bitacoraOperaciones =  new BitacoraOperaciones();
			
			bitacoraOperaciones.setIdOrdenCrims(idOrdenCrims);
			bitacoraOperaciones.setIdEstatus(bitacoraOperacionesVO.getIdEstatus());
			bitacoraOperaciones.setIdEvento(ConstantesMejorEjecucion.DESCARGA_ARCHIVO);
			bitacoraOperaciones.setFechaEvento(new Date());
			bitacoraOperaciones.setUsuario(username);

			bitacoraOperacionesJPA.save(bitacoraOperaciones);
			
		} catch (IOException e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}finally {

			if (c!= null)
				ftpServiceBase.desconectarSSHClient(ssh, c, fuenteDatosVO);
		}
		return rutaTemporal;
	}


	@Override
	public boolean eliminaArchivoLocal( String nombreArchivo) {
		boolean resultado = false;
		String localFilePath =  System.getProperty("java.io.tmpdir")+ nombreArchivo ;
		LOGGER.info("Local: "+localFilePath);

		File archivoLocal = new File(localFilePath);

		if (archivoLocal.exists()) {
			try{
				LOGGER.info("existe directorio o archivo");
				archivoLocal.delete();
				resultado = true;
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el archivo - "+ localFilePath);
				LOGGER.error(e.toString());
				e.getStackTrace();
			}        
		}else {
			LOGGER.error("no se encontro el archivo en la ruta local - "+ localFilePath);
		}
		return resultado;
	}


	@Override
	public void insertaBitacoraMejorEjecucion(BitacoraOperacionesVO bitacoraOperacionesVO) {
		try {
			if (bitacoraOperacionesVO != null) {
				BitacoraOperaciones  bitacoraOperaciones = new BitacoraOperaciones();
				BeanUtils.copyProperties(bitacoraOperacionesVO,bitacoraOperaciones);
				bitacoraOperacionesJPA.save(bitacoraOperaciones);
				LOGGER.info("se  inserto en bitacora: " + bitacoraOperacionesVO.getIdOrdenCrims());
				bitacoraActividadesService.insertaBitacoraActividadDespues(10, "bitacora_mejor_ejecucion", "INSERT-Solicitud de prorroga");
			}
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}
	}


	@Override
	public boolean enviaNotificacionesEnTiempo(Date fecha)throws Exception {
		boolean resultado  = false;
		LOGGER.info("notificacones en tiempo con fecha " +  fecha);

		try {
			List<BitacoraOperaciones> listaBitacoraOperaciones  = bitacoraOperacionesDAO.obtenNotificacionesEnTiempo(fecha);
			if (listaBitacoraOperaciones != null && listaBitacoraOperaciones.size()>0) {
				for (BitacoraOperaciones bitacoraOperaciones : listaBitacoraOperaciones) {
					LOGGER.info("" + bitacoraOperaciones);
					bitacoraOperacionesJPA.save(bitacoraOperaciones);
					LOGGER.info("notificaciones en tiempo para la  fecha:  " +  fecha + " se mandaron  " + listaBitacoraOperaciones.size() +" Notificaciones en tiempo");
				
					// envia correo
					Map<String, String> mapaParametros = new HashMap<String , String>();

					 mapaParametros.put("descripcion",bitacoraOperaciones.getDescripcionEvento());
					 mapaParametros.put("IdOrdenCrims", bitacoraOperaciones.getIdOrdenCrims().toString());
					 mapaParametros.put("horas", bitacoraOperaciones.getTiempo());
					emailService.sendEmailByEventoCorreo(29, mapaParametros, bitacoraOperaciones.getCorreo(), null);
					
				}
			}else {
				LOGGER.info(" no existen notificaicones en tiempo que enviar"); 
			}
			resultado = true;		
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		return resultado;
	}


	@Override
	public boolean enviaNotificacionesEnProrroga(Date fecha)throws Exception {
		boolean resultado  = false;
		LOGGER.info("notificacones en tiempo con fecha " +  fecha);

		try {
			List<BitacoraOperaciones> listaBitacoraOperaciones  = bitacoraOperacionesDAO.obtenNotificacionesEnProrroga(fecha);
			if (listaBitacoraOperaciones != null && listaBitacoraOperaciones.size()>0) {
				for (BitacoraOperaciones bitacoraOperaciones : listaBitacoraOperaciones) {
					LOGGER.info("" + bitacoraOperaciones);
					bitacoraOperacionesJPA.save(bitacoraOperaciones);
					//envio de correo
					Map<String, String> mapaParametros = new HashMap<String , String>();

					 mapaParametros.put("descripcion",bitacoraOperaciones.getDescripcionEvento());
					 mapaParametros.put("IdOrdenCrims", bitacoraOperaciones.getIdOrdenCrims().toString());
					 mapaParametros.put("horas", bitacoraOperaciones.getTiempo());
					emailService.sendEmailByEventoCorreo(29, mapaParametros, bitacoraOperaciones.getCorreo(), null);

					LOGGER.info("notificaciones en prorroga para la  fecha:  " +  fecha + " se mandaron  " + listaBitacoraOperaciones.size() +" Notificaciones en prorroga");
				}
			}else {
				LOGGER.info(" no existen notificaicones en prorroga que enviar"); 
			}
			resultado = true;

		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		return resultado;
	}


	@Override
	public boolean cierreOperacionEnTiempo(Date fecha)throws Exception{
		boolean resultado  = false;
		LOGGER.info("cierre en tiempo con fecha " +  fecha);

		try {
			List<BitacoraOperaciones> listaBitacoraOperaciones  = bitacoraOperacionesDAO.obtenOperacionParaCierreEnTiempo(fecha);
			if (listaBitacoraOperaciones != null && listaBitacoraOperaciones.size()>0) {
				for (BitacoraOperaciones bitacoraOperaciones : listaBitacoraOperaciones) {
					LOGGER.info("" + bitacoraOperaciones);
					bitacoraOperacionesJPA.save(bitacoraOperaciones);
				}
				LOGGER.info("cerradas con exito para la fecha  " +  fecha + " se cerraron " + listaBitacoraOperaciones.size() +" operaciones");
			}else {
				LOGGER.info(" no existen operaciones en tiempo que cerrar"); 
			}

			resultado = true;

		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		return resultado;
	}


	@Override
	public boolean cierreOperacionEnProrroga(Date fecha)throws Exception {
		boolean resultado  = false;
		LOGGER.info("cierre en prorroga con fecha " +  fecha);

		try {
			List<BitacoraOperaciones> listaBitacoraOperaciones  = bitacoraOperacionesDAO.obtenOperacionParaCierreEnProrroga(fecha);
			if (listaBitacoraOperaciones != null && listaBitacoraOperaciones.size()>0) {
				for (BitacoraOperaciones bitacoraOperaciones : listaBitacoraOperaciones) {
					LOGGER.info("" + bitacoraOperaciones);
					bitacoraOperacionesJPA.save(bitacoraOperaciones);
				}
				LOGGER.info("cerradas con exito para la fecha  " +  fecha + " se cerraron " + listaBitacoraOperaciones.size() +" operaciones");
			}else {
				LOGGER.info(" no existen operaciones en prorroga que cerrar"); 
			}

			resultado = true;

		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		return resultado;
	}
	

	@Override
	public boolean validarSolicitudProrroga(Long idOrdenCrims) {
		return bitacoraOperacionesDAO.validarSolicitudProrroga(idOrdenCrims);
	}
	
	

}
