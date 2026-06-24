package com.pro.calculadoras.services;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.web.multipart.MultipartFile;

import com.jcraft.jsch.SftpException;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.vo.TipoCurvasVO;

public interface ArchivoService {
	
	boolean descargaArchivo(ArchivoVO archivoVO);
	
	ArchivoVO descargaArchivo(ArchivoVO archivoVO, boolean borrarInfoCargada, int ftpOrgen, String txtBursatilidadABuscar);

	ArchivoVO descargaArchivo(ArchivoVO procesoArchivo, boolean reproceso);
	
	ArchivoVO descargaArchivoProceso(ArchivoVO proceso, Boolean reproceso, Boolean forzar);
	
	boolean descargaArchivoF24(ArchivoVO archivoVO);
	
	public boolean validaExisteSemaforoSftp(ArchivoVO archivoVO) ;

	
	List<ArchivoVO> obtenerPadresporOrigenActivos(String sftpProveedor);

	List<ArchivoVO> getArchivosSubrocesos(Integer claveArchivo);

	void fileSave(MultipartFile file, Path root);

	ArchivoVO getEstatusCargaArchivoVO(ArchivoVO archivoVO);

	ArchivoVO getArchivoVO(int parseInt);
	
	boolean descargaAnyDate(String nombre, String extension, String fecha, int ftpOrgen, Integer claveArchivo, String ruta);
	
	boolean descargaAnyDateSobre(String nombre, String sobreNombre, String extension, String extensionRemote, String fecha, int ftpOrgen,ArchivoVO  archivoVO);

	boolean descargaAnyDateProceso(String nombreArchivo,String fecha,int ftpOrgen, String path, Boolean reproceso, int reintentos,ArchivoVO archivoVO);
	
	boolean descargaAnyDateProceso(ArchivoVO proceso, Boolean reproceso, int reintentos);

	boolean descargaAnyDateF24(String nombre, String fecha, int ftpOrgen, Integer claveArchivo,ArchivoVO archivoVO);

	boolean descargaSecurityMasterCovaf(String nombreArchivo, String fecha, int ftpOrgen, String path, Boolean reproceso, int reintentos,ArchivoVO archivoVO);
	
	void eliminaArchivoDeLocalGenerico(ArchivoVO archivoVO)throws  BusinessException;

	ArchivoVO descargaArchivo(String nombre, String fechaArchivo, int clave, boolean borrarInfoCargada, int ftpValmer, Object object);

	List<ArchivoVO> getArchivosSubprocesos(ArchivoVO archivoVO, Integer cveProceso, String fechaArchivo, Boolean reproceso, Boolean forzar) throws FileNotFoundException;
	
	public String[][] lecturaXLS(String nombre) throws IOException;
	
	public String[][] lecturaXLSX(String nombre,int RowInicio,int totalColumnas,int ColumnaInicio) throws IOException;
	
	public String[][] lecturaXLS_Celdas(String nombre,int rowInicio, int rowTotal,int totalColumnas,int columnaInicio, int ct_arch_cve) throws IOException;
	
	public String[][] lecturaXLS_CeldasFondo(String nombre,int RowInicio,int totalColumnas,int ColumnaInicio);
	
	public String[][] lecturaXLS_CeldasDerechos(String nombre,int RowInicio,int totalColumnas,int ColumnaInicio);
	
	public String[][] lecturaXLS_CeldasDerechos(String nombre, InputStream fileDropbox, int RowInicio, int totalColumnas, int ColumnaInicio);
	
	public String[][] lecturaXLS_Celdas_PorNombre(String nombrePath, int ColumnaInicio, int TotalColumnas, int RowsABrincar,  String NombreFormatoTabla, String columnasXTablaTasasPrevias);
	
	public String[][] lecturaXLSX(String nombre);
	
	public String[][] lecturaCSV(String nombre,int ct_arch_cve,String fechaarch) throws FileNotFoundException;
	
	public String[][] lecturaCSV_PorNombre(String nombre,int ct_arch_cve,String fechaarch, String nombreColumna) throws FileNotFoundException;
	
	public String[][] lecturaTXT(String nombre, int ct_arch_cve,String SplitString);
	
