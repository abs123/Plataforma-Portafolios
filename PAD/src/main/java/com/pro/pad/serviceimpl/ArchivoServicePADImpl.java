/**
 * 
 */
package com.pro.pad.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.base.constantes.Constantes;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoPADVO;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.dao.ArchivoPADDAO;
import com.pro.pad.dao.BitacoraPADDAO;
import com.pro.pad.entity.ArchivoPAD;
import com.pro.pad.service.ArchivoServicePAD;
import com.pro.pad.service.FtpServicePAD;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.SecurityUserVO;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;
import net.schmizz.sshj.transport.verification.PromiscuousVerifier;

@Service

public class ArchivoServicePADImpl implements ArchivoServicePAD {

	@Autowired
	private ArchivoPADDAO archivoPADDAO;

	@Autowired
	private SecurityUserService securityUserService;

	@Autowired
	private FuenteDatosService fuenteDatosService;

	@Autowired
	private FtpServicePAD ftpServicePAD;

	@Autowired
	private BitacoraPADDAO bitacoraPADDAO;

	@Autowired
	LoadProperties loadProperties;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;


	public static final String AAAAMMDD = "AAAAMMDD";
	public static SimpleDateFormat sdfCambio = new SimpleDateFormat("yyyyMMdd");
	public static SimpleDateFormat sdfCambioyyyy = new SimpleDateFormat("YYYY");
	public static SimpleDateFormat sdfCambioMMMM = new SimpleDateFormat("MMMM", new Locale("es", "MX"));
	public static SimpleDateFormat sdfCambioddMMyyyy = new SimpleDateFormat("ddMMyyyy");
	public static SimpleDateFormat sdfCambioyyyyMMdd = new SimpleDateFormat("yyyyMMdd");
	public static SimpleDateFormat sdfCambioddMMyy = new SimpleDateFormat("ddMMyy");
	public static SimpleDateFormat sdfCambioMMMMyyyy = new SimpleDateFormat("MMMMyyyy", new Locale("es", "MX"));

	private static final Logger logger = (Logger) LoggerFactory.getLogger(ArchivoServicePADImpl.class);

	public void guardar(ArchivoPADVO archivoVO) {
		String resultado = null;
		boolean validoParaGuardar = false;

		if (archivoVO != null) {
			ArchivoPAD archivo = new ArchivoPAD();
			BeanUtils.copyProperties(archivoVO, archivo);
			// logger.info("id_objeto recibido" + archivo.getIdArchivo());

			// NUEVO ARCHIVO
			if (archivo.getIdArchivo() == null) {
				bitacoraActividadesService.insertaBitacoraActividadDespues(10, "archivo", "INSERT");
				logger.info("ID EN CERO");
				List<ArchivoPAD> listaArchivoPAD = archivoPADDAO.obtenerArchivosPAD();

				if (listaArchivoPAD != null) {

					for (ArchivoPAD registro : listaArchivoPAD) {
						if ((archivo.getNombreArchivoOrigen().equalsIgnoreCase(registro.getNombreArchivoOrigen())
								|| archivo.getAcronimo().equalsIgnoreCase(registro.getAcronimo()))
								&& registro.getActivo() == ConstantesPAD.EstatusInactivo) {
							logger.info("ACRONIMO O NOMBRE ENCONTRADO ESTATUS 0");
							// el mismo nombre y acronimo esta inactivo
							archivo.setIdArchivo(registro.getIdArchivo());
							validoParaGuardar = true;
							break;
						} else if (archivo.getNombreArchivoOrigen().equalsIgnoreCase(registro.getNombreArchivoOrigen())
								&& registro.getActivo() == ConstantesPAD.EstatusActivo) {
							// el mismo nombre y registro activo
							resultado = ConstantesPAD.ARCHIVO_NOMBRE_ARCHIVO_DUPLICADO;
							validoParaGuardar = true;
							break;
						} else if (archivo.getAcronimo().equalsIgnoreCase(registro.getAcronimo())
								&& registro.getActivo() == ConstantesPAD.EstatusActivo) {
							// el mismo acronimo y registro esta activo
							resultado = ConstantesPAD.ARCHIVO_ACRONIMO_DUPLICADO;
							validoParaGuardar = true;
							break	;
						}

					}
					validoParaGuardar = true;
				} else {
					validoParaGuardar = true;

				}

				if (validoParaGuardar) {
					logger.info("datos a guardar: " + archivo);
					archivoPADDAO.guardar(archivo);
					// logger.info(archivo.getIdArchivo().toString());
					archivoVO.setIdArchivo(archivo.getIdArchivo());
					SecurityUserVO securityUsersVO = securityUserService
							.buscarByIdUsuarioSistema(archivo.getIdUsuarioModificacion());
					archivoVO.setUsuarioModificacion(securityUsersVO.getUsername());
				} else {
					archivoVO.setErrorDescripcion(resultado);
				}

			}

			// EDITAR UN ARCHIVO
			if (archivo.getIdArchivo() != null) {
				bitacoraActividadesService.insertaBitacoraActividadDespues(11, "archivo", "UPDATE");

				// validar duplicdad
				List<ArchivoPAD> listaArchivoPAD = archivoPADDAO.obtenerArchivosPAD();

				if (listaArchivoPAD != null) {

					for (ArchivoPAD registro : listaArchivoPAD) {
						if ((archivo.getNombreArchivoOrigen().equalsIgnoreCase(registro.getNombreArchivoOrigen())
								|| archivo.getAcronimo().equalsIgnoreCase(registro.getAcronimo()))
								&& registro.getActivo() == ConstantesPAD.EstatusInactivo) {
							logger.info("ACRONIMO O NOMBRE ENCONTRADO ESTATUS 0");
							// el mismo nombre y acronimo esta inactivo
							archivo.setIdArchivo(registro.getIdArchivo());
							validoParaGuardar = true;
							break;
						} else if (archivo.getNombreArchivoOrigen().equalsIgnoreCase(registro.getNombreArchivoOrigen())
								&& registro.getActivo() == ConstantesPAD.EstatusActivo) {
							// el mismo nombre y registro activo
							resultado = ConstantesPAD.ARCHIVO_NOMBRE_ARCHIVO_DUPLICADO;
							validoParaGuardar = true;
							break;
						} else if (archivo.getAcronimo().equalsIgnoreCase(registro.getAcronimo())
								&& registro.getActivo() == ConstantesPAD.EstatusActivo) {
							// el mismo acronimo y registro esta activo
							resultado = ConstantesPAD.ARCHIVO_ACRONIMO_DUPLICADO;
							validoParaGuardar = true;
							break;
						}

					}
					validoParaGuardar = true;
				} else {
					validoParaGuardar = true;

				}

				if (validoParaGuardar) {
					logger.info("datos a guardar: " + archivo);
					archivoPADDAO.guardar(archivo);
					// logger.info(archivo.getIdArchivo().toString());
					archivoVO.setIdArchivo(archivo.getIdArchivo());
					SecurityUserVO securityUsersVO = securityUserService
							.buscarByIdUsuarioSistema(archivo.getIdUsuarioModificacion());
					archivoVO.setUsuarioModificacion(securityUsersVO.getUsername());
				} else {
					archivoVO.setErrorDescripcion(resultado);
				}
			}
		}
	}

