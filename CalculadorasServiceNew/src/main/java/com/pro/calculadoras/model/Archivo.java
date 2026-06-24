package com.pro.calculadoras.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name="ct_archivos")
public class Archivo {

	public Archivo(Integer claveArchivo) {
		super();
		this.claveArchivo = claveArchivo;
	}

	public Archivo() {
	}

	@Id
	@Column(name = "ct_arch_cve")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer claveArchivo;

	@Column(name = "archivopadre")
	private String archivoPadre;

	@Column(name = "nombrearchivo")
	private String nombreArchivo;

	@Column(name = "nombrettabla")
	private String nombreTabla;

	@Column(name = "columnasarchivo")
	private String columnasArchivo;

	@Column(name = "columnastabla")
	private String columnasTabla;

	@Column(name = "numerofilas")
	private Float numeroFilas;

	@Column(name = "comentario")
	private String comentario;

	@Column(name = "extension")
	private String extension;

	@Column(name = "indicador")
	private String indicador;

	@Column(name = "columnasnum")
	private Integer columnasNum;

	@Column(name = "historico")
	private String historico;

	@Column(name = "activo")
	private Integer activo;
	
	@Column(name = "fondo")
	private String fondo;

	@Column(name = "diasdiferencia")
	private Integer diferenciaDias;

	@Column(name = "activoWar")
	private Boolean activoWar;

	@Column(name = "activo_def")
	private Boolean activoDef;

	@Column(name = "cve_padre")
	private Integer claveArchivoPadre;

	@Temporal(TemporalType.TIME)
	@Column(name = "hora_inicio")
	private Date horaInicio;

	@Temporal(TemporalType.TIME)
	@Column(name = "hora_fin")
	private Date horaFin;

	@Column(name = "ftp_origen")
	private Integer ftpOrigen;
	@Column(name = "ruta_descarga")
	private String rutaDescarga;
	
	@Column(name = "sftp_proveedor")
	private String sftpProveedor;
	
	/*@Column(name = "ruta_origen")
	private String rutaOrigen;
	*/
	//Estas columnas no existen en la tabla de QA
	/*@Column(name = "ruta_destino")
	private String rutaDestino;
	
	@Column(name = "extension_nombre_archivo")
	private String extensionNombreArchivo;
	*/
	public String getFondo() {
		return fondo;
	}

	public void setFondo(String fondo) {
		this.fondo = fondo;
	}
	@Column(name = "clase_activo")
	private String claseActivo;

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


	public Integer getActivo() {
		return activo;
	}

	public void setActivo(Integer activo) {
		this.activo = activo;
	}

	public Boolean getActivoDef() {
		return activoDef;
	}

	public void setActivoDef(Boolean activoDef) {
		this.activoDef = activoDef;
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

	public Integer getClaveArchivoPadre() {
		return claveArchivoPadre;
	}

	public void setClaveArchivoPadre(Integer claveArchivoPadre) {
		this.claveArchivoPadre = claveArchivoPadre;
	}

	public Date getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(Date horaInicio) {
		this.horaInicio = horaInicio;
	}

	public Date getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(Date horaFin) {
		this.horaFin = horaFin;
	}

	public Integer getFtpOrigen() {
		return ftpOrigen;
	}

	public void setFtpOrigen(Integer ftpOrigen) {
		this.ftpOrigen = ftpOrigen;
	}

	/*public String getRutaOrigen() {
		return rutaOrigen;
	}

	public void setRutaOrigen(String rutaOrigen) {
		this.rutaOrigen = rutaOrigen;
	}

	public String getRutaDestino() {
		return rutaDestino;
	}

	public void setRutaDestino(String rutaDestino) {
		this.rutaDestino = rutaDestino;
	}

	public String getExtensionNombreArchivo() {
		return extensionNombreArchivo;
	}

	public void setExtensionNombreArchivo(String extensionNombreArchivo) {
		this.extensionNombreArchivo = extensionNombreArchivo;
	}
	*/
	public String getRutaDescarga() {
		return rutaDescarga;
	}
	public void setRutaDescarga(String rutaDescarga) {
		this.rutaDescarga = rutaDescarga;
	}

	public void setRutaArchivo(String rutaDescarga) {
		this.rutaDescarga = rutaDescarga;
	}
	public String getClaseActivo() {
		return claseActivo;
	}

	public void setClaseActivo(String claseActivo) {
		this.claseActivo = claseActivo;
	}

	public String getSftpProveedor() {
		return sftpProveedor;
	}

	public void setSftpProveedor(String sftpProveedor) {
		this.sftpProveedor = sftpProveedor;
	}
	
	

}
