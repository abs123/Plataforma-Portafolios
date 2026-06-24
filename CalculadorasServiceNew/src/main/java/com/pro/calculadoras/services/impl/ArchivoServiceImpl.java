package com.pro.calculadoras.services.impl;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.csvreader.CsvReader;
import com.dropbox.core.v2.DbxClientV2;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpATTRS;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.base.service.FtpServiceBase;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.utils.Util;
import com.pro.base.vo.AlertaVO;
import com.pro.base.vo.ArchivoVO;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.calculadoras.dao.ArchivoDAO;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.services.ArchivoService;
import com.pro.calculadoras.services.BursatilidadService;
import com.pro.calculadoras.services.CargaCarteraLiquidadaService;
import com.pro.calculadoras.services.CargaMovimientosCovafService;
import com.pro.calculadoras.services.CarteraTesoreriaService;
import com.pro.calculadoras.services.ConcentradoBrokersService;
import com.pro.calculadoras.services.CurvasService;
import com.pro.calculadoras.services.DerechosAplicadosService;
import com.pro.calculadoras.services.DetalleBalanzaService;
import com.pro.calculadoras.services.DividendosService;
import com.pro.calculadoras.services.DropboxService;
import com.pro.calculadoras.services.DuracionSobretasasService;
import com.pro.calculadoras.services.EstadoTransferService;
import com.pro.calculadoras.services.FanvitSecurityService;
import com.pro.calculadoras.services.FondoCarteraService;
import com.pro.calculadoras.services.FondoPrecioCargaService;
import com.pro.calculadoras.services.MNotasEFService;
import com.pro.calculadoras.services.VectorAnaliticoMDService;
import com.pro.calculadoras.utils.Constantes;
import com.pro.calculadoras.utils.FormatUtil;
import com.pro.calculadoras.utils.TXTBulkCopyImput;
import com.pro.calculadoras.utils.Utilities;
import com.pro.calculadoras.vo.TipoCurvasVO;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.FileAttributes;
import net.schmizz.sshj.sftp.SFTPClient;


@Service
public class ArchivoServiceImpl implements ArchivoService {

	private final static Logger LOGGER = LoggerFactory.getLogger(ArchivoServiceImpl.class);

	@Autowired
	private ArchivoDAO archivoDAO;

	@Autowired
	private DropboxService dropboxService;

	@Autowired
	private EstadoTransferService estadoTransferService;

	@Autowired
	private Util util;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private FtpServiceBase ftpServiceBase;

	@Autowired
	private FuenteDatosService fuenteDatosService;

	@Autowired
	private CargaCarteraLiquidadaService carteraLiquidadaService;

	@Autowired
	private FondoCarteraService fondoCarteraService;

	@Autowired
	private TXTBulkCopyImput txtBulkCopyImput;

	@Autowired
	private FanvitSecurityService fanvitSecurityService;

	@Autowired
	private DividendosService dividendosService;

	@Autowired
	private DerechosAplicadosService derechosAplicadosService;

	@Autowired
	private CargaMovimientosCovafService cargaMovimientosCovafService;

	@Autowired
	private CarteraTesoreriaService carteraTesoreriaService;

	@Autowired
	private DetalleBalanzaService detalleBalanzaService;

	@Autowired
	private VectorAnaliticoMDService vectorAnaliticoMDService;

	@Autowired
	private BursatilidadService bursatilidadService;

	@Autowired
	private CurvasService curvasService;

	@Autowired
	private DuracionSobretasasService duracionSobretasasService;

	@Autowired
	private ConcentradoBrokersService concentradoBrokersService;

	@Autowired
	private FondoPrecioCargaService fondoPrecioCargaService;