	/**
	 * Baja logica de archivos PAD
	 */
	public void bajaLogicaArchivo(BigInteger idArchivo) {
		logger.info("Entro baja archivo: " + idArchivo  );
		List<ArchivoPADVO> archivos = new ArrayList<ArchivoPADVO>();
		if (idArchivo != null ) {
			archivoPADDAO.eliminarXId(ConstantesPAD.EstatusInactivo, idArchivo);
		}
	}



	public List<ArchivoPADVO> obtenerArchivoVOActivos() {
		logger.info("Entro");
		List<ArchivoPADVO> listaArchivoPADVO = null;
		try {
			List<ArchivoPAD> listaArchivoPAD = archivoPADDAO.obtenerArchivosPAD();
			logger.info("numero de registros a procesar " + (listaArchivoPAD != null ? listaArchivoPAD.size() : 0));

			if (listaArchivoPAD != null) {
				listaArchivoPADVO = new ArrayList<ArchivoPADVO>();
				for (ArchivoPAD archivoPAD : listaArchivoPAD) {
					logger.debug("entro : " + archivoPAD.toString());
					ArchivoPADVO archivoVO = new ArchivoPADVO();
					BeanUtils.copyProperties(archivoPAD, archivoVO);
					listaArchivoPADVO.add(archivoVO);
				}
			}
		} catch (Exception e) {
			logger.error(e.toString());
			e.getStackTrace();
		}

		return listaArchivoPADVO;
	}

	public List<ArchivoPADVO> obtenerArchivoVOActivosScheduller(Date fechaCarga) {
		
		
		
		logger.info("Entro Scheduller");
		List<ArchivoPADVO> listaArchivoPADVO = null;

		logger.info("fechaSistema" + fechaCarga);

		try {
			List<ArchivoPAD> listaArchivoPAD = archivoPADDAO.obtenerArchivosPADScheduller(ConstantesPAD.EstatusActivo,fechaCarga);
			logger.info("numero de registros a procesar " + (listaArchivoPAD != null ? listaArchivoPAD.size() : 0));

			if (listaArchivoPAD != null) {
				listaArchivoPADVO = new ArrayList<ArchivoPADVO>();
				for (ArchivoPAD archivoPAD : listaArchivoPAD) {
					logger.debug("entro : " + archivoPAD.toString());
					ArchivoPADVO archivoVO = new ArchivoPADVO();
					BeanUtils.copyProperties(archivoPAD, archivoVO);
					this.completaArchivoVO(archivoVO, fechaCarga);
					listaArchivoPADVO.add(archivoVO);
					logger.debug("entro lista: ");
				}
			} else {
				logger.info(" no se encontraron registros a procesar en este dia y horario ");
			}
		} catch (Exception e) {
			logger.error(e.toString());
			e.getStackTrace();
		}

		return listaArchivoPADVO;
	}

