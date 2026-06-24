package com.pro.base.service.impl;

import com.pro.base.vo.ArchivoVO;



public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = -7063297207008804579L;
	private int codigo;
	private String descripcion;
	private ArchivoVO archivoVO;

	public BusinessException(int codigo, String descripcion) {
		super(descripcion);
		this.codigo = codigo;
		this.descripcion = descripcion;
	}


	public BusinessException(ArchivoVO archivoVO, int codigo, String descripcion) {
		super(descripcion);
		this.archivoVO = archivoVO;
		this.codigo = codigo;
		this.descripcion = descripcion;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public ArchivoVO getArchivoVO() {
		return archivoVO;
	}

	public void setArchivoVO(ArchivoVO archivoVO) {
		this.archivoVO = archivoVO;
	}

}