	@Autowired
	private MNotasEFService mNotasEFService;

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	public void borraInfoAnterior(String fecha, String tabla) {
		String sql="";
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();

		sql = "delete from " + tabla + " where fecha_archivo != CONVERT(date,'" + fecha + "',112)";	

		LOGGER.info(sql);
		try {
			msj.executeUpdate(sql);
		} catch (SQLException e) {
			LOGGER.warn( "Error : borraInfoAnterior", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	@Override
	public void borraInfoActual(String fecha, String tabla, String fondo) {
		String sql="";
		int fondoCve =Integer.valueOf(fondo);
		boolean cveSecurity = Arrays.stream(Constantes.LIST_SECURITY_CVE ).anyMatch(i -> i == fondoCve);


		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();
		if(fondo != null &&  cveSecurity) {
			sql = "delete from " + tabla + " where DATE_FILE = CONVERT(date,'" + fecha + "',112)";
		}else {
			sql = "delete from " + tabla + " where fecha_archivo = CONVERT(date,'" + fecha + "',112)";
		}
		if(fondo != null)
			if(tabla.equals("matrices"))
				sql = sql + " and clase_activo = '" + fondo + "'" ;
			else if(fondo != null && cveSecurity) {

			}else {
				sql = sql + " and fondo = '" + fondo + "'" ;
			}
		try {
			LOGGER.info("Borrado de la tabla " + tabla + " por fecha " + fecha + " y fondo " + fondo);
			LOGGER.info("query:  " + sql.toString());
			msj.executeUpdate(sql);
		} catch (SQLException e) {
			LOGGER.error("Error : borraInfoActual", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	@Override
	public void borraInfoActualGenerico(ArchivoVO archivoVO) {
		LOGGER.info("idArchivo " + archivoVO.getClaveArchivo() + " entra a borrar informacion ");
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();
		try {

			if(archivoVO.getTieneHijos()) {	
				LOGGER.debug("tiene hijos y no es zip por que no tiene ruta de descarga " + archivoVO.getClaveArchivo());
				LOGGER.debug(archivoVO.toString());
				String sql =  ""; 
				for(ArchivoVO archivoVOEliminarTabla : archivoVO.getListaArchivoVO()) {

					if(archivoVO.getReProceso() ||!estadoTransferService.existeArchivoCargadoExitosamente(archivoVOEliminarTabla.getClaveArchivo(), archivoVOEliminarTabla.getStrFechaArchivo(), null)) {
						LOGGER.debug("subproceso a borrar  " + archivoVOEliminarTabla.getClaveArchivo());

						boolean cveSecurity = Arrays.stream(Constantes.LIST_SECURITY_CVE ).anyMatch(i -> i == archivoVOEliminarTabla.getClaveArchivo());
						String nombreColumnaFecha = cveSecurity ?  "DATE_FILE" : "fecha_archivo" ;

						if (archivoVO.getClaveArchivo() == Constantes.CURVAS ) {
							LOGGER.info("idArchivo " +archivoVO.getClaveArchivo() + " borra curvas  " + archivoVOEliminarTabla.getClaveArchivo() +  " con fecha " + archivoVOEliminarTabla.getStrFechaArchivo());
							sql = sql + " delete from curvas where fecha_archivo = CONVERT(date,'" + archivoVOEliminarTabla.getStrFechaArchivo() + "',112) " ;
							sql = sql + " ;" ;
							LOGGER.info("query:  " + sql.toString());
							msj.executeUpdate(sql);
							break;
						}else { 
							sql = sql + " delete from " + archivoVOEliminarTabla.getNombreTabla() + " where "+ nombreColumnaFecha + " = CONVERT(date,'" + archivoVOEliminarTabla.getStrFechaArchivo() + "',112)";

							if(archivoVOEliminarTabla.getNombreTabla().equalsIgnoreCase(Constantes.TABLA_MATRICES) && archivoVOEliminarTabla.getClaseActivo() !=  null) {
								sql = sql + " and clase_activo = '" + archivoVOEliminarTabla.getClaseActivo() + "'" ;
								LOGGER.debug("Borrado de la tabla " + archivoVOEliminarTabla.getNombreTabla() + " por fecha " + archivoVOEliminarTabla.getStrFechaArchivo() + " y clase " + archivoVOEliminarTabla.getClaseActivo());
							}else if(archivoVOEliminarTabla.getFondo() != null && !cveSecurity) {
								sql = sql + " and fondo = '" + archivoVOEliminarTabla.getFondo() + "'" ;
								LOGGER.debug("Borrado de la tabla " + archivoVOEliminarTabla.getNombreTabla() + " por fecha " + archivoVOEliminarTabla.getStrFechaArchivo() + " y fondo " + archivoVOEliminarTabla.getFondo() );
							}
						}
						sql = sql + " ;" ;
						LOGGER.info("query:  " + sql.toString());
						msj.executeUpdate(sql);
						sql ="";
					}
				}
			} else if(archivoVO.getNombreTabla() != null){ // sin hijos
				LOGGER.debug(archivoVO.toString());
				boolean cveSecurity = Arrays.stream(Constantes.LIST_SECURITY_CVE ).anyMatch(i -> i == archivoVO.getClaveArchivo());
				String nombreColumnaFecha = cveSecurity ?  "DATE_FILE" : "fecha_archivo" ;

				String sql = "delete from " + archivoVO.getNombreTabla() + " where "+ nombreColumnaFecha + " = CONVERT(date,'" + archivoVO.getStrFechaArchivo() + "',112)";
				if(archivoVO.getNombreTabla().equalsIgnoreCase(Constantes.TABLA_MATRICES) && archivoVO.getClaseActivo() !=  null) {
					sql = sql + " and clase_activo = '" + archivoVO.getClaseActivo() + "'" ;
					LOGGER.debug("Borrado de la tabla " + archivoVO.getNombreTabla() + " por fecha " + archivoVO.getStrFechaArchivo() + " y clase " + archivoVO.getClaseActivo());

				}else if(archivoVO.getFondo() != null && !cveSecurity) {
					sql = sql + " and fondo = '" + archivoVO.getFondo() + "'" ;
					LOGGER.debug("Borrado de la tabla " + archivoVO.getNombreTabla() + " por fecha " + archivoVO.getStrFechaArchivo() + " y fondo " + archivoVO.getFondo() );

				}

				LOGGER.info("query:  " + sql.toString());
				msj.executeUpdate(sql);
			}
		} catch (SQLException e) {

			LOGGER.error("Error : borraInfoActual", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	@Override
	public void borraInfoHistoricoGenerico(ArchivoVO archivoVO) {
		LOGGER.info("Entra " + archivoVO  );

		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();
		try {

			if(archivoVO.getTieneHijos()) {	
				LOGGER.info("tiene hijos y no es zip por que no tiene ruta de descarga " + archivoVO.getClaveArchivo());
				LOGGER.info(archivoVO.toString());
				String sql =  ""; 
				for(ArchivoVO archivoVOEliminarTabla : archivoVO.getListaArchivoVO()) {
					if (archivoVOEliminarTabla.getHistorico() != null && archivoVO.getHistorico().equalsIgnoreCase("NO")) {
						LOGGER.info(archivoVOEliminarTabla.toString());

						boolean cveSecurity = Arrays.stream(Constantes.LIST_SECURITY_CVE ).anyMatch(i -> i == archivoVOEliminarTabla.getClaveArchivo());
						String nombreColumnaFecha = cveSecurity ?  "DATE_FILE" : "fecha_archivo" ;

						if (archivoVO.getClaveArchivo() == Constantes.CURVAS ) {
							sql = sql + " delete from curvas where fecha_archivo = CONVERT(date,'" + archivoVOEliminarTabla.getStrFechaArchivo() + "',112) " ;
							LOGGER.info("query:  " + sql.toString());
							break;
						}else if (archivoVOEliminarTabla.getNombreTabla()!= null){ 
							sql = sql + " delete from " + archivoVOEliminarTabla.getNombreTabla() + " where "+ nombreColumnaFecha + " != CONVERT(date,'" + archivoVOEliminarTabla.getStrFechaArchivo() + "',112)";

							if(archivoVOEliminarTabla.getNombreTabla().equalsIgnoreCase(Constantes.TABLA_MATRICES) && archivoVOEliminarTabla.getClaseActivo() !=  null) {
								sql = sql + " and clase_activo = '" + archivoVOEliminarTabla.getClaseActivo() + "'" ;
								LOGGER.info("Borrado de la tabla " + archivoVOEliminarTabla.getNombreTabla() + " por fecha " + archivoVOEliminarTabla.getStrFechaArchivo() + " y clase " + archivoVOEliminarTabla.getClaseActivo());
							}else if(archivoVOEliminarTabla.getFondo() != null && !cveSecurity) {
								sql = sql + " and fondo = '" + archivoVOEliminarTabla.getFondo() + "'" ;
								LOGGER.info("Borrado de la tabla " + archivoVOEliminarTabla.getNombreTabla() + " por fecha " + archivoVOEliminarTabla.getStrFechaArchivo() + " y fondo " + archivoVOEliminarTabla.getFondo() );
							}
						}
						sql = sql + " ;" ;
					}
				}
				LOGGER.info("query:  " + sql.toString());
				msj.executeUpdate(sql);
			} else if(archivoVO.getNombreTabla() != null && archivoVO.getHistorico() != null && archivoVO.getHistorico().equalsIgnoreCase("NO") ){ // sin hijos
				LOGGER.info(archivoVO.toString());
				boolean cveSecurity = Arrays.stream(Constantes.LIST_SECURITY_CVE ).anyMatch(i -> i == archivoVO.getClaveArchivo());
				String nombreColumnaFecha = cveSecurity ?  "DATE_FILE" : "fecha_archivo" ;

				String sql = "delete from " + archivoVO.getNombreTabla() + " where "+ nombreColumnaFecha + " = CONVERT(date,'" + archivoVO.getStrFechaArchivo() + "',112)";
				if(archivoVO.getNombreTabla().equalsIgnoreCase(Constantes.TABLA_MATRICES) && archivoVO.getClaseActivo() !=  null) {
					sql = sql + " and clase_activo = '" + archivoVO.getClaseActivo() + "'" ;
					LOGGER.info("Borrado de la tabla " + archivoVO.getNombreTabla() + " por fecha " + archivoVO.getStrFechaArchivo() + " y clase " + archivoVO.getClaseActivo());

				}else if(archivoVO.getFondo() != null && !cveSecurity) {
					sql = sql + " and fondo = '" + archivoVO.getFondo() + "'" ;
					LOGGER.info("Borrado de la tabla " + archivoVO.getNombreTabla() + " por fecha " + archivoVO.getStrFechaArchivo() + " y fondo " + archivoVO.getFondo() );

				}

				LOGGER.info("query:  " + sql.toString());
				msj.executeUpdate(sql);
			}
		} catch (SQLException e) {

			LOGGER.error("Error : borraInfoActual", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	@Override
	public void borrarTipoCurvaActual(Integer tipoCurvaCve, Date fechaArchivo){
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		String sql="";
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();

		sql = "delete from Curvas where fecha_archivo = '" +  formatter.format(fechaArchivo) + "'";
		sql = sql + " and Curva_cve = " + tipoCurvaCve ;
		try {
			LOGGER.info("Borrado de la tabla Curvas por fecha " + formatter.format(fechaArchivo) + " y TipoCurva " + tipoCurvaCve);
			msj.executeUpdate(sql);
		} catch (SQLException e) {
			LOGGER.error("Error : borraInfoActual", e);
		}finally{
			baseDatos.cerrarConexion();
		}

	}

	@Override
	public String obtenerEstatusDesc(int claveEstado) {
		String query ="";
		int n = 0;
		String descripcion="";
		BaseDeDatos baseDatos = new BaseDeDatos();
		Connection dbConnection = baseDatos.getConnection();
		ResultSet res;
		Statement msj;

		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT ct_cat_edo_desc FROM ct_cat_estado");
		sql.append(" WHERE ct_catedo_cve = " + claveEstado );

		try {
			msj = dbConnection.createStatement();
			res = msj.executeQuery(sql.toString());
			if (res != null )
				while (res.next()) {
					descripcion = res.getString("ct_cat_edo_desc");

				}
		} catch (SQLException ex) {
			LOGGER.error("Error ejecutando obtenerEstatusDesc ", ex);
		}finally{
			baseDatos.cerrarConexion();
		}
		return descripcion;
	}


	@Override
	public void borraInfoActualCurvas(String fecha, String tabla, Integer cveArchivo) {

		String sql="";

		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = baseDatos.getStatement();

		sql = "delete from " + tabla + " where fecha_archivo = CONVERT(date,'" + fecha + "',112)";

		try {
			LOGGER.info("Borrado de la tabla " + tabla + " por fecha " + fecha);
			msj.executeUpdate(sql);
		} catch (SQLException e) {
			LOGGER.error("Error : borraInfoActual", e);
		}finally{
			baseDatos.cerrarConexion();
		}
	}

	/**
	 * TODO IEMARB01
	 */
	public ArchivoVO descargaArchivo(ArchivoVO archivoVO,
			boolean borrarInfoCargada, int ftpOrgen, String txtBursatilidadABuscar) throws BusinessException {

		String rutaDescarga = archivoVO.getRutaDescarga();
		boolean rdescarga = false;
		boolean archivoCargado = false;
		boolean existeArchivoLocal = false;

		try {

			if (archivoVO != null && archivoVO.getActivoDef() && archivoVO.getStrFechaArchivo() != null) {
				LOGGER.info("archivoVO.getNombreArchivo()=" + archivoVO.getNombreArchivo());
				LOGGER.info("fechaDescarga=" + archivoVO.getStrFechaArchivo());

				archivoCargado = estadoTransferService.existeArchivoCargadoExitosamente(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo());
				if (!archivoCargado) {//No existe archivo cargado exitosamente

					existeArchivoLocal = this.existeArchivo(archivoVO.getNombreArchivo(), null, archivoVO.getStrFechaArchivo());
					LOGGER.info("El archivo " + archivoVO.getNombreArchivo() + "| existe en la ruta local = " + existeArchivoLocal);

					if(!existeArchivoLocal){
						if (archivoVO != null) {
							rdescarga = this.descargaAnyDate(archivoVO.getNombreArchivo(), archivoVO.getExtension(), archivoVO.getStrFechaArchivo(), ftpOrgen, archivoVO.getClaveArchivo(),rutaDescarga);

						}
					}else{
						rdescarga = true;
						LOGGER.info("El archivo " + archivoVO.getNombreArchivo() + " ya existe en la ruta local");
					}

					if (!rdescarga) {//no pudo descargar el archivo
						LOGGER.info("El archivo " + archivoVO.getNombreArchivo() + " no se pudo descargar ");		
						archivoVO = null;
						throw new BusinessException (archivoVO, 17,"El archivo " + archivoVO.getNombreArchivo() + " no se pudo descargar ");

					}
				} else {//Si exise Archivo cargado exitosamente
					archivoVO = null;
					LOGGER.info( Constantes.INFO_VERIFICAARCHIVOCARGADO + "Archivo = "  + archivoVO.getNombreArchivo()  + "." + archivoVO.getExtension());
					throw new BusinessException (archivoVO, 18, Constantes.INFO_VERIFICAARCHIVOCARGADO + "Archivo = "  + archivoVO.getNombreArchivo() );
				}   
			}else{
				if(archivoVO != null && !archivoVO.getActivoDef()) {
					LOGGER.error("El proceso " + archivoVO.getClaveArchivo() + "no esta activo  en base de datos");
					throw new BusinessException (archivoVO, 19,  "El Archivo no esta activo  en base de datos, Archivo = "  + archivoVO.getNombreArchivo() );
				}else { 
					LOGGER.info("La información no se encuentra en la base de datos");
					throw new BusinessException (archivoVO, 20,"La información no se encuentra en la base de datos");
				}
			}
		}catch(BusinessException e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
			throw new BusinessException (archivoVO, e.getCodigo(), e.getDescripcion());
		}
		return archivoVO;
	}

	@Override
	public List<ArchivoVO> getArchivosSubprocesos(ArchivoVO archivoVO, Integer cveProceso, String fechaArchivo, Boolean reproceso, Boolean forzar) throws FileNotFoundException{
		List<ArchivoVO>  archivosSubprocesos = null;

		archivosSubprocesos = archivoDAO.obteneHijosArchivoVO(cveProceso);	

		for(ArchivoVO archivoVOz: archivosSubprocesos) {
			archivoVOz.setDateFechaArchivo(archivoVO.getDateFechaArchivo());
			archivoVOz.setStrFechaArchivo(archivoVOz.getStrFechaArchivo());

			archivoVOz.setNombreArchivo(util.actualizaNombreConFecha(archivoVOz));
			archivoVOz.setRutaDescarga(util.actualizaRutaConFecha(archivoVOz));
			archivoVOz.setRutaLocal(util.getHOME_LOCAL() + archivoVOz.getStrFechaArchivo());
			File initialFile = new File(archivoVOz.getRutaLocal()+File.separator+archivoVOz.getNombreArchivo());
			if (initialFile != null) {
				InputStream targetStream = new FileInputStream(initialFile);
				archivoVOz.setArchivoDropbox(targetStream);
				initialFile.delete();
				if( targetStream != null){
					try {
						targetStream.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}


		}

		return archivosSubprocesos;
	}


	@Override
	public ArchivoVO descargaArchivoDropbox(ArchivoVO proceso){
		String nombreArchivo;
		String pathArchivo;
		String destDir;
		boolean existeArchivoLocal = false;
		FileInputStream localFile;

		if(proceso != null){
			LOGGER.info("Inicio proceso de desarga de archivo de Dropbox");			

			pathArchivo = loadProperties.getProperty("calculadoras","dropbox.curvas.path"); // + nombreArchivo; 
			destDir = util.getHOME_LOCAL() + proceso.getStrFechaArchivo() + File.separator ;
			existeArchivoLocal = this.existeArchivo(proceso.getArchivoPadre().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()), proceso.getExtension(), proceso.getStrFechaArchivo());

			if(proceso.getExtension().equals("zip")){
				nombreArchivo = proceso.getArchivoPadre().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()) + "." + proceso.getExtension();
				pathArchivo = pathArchivo + nombreArchivo;
			}else 
				nombreArchivo = proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo());			

			Utilities.creaDirectorioLocal(destDir + proceso.getArchivoPadre().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()));
			InputStream fileLocal = null;

			if(!existeArchivoLocal){
				//				fileLocal =  dropboxService.downloadFile(pathArchivo);
				fileLocal =  dropboxService.downloadZipFile(pathArchivo, destDir + nombreArchivo);
				if(fileLocal == null) {
					pathArchivo = pathArchivo.replace("_", "");
					fileLocal =  dropboxService.downloadZipFile(pathArchivo, destDir + nombreArchivo); 
				}
			}							

			if(fileLocal != null || existeArchivoLocal){
				String destPath = destDir + proceso.getArchivoPadre().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo());
				String srcFilePath = destDir + File.separator + nombreArchivo;
				//				destDir = destDir + File.separator + nombreArchivo; //+ "." + proceso.getExtension();
				Utilities.unzipFile(srcFilePath, destPath);
				return proceso;
			}else
				return null;	
		}else
			return null;

	}

	@Override
	public boolean descargaArchivo(ArchivoVO archivoVO) {
		String nombre;
		boolean rdescarga = false;
		boolean existeArchivoLocal = false;

		if (archivoVO != null && archivoVO.getStrFechaArchivo() != null) {
			LOGGER.info("archivoVO.getNombreArchivo() = " + archivoVO.getNombreArchivo());
			LOGGER.info("fechaDescarga = " + archivoVO.getStrFechaArchivo());

			nombre = archivoVO.getNombreArchivo();

			LOGGER.info("nombre = " + nombre);

			archivoVO.setExtension(archivoVO.getExtension()==null?"":archivoVO.getExtension());
			archivoVO.setFtpOrigen(archivoVO.getFtpOrigen()==null?0:archivoVO.getFtpOrigen());

			existeArchivoLocal = this.existeArchivo(nombre, null,archivoVO.getStrFechaArchivo());
			if(!existeArchivoLocal){
				rdescarga = this.descargaAnyDate(archivoVO.getNombreArchivo(), archivoVO.getExtension(), archivoVO.getStrFechaArchivo(), archivoVO.getFtpOrigen(), archivoVO.getClaveArchivo(), archivoVO.getRutaDescarga());
			}else{
				rdescarga = true;
				LOGGER.info("El archivo " + nombre  + " ya existe en la ruta local");
			}	

			if (!rdescarga) {//no pudo descargar el archivo
				LOGGER.info("El archivo " + nombre + "." + archivoVO.getExtension()  + " no se pudo descargar ");	
			}				
		}
		return rdescarga;
	}


	@Override
	public boolean descargaArchivoF24(ArchivoVO archivoVO) {
		String nombre;
		boolean rdescarga = false;
		boolean existeArchivoLocal = false;

		if (archivoVO != null && archivoVO.getStrFechaArchivo() != null) {
			LOGGER.info("archivoVO.getArchivopadre() = " + archivoVO.getArchivoPadre());
			//LOGGER.info("Util.FECHA_CAMBIO = " + Util.AAAAMMDD);
			LOGGER.info("fechaDescarga = " + archivoVO.getStrFechaArchivo());

			archivoVO.setNombreArchivo(FormatUtil.preProcessDateProperty((FormatUtil.preProcessDateProperty(archivoVO.getNombreArchivo(), archivoVO.getFondo(),archivoVO.getDateFechaArchivo()))
					, archivoVO.getDateFechaArchivo()));
			nombre = archivoVO.getNombreArchivo();
			//			nombre = archivoVO.getNombreArchivo().replace(Util.AAAAMMDD, archivoVO.getStrFechaArchivo());	
			LOGGER.info("nombre = " + nombre);

			existeArchivoLocal = this.existeArchivo(nombre, "", archivoVO.getStrFechaArchivo());
			if(!existeArchivoLocal){
				try {
					rdescarga = this.descargaAnyDateF24(nombre, archivoVO.getStrFechaArchivo(), archivoVO.getFtpOrigen(), archivoVO.getClaveArchivo(),archivoVO);
					//Constantes.ERRORDESC ="no se proceso el archivo";
				} catch (Exception e) {
					Constantes.ERRORDESC ="Error no se proceso el archivo";
				}
			}else{
				rdescarga = true;
				LOGGER.info("El archivo " + nombre  + " ya existe en la ruta local");
			}	

			if (!rdescarga) {//no pudo descargar el archivo
				LOGGER.info("El archivo " + nombre   + " no se pudo descargar ");	

			}				
		}

		return rdescarga;
	}


	@Override
	public ArchivoVO descargaArchivo(ArchivoVO procesoArchivo, boolean reproceso)throws BusinessException {


		boolean rdescarga = false;
		boolean archivoCargado = false;
		boolean existeArchivoLocal = false;


		LOGGER.info("archivoVO.getArchivopadre()=" + procesoArchivo.getArchivoPadre());
		LOGGER.info("fechaDescarga=" + procesoArchivo.getStrFechaArchivo());

		try {
			String nombre = procesoArchivo.getNombreArchivo();
			String archivoBursalitidad = procesoArchivo.getNombreArchivo();

			archivoCargado = estadoTransferService.existeArchivoCargadoExitosamente(procesoArchivo.getClaveArchivo(), procesoArchivo.getStrFechaArchivo(), archivoBursalitidad);

			//No existe archivo cargado exitosamente
			if (!archivoCargado || reproceso) {
				existeArchivoLocal = this.existeArchivo(nombre, null, procesoArchivo.getStrFechaArchivo());
				LOGGER.info("El archivo " + nombre  + " existe en la ruta local = " + existeArchivoLocal);

				if(!existeArchivoLocal || reproceso){
					rdescarga = this.descargaAnyDate(nombre, procesoArchivo.getExtension(), procesoArchivo.getStrFechaArchivo(), procesoArchivo.getFtpOrigen(), procesoArchivo.getClaveArchivo(), procesoArchivo.getRutaDescarga());

					if(!rdescarga)
						procesoArchivo = null;
				}else{
					rdescarga = true;
					LOGGER.info("El archivo " + nombre + "." + procesoArchivo.getExtension()  + " ya existe en la ruta local");		
				}	
			}

			if (!rdescarga) {//no pudo descargar el archivo
				LOGGER.info("El archivo " + nombre + "." + procesoArchivo.getExtension()  + " no se pudo descargar ");	
				throw new BusinessException (procesoArchivo, 11,"El archivo " + nombre + "." + procesoArchivo.getExtension()  + " no se pudo descargar ");

			}else {//Si exise Archivo cargado exitosamente
				LOGGER.info( Constantes.INFO_VERIFICAARCHIVOCARGADO + "Archivo = "  + procesoArchivo.getNombreArchivo());

			}  
		}catch( BusinessException e) {
			LOGGER.info(e.toString());
			e.getStackTrace();
			throw new BusinessException (procesoArchivo, e.getCodigo(), e.getDescripcion());
		}
		return procesoArchivo;
	}

	@Override
	public ArchivoVO descargaArchivoProceso(ArchivoVO proceso, Boolean reproceso, Boolean forzar) {
		boolean rdescarga = false;
		boolean archivoCargado = estadoTransferService.existeArchivoCargadoExitosamente(proceso.getClaveArchivo(), proceso.getStrFechaArchivo(), null);

		if((proceso != null && proceso.getActivoWar() && !archivoCargado) || reproceso){
			proceso.setRutaDescarga(FormatUtil.preProcessDateProperty(proceso.getRutaDescarga(), proceso.getFondo(), proceso.getDateFechaArchivo()));
			if(proceso.getFondo() != null) {
				proceso.setNombreArchivo(FormatUtil.preProcessDateProperty(proceso.getNombreArchivo(), proceso.getFondo(), proceso.getDateFechaArchivo()));	

				proceso.setNombreArchivo( proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()) );
				System.out.println("proceso.setNombreArchivo-->"+proceso.getNombreArchivo());

			}else {

				proceso.setNombreArchivo(FormatUtil.preProcessDateProperty(proceso.getNombreArchivo(), proceso.getDateFechaArchivo()));
				proceso.setNombreArchivo( proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()) );
				System.out.println("proceso.setNombreArchivo 222-->"+proceso.getNombreArchivo());
			}


			proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo());
			System.out.println("proceso.setNombreArchivo 333-->"+proceso.getNombreArchivo().replace(util.getAAAAMMDD(), proceso.getStrFechaArchivo()) );
			rdescarga = this.descargaAnyDateProceso(proceso, reproceso, 0);
			rdescarga = true;
			if(!rdescarga)
				proceso = null;
		}else {
			LOGGER.info("El archivo ya ha sido cargado anteriormene o no se encuentra activo");
			proceso = null;
		}
		return proceso;
	}


	/**
	 * CAMBIO A ftpService
	 */

	private boolean existeArchivo(String nombre, String extension, String fecha) {
		boolean existe = false;

		String filePath = null;
		filePath = util.getHOME_LOCAL() + fecha + File.separator + nombre;

		LOGGER.info("ruta = " + filePath);
		File dirLocal = new File(filePath);
		existe = dirLocal.exists();

		LOGGER.info("existe = " + existe);
		return existe;
	}


	public boolean validaExisteSemaforoSftp(ArchivoVO archivoVO) {
		LOGGER.info("datos de validacion: " + archivoVO.getClaveArchivo() + " fecha:" + archivoVO.getStrFechaArchivo() +  " nombre:" + archivoVO.getNombreArchivo() + " ruta:" + archivoVO.getRutaDescarga() + " idSftpOrigen:" + archivoVO.getFtpOrigen());

		boolean resultado  = false;
		String strFechaArchivo = archivoVO.getStrFechaArchivo();
		String nombreArchivo ="";
		String rutaArchivoOrigen ="";
		Integer sftpOrigen  = 0;

		if (archivoVO.getNombreArchivo() != null) {  

			nombreArchivo =util.actualizaNombreConFecha(archivoVO) ;
			rutaArchivoOrigen = util.actualizaRutaConFecha(archivoVO);
			sftpOrigen= archivoVO.getFtpOrigen();

			LOGGER.info("datos para validacion de archivo: " + " ClaveArchivo:"  + archivoVO.getClaveArchivo() +  "nombre:"+ nombreArchivo + "  ruta:" + rutaArchivoOrigen + " sftpOrigen: " + sftpOrigen + " fecha: "+  strFechaArchivo);

			//usa los catos obtenidos para buscar el archivo
			if(sftpOrigen!= 0 && !nombreArchivo.equalsIgnoreCase("") && rutaArchivoOrigen != null  && !rutaArchivoOrigen.equalsIgnoreCase("")) {
				try {
					resultado =  this.existeArchivo(rutaArchivoOrigen, nombreArchivo, archivoVO);
				}catch(Exception e){
					resultado = false;
				}

			}else {
				LOGGER.info("no se tienen los datos completos para validar la existencia del archivo: " + archivoVO.getClaveArchivo());
			}
		}else {
			LOGGER.info("no se tienen nombre del archivo: " + archivoVO.getClaveArchivo());
		}

		return resultado;
	}

	/**
	 * TODO IEMARB01
	 */
	@Override
	public List<ArchivoVO> obtenerTodos(String fecha) {
		return archivoDAO.obtenerTodosArchivoVO(fecha);
	}

	/**
	 * TODO IEMARB01
	 */
	@Override
	public ArchivoVO obtenerIndeval(Integer idIndeval, boolean reproceso, String fechaSistema) {
		LOGGER.info("idArchivo " + idIndeval + " obtener archivos");
		return archivoDAO.obteneHijosArchivoVOIndeval(idIndeval,reproceso, fechaSistema );
	}

	@Override
	public List<ArchivoVO> obtenerPadresporOrigenActivos(String sftpProveedor) {
		return archivoDAO.obtenerArchivoVOPorProveedor(sftpProveedor);
	}

	@Override
	public List<String> obtenergruposSFTP() {
		return archivoDAO.obtenergruposSFTP();
	}

	@Override
	public List<ArchivoVO> getArchivosSubrocesos(Integer claveArchivo) {
		return archivoDAO.obteneHijosArchivoVO(claveArchivo);
	}

	@Override
	public void fileSave(MultipartFile file, Path root) {
		archivoDAO.fileSave(file, root);
	}

	@Override
	public ArchivoVO getEstatusCargaArchivoVO(ArchivoVO archivoVO) {
		Integer estatus  = archivoDAO.obtenerEstatusCargaArchivoVO(archivoVO);
		LOGGER.info(archivoVO.getClaveArchivo() + " ESTATUS DEL ARCHIVO:  " +   estatus);
		archivoVO.setEstatusCarga(estatus);
		LOGGER.info("estatus set---->" + archivoVO.getEstatusCarga());
		return archivoVO;
	}

	@Override
	public ArchivoVO getArchivoVO(int parseInt) {
		return archivoDAO.obtenerArchivoVO(parseInt);
	}

	public boolean descargaAnyDate(String nombre, String extension, String fecha, int ftpOrgen, Integer claveArchivo, String ruta,ArchivoVO archivoVO)throws BusinessException {
		boolean resultado = false;
		boolean success = false;
		String remoteFilePath =  null;
		String localFilePath;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", new Locale("es", "MX"));

		try {
			File dirLocal = new File(util.getHOME_LOCAL()+fecha);
			if (!dirLocal.exists()) {
				try{
					dirLocal.mkdir();
				} 
				catch(SecurityException se){
					LOGGER.info("Error : mkdir", se);
					throw new BusinessException(15,"Error al crear directorio local del archivo "+ claveArchivo );
				}        
			}

			LOGGER.info( "Remote: "+ruta);

			localFilePath = util.getHOME_LOCAL() + fecha + File.separator + nombre ;
			LOGGER.info("Local: "+localFilePath);


			if (this.existeArchivo(ruta, nombre , archivoVO)){
				remoteFilePath = ruta + nombre ;
				success = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);
				if (success != true) {
					LOGGER.info("Error al descargar el archivo");
					return resultado;
				}

				if(extension!= null && extension.equalsIgnoreCase(util.getZIP())){
					LOGGER.info(util.getHOME_LOCAL() + fecha + File.separator + nombre);
					File archivosLocalZip = new File(util.getHOME_LOCAL() + fecha );
					if (!archivosLocalZip.exists()) {
						try{
							archivosLocalZip.mkdir();
						} 
						catch(SecurityException se){
							LOGGER.info("Error : mkdir", se);
							throw new BusinessException(16,"Error al crear directorio local para unzip del archivo "+ claveArchivo );
						}        
					}
					this.extraccionZIP(util.getHOME_LOCAL() + fecha + File.separator + nombre, util.getHOME_LOCAL() + fecha );
				}
				resultado = true;
			}else{
				LOGGER.debug("Error : el archivo : " + remoteFilePath + " no existe, hora : " + sdf.format(new Date()));
				throw new BusinessException(17," el archivo : " + claveArchivo + " no existe, no se pudo descargar del origen, hora : " + sdf.format(new Date()) );
			}
		}catch(BusinessException e){
			throw new BusinessException (e.getCodigo(), e.getDescripcion()) ;
		}
		return resultado;
	}
	@Override
	public boolean descargaSecurityMasterCovaf(String nombreArchivo,String fecha,int ftpOrgen, String path, Boolean reproceso, int reintentos,ArchivoVO archivoVO) {
		Boolean resultado = null;
		String remoteFilePath;
		String localFilePath;

		remoteFilePath = util.getHOME_COVAF() + path + nombreArchivo;
		localFilePath = util.getHOME_LOCAL_SECURITY() + fecha + File.separator + nombreArchivo;
		Path pathDir = Paths.get((util.getHOME_LOCAL_SECURITY() + fecha));
		//Si el directorio existe?
		if (!Files.exists(pathDir)) {
			try {
				Files.createDirectories(pathDir);
			} catch (IOException ioe) {
				//Falla al crear el directorio
				LOGGER.info("Error al crear directorio", ioe);
			}
		}		

		File archivoLocal = new File(localFilePath);
		if(archivoLocal.exists()){
			LOGGER.info("Local: "+localFilePath + ". El archivo ya se descargó en el directorio local.");
			if(reproceso != null && reproceso)
				resultado = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);
			else
				resultado = true;
		}	
		else 
			resultado = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);

		LOGGER.info("Remote: "+remoteFilePath);
		LOGGER.info("Local: "+localFilePath);

		if (resultado != true) {
			LOGGER.info("Error al descargar el archivo");
		} 
		return resultado;
	}




	@Override
	public boolean descargaAnyDateF24(String nombre, String fecha, int ftpOrgen, Integer claveArchivo,ArchivoVO archivoVO) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", new Locale("es", "MX"));
		boolean resultado = false;
		boolean success = false;
		String remoteFilePath;
		String localFilePath;
		File dirLocal = new File(util.getHOME_LOCAL()+fecha);
		if (!dirLocal.exists()) {
			try{
				dirLocal.mkdir();
			} 
			catch(SecurityException se){
				LOGGER.info("Error : mkdir", se);
			}        
		}
		if(ftpOrgen == Constantes.FTP_PIP)
			remoteFilePath = loadProperties.getProperty("calculadoras", "pip_Home"); // + nombre + "." + extension; 
		else
			remoteFilePath = loadProperties.getProperty("calculadoras", "proasset_Home")  + nombre ;
		LOGGER.info( "Remote: "+remoteFilePath);

		localFilePath = util.getHOME_LOCAL() + fecha + File.separator + nombre ;
		LOGGER.info("Local: "+localFilePath);

		if (this.existeArchivo(remoteFilePath, nombre, archivoVO)){
			if(ftpOrgen == Constantes.FTP_PIP)
				remoteFilePath = remoteFilePath + nombre ;
			success = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);
			if (success != true) {
				LOGGER.info("Error al descargar el archivo");
				return resultado;
			}


			resultado = true;
		}else{
			LOGGER.info("Error : el archivo : " + remoteFilePath + " no existe, hora : " + sdf.format(new Date()));
		}
		return resultado;
	}


	@Override
	public boolean descargaAnyDateProceso(ArchivoVO proceso, Boolean reproceso, int reintentos) {
		Boolean resultado = false;
		String remoteFilePath;
		String localFilePath;
		int conteoIntentos = 0;
		String nombreArchivo = "";
		String[] parts = null;

		if(proceso.getExtension() != null &&  proceso.getExtension().equals(util.getZIP())){
			parts = proceso.getNombreArchivo().split("[.]");
			nombreArchivo = parts[0]; // + proceso.getExtension();
		}else {
			//			if(proceso.getNombreArchivo().contains("."))
			nombreArchivo = proceso.getNombreArchivo();
			//			else
		}


		localFilePath = util.getHOME_LOCAL() + proceso.getStrFechaArchivo(); 

		File dirLocal = new File(localFilePath);
		if (!dirLocal.exists()) {
			try{
				dirLocal.mkdir();
			} 
			catch(SecurityException se){
				LOGGER.info("Error : mkdir", se);
			}        
		}

		File archivoLocal = new File(localFilePath + File.separator +  nombreArchivo + "." + proceso.getExtension());
		if( !archivoLocal.exists() || reproceso) {
			if (this.existeArchivo(proceso.getRutaDescarga(), nombreArchivo + "." + proceso.getExtension(), proceso)){
				remoteFilePath = proceso.getRutaDescarga() +  nombreArchivo + "." + proceso.getExtension();
				resultado = this.copiaArchivo(remoteFilePath,localFilePath, proceso);

				if (resultado != true) {
					LOGGER.info("Error al descargar el archivo" + remoteFilePath );
				}

				if(proceso.getExtension() != null && proceso.getExtension().equals(util.getZIP())){
					String unzipPath = util.getHOME_LOCAL() + proceso.getStrFechaArchivo() + File.separator;
					File archivosLocalZip = new File(unzipPath + nombreArchivo);
					if (!archivosLocalZip.exists()) {
						try{
							archivosLocalZip.mkdir();
						} 
						catch(SecurityException se){
							LOGGER.info("Error : mkdir", se);
						}        
					}
					this.extraccionZIP(localFilePath + File.separator + nombreArchivo+ "." + proceso.getExtension(), 
							localFilePath + File.separator + nombreArchivo);
				}
			}		
		}else {
			resultado = true;
		}	

		return resultado;
	}

	public synchronized boolean descargaAnyDateSobre(String nombre, String sobreNombre, String extension, String extensionRemote,
			String fecha, int ftpOrgen,ArchivoVO archivoVO) {
		boolean resultado = false;
		boolean success = false;
		String remoteFilePath;
		String localFilePath;

		File dirLocal = new File(util.getHOME_LOCAL()+fecha);
		if (!dirLocal.exists()) {
			try{
				dirLocal.mkdir();
			} 
			catch(SecurityException se){
				LOGGER.info("Error : mkdir", se);
			}        
		}
		remoteFilePath = util.getPROASSET_HOME() + nombre + "." + extensionRemote;
		LOGGER.info( "Remote: "+remoteFilePath);
		if(extension.equals("val")){
			extension="txt";
		}
		localFilePath = util.getHOME_LOCAL()+ fecha + File.separator + sobreNombre + "." + extensionRemote;
		LOGGER.info("Local: " + localFilePath);
		success = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);
		if (success != true) {
			LOGGER.info("Error al descargar el archivo");
			return resultado;
		}

		if(extensionRemote != null && extensionRemote.equals(util.getZIP())){
			LOGGER.info(util.getHOME_LOCAL()+fecha + File.separator + nombre);
			File archivosLocalZip = new File(util.getHOME_LOCAL() + fecha + File.separator + nombre);
			if (!archivosLocalZip.exists()) {
				try{
					archivosLocalZip.mkdir();
				} 
				catch(SecurityException se){
					LOGGER.info("Error : mkdir", se);
				}        
			}
			this.extraccionZIP(util.getHOME_LOCAL() + fecha + File.separator + sobreNombre + "." + extensionRemote, util.getHOME_LOCAL() + fecha + File.separator + sobreNombre);
		}
		resultado = true;
		return resultado;
	}