	public List<String[][]> lecturaTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni, int colIni) throws FileNotFoundException;
	
	public String[][] lecturaTXT(String nombre,int ct_arch_cve, String SplitString,String fechaarch) throws FileNotFoundException, Exception;
	
	String[][] lecturaTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni);
	
	public void extraccionZIP(String origen,String destino);

	String[][] lecturaXLS_ResumenMercado(String nombrePath, int ColumnaInicio, int TotalColumnas, int RowsABrincar, String NombreFormatoTabla, String columnasXTablaTasasPrevias);
	
	String[][] lecturaXLSX(XSSFSheet sheet, int rowInicio, int rowFin, int totalColumnas, int ColumnaInicio);
	
	int getNumeroColumnas(XSSFSheet sheet, int rowInicio, int columnaInicio);
	
	String[][] lecturaXLSXEspecific(XSSFSheet sheet, String fecha, int rowInicio, int rowFin, int indexValor, String instrumento, String isin, String precioTeorico, String precioVector, String[][] fechas, Integer totalColumnas);
	
	String[][] lecturaCSV_Curva(String nombre);
	
	public String[][] lecturaXLS(String nombre,int rowInicio, int rowFin,int totalColumnas,int ColumnaInicio);
	
	public String[][] lecturaXLS(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio)
			throws IOException,BusinessException;
	
	public String[][] lecturaXLS_CeldasVectores(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio);
	
	public String[][] lecturaCSV(String nombre, int ct_arch_cve, String fechaarch, int columnas);
	
	String[][] lecturaXLS_Dropbox(String nombre, InputStream fileDropbox, int RowInicio, int totalColumnas, int ColumnaInicio);
	
	String[][] lecturaCSV_Curva(String nombre, ArchivoVO archivoCurva, List<TipoCurvasVO> tipoCurva, List<Integer> plazos);

	String[][] lecturaXLS_CeldasIndeval(String nombre, int RowInicio, int totalColumnas, int ColumnaInicio);
	
	String[][] lecturaSecurityTXT(String nombre, int ct_arch_cve, String SplitString, int rowIni,int columnas);

	void borraInfoActual(String fecha, String tabla, String fondo);
	
	void borraInfoActualCurvas(String fecha, String tabla, Integer cveArchivo);
	
	void borraInfoAnterior(String fecha, String tabla);
	
	String obtenerEstatusDesc(int claveEstado);
	
	void borrarTipoCurvaActual(Integer tipoCurvaCve, Date fechaArchivo);

	List<ArchivoVO> getProcesoAutomatico();
	
	List<String> obtenergruposSFTP();

	void borraInfoActualGenerico(ArchivoVO archivoVO);
	
	public void obtenerListaDeHijos(ArchivoVO archivoVO) throws  BusinessException ;
	
	public void obtenArchivosSubProcesoIndeval(ArchivoVO archivoVO) throws  BusinessException ;

	void borraInfoHistoricoGenerico(ArchivoVO archivoVO);
	
	void  validaExisteArchivoEnRutaLocal(ArchivoVO archivoVO) throws BusinessException;
	
	public void lecturaXLStoTemporal(String nombre)throws BusinessException ;
	
	public void lecturaTemporalToBulkResumenMercados(String nombre)throws BusinessException ;

	ArchivoVO obtenerIndeval(Integer idIndeval, boolean reproceso, String fechaSistema);

	String[][] lecturaXLS_Celdas_fondo_cartera(String nombre, InputStream ins, int RowInicio, int totalColumnas,
			int ColumnaInicio);
	List<ArchivoVO> obtenerTodos(String fecha);

	public ArrayList<String> leeNombreArchivos(String archivosaLeer, ArchivoVO archivoVO );
	
	public boolean existeArchivo(String strRuta, String nombre, ArchivoVO archivoVO);
	
	public boolean copiaArchivo(String origen, String destino, ArchivoVO archivoVO);	

	public boolean borrarArchivoOrigen(ArchivoVO archivoVO)throws  BusinessException;
	
	public boolean descargarArchivoGenerico(ArchivoVO archivoVO)throws  BusinessException;

	public List<ArchivoVO> existeEnGrupoOrigenSftp (ArchivoVO archivoVO)throws  BusinessException, SftpException;
	
	public boolean subirArchivoCIF(InputStream datos, String destino,ArchivoVO archivoVO)throws BusinessException, IOException;

	public boolean eliminarArchivosInactivosCurvas(ArchivoVO archivoVO)throws BusinessException, Throwable;

	void cargarArchivoVOSincrono(ArchivoVO archivoVO) throws BusinessException;

	List<ArchivoVO> obtenerListaDeHijos(Integer cveArchPadre);

	ArchivoVO descargaArchivoDropbox(ArchivoVO proceso);

	List<ArchivoVO> obteneHijosArchivoVOConciliacion(String nombreArchivos);
	
}