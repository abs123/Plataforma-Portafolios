package com.pro.calculadoras.utils;

/*
 * Clase DTO de  tabla de transferencia de archivos
 * version 1.0
 * author MSF
 */
public class CtArchivo {
	private String archivopadre;
	 private String extension;
	 private String indicador;
	 private String nombrettabla;
	 private int columnasnum;
	 private int ct_arch_cve;
	 private String nombrearchivo;
	 
	 public String getArchivopadre() {
		return archivopadre;
	}
	public void setArchivopadre(String archivopadre) {
		this.archivopadre = archivopadre;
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
	public String getNombrettabla() {
		return nombrettabla;
	}
	public void setNombrettabla(String nombrettabla) {
		this.nombrettabla = nombrettabla;
	}
	public int getColumnasnum() {
		return columnasnum;
	}
	public void setColumnasnum(int columnasnum) {
		this.columnasnum = columnasnum;
	}
	public int getCt_arch_cve() {
		return ct_arch_cve;
	}
	public void setCt_arch_cve(int ct_arch_cve) {
		this.ct_arch_cve = ct_arch_cve;
	}
	public String getNombrearchivo() {
		return nombrearchivo;
	}
	public void setNombrearchivo(String nombrearchivo) {
		this.nombrearchivo = nombrearchivo;
	}

}