	@Override
	public boolean descargaAnyDateProceso(String nombreArchivo,String fecha,int ftpOrgen, String path, Boolean reproceso, int reintentos,ArchivoVO archivoVO) 
	{
		Boolean resultado = null;
		String remoteFilePath;
		String localFilePath;
		File archivoLocal = null;
		Path fileDireLocal = null;
		int conteoIntentos = 0;

		remoteFilePath = util.getHOME_COVAF() + path + nombreArchivo;
		localFilePath = util.getHOME_LOCAL() + fecha + File.separator + nombreArchivo;
		Path pathDir = Paths.get((util.getHOME_LOCAL() + fecha));
		//Si el directorio existe?
		if (!Files.exists(pathDir)) {
			try {
				Files.createDirectories(pathDir);
			} catch (IOException ioe) {
				//Falla al crear el directorio
				LOGGER.info("Error al crear directorio", ioe);
			}
		}	


		archivoLocal = new File(localFilePath);
		fileDireLocal = Paths.get(localFilePath);
		if(archivoLocal.exists()){
			LOGGER.info("Local: "+localFilePath + ". El archivo ya se descargó en el directorio local.");
			if(reproceso != null && reproceso) {
				String pathDest = nombreArchivo.replace(".", "_back.");
				Path dest = Paths.get(util.getHOME_LOCAL() + fecha + File.separator + pathDest);
				renameFile(fileDireLocal, dest);
				resultado = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);
			}

			else
				resultado = true;
		}	
		else 
			resultado = this.copiaArchivo(remoteFilePath,localFilePath, archivoVO);

		LOGGER.info("Remote: "+remoteFilePath);
		LOGGER.info("Local: "+localFilePath);

