package com.pro.base.vo;

import java.io.InputStream;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;



public class ArchivoVO {

	private Integer claveArchivo;
	private String archivoPadre;
	private String nombreArchivo;
	private String nombreTabla;
	
	private String columnasArchivo;
	private String columnasTabla;
	private Float numeroFilas;
	private String comentario;

	private String extension;
	private String indicador;
	private Integer columnasNum;
	private String historico;
	
	private Boolean activo;
	private Boolean activoDef;
	private Integer diferenciaDias;
	private Boolean activoWar;
	private Time horaInicio;
	private Time horaFin;
	private Integer cvePadre;
	private Integer ftpOrigen;
	private String strFechaArchivo;
	private Date dateFechaArchivo;
	private String extensionNombreArchivo;
	private String claseActivo;
	private String rutaDescarga;
	private String fondo;
	private Boolean reProceso;
	private Integer idError;
	private String errorDesc;
	private String ftpNombre;
	private Integer existeOrigen;
	private Boolean existeEnElOrigen;
	private Boolean existeEnRutaLocal;
	private Integer estatusCarga;
	private Date dataFechaArchivo1;
	private Boolean tieneHijos;
	private String rutaLocal;
	private List<ArchivoVO> listaArchivoVO;
	private List<AlertaVO> listAlertaVO;
	private List<ArchivoVO> listaHijosArchivoVO;
	private String sftpProveedor;

	public Boolean getExisteEnRutaLocal() {
		return existeEnRutaLocal;
	}

	public void setExisteEnRutaLocal(Boolean existeEnRutaLocal) {
		this.existeEnRutaLocal = existeEnRutaLocal;
	}

	public Boolean getExisteEnElOrigen() {
		return existeEnElOrigen;
	}

	public void setExisteEnElOrigen(Boolean existeEnElOrigen) {
		this.existeEnElOrigen = existeEnElOrigen;
	}

	public Date getDataFechaArchivo1() {
		return dataFechaArchivo1;
	}

	public void setDataFechaArchivo1(Date dataFechaArchivo1) {
		this.dataFechaArchivo1 = dataFechaArchivo1;
	}

	public Integer getIdError() {
		return idError;
	}