	/***
	 * METODO PARA DETONAR CRON
	 */
	public List<String> reprocesaAcronimoDesdeFecha(List<ArchivoPADVO> listArchivoPADVO, Date fecha,Integer idUsuario ) {
		List<String> listaResultados = new ArrayList<>(); 
		String resultado = ""; 
		FuenteDatosVO fuenteDatosOrigenPrevio = null;
		FuenteDatosVO fuenteDatosDestinoPrevio = null; 
		
		SFTPClient cOrigen = null; 
		SFTPClient cDestino = null; 
		SSHClient sshOrigen =  new SSHClient();
		SSHClient sshDestino = new SSHClient(); 
		
		
		
		try {
			for(ArchivoPADVO archivoPADVO: listArchivoPADVO) {
				logger.info("archivoVO: " +  archivoPADVO); 
				logger.info("----------origen previo: " + (fuenteDatosOrigenPrevio!= null ? fuenteDatosOrigenPrevio.getProveedor() :"Null") + " ,destino previo: " + (fuenteDatosDestinoPrevio!= null? fuenteDatosDestinoPrevio.getProveedor() : "null") + " ,origenActual : " + archivoPADVO.getFuenteDatosOrigen().getProveedor() + "  ,destinoActual: " +  archivoPADVO.getFuenteDatosDestino().getProveedor() );

				if((fuenteDatosOrigenPrevio== null && archivoPADVO.getFuenteDatosOrigen()!= null ) ||(fuenteDatosOrigenPrevio!= null && archivoPADVO.getFuenteDatosOrigen()!= null  && fuenteDatosOrigenPrevio.getIdFuenteDatos() != archivoPADVO.getFuenteDatosOrigen().getIdFuenteDatos())) {
					if (cOrigen!= null ) {
						logger.info(" cierra conexion origen anterior" ); 
						ftpServicePAD.desconectarSSHClient(sshOrigen, cOrigen, fuenteDatosOrigenPrevio);
					}
					logger.info("Se cambia fuente de datos origen de: " + fuenteDatosOrigenPrevio+ " ,a: " + archivoPADVO.getFuenteDatosOrigen() );
					fuenteDatosOrigenPrevio = archivoPADVO.getFuenteDatosOrigen();
					 
					if (fuenteDatosOrigenPrevio!= null ) {

						try {
							logger.info(" abre conexion origen actualizada" ); 
							cOrigen = null; 
							//sshOrigen =  new SSHClient();
							cOrigen = ftpServicePAD.conectarSSHClient(sshOrigen,fuenteDatosOrigenPrevio);
						} catch (Exception e) {
							logger.error("Error al abrir conexion Origen " + fuenteDatosOrigenPrevio.getProveedor() + "  error: " + e.getMessage());
							e.printStackTrace();
							cOrigen =  null;

						}
					}
					
				}
				
				if((fuenteDatosDestinoPrevio== null && archivoPADVO.getFuenteDatosDestino()!= null)|| ((fuenteDatosDestinoPrevio== null && archivoPADVO.getFuenteDatosDestino()!= null)|| (fuenteDatosDestinoPrevio!= null && archivoPADVO.getFuenteDatosDestino()!= null  && fuenteDatosDestinoPrevio.getIdFuenteDatos() != archivoPADVO.getFuenteDatosDestino().getIdFuenteDatos()))) {
					if (cDestino!= null ) {
						logger.info(" cierra conexion destino anterior" ); 
						ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestinoPrevio);
					}
					
					logger.info("Se cambia fuente de datos destino de: " + fuenteDatosDestinoPrevio+ " ,a: " + archivoPADVO.getFuenteDatosDestino() );
					fuenteDatosDestinoPrevio =archivoPADVO.getFuenteDatosDestino();
					
					if ( fuenteDatosDestinoPrevio!= null ) {
						try {
							logger.info(" abre conexion destino actualizada" ); 
							cDestino = null; 
							//sshDestino = new SSHClient(); 
							cDestino = ftpServicePAD.conectarSSHClient(sshDestino,fuenteDatosDestinoPrevio);
						} catch (Exception e) {
							logger.error("Error al abrir conexion destino " + fuenteDatosDestinoPrevio.getProveedor() + "  error: "   + e.getMessage());
							e.printStackTrace();
							cDestino = null; 
						}
					}
				}
				try {
					//cambia de archivoPAD a archivoVO

					archivoPADVO.setReproceso(true);
					archivoPADVO.setIdUsuarioModificacion(idUsuario);
					this.ejecutaReproceso(archivoPADVO, fecha, cOrigen, cDestino, sshOrigen, sshDestino);
					if(archivoPADVO.getErrorDescripcion()== null) {
						resultado = "--------->>>>>>> Se trabajo el acronimo: " + archivoPADVO.getAcronimo() ;
					}else {
						logger.warn("error en reproceso: " + archivoPADVO.getErrorDescripcion());
						resultado = "--------->>>>>>> Se trabajo el acronimo: " + archivoPADVO.getAcronimo() + " , error en reproceso: " + archivoPADVO.getErrorDescripcion() ;
					}
				} catch (Exception e) {
					logger.error(e.toString());
					e.getStackTrace();
					resultado = "--------->>>>>>> Error al copiar el archivo con el acronimo: " + archivoPADVO.getAcronimo() ;
				}

				listaResultados.add(resultado);
				//termina for
			}
		}catch(Exception e) {
			logger.error("Error : " + e.getMessage());
			e.printStackTrace();
		}finally {
			if (cOrigen!= null ) {
				ftpServicePAD.desconectarSSHClient(sshOrigen, cOrigen, fuenteDatosOrigenPrevio);
			}
			if (cDestino!= null ) {
				ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestinoPrevio);
			}
		}

		logger.info("" + listaResultados);
		return listaResultados; 
	}

	/***
	 * METODO PARA DETONAR CRON
	 */
	public void ejecutarProcesos() {
		int errores = 0;
		int correctos = 0;
		int registros = 0;
		Date fechaCarga = papParametrosSistemaService.getFechaSistema();
		List<ArchivoPADVO> listaArchivos = this.obtenerArchivoVOActivosScheduller(fechaCarga);
		if (listaArchivos!= null ) {
			for (ArchivoPADVO archivoVO : listaArchivos) {
				try {
					registros++;
					logger.info("-------- numero de proceso: " + registros + " de " + listaArchivos.size());
					this.ejecutaProceso(archivoVO,fechaCarga);
					correctos++;
				} catch (Exception e) {
					logger.error(e.toString());
					e.getStackTrace();
					errores++;
				}
			}
			logger.info("--------->>>>>>> Se trabajon " + listaArchivos.size() + ", procesos exitosos: " + correctos + " procesos erroneos: " + errores);
		}else {
			logger.info("--------->>>>>>> No existen archivos a procesar en horario y fecha ");
		}
	}

	/**
	 * 
	 * @param archivoVO
	 * @throws Exception
	 */
	@Transactional
	private void ejecutaProceso(ArchivoPADVO archivoVO,Date fechaProceso) throws Exception {
		boolean existeOrigen = false;
		boolean existeDestino = false; 
		Integer tamanio;

		Date fechaCarga = null;
		if (archivoVO.getDiasDiferencia()!= null && archivoVO.getDiasDiferencia()<0 && !archivoVO.isReproceso()) {
			fechaCarga =papParametrosSistemaService.getFechaSistemaxDiasDiferencia( archivoVO.getDiasDiferencia());
		}else {
			fechaCarga =fechaProceso;
		}
		logger.info("fecha con que se procesara--->  " + fechaProceso.toString() + " fechaProceso--> " + fechaCarga.toString());
		archivoVO.setNombreArchivoOrigen(this.actualizaNombreConFecha(archivoVO.getNombreArchivoOrigen(), fechaCarga, archivoVO.getExtension()));
		archivoVO.setNombreArchivoDestino(this.actualizaNombreConFecha(archivoVO.getNombreArchivoDestino(), fechaCarga,archivoVO.getExtension()));
		archivoVO.setRutaOrigen(this.actualizaNombreConFecha(archivoVO.getRutaOrigen(), fechaCarga, null));
		archivoVO.setRutaDestino(this.actualizaNombreConFecha(archivoVO.getRutaDestino(), fechaCarga, null));
		archivoVO.setFechaModificacion(fechaCarga);
		logger.info("Archivo " + archivoVO.toString());

		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		String fecha = formatter.format(fechaCarga);

		archivoVO.setRutaLocal(loadProperties.getProperty("schedulerpad", "home.local.pad") + fecha);
		String rutaLocal = archivoVO.getRutaLocal() + File.separator;
		logger.info("Ruta local: " + rutaLocal);

		// valida que la ruta local exista

		File dirLocal = new File(rutaLocal);
		if (dirLocal.exists()) {
			logger.info("Ruta local existe ");
		} else {
			try {
				dirLocal.mkdir();
			} catch (SecurityException se) {
				logger.info("Error : mkdir", se);
			}
			logger.info("Ruta local Creada ");
		}

		// Validar que los archivos existan en el origen
		logger.info("validar archivo en origen:" + archivoVO.getRutaOrigen() + archivoVO.getNombreArchivoOrigen());


		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatos(archivoVO.getIdFuenteDatosOrigen()) ;
		FuenteDatosVO fuenteDatosDestinoVO = fuenteDatosService.obtenerFuenteDatos(archivoVO.getIdFuenteDatosDestino()) ; ;

		SFTPClient cOrigen = null; 
		SFTPClient cDestino = null; 
		SSHClient sshOrigen =  new SSHClient();
		SSHClient sshDestino = new SSHClient(); 

		if (fuenteDatosOrigenVO != null ) {

			try {
				cOrigen = ftpServicePAD.conectarSSHClient(sshOrigen,fuenteDatosOrigenVO);
			} catch (Exception e) {
				logger.error("Error al abrir conexion Origen" + e.getMessage());
				e.printStackTrace();

			}
		}

		if (fuenteDatosDestinoVO != null ) {

			try {
				cDestino = ftpServicePAD.conectarSSHClient(sshDestino,fuenteDatosDestinoVO);
			} catch (Exception e) {
				logger.error("Error al abrir conexion destino" + e.getMessage());
				e.printStackTrace();

			}
		}


		if (fuenteDatosOrigenVO.getHost().equalsIgnoreCase("LOCAL")) {
			existeOrigen = this.existeArchivoLocal(archivoVO.getRutaOrigen(), archivoVO.getNombreArchivoOrigen());
		}else {
			existeOrigen = ftpServicePAD.existeArchivoSinAbrirConexion(archivoVO.getRutaOrigen(), archivoVO.getNombreArchivoOrigen(),
					archivoVO.getIdFuenteDatosOrigen(),fuenteDatosOrigenVO,cOrigen);
		}



		existeDestino = ftpServicePAD.existeArchivoSinAbrirConexion(archivoVO.getRutaDestino(),
				archivoVO.getNombreArchivoDestino(), archivoVO.getIdFuenteDatosDestino(),fuenteDatosDestinoVO,cDestino);
		logger.info(" existe en origen "+  existeOrigen + " existe en destino "+ existeDestino  );
		if (existeOrigen && !existeDestino) {
			// Si existe el archivo en origen descarga a local
			try {


				ftpServicePAD.descargaArchivoSinAbrirConexion(archivoVO.getRutaOrigen() + archivoVO.getNombreArchivoOrigen(), rutaLocal,
						archivoVO.getIdFuenteDatosOrigen(),fuenteDatosOrigenVO,cOrigen);

				this.cambioNombreLocal(rutaLocal, archivoVO.getNombreArchivoOrigen(), archivoVO.getNombreArchivoDestino());

				// Obtener tama�o del archivo
				tamanio = this.tamanioArchivo(archivoVO);
				archivoVO.setTamanio(tamanio);
				logger.info("Se cargara al destino el idArchivo " + archivoVO.getIdArchivo() + ", tamanio archivo: " + archivoVO.getTamanio()
				+ " bytes");

				// Copiar del origen al destino
				if(ftpServicePAD.subeArchivoDesdeOrigenSinAbrirConexion(rutaLocal + archivoVO.getNombreArchivoDestino(), archivoVO.getRutaDestino(),
						archivoVO.getIdFuenteDatosDestino(),fuenteDatosDestinoVO,cDestino)) 

					// Metodo para guadar el estatus de la carga en Bitacora
					bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_EXITO,
							archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), archivoVO.getTamanio(),
							new Date());


				else 
					bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_ERROR,
							archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), null,
							new Date());

				// Eliminar archivo de ruta local
				this.eliminar(archivoVO);
				logger.info("termino el subproceso " + archivoVO.getNombreArchivoOrigen());
			}catch(BusinessException e) {
				logger.info("el archivo no se descargo no se encontro en origen " + archivoVO.getIdArchivo());

				bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_ERROR,
						archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), null,
						new Date());
				logger.error(e.getMessage());
				throw new Exception(e.getMessage()); 
			}	
		} else if (!existeOrigen) {
			logger.info("el archivo no se encontro en origen " + archivoVO.getIdArchivo());
		} else if (existeDestino) {
			logger.info("el archivo ya se encuentra en el directorio destino No se copia: " + archivoVO.getIdArchivo());
		}

		if (cOrigen!= null ) {
			ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestinoVO);
		}

		if (cDestino!= null ) {
			ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestinoVO);
		}



	}


	/**
	 * 
	 * @param archivoVO
	 * @throws Exception
	 */
	
	@Transactional
	private void ejecutaReproceso(ArchivoPADVO archivoVO,Date fechaProceso,SFTPClient cOrigen, SFTPClient cDestino , SSHClient sshOrigen , SSHClient sshDestino ) throws Exception {
		boolean existeOrigen = false;
		boolean existeDestino = false; 
		Integer tamanio;
		try {

			Date fechaCarga = null;
			if (archivoVO.getDiasDiferencia()!= null && archivoVO.getDiasDiferencia()<0 && !archivoVO.isReproceso()) {
				fechaCarga =papParametrosSistemaService.getFechaSistemaxDiasDiferencia( archivoVO.getDiasDiferencia());
			}else {
				fechaCarga =fechaProceso;
			}
			logger.info("fecha con que se procesara--->  " + fechaProceso.toString() + " fechaProceso--> " + fechaCarga.toString());

			archivoVO.setNombreArchivoOrigen(this.actualizaNombreConFecha(archivoVO.getNombreArchivoOrigen(), fechaCarga, archivoVO.getExtension()));
			archivoVO.setNombreArchivoDestino(this.actualizaNombreConFecha(archivoVO.getNombreArchivoDestino(), fechaCarga,archivoVO.getExtension()));
			archivoVO.setRutaOrigen(this.actualizaNombreConFecha(archivoVO.getRutaOrigen(), fechaCarga, null));
			archivoVO.setRutaDestino(this.actualizaNombreConFecha(archivoVO.getRutaDestino(), fechaCarga, null));
			archivoVO.setFechaModificacion(fechaCarga);
			logger.info("Archivo " + archivoVO.toString());

			SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
			String fecha = formatter.format(fechaCarga);

			archivoVO.setRutaLocal(loadProperties.getProperty("schedulerpad", "home.local.pad") + fecha);
			String rutaLocal = archivoVO.getRutaLocal() + File.separator;
			logger.info("Ruta local: " + rutaLocal);

			// valida que la ruta local exista

			File dirLocal = new File(rutaLocal);
			if (dirLocal.exists()) {
				logger.info("Ruta local existe ");
			} else {
				try {
					dirLocal.mkdir();
				} catch (SecurityException se) {
					logger.info("Error : mkdir", se);
				}
				logger.info("Ruta local Creada ");
			}

			// Validar que los archivos existan en el origen
			logger.info("validar archivo en origen:" + archivoVO.getRutaOrigen() + archivoVO.getNombreArchivoOrigen());

			existeOrigen = ftpServicePAD.existeArchivoSinAbrirConexion(archivoVO.getRutaOrigen(), archivoVO.getNombreArchivoOrigen(),
						archivoVO.getIdFuenteDatosOrigen(),archivoVO.getFuenteDatosOrigen(),cOrigen);

			existeDestino = ftpServicePAD.existeArchivoSinAbrirConexion(archivoVO.getRutaDestino(),
					archivoVO.getNombreArchivoDestino(), archivoVO.getIdFuenteDatosDestino(),archivoVO.getFuenteDatosDestino(),cDestino);
			logger.info("validar archivo en origen ---->:" + archivoVO.getRutaOrigen() + archivoVO.getNombreArchivoOrigen() + " existe en origen "+  existeOrigen + ", existe en destino: "+ existeDestino  );
			if (existeOrigen && !existeDestino) {
				// Si existe el archivo en origen descarga a local
				try {
					ftpServicePAD.descargaArchivoSinAbrirConexion(archivoVO.getRutaOrigen() + archivoVO.getNombreArchivoOrigen(), rutaLocal,
							archivoVO.getIdFuenteDatosOrigen(),archivoVO.getFuenteDatosOrigen(),cOrigen);

					this.cambioNombreLocal(rutaLocal, archivoVO.getNombreArchivoOrigen(), archivoVO.getNombreArchivoDestino());

					// Obtener tamanio del archivo
					tamanio = this.tamanioArchivo(archivoVO);
					archivoVO.setTamanio(tamanio);
					logger.info("Se cargara al destino el idArchivo " + archivoVO.getIdArchivo() + ", tamanio archivo: " + archivoVO.getTamanio()
					+ " bytes");

					// Copiar del origen al destino
					if(ftpServicePAD.subeArchivoDesdeOrigenSinAbrirConexion(rutaLocal + archivoVO.getNombreArchivoDestino(), archivoVO.getRutaDestino(),
							archivoVO.getIdFuenteDatosDestino(),archivoVO.getFuenteDatosDestino(),cDestino)) 

						// Metodo para guadar el estatus de la carga en Bitacora
						bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_EXITO,
								archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), archivoVO.getTamanio(),
								new Date());


					else 
						bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_ERROR,
								archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), null,
								new Date());

					// Eliminar archivo de ruta local
					this.eliminar(archivoVO);
					logger.info("termino el subproceso " + archivoVO.getNombreArchivoOrigen());
				}catch(BusinessException e) {
					logger.info("el archivo no se descargo no se encontro en origen " + archivoVO.getIdArchivo());
					archivoVO.setErrorDescripcion("el archivo no se descargo no se encontro en origen " + archivoVO.getIdArchivo());

					bitacoraPADDAO.guardarBitacora(archivoVO.getIdArchivo(), ConstantesPAD.ESTATUS_ERROR,
							archivoVO.getIdUsuarioModificacion(), archivoVO.getFechaModificacion(), null,
							new Date());
					logger.error(e.getMessage());
					throw new Exception(e.getMessage()); 
				}	
			} else if (!existeOrigen) {
				logger.info("el archivo no se encontro en origen " + archivoVO.getIdArchivo());
				archivoVO.setErrorDescripcion("el archivo no se encontro en origen " + archivoVO.getIdArchivo());
			} else if (existeDestino) {
				logger.info("el archivo ya se encuentra en el directorio destino No se copia: " + archivoVO.getIdArchivo());
				archivoVO.setErrorDescripcion("el archivo ya se encuentra en el directorio destino No se copia: " + archivoVO.getIdArchivo());
			}
		}catch(Exception e) {
			archivoVO.setErrorDescripcion("Error al reprocesar archivo " + archivoVO.getAcronimo() + " con fecha : " +  fechaProceso);
		}
	}



	/**
	 * Obtener tama�o de archivo
	 */
	public Integer tamanioArchivo(ArchivoPADVO archivoVO) throws IOException {

		File f = new File(archivoVO.getRutaLocal());
		Path path = Paths.get(archivoVO.getRutaLocal() + File.separator + archivoVO.getNombreArchivoDestino());
		long tamanio = Files.size(path);
		logger.info(">>>>>>>>Archivo: " + f + "Tama�o archivo: " + tamanio + "bytes");
		int tamanioI = (int) tamanio;
		archivoVO.setTamanio(tamanioI);
		return tamanioI;

	}

	private String actualizaNombreConFecha(String CambioNombre, Date fechaArchivo, String extension) {
		String nombreArchivo = "";

		if (CambioNombre != null) {
			nombreArchivo = CambioNombre;

			if (nombreArchivo.contains("@@yyyy@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@yyyy@@", sdfCambioyyyy.format(fechaArchivo));
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}

			}
			if (nombreArchivo.contains("@@MMMM@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@MMMM@@", sdfCambioMMMM.format(fechaArchivo).toUpperCase());
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}

			}

			if (nombreArchivo.contains("@@ddMMyyyy@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@ddMMyyyy@@", sdfCambioddMMyyyy.format(fechaArchivo));
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}

			}
			if (nombreArchivo.contains("@@yyyyMMdd@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@yyyyMMdd@@", sdfCambioyyyyMMdd.format(fechaArchivo));
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}
			}
			if (nombreArchivo.contains("@@MMMMyyyy@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@MMMMyyyy@@",
							sdfCambioMMMMyyyy.format(fechaArchivo).toUpperCase());
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}
			}

			if (nombreArchivo.contains(AAAAMMDD)) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace(AAAAMMDD, sdfCambioyyyyMMdd.format(fechaArchivo));
				} else {
					logger.error("no se tiene strFechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}
			}
			if (nombreArchivo.contains("@@ddMMyy@@")) {
				if (fechaArchivo != null) {
					nombreArchivo = nombreArchivo.replace("@@ddMMyy@@", sdfCambioddMMyy.format(fechaArchivo));
				} else {
					logger.error("no se tiene fechaArchivo para actualizar nombreArchivo" + nombreArchivo);
				}

			}

			if (!nombreArchivo.contains(".") && extension != null) {
				nombreArchivo = nombreArchivo + "." + extension;
			}
		}

		return nombreArchivo;
	}

	private void cambioNombreLocal(String rutaLocal, String nombreOrigen, String nombreDestino) throws IOException {
		logger.info("valida cambio de nombre rutaLocal:" + rutaLocal + " nombreOrigen: " + nombreOrigen + " nombreDestino:" + nombreDestino +  " validacion: " + nombreOrigen.equals(nombreDestino));
		if (rutaLocal != null && nombreOrigen!= null && nombreDestino!= null) 
			if ( !nombreOrigen.equals(nombreDestino)) {
				File file1 = new File(rutaLocal + nombreOrigen);
				File file2 = new File(rutaLocal + nombreDestino);
				if (!file2.exists()) {

					boolean success = file1.renameTo(file2);
					if (success) {
						logger.info("Nombre de archivo editado de: " + nombreOrigen + " a :" + nombreDestino);
					} else
						logger.error("Nombre de archivo no se pudo editar de: " + nombreOrigen + " a :" + nombreDestino);
				}
			}else {
				logger.info("el nombre origen y destino son el mismo.");
			}
	}

	/***
	 * Eliminar de Local
	 * 
	 * @param archivoVO
	 * @return
	 * @throws BusinessException
	 */
	public boolean eliminar(ArchivoPADVO archivoVO) throws BusinessException {
		boolean resultado = false;
		String localFilePath = archivoVO.getRutaLocal() + File.separator + archivoVO.getNombreArchivoDestino();
		logger.info("Local: " + localFilePath);
		File archivoLocal = new File(localFilePath);
		if (archivoLocal.exists()) {
			try {
				logger.info("existe directorio o archivo");
				archivoLocal.delete();
				resultado = true;
			} catch (SecurityException e) {
				logger.error("Error : al borrar el archivo - " + localFilePath);
				logger.error(e.toString());
				e.getStackTrace();
			}
		} else {
			logger.error("no se encontro el archivo en la ruta local - " + localFilePath);
		}
		return resultado;
	}

	public boolean existeArchivoLocal (String rutaLocal, String nombreOrigen) {
		logger.info("valida cambio de nombre ");
		boolean respuesta = false;
		if (rutaLocal != null && nombreOrigen != null ) {
			File file1 = new File(rutaLocal + nombreOrigen);
			if (file1.exists()) {
				respuesta = true; 
			}
		}
		return respuesta;
	}

	private void completaArchivoVO(ArchivoPADVO archivoVO,Date fechaProceso) throws Exception {
		Date fechaCarga = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

		if (archivoVO.getDiasDiferencia()!= null && archivoVO.getDiasDiferencia()<0) {
			fechaCarga =papParametrosSistemaService.getFechaHabilAnterior();
		}else {
			fechaCarga =fechaProceso;
		}
		logger.info("fecha con que se procesara--->  " + fechaProceso.toString() + " fechaProceso--> " + fechaCarga.toString());
		archivoVO.setNombreArchivoOrigen(this.actualizaNombreConFecha(archivoVO.getNombreArchivoOrigen(), fechaCarga, archivoVO.getExtension()));
		archivoVO.setNombreArchivoDestino(this.actualizaNombreConFecha(archivoVO.getNombreArchivoDestino(), fechaCarga,archivoVO.getExtension()));
		archivoVO.setRutaOrigen(this.actualizaNombreConFecha(archivoVO.getRutaOrigen(), fechaCarga, null));
		archivoVO.setRutaDestino(this.actualizaNombreConFecha(archivoVO.getRutaDestino(), fechaCarga, null));
		archivoVO.setFechaModificacion(fechaCarga);
		archivoVO.setRutaLocal(loadProperties.getProperty("schedulerpad", "home.local.pad") + formatter.format(fechaCarga));

		logger.info("Archivo " + archivoVO.toString());

	}

	/***
	 * METODO PARA DETONAR CRON
	 */
	
		public void ejecutarProcesosAgrupados() {
			int errores = 0;
			int correctos = 0;
			int registros = 0;
			Date fechaCarga = papParametrosSistemaService.getFechaSistema();
			List<ArchivoPADVO> listaArchivos = this.obtenerArchivoVOActivosScheduller(fechaCarga);
			List<FuenteDatosVO> listaFuenteDato = fuenteDatosService.obtenerListaFuenteDatos();

			if (listaArchivos!= null && listaFuenteDato!= null ) {
				for (FuenteDatosVO fuenteDatosVO : listaFuenteDato) {
					for (ArchivoPADVO archivoVO : listaArchivos) {
						if(fuenteDatosVO.getIdFuenteDatos()== archivoVO.getIdFuenteDatosOrigen()) {
							archivoVO.setFuenteDatosOrigen(fuenteDatosVO);
						}else if(fuenteDatosVO.getIdFuenteDatos()== archivoVO.getIdFuenteDatosDestino()) {
							archivoVO.setFuenteDatosDestino(fuenteDatosVO);
						}
						try {
							this.completaArchivoVO(archivoVO, fechaCarga);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
				for (FuenteDatosVO fuenteDatosVO : listaFuenteDato) {
					logger.info(" valida existencia de los archivos en el origen por fuente de datos:" + fuenteDatosVO.getProveedor() );
					ftpServicePAD.validarExistenciaPorConexionSFTPOrigen(listaArchivos, fuenteDatosVO);
					logger.info(" valida existencia de los archivos en el destino por fuente de datos:" + fuenteDatosVO.getProveedor() );
					ftpServicePAD.validarExistenciaPorConexionSFTPDestino(listaArchivos, fuenteDatosVO);
				}	
				for (FuenteDatosVO fuenteDatosVO : listaFuenteDato) {
					try {
						logger.info(" descarga los archivos en el destino por fuente de datos:" + fuenteDatosVO.getProveedor() );
						ftpServicePAD.descargaArchivoPorConexionSFTP(listaArchivos, fuenteDatosVO);
					} catch (BusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					try {
						logger.info(" carga al destino los archivos de local por fuente de datos:" + fuenteDatosVO.getProveedor() );
						ftpServicePAD.subeArchivoLocalDestinoPorConexionSFTP(listaArchivos, fuenteDatosVO);
					} catch (BusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}	
				for (FuenteDatosVO fuenteDatosVO : listaFuenteDato) {
					try {
						logger.info(" carga al destino los archivos de local por fuente de datos:" + fuenteDatosVO.getProveedor() );
						ftpServicePAD.subeArchivoLocalDestinoPorConexionSFTP(listaArchivos, fuenteDatosVO);
					} catch (BusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}	
				for (ArchivoPADVO archivoVO : listaArchivos) {
					
					registros++;
					if ((archivoVO.isExisteOrigen() && !archivoVO.isExisteDestino() && archivoVO.isCargadoalDestino()) || (archivoVO.isExisteOrigen() && archivoVO.isExisteDestino()) ) {
						correctos ++;
						logger.info("-------- numero de proceso: " + registros + " de " + listaArchivos.size() + " EXITO!!! --->nombre: " + archivoVO.getNombreArchivoOrigen() +  " cargado a destino:  " + archivoVO.isCargadoalDestino()  );

					}else {
						errores ++;
						logger.warn("-------- numero de proceso: " + registros + " de " + listaArchivos.size() + " ERROR!!!--->existe origen: " + archivoVO.isExisteOrigen() + " existe en Destino: " + archivoVO.isExisteDestino() +  " cargado a destino:  " + archivoVO.isCargadoalDestino()  );

					}
								}
				logger.info(" TERMINA procesamiento de: " + listaArchivos.size() + " ,registros exitosos: " +  correctos +  " erroneos: " + errores ); 
			}
		}
		

		/***
		 * METODO PARA validar el proceso de copiado a PAD
		 */
		public String verificarProcesoCopiadoPADDesdeFecha(Date fechaInicial ) {
			String resultado = ""; 
			int errores = 0;
			int correctos = 0;
			int registros = 0;
			List<Date> listaFechas = papParametrosSistemaService.getListaFechasDesdeFechaHastaFechaSistema(fechaInicial);

			List<ArchivoPAD> listaARchivosActivos = archivoPADDAO.obtenerArchivosPAD();
			SFTPClient cDestino = null; 
			SSHClient sshDestino = new SSHClient();
			String proveedorDestino = ""; 
			FuenteDatosVO  fuenteDatosDestino  = null; 
			
			for (ArchivoPAD archivoPAD :listaARchivosActivos) {
				logger.info("----------destino de archivo por acronimo : " + archivoPAD.getAcronimo() + " ,destino: " + archivoPAD.getFuenteDatosDestino()  );
				if (proveedorDestino != "" && !archivoPAD.getProveedorDestino().equalsIgnoreCase(archivoPAD.getFuenteDatosDestino().getProveedor())) { 
					proveedorDestino = archivoPAD.getProveedorDestino();	
					
					ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestino);
					sshDestino = new SSHClient();
					cDestino = null; 
					if ( archivoPAD.getFuenteDatosDestino()!= null ) {
						try {
							cDestino = ftpServicePAD.conectarSSHClient(sshDestino,archivoPAD.getFuenteDatosDestino());
							fuenteDatosDestino= archivoPAD.getFuenteDatosDestino();
						} catch (Exception e) {
							logger.error("Error al abrir conexion destino " + archivoPAD.getFuenteDatosDestino().getProveedor() + "  error: "   + e.getMessage());
							e.printStackTrace();
							cDestino = null; 
						}
					}
				}else if (proveedorDestino == ""){
					proveedorDestino = archivoPAD.getProveedorDestino();	
					if ( archivoPAD.getFuenteDatosDestino()!= null ) {
						try {
							cDestino = ftpServicePAD.conectarSSHClient(sshDestino,archivoPAD.getFuenteDatosDestino());
							fuenteDatosDestino=archivoPAD.getFuenteDatosDestino();
						} catch (Exception e) {
							logger.error("Error al abrir conexion destino " + archivoPAD.getFuenteDatosDestino().getProveedor() + "  error: "   + e.getMessage());
							e.printStackTrace();
							cDestino = null; 
						}
					}

				}
				String resultadosACronimo  ="Acronimo:  " + archivoPAD.getAcronimo() + " [";
				Integer erroresAcronimo = 0;
				Integer correctosAcronimo = 0; 
				//
				if (listaFechas!= null && listaFechas.size()>0) {
					for(Date fecha : listaFechas) {
						try {
							registros++;
							logger.info("-------- fecha: " + fecha + " ,registro: " +registros + "de " + listaFechas.size());

							//cambia de archivoPAD a archivoVO
							ArchivoPADVO archivoVO = new ArchivoPADVO();
							BeanUtils.copyProperties( archivoPAD,archivoVO);
							archivoVO.setFuenteDatosOrigen(archivoPAD.getFuenteDatosOrigen()); 
							archivoVO.setFuenteDatosDestino(archivoPAD.getFuenteDatosDestino()); 
							
							archivoVO.setNombreArchivoOrigen(this.actualizaNombreConFecha(archivoVO.getNombreArchivoOrigen(), fecha, archivoVO.getExtension()));
							archivoVO.setNombreArchivoDestino(this.actualizaNombreConFecha(archivoVO.getNombreArchivoDestino(), fecha,archivoVO.getExtension()));
							archivoVO.setRutaOrigen(this.actualizaNombreConFecha(archivoVO.getRutaOrigen(), fecha, null));
							archivoVO.setRutaDestino(this.actualizaNombreConFecha(archivoVO.getRutaDestino(), fecha, null));
							
							
							if( !ftpServicePAD.existeArchivoSinAbrirConexion(archivoVO.getRutaDestino(), archivoVO.getNombreArchivoDestino(),
									archivoVO.getIdFuenteDatosDestino(),archivoVO.getFuenteDatosDestino(),cDestino)) {
								resultadosACronimo += " ," + archivoVO.getNombreArchivoDestino();
								erroresAcronimo++;
							}else {
								correctosAcronimo++;
							}
						} catch (Exception e) {
							logger.error(e.toString());
							e.getStackTrace();
							errores++;
						}
					}
					resultadosACronimo += " ],archivosFaltantes " + erroresAcronimo  +  " de " + listaFechas.size()  ; 
					logger.info( "--------->>>>>>> Se trabajon " + listaFechas.size() + ",del acronimo: " + archivoPAD.getAcronimo() +" procesos erroneos: " + erroresAcronimo);
					resultado += resultadosACronimo;
					if (erroresAcronimo >0)
						errores++;


					

				}else {
					resultado = "--------->>>>>>> No existen fechas a procesar " ;
				}
				//
			}
			resultado += " --->Resumen: ARchivosValidados" +  listaFechas.size()  + " registros con fechasFaltantes :" +  errores;
			if (cDestino!= null ) {
				ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosDestino);
			}

			
			
			logger.info(resultado);
			return resultado; 
		}

		@Override
		public List<String> ejecutarReproceso(Date fechaProceso, Integer idUsuario) {
			List<String> retornoGral = null;
			try {
				List<ArchivoPADVO > listaAcronimos = this.obtenerArchivoVOActivos(); 
				if(listaAcronimos!= null ) {
					logger.info("fecha: " + fechaProceso + " ,idUsuario:" + idUsuario);
					retornoGral = this.reprocesaAcronimoDesdeFecha(listaAcronimos, fechaProceso, idUsuario);
				}
			} catch (Exception e) {
				logger.error("Error "+   e.getMessage());
				e.printStackTrace();
			} 
			
			return retornoGral ;
		}

		@Override
		public ArchivoPADVO obtenerArchivoPADActivoPorAcronimo(String acronimo) {
			ArchivoPADVO archivoVO =  null; 
			
			try {
				ArchivoPAD archivoPAD = archivoPADDAO.obtenerArchivoPADActivoPorAcronimo(acronimo); 
				//cambia de archivoPAD a archivoVO
				archivoVO = new ArchivoPADVO();
				BeanUtils.copyProperties( archivoPAD,archivoVO);
				archivoVO.setFuenteDatosOrigen(archivoPAD.getFuenteDatosOrigen()); 
				archivoVO.setFuenteDatosDestino(archivoPAD.getFuenteDatosDestino()); 
				
			}catch(Exception e) {
				logger.error("Error "+   e.getMessage());
				e.printStackTrace();
			}
			
			
			return archivoVO;
		}
		
		@Override
		public List<ArchivoPADVO> obtenerArchivosPADXFuenteDatos(BigInteger idFuenteDatos) {
			List<ArchivoPADVO>  listaArchivoPADVO  =  null; 
			
			try {
				List<ArchivoPAD>  listaArchivoPAD  = archivoPADDAO.obtenerArchivosPADXFuenteDatos(idFuenteDatos);
				if (listaArchivoPAD != null) {
					listaArchivoPADVO = new ArrayList<ArchivoPADVO>();
					for (ArchivoPAD archivoPAD : listaArchivoPAD) {
						logger.debug("entro : " + archivoPAD.toString());
						ArchivoPADVO archivoVO = new ArchivoPADVO();
						BeanUtils.copyProperties(archivoPAD, archivoVO);
						listaArchivoPADVO.add(archivoVO);
					}
				}
			}catch(Exception e) {
				logger.error("Error "+   e.getMessage());
				e.printStackTrace();
			}
			
			
			return listaArchivoPADVO;
		}

		@Override
		public List<String> reprocesaAcronimoDesdeFechaXFuenteDatos( Date fecha,Integer idUsuario ) {
			List<String> listaResultados = new ArrayList<>(); 


			List<FuenteDatosVO> listFuenteDatos = fuenteDatosService.obtenerListaFuenteDatosXStatus(Constantes.EstatusActivo);
			if(listFuenteDatos!= null) {
				//se itera por fuente de datos Origen
				for (FuenteDatosVO fuenteDatos : listFuenteDatos) {
					SFTPClient cOrigen = null; 
					SFTPClient cDestino = null; 
					SSHClient sshOrigen =  new SSHClient();
					SSHClient sshDestino = new SSHClient(); 
					FuenteDatosVO fuenteDatosVOOrigen = null; 
					FuenteDatosVO fuenteDatosVODestino = null; 
					try {
						logger.info("fuente de datos a procesar: " +  fuenteDatos.getProveedor()); 
						listaResultados.add("<<<<<------------ Se reprocesa fuente de datos " +  fuenteDatos.getProveedor()) ;
						List<ArchivoPADVO>  listaArchivoPADVO = this.obtenerArchivosPADXFuenteDatos(fuenteDatos.getIdFuenteDatos());
						logger.info("archivos x fuente de datos: " +  fuenteDatos.getProveedor() + " archivos a procesar: " + (listaArchivoPADVO!= null? listaArchivoPADVO.size(): "No se encontraron archivos activos para esta fuente de datos") ); 

						if(listaArchivoPADVO!= null) {
							
							

							try {
								for(ArchivoPADVO archivoPADVO: listaArchivoPADVO) {
									String resultado = ""; 
									try {
										if (cOrigen ==null ||cDestino  ==null) {
											
											fuenteDatosVOOrigen = archivoPADVO.getFuenteDatosOrigen();
											fuenteDatosVODestino = archivoPADVO.getFuenteDatosDestino();
											
											logger.info("----------origen : " + fuenteDatosVOOrigen.getProveedor() + "  ,destino: " +  fuenteDatosVODestino.getProveedor() );
											// abre conexion origen
											logger.info(" abre conexion origen actualizada" ); 
											try {
												cOrigen = ftpServicePAD.conectarSSHClient(sshOrigen,fuenteDatosVOOrigen);
											} catch (Exception e) {
												logger.error("Error al conectar a SFTP origen: " + e.getMessage() );
												e.printStackTrace();
												
											}
											

											//abre conexion destino
											logger.info(" abre conexion destino actualizada" ); 
											try {
												cDestino = ftpServicePAD.conectarSSHClient(sshDestino,fuenteDatosVODestino);
											} catch (Exception e) {
												logger.error("Error al conectar a SFTP destino : " + e.getMessage() );
												e.printStackTrace();
												
											}
											
										}
										if (cOrigen !=  null  &&cDestino!= null ) {
											//asigna usuario y bandera de reprocesar
											logger.info("archivoVO: " +  archivoPADVO); 

											archivoPADVO.setReproceso(true);
											archivoPADVO.setIdUsuarioModificacion(idUsuario);
											this.ejecutaReproceso(archivoPADVO, fecha, cOrigen, cDestino, sshOrigen, sshDestino);
											if(archivoPADVO.getErrorDescripcion()== null) {
												resultado = "--------->>>>>>> Se trabajo el acronimo: " + archivoPADVO.getAcronimo() +" de la fuente de datos " + fuenteDatosVOOrigen.getProveedor()  ;
											}else {
												logger.warn("error en reproceso: " + archivoPADVO.getErrorDescripcion());
												resultado = "--------->>>>>>> Se trabajo el acronimo: " + archivoPADVO.getAcronimo() +" de la fuente de datos " + fuenteDatosVODestino.getProveedor()+ " , error en reproceso: " + archivoPADVO.getErrorDescripcion() ;
											}
										}else if (cOrigen ==  null ){
											resultado = "--------->>>>>>> Error al copiar el archivo con el acronimo: " + archivoPADVO.getAcronimo()+" no existe conexion al SFTP origen  " + fuenteDatosVOOrigen.getProveedor() ;
											break;
										}else if (cDestino ==  null ){
											resultado = "--------->>>>>>> Error al copiar el archivo con el acronimo: " + archivoPADVO.getAcronimo()+" no existe conexion al SFTP destino " + fuenteDatosVODestino.getProveedor() ;
											break;
										}

									} catch (Exception e) {
										logger.error(e.toString());
										e.getStackTrace();
										resultado = "--------->>>>>>> Error al copiar el archivo con el acronimo: " + archivoPADVO.getAcronimo()+" de la fuente de datos " + fuenteDatosVOOrigen.getProveedor() ;
									}

									listaResultados.add(resultado);
									//termina for
								}
							}catch(Exception e) {
								logger.error("Error "+   e.getMessage());
								e.printStackTrace();
							}finally {
								if (cOrigen!= null ) {
									ftpServicePAD.desconectarSSHClient(sshOrigen, cOrigen, fuenteDatosVOOrigen);
								}
								if (cDestino!= null ) {
									ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosVODestino);
								}
							}
						}

					}catch(Exception e) {
						logger.error("Error "+   e.getMessage());
						e.printStackTrace();
					}finally {
						if (cOrigen!= null ) {
							ftpServicePAD.desconectarSSHClient(sshOrigen, cOrigen, fuenteDatosVOOrigen);
						}
						if (cDestino!= null ) {
							ftpServicePAD.desconectarSSHClient(sshDestino, cDestino, fuenteDatosVODestino);
						}
					}
				}
			}
			logger.info("" + listaResultados);
			return listaResultados; 
		}
}