		if (resultado != true) {
			LOGGER.info("Error al descargar el archivo");

		}
		return resultado;
	}

	private Boolean renameFile(Path source, Path destination) {
		Boolean exito = false;

		try {
			Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING);
			exito = true;
		} catch (IOException ioe) {
			LOGGER.error("Error al tratar de renombrar el archivo", ioe);
		}

		return exito;
	}
	/**
	 * TODO IEMARB01 
	 */
	@Override
	public void eliminaArchivoDeLocalGenerico(ArchivoVO archivoVO)throws  BusinessException {

		LOGGER.info("nombre del archivo eliminar: " + archivoVO.getNombreArchivo() + archivoVO.getExtension());
		try {
			if(archivoVO.getTieneHijos()) {	
				List<ArchivoVO> listaHijos = this.getArchivosSubrocesos(archivoVO.getClaveArchivo());
				for (ArchivoVO archivoHijo : listaHijos) {
					archivoHijo.setStrFechaArchivo(archivoVO.getStrFechaArchivo());
					archivoHijo.setEstatusCarga(archivoDAO.obtenerEstatusCargaArchivoVO(archivoHijo));
					archivoHijo.setNombreArchivo(util.actualizaNombreConFecha(archivoHijo));
					archivoHijo.setRutaLocal(archivoVO.getRutaLocal());
					archivoHijo.setCvePadre(archivoVO.getClaveArchivo());
					archivoHijo.setExtension(archivoHijo.getExtension());
					LOGGER.info("Borra archivo hijo: " + archivoHijo.getNombreArchivo());

					this.borrarArchivoOrigen(archivoHijo);
				}
			}else {
				archivoVO.setEstatusCarga(archivoDAO.obtenerEstatusCargaArchivoVO(archivoVO));
				LOGGER.info("Borra archivo padre sin hijos: " + archivoVO.getNombreArchivo());
				if(!archivoVO.getNombreArchivo().contains(".")) {
					archivoVO.setNombreArchivo(archivoVO.getNombreArchivo() + "." + archivoVO.getExtension());
					LOGGER.info("se actualizo nombreArchivo por perdida de extension en proceso: " + archivoVO.getNombreArchivo());
				}
				this.borrarArchivoOrigen(archivoVO);
			}

			if(archivoVO.getClaveArchivo() == Constantes.CURVAS) {
				LOGGER.info("Borra directorio unzip de curvas: " + archivoVO.getNombreArchivo() + " " + archivoVO.getExtension());
				this.borrarArchivoOrigen(archivoVO);
				try {
					this.eliminarArchivosInactivosCurvas(archivoVO);
				} catch (Throwable e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			if(archivoVO.getClaveArchivo() == Constantes.M_Cambios_ACC) {
				LOGGER.info("Borra archivo zip de 1010: " + archivoVO.getNombreArchivo());
				this.borrarArchivoOrigen(archivoVO);
			}

			if(archivoVO.getClaveArchivo() == Constantes.MIND) {
				LOGGER.info("Borra archivo zip de 1012: " + archivoVO.getNombreArchivo());
				this.borrarArchivoOrigen(archivoVO);
			}

			if(archivoVO.getClaveArchivo() == Constantes.MVR) {
				LOGGER.info("Borra archivo zip de 1014: " + archivoVO.getNombreArchivo());
				this.borrarArchivoOrigen(archivoVO);
			}

			if(archivoVO.getClaveArchivo() == Constantes.MV) {
				LOGGER.info("Borra archivo zip de 1013: " + archivoVO.getNombreArchivo());
				this.borrarArchivoOrigen(archivoVO);
			}


		}catch(BusinessException e) {
			LOGGER.error("Error al borrar archivos de la ruta local " +  archivoVO.getClaveArchivo() );
			throw new BusinessException(archivoVO, 8,"Error al borrar archivos de la ruta local " +  archivoVO.getClaveArchivo() );
		}
	}

	@Override
	public ArchivoVO descargaArchivo(String nombre, String fechaArchivo, int clave, boolean borrarInfoCargada,
			int ftpValmer, Object object) {
		// TODO Auto-generated method stub
		return null;
	}
	public String[][] lecturaXLS(String nombre) throws IOException {
		int cont = 0;
		String arreglo[][] = null;
		try {
			POIFSFileSystem fs = new POIFSFileSystem(new FileInputStream(nombre));

			HSSFWorkbook wb = new HSSFWorkbook(fs);

			HSSFSheet sheet = wb.getSheetAt(0);
			HSSFSheet sheet2 = wb.getSheetAt(0);
			Row myrow2 = sheet2.getRow(0);

			arreglo = new String[sheet.getPhysicalNumberOfRows()][myrow2.getPhysicalNumberOfCells()];

			int x = 0;
			int y = 0;
			for (Row myrow : sheet) {
				y = 0;
				for (Cell mycell : myrow) {
					arreglo[x][y] = mycell.toString();
					y++;
				}
				x++;
			}


		} catch (IOException ex) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", ex);
		}
		return arreglo;
	}

	public String[][] lecturaXLSX(String nombre)  {
		String arreglo[][] = null;
		XSSFWorkbook workbook =  null;
		try {

			workbook = new XSSFWorkbook((nombre));
			XSSFSheet sheet = workbook.getSheetAt(0);	

			Iterator<Row> rowIterator = sheet.rowIterator();

			XSSFRow row = (XSSFRow) rowIterator.next();

			arreglo = new String[sheet.getPhysicalNumberOfRows()][row.getPhysicalNumberOfCells()];

			int x = 0;
			while (rowIterator.hasNext()) {
				row = (XSSFRow) rowIterator.next();
				Iterator<Cell> cellIterator = row.cellIterator();
				int y = 0;
				while (cellIterator.hasNext()) 
				{
					XSSFCell cell = (XSSFCell) cellIterator.next();
					if (cell.getCellType() == CellType.STRING && cell.getStringCellValue()!=null) 
						arreglo[x][y] = cell.getStringCellValue();
					else if (cell.getCellType() == CellType.NUMERIC ) 
						arreglo[x][y] = String.valueOf(cell.getNumericCellValue());
					else if (cell.getCellType() == CellType.FORMULA ) 
						arreglo[x][y] = String.valueOf(cell.getCachedFormulaResultType());

					y++;
				}
				x++;
			}

		} catch (IOException e) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
			e.printStackTrace();
		}catch (Exception e) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
			e.printStackTrace();
		}finally {
			if(workbook != null) {
				try {
					workbook.close();
				} catch (IOException e) {
					LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
					e.printStackTrace();
				}
			}
		}
		return arreglo;
	}

	public String[][] lecturaXLSX(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio)
			throws IOException,BusinessException  {
		LOGGER.info("ruta = " + nombre);

		int rowTotal = 0;
		String arreglo[][] = null;
		XSSFWorkbook workbook =  null;
		try {
			File archivo  = new File(nombre);
			if (archivo != null ) {
				workbook = new XSSFWorkbook( archivo);

				if (workbook != null ) {
					XSSFSheet sheet = workbook.getSheetAt(0);	
					if(sheet != null ) {
						rowTotal= sheet.getPhysicalNumberOfRows();
						LOGGER.info("rowTotal: "+rowTotal);
						LOGGER.info("totalColumnas: "+totalColumnas);			
						LOGGER.info("RowInicio: "+RowInicio);

						Iterator<Row> rowIterator = sheet.rowIterator();

						XSSFRow row = (XSSFRow) rowIterator.next();

						arreglo = new String[rowTotal - RowInicio + 1  ][totalColumnas];

						int x = 0;
						while (rowIterator.hasNext()) {
							row = (XSSFRow) rowIterator.next();
							if( row.getRowNum() >= RowInicio) {

								LOGGER.debug("NUMERO DE COLUMNAS DE LA FILA:" + row.getPhysicalNumberOfCells());
								for (int y = 0;  y< totalColumnas; y++) {
									LOGGER.debug("x:" + x +"y: " + y);
									XSSFCell cell = (XSSFCell) row.getCell(y);
									if (cell != null ) {
										LOGGER.debug("columna " + cell.getColumnIndex() + " ,tipo:"+ cell.getCellType()  + "  ,valor:" + cell.toString() );
										if( cell.getColumnIndex()  >= ColumnaInicio && cell.getColumnIndex()  < totalColumnas ) {

											if (cell.getCellType() == CellType.STRING ) {
												arreglo[x][y] = cell.getStringCellValue();
												LOGGER.debug("STRING: "+  arreglo[x][y]+ "-");
											}else if (cell.getCellType() == CellType.NUMERIC ) {
												arreglo[x][y] = String.valueOf(cell.getNumericCellValue());
												LOGGER.debug("NUMERICO: "+  arreglo[x][y]+ "-");
											}else if (cell.getCellType() == CellType.FORMULA ) {
												arreglo[x][y] = String.valueOf(cell.getCachedFormulaResultType());
												LOGGER.debug("FORMULA: "+  arreglo[x][y]+ "-");
											}else  {
												arreglo[x][y] = "" ;
												LOGGER.debug("columna vacia: "+  y + "  , valor:" + arreglo[x][y] + "-");
											}
										}
									}else {
										LOGGER.debug("columna no existente en el archivo de excel: "+ x  +  ","+  y + "  , valor:-");
										arreglo[x][y] = "" ;

									}
								}
								x++;
							}

						}
						workbook.close();
					}

				}
			}
		} catch (IOException ex) {
			LOGGER.error( "Error : LecturaArchivosImpl.lecturaXLS", ex);
			if(workbook != null) {
				try {
					workbook.close();
				} catch (IOException e) {
					LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
					e.printStackTrace();
				}
			}
			throw new BusinessException (null, 67,"Error de lectura en archivo" + nombre);
		}catch (BusinessException ex) {
			LOGGER.error( "Error : LecturaArchivosImpl.lecturaXLS", ex);
			if(workbook != null) {
				try {
					workbook.close();
				} catch (IOException e) {
					LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
					e.printStackTrace();
				}
			}
			throw new BusinessException (null, ex.getCodigo(),ex.getDescripcion());
		}catch (Exception ex) {
			LOGGER.error( "Error : LecturaArchivosImpl.lecturaXLS", ex);
			if(workbook != null) {
				try {
					workbook.close();
				} catch (IOException e) {
					LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", e);
					e.printStackTrace();
				}
			}
			throw new BusinessException (null, 68,"Error generico en lectura de archivo" + nombre);
		}

		return arreglo;
	}

	public String[][] lecturaXLS_Celdas(String nombre, int rowInicio, int rowTotal, int totalColumnas,
			int columnaInicio, int ct_arch_cve) throws IOException {
		int cont = 0;
		String arreglo[][] = null;
		try {
			POIFSFileSystem fs = new POIFSFileSystem(new FileInputStream(nombre));
			HSSFWorkbook wb = new HSSFWorkbook(fs);
			HSSFSheet sheet = wb.getSheetAt(0);
			HSSFRow inicio;

			arreglo = new String[rowTotal][totalColumnas];
			int y = 0,x=0;

			LOGGER.info( "TotalFilas: "+rowTotal);
			rowTotal=rowInicio+rowTotal;
			LOGGER.info( "rowTotal: "+rowTotal);
			LOGGER.info( "totalColumnas: "+totalColumnas);
			LOGGER.info( "Total: "+arreglo.length);
			LOGGER.info("columnaInicio: "+rowInicio);
			LOGGER.info( "rowTotal: "+rowInicio);

			for(int i=rowInicio;i<rowTotal;i++){
				inicio =sheet.getRow(i);

				for(int clm=columnaInicio;clm<columnaInicio+totalColumnas;clm++){
					//LOGGER.info(" "+inicio.getCell(clm));
					arreglo[x][y] = inicio.getCell(clm).toString();
					y++;
				}
				y=0;
				x++;
			}
		} catch (IOException ex) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", ex);
		}
		return arreglo;
	}

	public String[][] lecturaXLS_CeldasFondo(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio) {
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("##########################################Archivo: "+nombre);

			FileInputStream archivo = new FileInputStream(nombre); 
			if(archivo != null && archivo.available()>0) {
				POIFSFileSystem fs = new POIFSFileSystem(archivo);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				RowTotal= sheet.getPhysicalNumberOfRows();
				LOGGER.info("##########################################RowTotal="+RowTotal +"  RowInicio="+RowInicio+"   totalColumnas="+totalColumnas+ "     ColumnaInicio="+ColumnaInicio + "   totalColumnas="+totalColumnas);
				if((RowTotal - RowInicio )>=0) {
					arreglo = new String[(RowTotal - RowInicio)+1][totalColumnas];
					for(i = RowInicio;i<=RowTotal;i++){
						inicio =sheet.getRow(i);	
						if(inicio != null){
							for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
								LOGGER.trace( "detalle del registro:  columna: " + clm + " [x y y]  " + x + " , " +  y + "  ---> " + inicio.getCell(clm)   );
								arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";

								y++;
							}
							y=0;
							x++;}
					}
				}
			}else {
				LOGGER.error( "Error : no se encontro el archivo en el origen Archvo: " + nombre );
			}
		} catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasFondo IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasFondo Exception", e);
		}
		return arreglo;
	}

	@Override
	public String[][] lecturaXLS_CeldasVectores(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio) {
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: "+nombre);
			POIFSFileSystem fs = new POIFSFileSystem(new FileInputStream(nombre));
			HSSFWorkbook wb = new HSSFWorkbook(fs);
			HSSFSheet sheet = wb.getSheetAt(0);
			RowTotal= sheet.getPhysicalNumberOfRows();

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			arreglo = new String[RowTotal - RowInicio + 1  ][totalColumnas];
			BigDecimal valorDec = null;
			DecimalFormat numSinDec = new DecimalFormat("####");
			for(i = RowInicio;i<=RowTotal;i++){
				inicio =sheet.getRow(i);	
				if(inicio != null){
					for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
						if(inicio.getCell(clm) != null && inicio.getCell(clm).getCellType() == CellType.NUMERIC ){
							if(DateUtil.isCellDateFormatted(inicio.getCell(clm))){
								Date date = (inicio.getCell(clm)).getDateCellValue();
								arreglo[x][y] = sdf.format(date);
							}else{
								valorDec = new BigDecimal(inicio.getCell(clm).getNumericCellValue());

								Long parteEntera = valorDec.longValue();
								BigDecimal parteDecimal = valorDec.remainder(BigDecimal.ONE);

								if(parteDecimal.scale() == 0)
									arreglo[x][y] = numSinDec.format(valorDec);
								else{
									valorDec = valorDec.setScale(6, RoundingMode.DOWN);
									arreglo[x][y] = String.valueOf(valorDec);							
								}	
							}	
						}else{	
							arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
						}
						y++;
					}
					y=0;
					x++;}
			}
		} catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasFondo IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasFondo Exception", e);
		}
		return arreglo;
	}

	@Override
	public String[][] lecturaCSV(String nombre, int ct_arch_cve, String fechaarch, int columnas){
		String arreglo[][] = null;
		String instrumentoAnterior="";
		LOGGER.info("Inicio de lectura de archivo " + nombre);
		try {
			CsvReader archivoCSV = new CsvReader(nombre);
			int cont = 0;			
			CsvReader archivoCSV2 = new CsvReader(nombre);
			ArchivoVO file = archivoDAO.obtenerArchivoVO(ct_arch_cve);

			while (archivoCSV.readRecord()) {
				cont++;
			}
			archivoCSV.close();			
			arreglo = new String[cont][columnas];

			cont = 0;
			while (archivoCSV2.readRecord()) {

				for (int x = 0; x < archivoCSV2.getColumnCount(); x++) {
					try {
						if(nombre.contains("CALC_Flujos_CGE") &&  ( archivoCSV2.get(x).equals("DIAS") || archivoCSV2.get(x).equals("INSTRUMENTO") 
								|| archivoCSV2.get(x).equals("PERIODO") || archivoCSV2.get(x).equals("INTERES") || archivoCSV2.get(x).equals("VALOR NOMINAL") 
								|| archivoCSV2.get(x).equals("AMORTIZACION") || archivoCSV2.get(x).equals("FLUJO")) ){}
						else {
							if(ct_arch_cve == file.getClaveArchivo()){
								if(x==0){
									if( archivoCSV2.get(x).trim().length() > 0){
										instrumentoAnterior =  archivoCSV2.get(x);
										arreglo[cont][x] = archivoCSV2.get(x);
									}else{
										arreglo[cont][x]	= instrumentoAnterior;
									}	
								}else{
									arreglo[cont][x] = archivoCSV2.get(x);
								}
							}else{
								if( archivoCSV2.get(x).trim().length() > 0 )
									arreglo[cont][x] = archivoCSV2.get(x);
							}

						}
					} catch (ArrayIndexOutOfBoundsException e) {
						LOGGER.error("Error : LecturaArchivosImpl ArrayIndexOutOfBoundsException \nArchivo: " + nombre + "linea : " + cont + " " + archivoCSV2.get(x), e);
					}
				}
				cont++;
			}
			archivoCSV2.close();
		} catch (FileNotFoundException e) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV\nArchivo: " + nombre, e);

		} catch (IOException e) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV\nArchivo: " + nombre, e);

		}
		return arreglo;
	}
	public String[][] lecturaCSV(String nombre, int ct_arch_cve, String fechaarch) throws FileNotFoundException {
		String arreglo[][] = null;
		int col = 0;
		String instrumentoAnterior="";
		ArchivoVO file = archivoDAO.obtenerArchivoVO(ct_arch_cve);
		LOGGER.info("Inicio de lectura de archivo " + nombre);
		try {
			CsvReader archivoCSV = new CsvReader(nombre);
			int cont = 0;
			while (archivoCSV.readRecord()) {
				cont++;
				col = archivoCSV.getColumnCount();	
			}

			archivoCSV.close();
			CsvReader archivoCSV2 = new CsvReader(nombre);
			arreglo = new String[cont][col];
			cont = 0;
			while (archivoCSV2.readRecord()) {
				for (int x = 0; x < archivoCSV2.getColumnCount(); x++) {
					try {
						if(nombre.contains("CALC_Flujos_CGE") &&  ( archivoCSV2.get(x).equals("DIAS") || archivoCSV2.get(x).equals("INSTRUMENTO") 
								|| archivoCSV2.get(x).equals("PERIODO") || archivoCSV2.get(x).equals("INTERES") || archivoCSV2.get(x).equals("VALOR NOMINAL") 
								|| archivoCSV2.get(x).equals("AMORTIZACION") || archivoCSV2.get(x).equals("FLUJO")) ){}
						else {
							if(ct_arch_cve == file.getClaveArchivo()){
								if(x==0){
									if( archivoCSV2.get(x).trim().length() > 0){
										instrumentoAnterior =  archivoCSV2.get(x);
										arreglo[cont][x] = archivoCSV2.get(x);
									}else{
										arreglo[cont][x]	= instrumentoAnterior;
									}	
								}else{
									arreglo[cont][x] = archivoCSV2.get(x);
								}
							}else{
								arreglo[cont][x] = archivoCSV2.get(x);
							}

						}
					} catch (ArrayIndexOutOfBoundsException e) {
						LOGGER.error("Error : LecturaArchivosImpl ArrayIndexOutOfBoundsException \nArchivo: " + nombre + "linea : " + cont + " " + archivoCSV2.get(x), e);
					}
				}
				cont++;
			}
			archivoCSV2.close();
		} catch (FileNotFoundException e) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV\nArchivo: " + nombre, e);

		} catch (IOException e) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV\nArchivo: " + nombre, e);

		}
		return arreglo;
	}

	public String[][] lecturaCSV_PorNombre(String nombre, int ct_arch_cve, String fechaarch, String nombreColumna)
			throws FileNotFoundException {
		String arreglo[][] = null;
		boolean continuarBusqueda=true,encontroNombre=false, salir=false;
		int col = 0,ColumnaInicio=0,ColumnaFin=0,totalColumnas=0;
		try {
			CsvReader archivoCSV = new CsvReader(nombre);
			int cont = 0;

			archivoCSV.close();
			CsvReader archivoCSV2 = new CsvReader(nombre);

			/**
			 * FALTA TOMAR LINEA DE INICIO, LINEA FIN DE DONDE SE ENCUENTRA EL TEXTO
			 * TOMAR LOS VALORES DE LAS LINEAS INTERMEDIAS
			 * METERLOS AL ARRAY
			 * Y SEGUIR PROCESO NORMAL PARA EL ARCHIVO DE bursatilidad_circulacion_ha_20160106
			 */
			List<String> arr  = new ArrayList<String>();
			while (archivoCSV2.readRecord()) {
				if(continuarBusqueda){
					String tmpS="";
					//Ciclo RowxRow
					for (int x = 0; x < archivoCSV2.getColumnCount(); x++) {
						try {
							//Buscar la columna
							if(archivoCSV2.get(x).trim().toLowerCase().equals(nombreColumna.toLowerCase())){
								encontroNombre=true;
								ColumnaInicio=cont;
							}

							//Detectar fin de la tabla
							if(encontroNombre && archivoCSV2.get(x).trim().toLowerCase().contains("bursatilidad") ){ // && (archivoCSV2.get(x).trim().toLowerCase().contains("bursatilidad") || archivoCSV2.get(x).trim().toLowerCase().contains("")||archivoCSV2.get(x).trim().toLowerCase().contains("null")||archivoCSV2.get(x).trim().toLowerCase().contains(null)) ){
								if(!archivoCSV2.get(x).trim().toLowerCase().equals(nombreColumna.toLowerCase())){
									ColumnaFin=cont;
									salir=true;
									break;
								}
							}else if(encontroNombre && cont>ColumnaInicio){
								tmpS+=archivoCSV2.get(x)+"lxDl";
								totalColumnas = archivoCSV2.getColumnCount();
							}

						} catch (ArrayIndexOutOfBoundsException e) {
							LOGGER.error("Error : LecturaArchivosImpl ArrayIndexOutOfBoundsException", e);
						}
					}

					if(encontroNombre && cont>ColumnaInicio && !salir)arr.add(tmpS);
					//Bandera para salir del while
					if(salir){
						LOGGER.info("Salir del Loop");
						break;
					}

				}
				cont++;
			}//Termina while

			col = archivoCSV.getColumnCount();
			int totalRows=ColumnaFin-ColumnaInicio;

			/*LOGGER.info("Inicio: "+ColumnaInicio);
			LOGGER.info("Fin: "+ColumnaFin);
			LOGGER.info("totalRows: "+totalRows);
			LOGGER.info("totalColumnas: "+archivoCSV2.getColumnCount());
			 */

			LOGGER.info("____________________________________________  "+arr.size());
			cont=0;
			int xx=0;

			LOGGER.info("arreglo2[]: "+arr.size());
			LOGGER.info("totalColumnas2[]: "+totalColumnas);
			arreglo = new String[arr.size()][totalColumnas];		

			LOGGER.info("Paso");
			for (int y = 0; y <arr.size(); y++) {
				String[] line = arr.get(y).split("lxDl");
				try{
					for (int x = 0; x < line.length; x++) {
						arreglo[y][x] = line[x];
					}
				}catch(Exception e){
					LOGGER.info("Linea: "+y+"Error detectado!"+ arr.get(y));
					e.printStackTrace();
				}
			}

			archivoCSV2.close();
		} catch (FileNotFoundException e)  {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV", e);
			//archivoService.insertarctEdoTransfer(Constantes.EDOTRAN_ARCHIVOSINLEERREGS, ct_arch_cve,nombre,fechaarch);
		} catch (IOException e) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaCSV", e);
			//archivoService.insertarctEdoTransfer(Constantes.EDOTRAN_ARCHIVOSINLEERREGS, ct_arch_cve,nombre,fechaarch);
		}catch(Exception e){
			e.printStackTrace();
		}
		return arreglo;
	}

	public String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString){
		BufferedReader buffReader = null;BufferedReader x=null;
		String tmp[]=null; String arreglo[][]=null;
		try{
			buffReader = new BufferedReader (new FileReader(nombre));
			x=buffReader;
			String line = buffReader.readLine();
			int cnt=0;

			while(line != null){
				cnt++;
				if(cnt==1){
					tmp = line.split(SplitString);
				}
				line = buffReader.readLine();
			}
			buffReader.close();
			buffReader=null;

			LOGGER.info("Total registros: "+cnt);
			//-------------------------------------------------------------
			arreglo = new String[cnt][tmp.length];
			cnt=0;

			x= new BufferedReader (new FileReader(nombre));
			line = x.readLine();
			String s="";
			while(line != null){
				tmp = line.split(SplitString);
				s=line;
				for (int x2 = 0; x2 < tmp.length; x2++) {
					try {
						arreglo[cnt][x2] = tmp[x2];
					} catch (Exception e) {
						LOGGER.warn("Error: " ,e);
					}
				}
				cnt++;
				line = x.readLine();
			}
			//-------------------------------------
		}catch(IOException ioe){
			LOGGER.warn("Err: " ,ioe);
			ioe.printStackTrace();
		}finally{
			try{
				x.close();
			}catch(IOException ioe1){
				LOGGER.warn("Err: " ,ioe1);
			}
		}
		return arreglo;
	}

	@Override
	public String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni){
		BufferedReader buffReader = null;BufferedReader x=null;
		String tmp[]=null; String arreglo[][]=null;
		try{
			buffReader = new BufferedReader (new FileReader(nombre));
			x=buffReader;
			String line = buffReader.readLine();
			int cnt=0;
			Integer valAux = 0; 

			while(line != null){
				if(cnt >= rowIni){
					tmp = line.split(SplitString);
					if(tmp.length > valAux)
						valAux = tmp.length;	
				}
				cnt++;
				line = buffReader.readLine();
			}
			buffReader.close();
			buffReader=null;

			LOGGER.info("Total registros: "+cnt);

			//-------------------------------------------------------------
			arreglo = new String[cnt][valAux];
			cnt=0;
			int intaux = cnt;

			x= new BufferedReader (new FileReader(nombre));
			line = x.readLine();
			String s="";
			while(line != null){
				tmp = line.split(SplitString);
				s=line;
				if(cnt >= rowIni){
					for (int x2 = 0; x2 < tmp.length ; x2++) {
						try {
							arreglo[intaux][x2] = tmp[x2];

						} catch (Exception e) {
							LOGGER.warn("Error: " ,e);
						}
					}
					cnt++;
					intaux ++;					
				}else
					cnt++;
				line = x.readLine();
			}
			//-------------------------------------
		}catch(IOException ioe){
			LOGGER.warn("Err: " ,ioe);
			ioe.printStackTrace();
		}finally{
			try{
				x.close();
			}catch(IOException ioe1){
				LOGGER.warn("Err: " ,ioe1);
			}
		}
		return arreglo;
	}

	public List<String[][]> lecturaTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni, int colIni) throws FileNotFoundException {
		BufferedReader buffReader = null;BufferedReader x=null;
		List<String[][]> listaDatos = null;
		String tmp[]=null; String arreglo[][]=null;
		try{
			buffReader = new BufferedReader (new FileReader(nombre));
			x=buffReader;
			String line = buffReader.readLine();
			int cnt= rowIni;

			while(line != null){
				cnt++;
				if(cnt==1){
					tmp = line.split(SplitString);
				}
				line = buffReader.readLine();
			}
			buffReader.close();
			buffReader=null;

			LOGGER.info("Total registros: "+cnt);
			//-------------------------------------------------------------
			arreglo = new String[cnt][tmp.length];
			cnt=0;

			x= new BufferedReader (new FileReader(nombre));
			line = x.readLine();
			String s="";
			listaDatos = new ArrayList<String[][]>();
			while(line != null){
				tmp = line.split(SplitString);
				s=line;
				for (int x2 = 0; x2 < tmp.length - colIni; x2++) {
					try {
						arreglo[cnt][x2] = tmp[x2 + colIni];
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				if(cnt % Constantes.tamciclos == 999)
					listaDatos.add(arreglo); 
				cnt++;
				line = x.readLine();

			}
		}catch(IOException ioe){
			LOGGER.warn("Err: " ,ioe);
			ioe.printStackTrace();
		}finally{
			try{
				x.close();
			}catch(IOException ioe1){
				LOGGER.warn("Err: " ,ioe1);
			}
		}
		return listaDatos;
	}

	public String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString, String fechaarch){
		BufferedReader buffReader = null;BufferedReader x=null;
		String tmp[]=null; String arreglo[][]=null;
		int cnt=0;
		LOGGER.info("Inicia lecturaTXT : ");
		try{
			buffReader = new BufferedReader (new FileReader(nombre));
			x=buffReader;
			String line = buffReader.readLine();

			while(line != null){
				cnt++;
				if(cnt==1){
					tmp = line.split(SplitString);
				}
				line = buffReader.readLine();
			}
			buffReader.close();
			buffReader=null;


			//-------------------------------------------------------------
			arreglo = new String[cnt][tmp.length];
			cnt=0;

			x= new BufferedReader (new FileReader(nombre));
			line = x.readLine();
			String s="";
			while(line != null){
				tmp = line.split(SplitString);
				s=line;
				for (int x2 = 0; x2 < tmp.length; x2++) {
					arreglo[cnt][x2] = tmp[x2];
					System.out.print(arreglo[cnt][x2]);
				}
				System.out.println();
				cnt++;
				line = x.readLine();
			}
		}catch(IOException e){
			LOGGER.error("Error : LecturaArchivosImpl.lecturaTXT", e);

		}finally{
			try{
				LOGGER.info("Registros  cargados en memoria : " + cnt);
				x.close();
			}catch(IOException ioe1){
				LOGGER.error("Error : LecturaArchivosImpl.lecturaTXT", ioe1);
			}
		}
		return arreglo;
	}

	public void extraccionZIP(String origen, String destino) {
		byte[] buffer = new byte[1024];
		try {
			ZipInputStream zis = new ZipInputStream(new FileInputStream(origen));

			ZipEntry ze = zis.getNextEntry();

			while (ze != null) {
				String fileName = ze.getName();
				File newFile = new File(destino + File.separator + fileName);

				new File(newFile.getParent()).mkdirs();

				FileOutputStream fos = new FileOutputStream(newFile);

				int len;
				while ((len = zis.read(buffer)) > 0) {
					fos.write(buffer, 0, len);
				}

				fos.close();
				ze = zis.getNextEntry();
			}
			zis.closeEntry();
			zis.close();

		} catch (IOException ex) {
			LOGGER.error("Error : LecturaArchivosImpl.extraccionZIP", ex);
		}
	}

	public String[][] lecturaXLS_ResumenMercado(String nombrePath, int columnaInicio, int totalColumnas,
			int rowsABrincar, String nombreFormatoTabla, String columnasXTablaTasasPrevias) {
		int cont = 0;
		String arreglo[][] = null;
		String value ="";
		FileInputStream excelFile = null;
		try {
			LOGGER.info("INICIA LECTURA DEL ARCHIVO:  " + nombrePath  + " nombreFormatoTabla  " +  nombreFormatoTabla + " columnasXTablaTasasPrevias " + columnasXTablaTasasPrevias);
			excelFile = new FileInputStream(nombrePath);

			POIFSFileSystem fs = new POIFSFileSystem(excelFile);
			HSSFWorkbook wb =  (HSSFWorkbook)WorkbookFactory.create(fs);
			HSSFSheet sheet = wb.getSheetAt(0);
			String celda="",celdaProx="",celdaCero="",celdaUno="";

			int x=0, inicioDeTabla=0;
			boolean continuarLlenado=true,encontroNombre=false;		
			List<String> tmp= new ArrayList<String>();
			LOGGER.info("valida numero de merge : " + sheet.getNumMergedRegions());
			for (int i = sheet.getNumMergedRegions() - 1; i >= 0; i--) {
				CellRangeAddress region = sheet.getMergedRegion(i);
				Row firstRow = sheet.getRow(region.getFirstRow());
				value ="";
				Cell firstCellOfFirstRow = firstRow.getCell(region.getFirstColumn());

				if (firstCellOfFirstRow.getCellType() == CellType.STRING) {
					value=firstCellOfFirstRow.getStringCellValue();
				}

				sheet.removeMergedRegion(i);

				if(nombreFormatoTabla.equals("Tipos de Cambio")){
					LOGGER.info(nombreFormatoTabla + " region numero =  " + i + " " + region.toString());
				}

				for (Row row : sheet) {
					for (Cell cell : row) { 
						LOGGER.debug(cell.toString() + ", ");
						if (region.isInRange(cell.getRowIndex(), cell.getColumnIndex())) {
							cell.setCellType(CellType.STRING);
							cell.setCellValue(value);
						}
					}
					LOGGER.debug("");
				}

			}
			String line="";

			for (Row row : sheet) {
				for (Cell cell : row) { 
					LOGGER.debug(cell.toString() + ", ");
					if(cell.toString().trim().equals(nombreFormatoTabla)){
						LOGGER.debug( "celda: "+celda);
						encontroNombre=true;
						inicioDeTabla=row.getRowNum();
						break;
					}
				}
				if(encontroNombre)
					break;
				LOGGER.debug("");
			}

			for(final Row x1 : sheet){
				line="";
				if(x1.getRowNum()  == 100){
					LOGGER.info(nombreFormatoTabla + " - fila = " + x1.getRowNum()  );
				}
				LOGGER.info(nombreFormatoTabla + " - fila = " + x1.getRowNum()  );
				if(  x1.getRowNum() >= inicioDeTabla+rowsABrincar ){
					if(continuarLlenado){
						for(int clm=columnaInicio;clm<columnaInicio+totalColumnas;clm++){
							celdaCero=""+x1.getCell(columnaInicio);
							celdaUno=""+x1.getCell(columnaInicio + 1);
							celda=""+x1.getCell(clm);	
							celdaProx=""+x1.getCell(clm+2);
							if(nombreFormatoTabla.equals("Tipos de Cambio")){
								LOGGER.info( clm + "," );
							}
							if(celda.trim().equals(nombreFormatoTabla)){
								LOGGER.info( "celda: "+celda);
								encontroNombre=true;
								inicioDeTabla=Integer.parseInt(""+x1.getRowNum());
								break;
							}
							if(x1.getRowNum() >inicioDeTabla+rowsABrincar){
								//Checa el primer null despues de los datos y corta el ciclo para ver si ya  acabo de  revisar renglones de la tabla
								if ( (encontroNombre && (
										(celdaCero.trim().equals("") || celdaCero.equals("null") ) &&
										(celdaUno.trim().equals("") || celdaUno.equals("null") )&&
										(celda.trim().equals("") || celda.equals("null") )&&
										(celdaProx.trim().equals("") || celdaProx.equals("null") )
										) 
										&& x1.getRowNum() >inicioDeTabla+rowsABrincar)){
									continuarLlenado=false;
									break;
								}else if(encontroNombre  && x1.getRowNum() >inicioDeTabla+rowsABrincar){
									if(celda==""|| celda==" ")celda="null";
									line+=celda+",";
								}
							}
						} 

						if((encontroNombre && celdaProx=="Contrato") ){
							x++;
							if(line.length()>1)
								tmp.add(line);
						}else if( (encontroNombre && x1.getRowNum() >inicioDeTabla+rowsABrincar) ){
							x++;
							if(line.length()>1)
								tmp.add(line);
						}
					}else{
						break;
					}
				}
				LOGGER.info(line);
			}

			//Crear arreglo de salida
			arreglo = new String[tmp.size()][Constantes.columnasTasasPrevias];
			String temporal[]=null;
			String[] lineS=null;
			temporal = columnasXTablaTasasPrevias.split(",");
			for(int i=0;i<tmp.size();i++){
				lineS=tmp.get(i).split(",");				
				for(int o=0;o<lineS.length;o++){
					arreglo[i][Integer.parseInt(temporal[o]) - 1] = lineS[o];
				}
			}	
			return arreglo;
		} catch (IOException ex) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", ex);		
			return null;
		} finally{
			if(excelFile != null){
				try {
					excelFile.close();
				} catch (IOException e) {
					LOGGER.error("Error al cerrar archivo : LecturaArchivosImpl.lecturaXLS", e);
				}	
			}
		}	

	}

	public String[][] lecturaXLSX(XSSFSheet sheet, int rowInicio, int rowFin, int totalColumnas, int ColumnaInicio) {
		int cont = 0;
		String arreglo[][] = null;
		try {
			Row inicio;				

			arreglo = new String[rowFin - rowInicio  ][totalColumnas];

			int n = 0;
			int m = 0;

			for(int x = rowInicio; x < rowFin; x++){
				inicio =sheet.getRow(x);	
				for(int y=ColumnaInicio; y<ColumnaInicio+totalColumnas; y++){
					arreglo[n][m] =  inicio.getCell(y) != null && !(""+inicio.getCell(y)).equals("") && inicio.getCell(y).getCellType() != CellType.BLANK? inicio.getCell(y).toString():"";
					m++;
				}
				m = 0;
				n++;
			}

		}catch (Exception ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS", ex);
		}
		return arreglo;

	}

	public int getNumeroColumnas(XSSFSheet sheet, int rowInicio, int columnaInicio) {
		int columnas = 0;
		XSSFRow inicio  =sheet.getRow(rowInicio);	
		while( inicio.getCell(columnaInicio) != null 
				&& !(""+inicio.getCell(columnaInicio)).equals("") 
				&& inicio.getCell(columnaInicio).getCellType() != CellType.BLANK ){
			columnas++;
			columnaInicio++;
		}
		return columnas;
	}
	public String[][] lecturaXLSXEspecific(XSSFSheet sheet, String fecha, int rowInicio, int rowFin, int indexValor,
			String instrumento, String isin, String precioTeorico, String precioVector, String[][] fechas,
			Integer totalColumnas) {
		int cont = 0;
		String arreglo[][] = null;
		try {

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
			SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");

			Row inicio;						
			int x=0;					
			int y=499;				
			int z=999;		

			arreglo = new String[1000][totalColumnas];

			for(int i = rowInicio; i < rowFin ; i++){
				inicio =sheet.getRow(i);	
				if(inicio != null){

					String[] instrumentos = instrumento.split("_");

					arreglo[y][0] = fecha;
					arreglo[y][1] = instrumentos[0];
					arreglo[y][2] = instrumentos[1];
					arreglo[y][3] = instrumentos[2];

					arreglo[y][4] = isin;
					arreglo[y][5] = Utilities.getValueFormat("##############0.00", new Double(precioTeorico));
					arreglo[y][6] = Utilities.getValueFormat("##############0.00", new Double(precioVector));
					arreglo[y][7] =  inicio.getCell(0) != null ?  sdf2.format(sdf.parse( inicio.getCell(0).toString())) : "";
					arreglo[y][8] = String.valueOf(y + 1);
					arreglo[y][9] =  inicio.getCell(indexValor) != null ? inicio.getCell(indexValor).toString() : "";
					arreglo[y][10] = instrumento;
					arreglo[y][11] = "notas";

					LOGGER.trace("fecha=" + arreglo[x][0] + " tv=" + arreglo[x][1] + " emisora=" + arreglo[x][2] + " serie=" + arreglo[x][3] 
							+ " isin=" + arreglo[x][4] + " teorico=" + arreglo[x][5] + " vector=" + arreglo[x][6] + " fecha=" + arreglo[x][7] 
									+ " escenario=" + arreglo[x][8] + " valor=" + arreglo[x][9] + " instrumento=" + arreglo[x][10] + " clase=" + arreglo[x][11]);

					arreglo[z][0] = fecha;
					arreglo[z][1] = instrumentos[0];
					arreglo[z][2] = instrumentos[1];
					arreglo[z][3] = instrumentos[2];

					arreglo[z][4] = isin;
					arreglo[z][5] = Utilities.getValueFormat("##############0.00", new Double(precioTeorico));
					arreglo[z][6] = Utilities.getValueFormat("##############0.00", new Double(precioVector));
					arreglo[z][7] = fechas[z][0] != null ?  sdf2.format(sdf2.parse( fechas[z][0] )) : "";
					arreglo[z][8] = String.valueOf(z + 1);
					arreglo[z][9] = inicio.getCell(indexValor) != null ? inicio.getCell(indexValor).toString() : "";
					arreglo[z][10] = instrumento;
					arreglo[z][11] = "notas";

					x++;
					y--;
					z--;
				}
			}

		}catch (Exception ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS", ex);
		}
		return arreglo;
	}

	public String[][] lecturaCSV_Curva(String nombre) {
		String arreglo[][] = null;
		int col = 0;
		try {
			CsvReader archivoCSV = new CsvReader(nombre);
			int cont = 0;

			while (archivoCSV.readRecord()) {
				cont++;
				col = archivoCSV.getColumnCount();
			}

			archivoCSV.close();
			CsvReader archivoCSV2 = new CsvReader(nombre);
			arreglo = new String[cont][col];

			cont = 0;
			while (archivoCSV2.readRecord()) {
				for (int x = 0; x < archivoCSV2.getColumnCount(); x++) {
					try {
						arreglo[cont][x] = archivoCSV2.get(x);
					} catch (ArrayIndexOutOfBoundsException e) {
					}
				}
				cont++;
			}

			archivoCSV2.close();

		} catch (FileNotFoundException e) {
			LOGGER.warn( "Error de lectura archivo : LecturaArchivosImpl.lecturaCSV_Curva " + nombre, e);
			arreglo = null;
		} catch (IOException e) {
			LOGGER.warn( "Error de lectura archivo : LecturaArchivosImpl.lecturaCSV_Curva " + nombre, e);
			arreglo = null;
		}
		return arreglo;
	}

	@SuppressWarnings("null")
	public String[][] lecturaCSV_Curva(String rutaDescompresion, ArchivoVO archivoCurva, List<TipoCurvasVO> tipoCurva, List<Integer> plazos){
		String arreglo[][] = null;
		LOGGER.info(" RUTA+ NOMBRE DEL HIJO " + rutaDescompresion);
		try {
			Reader in = null; 	
			Boolean encabezado = null;
			Boolean cargaTodo = null;
			Iterable<CSVRecord> records = null;
			Integer valor  = null;
			int renglones = 0;
			int cont = 0;
			if(tipoCurva != null && !tipoCurva.isEmpty()){
				encabezado = tipoCurva.get(0).getEncabezado();
				cargaTodo = tipoCurva.get(0).getCargaTodo();

				if(cargaTodo){
					renglones = (tipoCurva.get(0).getTotalRenglones().intValue()) * tipoCurva.size();
				}else
					renglones =(plazos.size() +1) * tipoCurva.size();
				arreglo = new String[renglones][7]; 					 
			}

			int i =0;

			for(TipoCurvasVO tipo: tipoCurva){
				in = new FileReader(rutaDescompresion);		
				records = CSVFormat.RFC4180.parse(in);
				for (CSVRecord record : records) {
					valor = null;
					try{
						valor = Integer.parseInt(record.get(convertirLetraAEntero(tipo.getColumnaPlazo())));
						//					}catch(NumberFormatException n){
					}catch(Exception n){
						valor = null;
						//						return null;
					}

					if(i< plazos.size() && valor != null){
						if(valor != null && valor.equals(plazos.get(i)) || cargaTodo){
							//							LOGGER.info("Registro :" + valor + " , " + tipo.getTipoCurva());
							arreglo[cont][0] = tipo.getIdArchCve().toString();
							arreglo[cont][1] = tipo.getTipoCurva();
							arreglo[cont][2] = valor.toString();
							try{
								arreglo[cont][3] = (record.get(convertirLetraAEntero(tipo.getColumnasValor())).trim());

							} catch (ArrayIndexOutOfBoundsException indexExc) {
								LOGGER.warn( "Error de lectura archivo no se puede acceder a la columna requerida : LecturaArchivosImpl.lecturaCSV_Curva " + rutaDescompresion, indexExc);
								arreglo[cont][3] =  null;
							}


							cont ++;
							i++;
						}else if(valor == tipo.getTotalRenglones().intValue()){
							//							LOGGER.info("Ultimo Registro :" + valor + " , " + tipo.getTipoCurva());
							arreglo[cont][0] = tipo.getIdArchCve().toString();
							arreglo[cont][1] = tipo.getTipoCurva();
							arreglo[cont][2] = valor.toString();
							try{
								arreglo[cont][3] = (record.get(convertirLetraAEntero(tipo.getColumnasValor())).trim());
							} catch (ArrayIndexOutOfBoundsException indexExc) {
								LOGGER.warn( "Error de lectura archivo no se puede acceder a la columna requerida : LecturaArchivosImpl.lecturaCSV_Curva " + rutaDescompresion, indexExc);
								arreglo[cont][3] =  null;
							}	

							cont ++;
							i++;
						}							

					}else{
						if(valor != null)
							break;
					}					
				}
				i=0;
				in.close();
				records = null;
			}

		} catch (FileNotFoundException e) {
			LOGGER.warn( "Error de lectura archivo : LecturaArchivosImpl.lecturaCSV_Curva " + rutaDescompresion, e);
			arreglo = null;
		} catch (IOException ioe) {
			LOGGER.warn( "Error de lectura archivo : LecturaArchivosImpl.lecturaCSV_Curva " + rutaDescompresion, ioe);
			arreglo = null;
		}

		return arreglo;
	}

	private boolean buscaPlazo(Integer valor, List<Integer> plazos) {
		boolean encontrado = false;

		for(Integer plazo: plazos){
			if(valor.equals(plazo) || valor >= 10920){
				if(valor.equals(plazo))
					encontrado = true;
				break;
			}			
		}		
		return encontrado;
	}

	public String[][] lecturaXLS(String nombre, int rowInicio, int rowFin, int totalColumnas, int ColumnaInicio) {
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		try {
			FileInputStream myFile=new FileInputStream(new File(nombre));
			HSSFWorkbook wb=new HSSFWorkbook(myFile);

			HSSFSheet sheet = wb.getSheetAt(0);

			Row inicio;				
			RowTotal= sheet.getPhysicalNumberOfRows();

			LOGGER.info("Renglones fisicos: " + sheet.getPhysicalNumberOfRows());
			LOGGER.info("Ultimo row number: " + sheet.getLastRowNum());
			LOGGER.info("RowTotal: " + RowTotal);
			LOGGER.info("totalColumnas: " + totalColumnas);			
			LOGGER.info("rowInicio: " + rowInicio);

			arreglo = new String[rowFin - rowInicio  ][totalColumnas];

			LOGGER.info("Total: "+arreglo.length);
			int n = 0;
			int m = 0;
			for(int x = rowInicio; x < rowFin; x++){
				inicio =sheet.getRow(x);	
				LOGGER.info(x + "---" );
				for(int y=ColumnaInicio; y<ColumnaInicio+totalColumnas; y++){
					LOGGER.info(inicio.getCell(y) + ", ");
					arreglo[n][m] =  inicio.getCell(y) != null ? inicio.getCell(y).toString():"";
					m++;
				}
				m = 0;
				n++;
			}

		} catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS", ex);
		}catch (Exception ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS", ex);
		}
		return arreglo;
	}

	public String[][] lecturaXLS_CeldasDerechos(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio) {
		InputStream ins;
		DbxClientV2 cliente = null;
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: " + nombre);
			cliente = dropboxService.getClientConextion();
			ins = dropboxService.downloadFile(cliente, nombre);

			if(ins == null){
				LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos");
				throw new NullPointerException("No se pudo descargar el archivo " + nombre + " de la cuenta de Dropbox" );
			}else {
				POIFSFileSystem fs = new POIFSFileSystem(ins);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
				LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
				RowTotal= sheet.getPhysicalNumberOfRows();

				arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

				for(i = RowInicio + 8;i<=RowTotal + 5;i++){
					inicio =sheet.getRow(i);	
					if(inicio != null){
						for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
							arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
							y++;	
						}
						y=0;
						x++;
					}				
				}
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}
		return arreglo;
	}

	public String[][] lecturaXLS_CeldasDerechosGenerico(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio) {
		InputStream ins;
		DbxClientV2 cliente = null;
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: " + nombre);
			cliente = dropboxService.getClientConextion();
			ins = dropboxService.downloadFile(cliente, nombre);

			if(ins == null){
				LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos");
				throw new NullPointerException("No se pudo descargar el archivo " + nombre + " de la cuenta de Dropbox" );
			}else {
				POIFSFileSystem fs = new POIFSFileSystem(ins);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
				LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
				RowTotal= sheet.getPhysicalNumberOfRows();

				arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

				for(i = RowInicio + 8;i<=RowTotal + 5;i++){
					inicio =sheet.getRow(i);	
					if(inicio != null){
						for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
							arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
							y++;	
						}
						y=0;
						x++;
					}				
				}
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}
		return arreglo;
	}

	@SuppressWarnings("deprecation")
	@Override
	public String[][] lecturaXLS_CeldasDerechos(String nombre, InputStream ins, int RowInicio, int totalColumnas, int ColumnaInicio) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: " + nombre);

			if(ins == null){
				LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos");
				throw new NullPointerException("No se pudo descargar el archivo de la ruta local" );
			}else {
				POIFSFileSystem fs = new POIFSFileSystem(ins);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
				LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
				LOGGER.info("Inicio row number: "+RowInicio);
				RowTotal= sheet.getPhysicalNumberOfRows();

				if((RowTotal - RowInicio )>=0) {

					arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

					for(i = RowInicio + 10;i<=RowTotal + 5;i++){
						inicio =sheet.getRow(i);	
						if(inicio != null){
							for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
								HSSFCell celda = inicio.getCell(clm);

								if(celda != null) {
									if(celda.getCellType() == CellType.NUMERIC){
										double val = celda.getNumericCellValue();
										if (HSSFDateUtil.isCellDateFormatted(celda)) {
											Date date = HSSFDateUtil.getJavaDate(val);
											arreglo[x][y] = sdf.format(date);
										}else {
											DecimalFormat df = new DecimalFormat("#.########");
											arreglo[x][y] = inicio.getCell(clm) != null ? df.format(val):"";
										}
									}else if(celda.getCellType() == CellType.STRING){
										arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
									}
									LOGGER.debug("registro de DErechosAplicados: " + arreglo[x][y]);
								}
								y++;	
							}
							y=0;
							x++;
						}				
					}
				}
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}
		return arreglo;
	}

	@Override
	public String[][] lecturaXLS_CeldasIndeval(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio) {
		InputStream ins = null;;
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		File archivo = null; 
		POIFSFileSystem fs =  null;
		try {
			archivo  =  new File(nombre);
			fs = new POIFSFileSystem(archivo);
			HSSFWorkbook wb = new HSSFWorkbook(fs);
			HSSFSheet sheet = wb.getSheetAt(0);
			LOGGER.info("Renglones fisicos: "+sheet.getPhysicalNumberOfRows());
			LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
			RowTotal= sheet.getPhysicalNumberOfRows();

			arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

			for(i = RowInicio+8;i<=RowTotal + 5;i++){
				inicio =sheet.getRow(i);	
				if(inicio != null){
					for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
						HSSFCell celda = inicio.getCell(clm);

						if(celda != null) {
							if(celda.getCellType() == CellType.NUMERIC){
								double val = celda.getNumericCellValue();
								DecimalFormat df = new DecimalFormat("#.########");
								arreglo[x][y] = inicio.getCell(clm) != null ? df.format(val):"";
							}else if(celda.getCellType() == CellType.STRING){
								arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
							}
						}
						y++;	
					}
					y=0;
					x++;
				}				
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}finally {
			try {
				if(fs!= null)
					fs.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return arreglo;
	}

	@Override
	public String[][] lecturaXLS_Dropbox(String nombre, InputStream inputStreamLocal, int RowInicio, int totalColumnas, int ColumnaInicio) {
		InputStream ins = null;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: " + nombre);
			if(inputStreamLocal == null)
				return null; 
			else 
				ins = inputStreamLocal;

			POIFSFileSystem fs = new POIFSFileSystem(ins);
			HSSFWorkbook wb = new HSSFWorkbook(fs);
			HSSFSheet sheet = wb.getSheetAt(0);
			LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
			LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
			RowTotal= sheet.getPhysicalNumberOfRows();

			arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

			for(i = RowInicio;i<=RowTotal;i++){
				inicio =sheet.getRow(i);	
				if(inicio != null){
					for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
						arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
						y++;	
					}
					y=0;
					x++;
				}				
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}
		return arreglo;
	}

	public String[][] lecturaXLS_Celdas_PorNombre(String nombrePath, int ColumnaInicio, int TotalColumnas,
			int RowsABrincar, String NombreFormatoTabla, String columnasXTablaTasasPrevias) {
		int cont = 0;
		String arreglo[][] = null;
		String value ="";
		FileInputStream excelFile = null;
		try {
			excelFile = new FileInputStream(nombrePath);

			POIFSFileSystem fs = new POIFSFileSystem(excelFile);
			HSSFWorkbook wb = new HSSFWorkbook(fs);

			HSSFSheet sheet = wb.getSheetAt(0);
			String celda="",celdaProx="",celdaCero="",celdaUno="";

			int x=0, inicioDeTabla=0;
			boolean continuarLlenado=true,encontroNombre=false;		
			List<String> tmp= new ArrayList<String>();

			for (int i = sheet.getNumMergedRegions() - 1; i >= 0; i--) {
				CellRangeAddress region = sheet.getMergedRegion(i);
				Row firstRow = sheet.getRow(region.getFirstRow());
				value ="";
				Cell firstCellOfFirstRow = firstRow.getCell(region.getFirstColumn());

				if (firstCellOfFirstRow.getCellType() == CellType.STRING) {
					value=firstCellOfFirstRow.getStringCellValue();
				}

				sheet.removeMergedRegion(i);

				if(NombreFormatoTabla.equals("Tipos de Cambio")){
					LOGGER.trace(NombreFormatoTabla + " region numero =  " + i + " " + region.toString());
				}
				for (Row row : sheet) {
					for (Cell cell : row) { 
						LOGGER.trace(cell.toString() + ", ");
						if (region.isInRange(cell.getRowIndex(), cell.getColumnIndex())) {
							cell.setCellType(CellType.STRING);
							cell.setCellValue(value);
						}
					}
				}
			}
			String line="";

			for (Row row : sheet) {
				for (Cell cell : row) { 
					LOGGER.trace(cell.toString() + ", ");
					if(cell.toString().trim().equals(NombreFormatoTabla)){
						LOGGER.trace( "celda: "+celda);
						encontroNombre=true;
						inicioDeTabla=row.getRowNum();
						break;
					}
				}
				if(encontroNombre)
					break;
				LOGGER.trace("");
			}

			for(final Row x1 : sheet){
				line="";
				if(x1.getRowNum()  == 100){
					LOGGER.trace(NombreFormatoTabla + " - fila = " + x1.getRowNum()  );
				}
				if(  x1.getRowNum() >= inicioDeTabla+RowsABrincar ){
					if(continuarLlenado){
						for(int clm=ColumnaInicio;clm<ColumnaInicio+TotalColumnas;clm++){
							celdaCero=""+x1.getCell(ColumnaInicio);
							celdaUno=""+x1.getCell(ColumnaInicio + 1);
							celda=""+x1.getCell(clm);	
							celdaProx=""+x1.getCell(clm+2);
							if(NombreFormatoTabla.equals("Tipos de Cambio")){
								LOGGER.trace( clm + "," );
							}
							if(celda.trim().equals(NombreFormatoTabla)){
								LOGGER.trace( "celda: "+celda);
								encontroNombre=true;
								inicioDeTabla=Integer.parseInt(""+x1.getRowNum());
								break;
							}
							if(x1.getRowNum() >inicioDeTabla+RowsABrincar){
								//Checa el primer null despues de los datos y corta el ciclo para ver si ya  acabo de  revisar renglones de la tabla
								if ( (encontroNombre && (
										(celdaCero.trim().equals("") || celdaCero.equals("null") ) &&
										(celdaUno.trim().equals("") || celdaUno.equals("null") )&&
										(celda.trim().equals("") || celda.equals("null") )&&
										(celdaProx.trim().equals("") || celdaProx.equals("null") )
										) 
										&& x1.getRowNum() >inicioDeTabla+RowsABrincar)){
									continuarLlenado=false;
									break;
								}else if(encontroNombre  && x1.getRowNum() >inicioDeTabla+RowsABrincar){
									if(celda==""|| celda==" ")celda="null";
									line+=celda+",";
								}
							}
						} //for

						if((encontroNombre && celdaProx=="Contrato") ){
							x++;
							if(line.length()>1)
								tmp.add(line);
						}else if( (encontroNombre && x1.getRowNum() >inicioDeTabla+RowsABrincar) ){
							x++;
							if(line.length()>1)
								tmp.add(line);
						}
					}else{
						break;
					}
				}
			}//for

			//Crear arreglo de salida
			arreglo = new String[tmp.size()][Constantes.columnasTasasPrevias];
			String temporal[]=null;
			String[] lineS=null;
			temporal = columnasXTablaTasasPrevias.split(",");
			for(int i=0;i<tmp.size();i++){
				lineS=tmp.get(i).split(",");				
				for(int o=0;o<lineS.length;o++){
					arreglo[i][Integer.parseInt(temporal[o]) - 1] = lineS[o];
				}
			}	
			return arreglo;
		} catch (IOException ex) {
			LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS", ex);
			return null;
		}finally{
			if(excelFile != null){
				try {
					excelFile.close();
				} catch (IOException e) {
					LOGGER.error("Error al cerrar archivo : LecturaArchivosImpl.lecturaXLS", e);
				}	
			}
		}
	}

	private Integer convertirLetraAEntero(String letra){
		String aux = "";
		char l = letra.toUpperCase().charAt(0);
		//		aux = (aux + letra).toUpperCase();
		//		letra = aux.charAt(0); 


		if((int)l >  64 && (int)l <= 90)
			return (int)l % 65;
		else
			return null;
	}

	@Override
	public String[][] lecturaSecurityTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni, int columnas) {
		BufferedReader buffReader = null;BufferedReader x=null;
		String tmp[]=null; String arreglo[][]=null;
		try{
			buffReader = new BufferedReader (new FileReader(nombre));
			x=buffReader;
			String line = buffReader.readLine();
			int cnt=0;
			Integer valAux = 0; 

			while(line != null){
				if(cnt >= rowIni){

					tmp = line.split(SplitString);
					if(tmp.length > valAux)
						valAux = tmp.length;	



				} 

				cnt++;
				line = buffReader.readLine();
			}
			LOGGER.info("column--<"+valAux);

			LOGGER.info("contador de filas-->"+cnt);
			buffReader.close();
			buffReader=null;

			LOGGER.info("Total registros: "+cnt);

			//-------------------------------------------------------------
			arreglo = new String[cnt][columnas];
			cnt=0;
			int intaux = cnt;

			x= new BufferedReader (new FileReader(nombre));
			line = x.readLine();

			while(line != null){
				line = line.replace("'","''");
				tmp = line.split(SplitString);

				//				LOGGER.info("line--"+line);
				//				LOGGER.info("tmp-le-->"+ tmp.length);
				if(cnt >= rowIni){

					for (int x2 = 0; x2 < columnas; x2++) {
						try {

							arreglo[intaux][x2] = tmp[x2];

						} catch (Exception e) {
							//								LOGGER.log(Level.WARN,"Error: " ,e);
						}
					}
					cnt++;
					intaux ++;					
				}else
					cnt++;
				line = x.readLine();
			}
			//-------------------------------------
		}catch(IOException ioe){
			LOGGER.error("Err: " ,ioe);
			ioe.printStackTrace();
		}finally{
			try{
				x.close();
			}catch(IOException ioe1){
				LOGGER.error("Err: " ,ioe1);
			}
		}
		return arreglo;
	}

	@Override
	public List<ArchivoVO> getProcesoAutomatico() {
		return archivoDAO.getProcesoAutomatico();
	}


	public void obtenerListaDeHijos(ArchivoVO archivoVO) throws  BusinessException {
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " Entra a validar si tiene hijos");
		// valida si el archivo tiene hijos o es zip-no tiene hijos
		try {

			if(archivoVO.getTieneHijos() ) {	
				LOGGER.info("tiene hijos y no es zip por que no tiene ruta de descarga clave archivo: [ " + archivoVO.getClaveArchivo() + "]");
				LOGGER.debug(archivoVO.toString());

				List<ArchivoVO> listaArchivos = archivoDAO.obteneHijosArchivoVO(archivoVO.getClaveArchivo());

				for(ArchivoVO archivoVOEliminarTabla : listaArchivos) {

					archivoVOEliminarTabla.setStrFechaArchivo(archivoVO.getStrFechaArchivo());
					archivoVOEliminarTabla.setDateFechaArchivo(archivoVO.getDateFechaArchivo());

					archivoVOEliminarTabla.setNombreArchivo(util.actualizaNombreConFecha(archivoVOEliminarTabla));
					archivoVOEliminarTabla.setRutaDescarga(util.actualizaRutaConFecha(archivoVOEliminarTabla));
					archivoVOEliminarTabla.setRutaLocal(archivoVO.getRutaLocal());
					archivoVOEliminarTabla.setReProceso(archivoVO.getReProceso());

					LOGGER.debug(archivoVOEliminarTabla.toString());
				}
				archivoVO.setListaArchivoVO(listaArchivos);
			}
		}catch(Exception e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
			throw new BusinessException (archivoVO,200, "Error al obtener a los hijosdel proceso");
		}
	}

	public void obtenArchivosSubProcesoIndeval(ArchivoVO archivoVO) throws  BusinessException {
		// valida si el archivo tiene hijos o es zip-no tiene hijos
		LOGGER.info("idArchivo " + archivoVO.getClaveArchivo() + " entra a obtener los archivos de los subprocesos");

		try {

			if(archivoVO.getTieneHijos() ) {	
				List<ArchivoVO> listaArchivos = archivoDAO.obteneHijosArchivoVOGmail(archivoVO.getClaveArchivo());
				LOGGER.info("idArchivo" + archivoVO.getClaveArchivo()+ " se encontraron:  " + listaArchivos.size() + "  hijos activos"    );
				for(ArchivoVO archivoVOEliminarTabla : listaArchivos) {

					archivoVOEliminarTabla.setStrFechaArchivo(archivoVO.getStrFechaArchivo());
					archivoVOEliminarTabla.setDateFechaArchivo(archivoVO.getDateFechaArchivo());

					archivoVOEliminarTabla.setNombreArchivo(util.actualizaNombreConFecha(archivoVOEliminarTabla));
					archivoVOEliminarTabla.setRutaDescarga(util.actualizaRutaConFecha(archivoVOEliminarTabla));
					archivoVOEliminarTabla.setRutaLocal(archivoVO.getRutaLocal());
					archivoVOEliminarTabla.setReProceso(archivoVO.getReProceso());

					LOGGER.debug(archivoVOEliminarTabla.toString());

				}
				archivoVO.setListaArchivoVO(listaArchivos);
			}
		}catch(Exception e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
			throw new BusinessException (archivoVO,200, "Error al obtener a los hijos del proceso: " + archivoVO.getClaveArchivo());
		}
	}

	@Override
	public String[][] lecturaXLS(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio)
			throws IOException,BusinessException  {
		String arreglo[][] = null;
		int rowTotal = 0;
		try {

			HSSFWorkbook wb = new HSSFWorkbook(new FileInputStream(nombre));

			HSSFSheet sheet = wb.getSheetAt(0);

			Row inicio;						
			int y = 0,x=0;			
			LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
			LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
			rowTotal= sheet.getPhysicalNumberOfRows();
			LOGGER.info("rowTotal: "+rowTotal);
			LOGGER.info("totalColumnas: "+totalColumnas);			
			LOGGER.info("RowInicio: "+RowInicio);

			arreglo = new String[rowTotal - RowInicio + 1  ][totalColumnas];
			//arreglo = new String[rowTotal - RowInicio][totalColumnas];
			LOGGER.info("Total: "+arreglo.length);
			for(int i=RowInicio;i<=rowTotal - RowInicio;i++){
				inicio =sheet.getRow(i);	
				if(inicio != null){
					for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
						if(inicio.getCell(clm) != null)
							//						LOGGER.info("Valor de la celda: "+ inicio.getCell(clm).toString());
							arreglo[x][y] =  inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
						y++;
					}
					y=0;
					x++;}
			}
			//			wb.close();

		} catch (IOException ex) {
			LOGGER.error( "Error : LecturaArchivosImpl.lecturaXLS", ex);
			throw new BusinessException (null, 67,"Error de lectura en archivo" + nombre);
		}catch (Exception ex) {
			LOGGER.error( "Error : LecturaArchivosImpl.lecturaXLS", ex);
			throw new BusinessException (null, 68,"Error generico en lectura de archivo" + nombre);
		}

		return arreglo;
	}

	@Override
	public void validaExisteArchivoEnRutaLocal(ArchivoVO archivoPadreVO) throws BusinessException {
		LOGGER.info( "idArchivo" + archivoPadreVO.getClaveArchivo() + " entra a validar que exista archivo en ruta local");

		// metodo que valida que el archivoVO y/o todos sus hijos existan en local previo a su descarga

		if(archivoPadreVO.getTieneHijos() && archivoPadreVO.getRutaDescarga() == null ) {
			LOGGER.info (" Entra si la ruta de descarga esta vacia y si tiene hijos"  );

			//para este caso el registro solo es un agrupador; tiene hijos, estos registros hijos son los que tiene la configuracion  de los archivos a procesar
			for(ArchivoVO archivoHijo : archivoPadreVO.getListaArchivoVO()) {

				String filePath = archivoHijo.getRutaLocal() + archivoPadreVO.getNombreArchivo();

				LOGGER.info("idArchivo" + archivoHijo.getClaveArchivo() + " ruta = " + filePath);
				File dirLocal = new File(filePath);

				archivoHijo.setExisteEnRutaLocal(dirLocal.exists());

			}
		}else if(archivoPadreVO.getRutaDescarga()!= null)  {
			LOGGER.info (" Entra si la ruta de descarga no esta vacia "  );

			String filePath = archivoPadreVO.getRutaLocal() + archivoPadreVO.getNombreArchivo();

			LOGGER.info("idArchivo" + archivoPadreVO.getClaveArchivo() + " ruta = " + filePath);
			File dirLocal = new File(filePath);

			archivoPadreVO.setExisteEnRutaLocal(dirLocal.exists());

		}

		return ;
	}

	public void lecturaXLStoTemporal(String nombre)throws BusinessException {
		HSSFWorkbook wb;
		FileOutputStream outputStream = null;
		LOGGER.info(" hora Inico Temporal " + new Date());
		try {
			wb = new HSSFWorkbook(new FileInputStream(new File(nombre)));
			if (wb != null) {
				HSSFSheet sheet = wb.getSheetAt(0);
				outputStream = new FileOutputStream(nombre+"temp"); 

				int y = 0;
				for (Row myrow : sheet) {
					y = 0;
					StringBuilder sbs = null;
					for (Cell mycell : myrow) {
						if ( y == 1) {
							if( mycell.getCellType() == CellType.BLANK ) {
								sbs = new StringBuilder();
								sbs.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t\n");
								outputStream.write(sbs.toString().getBytes());
								break;
							}else {
								sbs = new StringBuilder();
							}		
						}
						if (y > 0 && y <= 10) {
							sbs.append(mycell.toString()).append("\t");

						}
						if ( y == 10) {
							sbs.append("\n");  // salto de linea
							outputStream.write(sbs.toString().getBytes());
							break; 
						}
						y++;
					}
				}

				for (Row myrow : sheet) {
					y = 0;
					StringBuilder sbs = null;
					for (Cell mycell : myrow) {
						if ( y == 12) {
							if( mycell.getCellType() == CellType.BLANK ) {
								sbs = new StringBuilder();
								sbs.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t")
								.append("").append("\t\n");
								outputStream.write(sbs.toString().getBytes());
								break;
							}else {
								sbs = new StringBuilder();
							}	
						}
						if (y >= 12 && y <= 19) {
							sbs.append(mycell.toString()).append("\t");
						}
						if ( y == 19) {
							sbs.append("\n");  // salto de linea
							outputStream.write(sbs.toString().getBytes());
							break; 
						}
						y++;
					}
				}
				wb.close();
			}
			LOGGER.info(" hora Fin Temporal " + new Date());
		} catch (IOException e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw new BusinessException(null, 301 ,"error al ller archivo excel to bulk");
		}catch(BusinessException e) {
			throw new BusinessException(null, e.getCodigo() ,e.getDescripcion());
		}finally {
			try {
				outputStream.close();
			} catch (IOException e) {
				e.printStackTrace();
			}

		}
	}

	public void lecturaTemporalToBulkResumenMercados(String nombre)throws BusinessException {
		HSSFWorkbook wb;
		FileOutputStream outputStream = null;

		try {
			wb = new HSSFWorkbook(new FileInputStream(new File(nombre)));
			if (wb != null) {
				HSSFSheet sheet = wb.getSheetAt(0);
				outputStream = new FileOutputStream(nombre+"temp"); 

				int y = 0;
				for (Row myrow : sheet) {
					y = 0;
					StringBuilder sbs = null;
					for (Cell mycell : myrow) {
						if ( y == 1) {
							if( mycell.getCellType() == CellType.BLANK ) 
								break;
							else 
								sbs = new StringBuilder();

						}
						if (y > 0 && y <= 10) {
							if (mycell.getCellType() == CellType.STRING ) 
								sbs.append(mycell.getStringCellValue()).append("\t");
							else if (mycell.getCellType() == CellType.NUMERIC ) 
								sbs.append(mycell.getNumericCellValue()).append("\t");
							else if (mycell.getCellType() == CellType.FORMULA ) 
								sbs.append(mycell.getCachedFormulaResultType()).append("\t");
							else if (mycell.getCellType() == CellType.BLANK ) 
								sbs.append("").append("\t");
						}
						if ( y == 10) {
							sbs.append("\n");  // salto de linea
							if (sbs.toString().length()>0)
								outputStream.write(sbs.toString().getBytes());
							break; 
						}
						y++;
					}
				}

				for (Row myrow : sheet) {
					y = 0;
					StringBuilder sbs = null;
					for (Cell mycell : myrow) {
						if ( y == 12) {
							if( mycell.getCellType() == CellType.BLANK ) 
								break;
							else 
								sbs = new StringBuilder();

						}
						if (y >= 12 && y <= 19) {
							if (mycell.getCellType() == CellType.STRING ) 
								sbs.append(mycell.getStringCellValue()).append("\t");
							else if (mycell.getCellType() == CellType.NUMERIC ) 
								sbs.append(mycell.getNumericCellValue()).append("\t");
							else if (mycell.getCellType() == CellType.FORMULA ) 
								sbs.append(mycell.getCachedFormulaResultType()).append("\t");
							else if (mycell.getCellType() == CellType.BLANK ) 
								sbs.append("").append("\t");
						}
						if ( y == 19) {
							sbs.append("\n");  // salto de linea
							if (sbs.toString().length()>0)
								outputStream.write(sbs.toString().getBytes());
							break; 
						}
						y++;
					}
				}
				wb.close();
			}
		} catch (IOException e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
			throw new BusinessException(null, 301 ,"error al ller archivo excel to bulk");
		}catch(BusinessException e) {
			throw new BusinessException(null, e.getCodigo() ,e.getDescripcion());
		}finally {
			try {
				outputStream.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}

	@SuppressWarnings("deprecation")
	@Override
	public String[][] lecturaXLS_Celdas_fondo_cartera(String nombre, InputStream ins, int RowInicio, int totalColumnas, int ColumnaInicio) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		int cont = 0;
		String arreglo[][] = null;
		int RowTotal = 0;
		int y = 0,x=0;
		HSSFRow inicio;	
		int i=0;
		try {
			LOGGER.info("Archivo: " + nombre);

			if(ins == null){
				LOGGER.error("Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos");
				throw new NullPointerException("No se pudo descargar el archivo de la ruta local" );
			}else {
				POIFSFileSystem fs = new POIFSFileSystem(ins);
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				LOGGER.info("Renflones fisicos: "+sheet.getPhysicalNumberOfRows());
				LOGGER.info("Ultimo row number: "+sheet.getLastRowNum());
				LOGGER.info("Inicio row number: "+RowInicio);
				RowTotal= sheet.getPhysicalNumberOfRows();

				if((RowTotal - RowInicio )>=0) {

					arreglo = new String[RowTotal - (RowInicio) + 1  ][totalColumnas];

					for(i = RowInicio + 7;i<=RowTotal + 5;i++){
						inicio =sheet.getRow(i);	
						if(inicio != null){
							for(int clm=ColumnaInicio;clm<ColumnaInicio+totalColumnas;clm++){
								HSSFCell celda = inicio.getCell(clm);

								if(celda != null) {
									if(celda.getCellType() == CellType.NUMERIC){
										double val = celda.getNumericCellValue();
										if (HSSFDateUtil.isCellDateFormatted(celda)) {
											Date date = HSSFDateUtil.getJavaDate(val);
											arreglo[x][y] = sdf.format(date);
										}else {
											DecimalFormat df = new DecimalFormat("#.########");
											arreglo[x][y] = inicio.getCell(clm) != null ? df.format(val):"";
										}
									}else if(celda.getCellType() == CellType.STRING){
										arreglo[x][y] = inicio.getCell(clm) != null ? inicio.getCell(clm).toString():"";
									}
									LOGGER.debug("registro de DErechosAplicados: " + arreglo[x][y]);
								}
								y++;	
							}
							y=0;
							x++;
						}				
					}
				}
			}
		}catch(NullPointerException npe){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos NullPointerException", npe);

		}catch (IOException ex) {
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos IOException", ex);
		}catch(Exception e){
			LOGGER.warn( "Error : LecturaArchivosImpl.lecturaXLS_CeldasDerechos Exception", e);
		}
		return arreglo;
	}

	@Override
	public boolean descargaAnyDate(String nombre, String extension, String fecha, int ftpOrgen, Integer claveArchivo,
			String ruta) {
		// TODO Auto-generated method stub
		return false;
	}

	@SuppressWarnings("unchecked")
	public synchronized ArrayList<String> leeNombreArchivos(String archivosaLeer, ArchivoVO archivoVO) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<String>();
		ChannelSftp c = null;

		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getSftpProveedor());

		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();
		
	
		Channel channel = null;
		Session session = null;

		try {
			c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
			Vector<ChannelSftp.LsEntry> lista = c.ls(archivosaLeer);//c.ls("*.csv");		
			for (ChannelSftp.LsEntry entry : lista) {
				list.add(entry.getFilename());
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			LOGGER.error("Error:", ex);

		}finally{
			ftpServiceBase.desconectar(c, session, channel);
		}
		return list;
	}
	/**
	 * IEMARB
	 */
	@SuppressWarnings("unchecked")
	public synchronized boolean existeArchivo(String strRuta, String nombre,ArchivoVO archivoVO)throws BusinessException {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<String>();
		boolean existe = false;
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;

		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();

		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getSftpProveedor());
		try {
			c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
			LOGGER.debug("ls strRuta =" + strRuta);
			if(c != null){
				String [] directorios = strRuta.split("/");
				String rutaActual =  "";// ruta base
				boolean rutaEsiste =  true;
				for(String directorio : directorios) {
					if (directorio != null && !directorio.equals("")) {
						rutaActual =  File.separator + directorio;
						try{ 
							c.cd(rutaActual);
						}catch(SftpException ex){
							LOGGER.error("directorio no existe " + rutaActual);
							rutaEsiste =  false;
							throw new BusinessException(19,"directorio: " + rutaActual + " no existe en origen para el archivo " + nombre  ); 
						}
					}
				}
				if (rutaEsiste) {
					try{ 
						Vector<ChannelSftp.LsEntry> lista = c.ls(strRuta);
						for (ChannelSftp.LsEntry entry : lista) {
							if (entry.getFilename().equalsIgnoreCase(nombre)){
								list.add(entry.getFilename());
								LOGGER.debug("Filename=" + entry.getFilename());
								LOGGER.debug("Longname()" + entry.getLongname());
								SftpATTRS attrs = entry.getAttrs();
								LOGGER.debug("SftpATTRS=" + attrs);
								LOGGER.debug("PermissionsString=" + attrs.getPermissionsString());
							}
						}
					}catch(SftpException ex){
						LOGGER.error("El archivo no existe en origen " + nombre);
						throw new BusinessException(20,"El archivo no existe en origen " + nombre); 
					}
				}else {
					LOGGER.error("El archivo no existe en origen " + nombre);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error:", e.toString());
			ftpServiceBase.desconectar(c, session, channel);// al crear la excepcion ya no cerraria la conexion validar ! 
			throw new BusinessException(18,"error al conectar sftp"); 

		}finally{
			ftpServiceBase.desconectar(c, session, channel);
		}
		if(list.size() == 1)
			existe = true;

		LOGGER.info("nombre:" + nombre + " resultado :" + existe);
		return existe;
	}

	/**
	 * IEMARB
	 */
	public synchronized boolean copiaArchivo(String origen, String destino,ArchivoVO archivoVO)throws BusinessException {

		boolean res = true;
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;

		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();

		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getSftpProveedor());

		try {

			c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
			c.get(origen, destino);
			ftpServiceBase.desconectar(c, session, channel);


		} catch (Exception e) {
			LOGGER.info(" item con error "+origen +"--"+  destino);
			e.printStackTrace();
			Constantes.ERRORDESC="No se encontro el archivo en el SFTP";
			throw new BusinessException(18,"No se encontro el archivo en el SFTP, item con error "+origen +"--"+  destino ); 
		}finally {

			ftpServiceBase.desconectar(c, session, channel);

		}
		return res;
	}

	public synchronized boolean copiaArchivoOriginal(String origen, String destino, int origenFtp, ArchivoVO archivoVO ) {
		// TODO Auto-generated method stub
		boolean res = true;
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;


		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();

		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getSftpProveedor());

		try {
			c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);

			InputStream initialStream = c.get(origen);

			File targetFile = new File(destino);
			OutputStream outStream = new FileOutputStream(targetFile);

			byte[] buffer = new byte[8 * 1024];
			int bytesRead;
			while ((bytesRead = initialStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}
			IOUtils.closeQuietly(initialStream);
			IOUtils.closeQuietly(outStream);
		} catch (SftpException e) {
			LOGGER.info("Remote: " + origen);
			LOGGER.info("Local: " + destino);
			LOGGER.info("*********Es posible que el archivo no exista o que no se pueda conectar");
			LOGGER.error("Error:", e);
			res = false;
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			ftpServiceBase.desconectar(c, session, channel);
		}
		return res;
	}




	@Override
	public boolean borrarArchivoOrigen(ArchivoVO archivoVO) throws BusinessException {
		LOGGER.info("borrar origen : "  + archivoVO.toString());
		boolean resultado = false;
		String localFilePath ;

		if(archivoVO.getCvePadre() == Constantes.CURVAS  && archivoVO.getRutaDescarga() == null) {

			localFilePath = archivoVO.getRutaLocal() + Constantes.Curvas+ File.separator + archivoVO.getNombreArchivo() ;
			LOGGER.info("entro a eliminar archivos de curvas " + localFilePath);
		}else {
			localFilePath = archivoVO.getRutaLocal() +  archivoVO.getNombreArchivo() ;

		}


		LOGGER.debug("Archivo hijo ruta local : "+localFilePath);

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
	/**
	 * IEMARB
	 */
	@Override
	public boolean descargarArchivoGenerico(ArchivoVO archivoVO) throws BusinessException {
		LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() + " entra al metodo de descarga generico " );
		boolean resultado = false; 
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;

		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();
		LOGGER.debug("fuenteDatosOrigenVO: [" + archivoVO.getFtpNombre() + "]");
		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getFtpNombre());



		try{
			//valida que la ruta local exista
			String rutaLocal = archivoVO.getRutaLocal() ;
			File dirLocal = new File(rutaLocal);
			if(dirLocal.exists()) {
				LOGGER.info("Ruta local existe ");
			}else {
				try{
					dirLocal.mkdir();
				}catch(SecurityException se){
					LOGGER.info("Error : mkdir", se);
					throw new BusinessException(15,"Error al crear directorio local del archivo "+ rutaLocal );
				}  
				LOGGER.info("Ruta local Creada ");
			}

			//el archivo tiene hijos y no tiene  ruta es un agrupador
			List<ArchivoVO> listaArchivos =  null; 
			if(archivoVO.getTieneHijos() && archivoVO.getRutaDescarga() == null ) {	
				LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo() +" tiene hijos y no es zip por que no tiene ruta de descarga " );
				listaArchivos = new ArrayList<>();
				for(ArchivoVO actualizarRegistro : archivoVO.getListaArchivoVO()) {
					LOGGER.info("ruta origen: " + actualizarRegistro.getRutaDescarga()+ actualizarRegistro.getNombreArchivo() + " ruta local: " + actualizarRegistro.getRutaLocal() );
					listaArchivos.add(actualizarRegistro);
				}

			}else {
				listaArchivos = new ArrayList<>();
				listaArchivos.add(archivoVO);
			}

			// conecta al ftp

			if (listaArchivos!= null && listaArchivos.size()>0 ) {
				String rutaDescarga =  "";
				List<String> listaArchivosNoEncontrados = new ArrayList<>();


				c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
				if(c == null) {
					throw new BusinessException(archivoVO, 32,"Error al conectar con Origen "+ archivoVO.getFtpOrigen()); 
				}

				//bucle por cada archivo
				for(ArchivoVO archivoVOdescargar:listaArchivos) {
					try {
						LOGGER.info("ruta origen: " + archivoVOdescargar.getRutaDescarga()+ archivoVOdescargar.getNombreArchivo() + " ruta local: " + archivoVOdescargar.getRutaLocal() );
						
						c.get(archivoVOdescargar.getRutaDescarga()+ archivoVOdescargar.getNombreArchivo(), archivoVOdescargar.getRutaLocal());
						
					} catch (Exception e) {
						LOGGER.info("No se encontro el archivo  " + archivoVOdescargar.getNombreArchivo() + " en la ruta origen:" + archivoVOdescargar.getRutaDescarga());
						e.printStackTrace();
						LOGGER.error("No se encontro el archivo en la ruta origen " + e);
						resultado = false;
					}
				}
				//cierra conexion
				ftpServiceBase.desconectar(c, session, channel);
				
				//Validar que exista en en local 

				//si es zip 
				for(ArchivoVO archivoVOdescargar:listaArchivos) {
					LOGGER.info("idArchivo "+ archivoVO.getClaveArchivo() +" ruta descarga" + archivoVOdescargar.getRutaDescarga());
					if (archivoVOdescargar.getClaveArchivo() == Constantes.CURVAS) {
						archivoVOdescargar.setRutaDescarga(archivoVOdescargar.getRutaLocal() + Constantes.Curvas);
						LOGGER.info("descarga si es curvas --> origen: [ " + archivoVOdescargar.getRutaLocal() + archivoVOdescargar.getNombreArchivo()+ "] Destino: [" + archivoVOdescargar.getRutaDescarga()+ "]");
						this.extraccionZIP(archivoVOdescargar.getRutaLocal() + archivoVOdescargar.getNombreArchivo(), archivoVOdescargar.getRutaDescarga());
					}else if(archivoVOdescargar.getTieneHijos() && archivoVOdescargar.getRutaDescarga()!= null){


						LOGGER.info("descarga si es zip --> origen: [ " + archivoVOdescargar.getRutaLocal() +"] Destino: ["+ archivoVOdescargar.getNombreArchivo(), archivoVOdescargar.getRutaLocal()+ "]");
						this.extraccionZIP(archivoVOdescargar.getRutaLocal() + archivoVOdescargar.getNombreArchivo(), archivoVOdescargar.getRutaLocal());

					}
				}

			}else {
				LOGGER.error("No se encontro listas de archivos a descargar " + archivoVO.getNombreArchivo());	
				throw new BusinessException (archivoVO, 32,"No se encontro listas de archivos a descargar " + archivoVO.getNombreArchivo());	
			}

			resultado = true;
		} catch(BusinessException e){
			LOGGER.error("Error : al borrar el archivo");
			LOGGER.error(e.toString());
			e.getStackTrace();
			//throw new BusinessException ( archivoVO,e.getCodigo(), e.getDescripcion());
		}     
		return resultado;
	}

	public List<ArchivoVO> existeEnGrupoOrigenSftp (ArchivoVO archivoVO)throws  BusinessException  {
		LOGGER.info("--> SFTP origen " + archivoVO.getSftpProveedor());
		List<ArchivoVO> listaRespuesta = this.obtenerPadresporOrigenActivos(archivoVO.getSftpProveedor());
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;


		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getSftpProveedor());
		LOGGER.info("Datos de conexion server[" + fuenteDatosOrigenVO.getProveedor() +  "] host[" +fuenteDatosOrigenVO.getHost() + "] usuario[" + fuenteDatosOrigenVO.getUsuario() + "]"  +"puerto[" +fuenteDatosOrigenVO.getPuerto()+"]" );

		String error = ""; 
		try {
			LOGGER.info("FTPOrigen a procesar:"+ archivoVO.getSftpProveedor() 
			+ " fechaStr:"+ archivoVO.getStrFechaArchivo() 
			+ " fechaDate: " +archivoVO.getDateFechaArchivo()); 
			//validar tipo de conexion ftpOrigen

			SFTPClient cv = null;
			SSHClient sshClient = new SSHClient();

			try { 
				//abrir conexion 
				c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
				if(c != null) {
					// obtenemos a los archivos filtrados por el FTPorigen y activos 
					LOGGER.info("sesion activa");
					for (ArchivoVO archivoVOdescargar : listaRespuesta) {

						archivoVOdescargar.setStrFechaArchivo(archivoVO.getStrFechaArchivo());
						archivoVOdescargar.setDateFechaArchivo(archivoVO.getDateFechaArchivo());

						archivoVOdescargar.setNombreArchivo(util.actualizaNombreConFecha(archivoVOdescargar));
						archivoVOdescargar.setRutaDescarga(util.actualizaRutaConFecha(archivoVOdescargar));
						archivoVOdescargar.setRutaLocal(archivoVO.getRutaLocal());

						LOGGER.info(archivoVOdescargar.toString());

						if(archivoVOdescargar.getTieneHijos() && archivoVOdescargar.getRutaDescarga() == null ) {	
							//para este caso el registro solo es un agrupador; tiene hijos, estos registros hijos son los que tiene la configuracion  de los archivos a procesar
							LOGGER.info("tiene hijos y no es zip por que no tiene ruta de descarga " + archivoVO.getClaveArchivo());
							List<ArchivoVO> listaArchivos = archivoDAO.obteneHijosArchivoVO(archivoVOdescargar.getClaveArchivo());
							Integer OrigenExito = 0;
							Integer OrigenError = 0;

							for(ArchivoVO actualizarRegistro : listaArchivos) {

								actualizarRegistro.setStrFechaArchivo(archivoVO.getStrFechaArchivo());
								actualizarRegistro.setDateFechaArchivo(archivoVO.getDateFechaArchivo());

								actualizarRegistro.setNombreArchivo(util.actualizaNombreConFecha(actualizarRegistro));
								actualizarRegistro.setRutaDescarga(util.actualizaRutaConFecha(actualizarRegistro));
								actualizarRegistro.setRutaLocal(archivoVO.getRutaLocal());

								LOGGER.info(actualizarRegistro.toString());
								if(actualizarRegistro.getRutaDescarga()!= null) {
									SftpATTRS attrs = null;
									try {
										attrs = c.stat(actualizarRegistro.getRutaDescarga()+ actualizarRegistro.getNombreArchivo());
									} catch (Exception e) {
										LOGGER.info("No se encontro el archivo en la ruta origen:  " + actualizarRegistro.getRutaDescarga()+ actualizarRegistro.getNombreArchivo());
									}

									if (attrs != null) 
										OrigenExito ++;
									else
										OrigenError ++;
								}else {
									OrigenError ++;
									LOGGER.info("el registro no tiene ruta de descarga " + actualizarRegistro.getClaveArchivo());
								}
							}
							//validacion de hijos todales
							if (OrigenExito > 0 && OrigenError > 0) { 
								//si al menos un hijo no existe el resultado mandara warning 
								archivoVOdescargar.setExisteOrigen(25);
							} else if (OrigenExito > 0 && OrigenError == 0) {
								// si no tiene ningun hijo con error se anda ok
								archivoVOdescargar.setExisteOrigen(1);
							} else if ((OrigenExito == 0 && OrigenError > 0) || (OrigenExito == 0 && OrigenError == 0)) {
								// si no encuentra ningun hijo o todos los hijos son erroneos el resultado del padre es error
								archivoVOdescargar.setExisteOrigen(0);
							} else {
								//la excepcion para que se vea bonito, no deberia de pasar nunca pero muestra un color gris de sin informacion
								archivoVOdescargar.setExisteOrigen(-1);
							}

						} else { 
							//el segundo escenario indica un archivo "padre" con extension ZIP ; el cual contiene la configuracion de descarga
							//este archivo  es de tipo zip sus hijos no deben traer ruta de descarga

							//el tercer escenario es aquel archivo que no tiene hijos, tienen la configuracion de descarga
							LOGGER.debug(archivoVOdescargar.toString());
							if(archivoVOdescargar.getRutaDescarga()!= null) {
								SftpATTRS attrs=null;
								try {
									String rutaDescarga =  archivoVOdescargar.getRutaDescarga() + archivoVOdescargar.getNombreArchivo();
									LOGGER.info(rutaDescarga);
									attrs = c.stat(rutaDescarga);
								} catch (Exception e) {
									LOGGER.info("No se encontro el archivo en la ruta origen " + archivoVOdescargar.getNombreArchivo());
								}

								archivoVOdescargar.setExisteOrigen(attrs != null ? 1:0);
							}else {
								LOGGER.info("el registro no tiene ruta de descarga " + archivoVOdescargar.getClaveArchivo());
								archivoVOdescargar.setExisteOrigen(0);
							}



							//------------------------ fin de zip o sin hijos
						}
					}
				}else {
					error = "No se pudo conectar al FTP: " + archivoVO.getSftpProveedor(); 
				}
			}catch(Exception ex){
				LOGGER.error("No se pudo conectar al FTP: "  + archivoVO.getSftpProveedor());
				ex.printStackTrace();

			}finally {
				//cierra conexion 
				ftpServiceBase.desconectar(c, session, channel);
			}

		}catch(Exception e){ 
			LOGGER.error("No se pudo conectar al FTP" ); 
			throw new BusinessException(50,error);
		}
		return listaRespuesta;
	}

	public synchronized boolean subirArchivoCIF(InputStream datos, String destino,ArchivoVO archivoVO)throws BusinessException {
		LOGGER.info("idArchivo " +  archivoVO.getClaveArchivo() +  " entra a subir archivo, recibe el nombre del sftp " + archivoVO.getFtpNombre() + " el nombre del archivo a subir es " + archivoVO.getNombreArchivo() );
		boolean res = true;
		OutputStream outputStream = null;

		SFTPClient cv = null;
		SSHClient sshClient = new SSHClient();
		
		ChannelSftp c = null;
		Channel channel = null;
		Session session = null;

		String rutaLocalTemporal = System.getProperty("java.io.tmpdir") ;
		rutaLocalTemporal =  rutaLocalTemporal.substring(rutaLocalTemporal.length()-1,rutaLocalTemporal.length()).equals(File.separator)  ? rutaLocalTemporal: rutaLocalTemporal + File.separator;
		archivoVO.setRutaLocal(rutaLocalTemporal);


		//Generar nombre de archivo
		File file = new File(rutaLocalTemporal + archivoVO.getNombreArchivo() );
		LOGGER.info("se genera archivo " + file);

		try {
			outputStream = new FileOutputStream(file);
			int read = 0;        
			byte[] bytes = new byte[1024];        
			while ((read = datos.read(bytes)) != -1) {            
				outputStream.write(bytes, 0, read);        
			}    
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} finally    { 
			if(outputStream != null)        {           
				try {
					outputStream.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}      
			}
		}

		FuenteDatosVO fuenteDatosOrigenVO = fuenteDatosService.obtenerFuenteDatosxProveedor(archivoVO.getFtpNombre());

		try {
			c = ftpServiceBase.conectar(session, channel, fuenteDatosOrigenVO);
			LOGGER.info("se sube el archivo a la ruta destino " +  destino);


			String [] directorios = destino.split("/"); 
			String rutaActual = "";

			//valida que la ruta de origen existe 
			for(String directorio : directorios) {
				if (directorio != null && !directorio.equals("") && !directorio.contains(".")) { 
					rutaActual = File.separator + directorio; 

					try{
						cv.mkdir(rutaActual); 
					}catch(Exception ex){
						LOGGER.error("El directorio no existe " + directorio); 

					} 
				} 
			} 

			c.put(rutaLocalTemporal + archivoVO.getNombreArchivo() , destino);


		} catch (Exception e) {
			LOGGER.info(" item con error --"+  destino);
			e.printStackTrace();
			Constantes.ERRORDESC="No se encontro el archivo en el SFTP";
			throw new BusinessException(19,"No se encontro el archivo en el SFTP, item con error --"+  destino ); 
		}finally {
			ftpServiceBase.desconectar(c, session, channel);
		}
		return res;
	}



	public static void convertInputStreamToFileCommonWay(InputStream is) throws IOException{  
		OutputStream outputStream = null;    
		try    {       
			File file = new File("C:\\Users\\user\\Desktop\\test\\output.txt");        
			outputStream = new FileOutputStream(file);                
			int read = 0;        
			byte[] bytes = new byte[1024];        
			while ((read = is.read(bytes)) != -1) {            
				outputStream.write(bytes, 0, read);        
			}    
		}   

		finally    { 
			if(outputStream != null)        {           
				outputStream.close();      
			}
		}

	}

	public boolean eliminarArchivosInactivosCurvas (ArchivoVO archivoVO) throws Throwable  {
		LOGGER.info("--->> eliminar archivos inactivos de curvas: " + archivoVO.getRutaLocal());
		File directory = new File(archivoVO.getRutaLocal()+File.separator+ Constantes.Curvas);
		LOGGER.info("ruta local eliminar archivos inactivo: " + directory);
		boolean resultado = false;

		if (directory.isDirectory()) {
			try{
				LOGGER.info("existe directorio o archivo");
				FileUtils.deleteDirectory(directory);
				resultado = true;
			}catch(SecurityException e){
				LOGGER.error("Error : al borrar el directorio - "+ directory);
				LOGGER.error(e.toString());
				e.getStackTrace();
			} 
		}else {
			LOGGER.error("no se encontro el archivo en la ruta local - "+ directory);
		}

		return resultado;
	}


	public void cargarArchivoVOSincrono(ArchivoVO archivoVO) throws BusinessException {
		try {

			if(archivoVO == null ){
				LOGGER.error("Error por archivo, no se recibio archivo");
				throw new BusinessException(new ArchivoVO(), 4 ,"No se recibio registro de Archivo");
			}


			LOGGER.info("ClaveArchivo = " + archivoVO.getClaveArchivo() );
			LOGGER.info("ArchivoPadre = " + archivoVO.getArchivoPadre());
			LOGGER.info("Numero de proceso = " + archivoVO.getClaveArchivo());
			LOGGER.info("Fecha = " + archivoVO.getStrFechaArchivo());
			LOGGER.info("ActivoDef = " + archivoVO.getActivoDef());
			LOGGER.info("reproceso = " + archivoVO.getReProceso());
			LOGGER.info("ftpOrigen = " + archivoVO.getFtpOrigen());
			LOGGER.info("nombre proveedor = " + archivoVO.getFtpNombre());

			// si la ruta de descarga es null le quita la extension
			if (archivoVO.getRutaDescarga()== null)  
				archivoVO.getNombreArchivo().replace(".zip", "");

			archivoVO.setNombreArchivo(util.actualizaNombreConFecha(archivoVO));
			archivoVO.setRutaDescarga(util.actualizaRutaConFecha(archivoVO));
			archivoVO.setRutaLocal(util.getHOME_LOCAL() + archivoVO.getStrFechaArchivo() + File.separator);


			//Si esta en exito o en proceso 
			if (estadoTransferService.existeArchivoProcesando(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo())) {
				LOGGER.info( "idArchivo " + archivoVO.getClaveArchivo()+ " El proceso ya esta en ejecución " );
				throw new BusinessException (archivoVO, 40,"El proceso ya esta en ejecución idArchivo: " + archivoVO.getClaveArchivo());
			}

			this.obtenerListaDeHijos(archivoVO);

			estadoTransferService.insertarEstadoTransfer(archivoVO, Constantes.EDOTRAN_EN_PROCESO);

			this.validaExisteArchivoEnRutaLocal(archivoVO);

			this.descargarArchivoGenerico(archivoVO);

			this.borraInfoActualGenerico(archivoVO);

			switch (archivoVO.getClaveArchivo()) {

			case Constantes.FANVIT_SECURITY:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.FANVIT_SECURITY_CUST:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.FANVIT_PUT_CALL:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.FANVIT_SECURITY_RATING:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.INFOTESO_POSITION:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.INFOTESO_FUND:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.FANVIT_POSITION:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.FANVIT_FUND:
				fanvitSecurityService.procesarFANVIT_SECURITY(archivoVO, archivoVO.getArchivoPadre(), archivoVO.getStrFechaArchivo(), archivoVO.getClaveArchivo(), this);

				break;
			case Constantes.M_Cambios_ACC:
				mNotasEFService.procesaMatriz(archivoVO);
				break;

			case Constantes.MDER:
				mNotasEFService.procesa1011(archivoVO);
				break;

			case Constantes.MIND:
				mNotasEFService.procesaMatriz(archivoVO);
				break;

			case Constantes.MV:
				mNotasEFService.procesaMatriz(archivoVO);
				break;

			case Constantes.MVR:
				mNotasEFService.procesaMVR(archivoVO);
				break;

			case Constantes.VD_PRO:
				vectorAnaliticoMDService.procesar_1021(archivoVO);	
				break;

			case Constantes.MATRIX_NOTAS:
				mNotasEFService.gestionaInsert(archivoVO.getArchivoPadre(), archivoVO.getNombreTabla(), archivoVO.getColumnasNum(), archivoVO.getStrFechaArchivo(),
						archivoVO.getClaveArchivo(), "val");
				break;

			case Constantes.FONDO_PRECIO_CARGA:
				//fondoPrecioCargaService.procesaFondoPrecioCarga(archivoVO);
				fondoPrecioCargaService.gestionaInsert_fondo_precio(archivoVO, this);
				break;

			case Constantes.DIVIDENDOS:
				dividendosService.insertarDividendos(archivoVO, this);
				break;

			case Constantes.CONCENTRADO_BROKERS:
				concentradoBrokersService.gestionaInsert(archivoVO, this);
				break;

			case Constantes.DURACION_SOBRE_TASAS:
				duracionSobretasasService.gestionaInsert(archivoVO, this);
				break;

			case Constantes.CURVAS:
				curvasService.procesar(archivoVO, this);	
				break;

			case Constantes.VECTOR_ANALITICO:
				vectorAnaliticoMDService.procesar_1019(archivoVO);	

				break;

			case Constantes.VECTOR_ANALITICO_24H:
				vectorAnaliticoMDService.procesar_1020(archivoVO);	
				break;

			case Constantes.TASAS_PREVIAS:
				vectorAnaliticoMDService.procesar_1018(archivoVO);
				break;

			case Constantes.ROTACION_SI:
				vectorAnaliticoMDService.procesar(archivoVO, 2, "", this);
				break;

			case Constantes.RESUMEN_MERCADO:
				vectorAnaliticoMDService.procesar_1016(archivoVO);
				break;

			case Constantes.BURSATILIDAD_CIRCULACION_HA:
				bursatilidadService.gestionaInsert(archivoVO, this);
				break;

			case Constantes.BASE_GUBERNAMENTAL:
				vectorAnaliticoMDService.procesar(archivoVO, 1,"", this);
				break;

			case Constantes.CARACTERISTICAS_EUROBONOS:
				vectorAnaliticoMDService.procesar(archivoVO, 1,"", this);
				break;

			case Constantes.BASE_CORPORATIVA:
				vectorAnaliticoMDService.procesar(archivoVO, 1,"", this);
				break;

			case Constantes.BASE_BANCARIA:
				vectorAnaliticoMDService.procesar(archivoVO, 1,"", this);
				break;

			case Constantes.CALC_FLUJOS:
				//vectorAnaliticoMDService.procesar(archivoVO, 1,"", this);
				vectorAnaliticoMDService.procesar_1009(archivoVO);
				break;

			case Constantes.VECTOR_ANALITICO_MD_PIP:
				vectorAnaliticoMDService.procesar(archivoVO, 0,"", this);	
				break;

			case Constantes.VECTOR_ANALITICO_24H_PIP:
				vectorAnaliticoMDService.procesar(archivoVO, 0,"", this);	
				break;

			case Constantes.DETALLE_BALANZA:
				detalleBalanzaService.gestionaInsert(archivoVO, archivoVO.getListaArchivoVO(), null, archivoVO.getReProceso(), this);
				break;

			case Constantes.CARTERA_TESORERIA:
				carteraTesoreriaService.gestionaInsert(archivoVO, this);
				break;

			case Constantes.FONDO_CARTERA:
				fondoCarteraService.gestionaInsert_fondo_cartera(archivoVO, this);
				break;

			case Constantes.DERECHOS_APLICADOS:
				derechosAplicadosService.gestionaInsert(archivoVO, archivoVO.getListaArchivoVO(), archivoVO.getReProceso(), this);

				break;
			case Constantes.MOVIMIENTOS_COVAF:
				cargaMovimientosCovafService.procesaMovimientosCovaf(archivoVO, this);
				break;

			case Constantes.POSITION_COVAF:
				cargaMovimientosCovafService.gestionaPosition(archivoVO, archivoVO.getReProceso(), this);
				break;

			case Constantes.CARTERA_LIQUIDADA_COVAF:
				carteraLiquidadaService.gestionaInsert(archivoVO, this);
				break;

			case Constantes.CARTERA_LIQUIDADA_CUSTODIO:
				carteraLiquidadaService.gestionaInsert(archivoVO, this);
				break;

			default:
				LOGGER.info("Numero de proceso no encontrado");
				throw new BusinessException (null, 1, "Numero de proceso no encontrado");
			}
			estadoTransferService.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(), Constantes.EDOTRAN_CARGAEXITOSA);
			LOGGER.debug("actualiza con exito");
			//Borrado de archivos que se procesaron con exito
			this.eliminaArchivoDeLocalGenerico(archivoVO);
			LOGGER.debug("eliminar archivo de local ");

			//borrar historico, aplica para matrices
			this.borraInfoHistoricoGenerico(archivoVO);
			LOGGER.debug("borra info historico generico");



		
		} catch (Exception e) {
			estadoTransferService.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(), Constantes.EDOTRAN_FINALIZA_INCOMPLETO);
			this.eliminaArchivoDeLocalGenerico(archivoVO);

			//Eliminar los archivos de matrices con error
			if(archivoVO.getClaveArchivo() == Constantes.M_Cambios_ACC || archivoVO.getClaveArchivo() == Constantes.MIND || archivoVO.getClaveArchivo() == Constantes.MV ||archivoVO.getClaveArchivo() == Constantes.MVR) {
				txtBulkCopyImput.deleteBulkFile(archivoVO);
			}
			//Archivos sin descargar de ruta origen
			if(archivoVO.getListAlertaVO() != null) {
				for(AlertaVO lista : archivoVO.getListAlertaVO()) {
					if (lista.getType() == Constantes.EDOTRAN_ARCHIVOSINDESCARGAR && archivoVO.getClaveArchivo().equals(Constantes.FONDO_CARTERA)||archivoVO.getClaveArchivo().equals(Constantes.FONDO_PRECIO_CARGA) ) {
						estadoTransferService.actualizaTopEstadoTransfer(archivoVO.getClaveArchivo(), archivoVO.getStrFechaArchivo(), archivoVO.getNombreArchivo(), Constantes.EDOTRAN_ARCHIVOSINDESCARGAR);

					}
				}
			}
			LOGGER.error("se cacha error general");
			e.printStackTrace();
			
		} 
	}

	@Override
	public List<ArchivoVO> obteneHijosArchivoVOConciliacion(String nombreArchivos){

		List<ArchivoVO>  listaArchivos = archivoDAO.obteneHijosArchivoVOConciliacion(nombreArchivos);

		return listaArchivos;
	}


	@Override
	public List<ArchivoVO> obtenerListaDeHijos(Integer cveArchPadre) {
		List<ArchivoVO>  listaArchivos = archivoDAO.obteneHijosArchivoVO(cveArchPadre);

		return listaArchivos;
	}



}