	public void setIdError(Integer idError) {
		this.idError = idError;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public Boolean getReProceso() {
		return reProceso;
	}

	public void setReProceso(Boolean reProceso) {
		this.reProceso = reProceso;
	}

	public Boolean getActivoDef() {
		return activoDef;
	}

	public void setActivoDef(Boolean activo_def) {
		this.activoDef = activo_def;
	}
	
	private InputStream archivoDropbox;
	
	public ArchivoVO() {
		super();	
	}
	
	public ArchivoVO(Integer claveArchivo, String nombreArchivo, String extension, String nombreTabla ) {
		this.claveArchivo = claveArchivo;
		this.nombreArchivo = nombreArchivo;
		this.extension = extension;
		this.nombreTabla = nombreTabla;
	}

	public Integer getClaveArchivo() {
		return claveArchivo;
	}

	public void setClaveArchivo(Integer claveArchivo) {
		this.claveArchivo = claveArchivo;
	}

	public String getArchivoPadre() {
		return archivoPadre;
	}

	public void setArchivoPadre(String archivoPadre) {
		this.archivoPadre = archivoPadre;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getNombreTabla() {
		return nombreTabla;
	}

	public void setNombreTabla(String nombreTabla) {
		this.nombreTabla = nombreTabla;
	}

	public String getColumnasArchivo() {
		return columnasArchivo;
	}

	public void setColumnasArchivo(String columnasArchivo) {
		this.columnasArchivo = columnasArchivo;
	}

	public String getColumnasTabla() {
		return columnasTabla;
	}

	public void setColumnasTabla(String columnasTabla) {
		this.columnasTabla = columnasTabla;
	}

	public Float getNumeroFilas() {
		return numeroFilas;
	}

	public void setNumeroFilas(Float numeroFilas) {
		this.numeroFilas = numeroFilas;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getIndicador() {
		return indicador;
	}

	public void setIndicador(String indicador) {
		this.indicador = indicador;
	}

	public Integer getColumnasNum() {
		return columnasNum;
	}

	public void setColumnasNum(Integer columnasNum) {
		this.columnasNum = columnasNum;
	}

	public String getHistorico() {
		return historico;
	}

	public void setHistorico(String historico) {
		this.historico = historico;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	public Integer getDiferenciaDias() {
		return diferenciaDias;
	}

	public void setDiferenciaDias(Integer diferenciaDias) {
		this.diferenciaDias = diferenciaDias;
	}
	
	public Boolean getActivoWar() {
		return activoWar;
	}

	public void setActivoWar(Boolean activoWar) {
		this.activoWar = activoWar;
	}
	
	public InputStream getArchivoDropbox() {
		return archivoDropbox;
	}

	public void setArchivoDropbox(InputStream archivoDropbox) {
		this.archivoDropbox = archivoDropbox;
	}

	public Time getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(Time horaInicio) {
		this.horaInicio = horaInicio;
	}

	public Time getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(Time horaFin) {
		this.horaFin = horaFin;
	}

	public Integer getFtpOrigen() {
		return ftpOrigen;
	}

	public void setFtpOrigen(Integer ftpOrigen) {
		this.ftpOrigen = ftpOrigen;
	}
	
	public String getFtpNombre() {
		return ftpNombre;
	}

	public void setFtpNombre(String ftpNombre) {
		this.ftpNombre = ftpNombre;
	}

	public String getStrFechaArchivo() {
		return strFechaArchivo;
	}

	public void setStrFechaArchivo(String strFechaArchivo) {
		this.strFechaArchivo = strFechaArchivo;
	}

	public Date getDateFechaArchivo() {
		return dateFechaArchivo;
	}
	

	public String getExtensionNombreArchivo() {
		return extensionNombreArchivo;
	}

	public void setExtensionNombreArchivo(String extensionNombreArchivo) {
		this.extensionNombreArchivo = extensionNombreArchivo;
	}

	public String getClaseActivo() {
		return claseActivo;
	}

	public void setClaseActivo(String claseActivo) {
		this.claseActivo = claseActivo;
	}
	
	public Integer getCvePadre() {
		return cvePadre;
	}

	public void setCvePadre(Integer cvePadre) {
		this.cvePadre = cvePadre;
	}
	
	public String getRutaDescarga() {
		return rutaDescarga;
	}

	public void setRutaDescarga(String rutaDescarga) {
		this.rutaDescarga = rutaDescarga;
	}

	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}
	
	public void setDateFechaArchivo(Date dateFechaArchivo) {
		SimpleDateFormat formatoFecha =  new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));	
		this.setStrFechaArchivo(formatoFecha.format(dateFechaArchivo));
		this.dateFechaArchivo = dateFechaArchivo;
	}
	
	public Integer getExisteOrigen() {
		return existeOrigen;
	}

	public void setExisteOrigen(Integer existeOrigen) {
		this.existeOrigen = existeOrigen;
	}

	public Integer getEstatusCarga() {
		return estatusCarga;
	}

	public void setEstatusCarga(Integer estatusCarga) {
		this.estatusCarga = estatusCarga;
	}

	public Boolean getTieneHijos() {
		return tieneHijos;
	}

	public void setTieneHijos(Boolean tieneHijos) {
		this.tieneHijos = tieneHijos;
	}
	
	public String getRutaLocal() {
		return rutaLocal;
	}

	public void setRutaLocal(String rutaLocal) {
		this.rutaLocal = rutaLocal;
	}

	public List<ArchivoVO> getListaArchivoVO() {
		return listaArchivoVO;
	}

	public void setListaArchivoVO(List<ArchivoVO> listaArchivoVO) {
		this.listaArchivoVO = listaArchivoVO;
	}

	public List<AlertaVO> getListAlertaVO() {
		return listAlertaVO;
	}

	public void setListAlertaVO(List<AlertaVO> listAlertaVO) {
		this.listAlertaVO = listAlertaVO;
	}

	public List<ArchivoVO> getListaHijosArchivoVO() {
		return listaHijosArchivoVO;
	}

	public void setListaHijosArchivoVO(List<ArchivoVO> listaHijosArchivoVO) {
		this.listaHijosArchivoVO = listaHijosArchivoVO;
	}

	public String getSftpProveedor() {
		return sftpProveedor;
	}

	public void setSftpProveedor(String sftpProveedor) {
		this.sftpProveedor = sftpProveedor;
	}

	@Override
	public String toString() {
		return "ArchivoVO [claveArchivo=" + claveArchivo + ", archivoPadre=" + archivoPadre + ", nombreArchivo="
				+ nombreArchivo + ", nombreTabla=" + nombreTabla + ", columnasArchivo=" + columnasArchivo
				+ ", columnasTabla=" + columnasTabla + ", numeroFilas=" + numeroFilas + ", comentario=" + comentario
				+ ", extension=" + extension + ", indicador=" + indicador + ", columnasNum=" + columnasNum
				+ ", historico=" + historico + ", activo=" + activo + ", activoDef=" + activoDef + ", diferenciaDias="
				+ diferenciaDias + ", activoWar=" + activoWar + ", horaInicio=" + horaInicio + ", horaFin=" + horaFin
				+ ", cvePadre=" + cvePadre + ", ftpOrigen=" + ftpOrigen + ", strFechaArchivo=" + strFechaArchivo
				+ ", dateFechaArchivo=" + dateFechaArchivo + ", extensionNombreArchivo=" + extensionNombreArchivo
				+ ", claseActivo=" + claseActivo + ", rutaDescarga=" + rutaDescarga + ", fondo=" + fondo
				+ ", reProceso=" + reProceso + ", idError=" + idError + ", errorDesc=" + errorDesc + ", ftpNombre="
				+ ftpNombre + ", existeOrigen=" + existeOrigen + ", estatusCarga=" + estatusCarga
				+ ", dataFechaArchivo1=" + dataFechaArchivo1 + ", tieneHijos=" + tieneHijos + ", rutaLocal=" + rutaLocal
				+ ", listaArchivoVO=" + listaArchivoVO + ", listAlertaVO=" + listAlertaVO + ", listaHijosArchivoVO="
				+ listaHijosArchivoVO + ", archivoDropbox=" + archivoDropbox + "]";
	}

	


	
}
