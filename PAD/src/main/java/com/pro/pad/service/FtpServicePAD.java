package com.pro.pad.service;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import com.pro.base.service.FtpServiceBase;
import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoPADVO;
import com.pro.base.vo.FuenteDatosVO;


public interface FtpServicePAD extends FtpServiceBase{

	public boolean existeArchivo(String strRuta, String nombre, BigInteger origen,FuenteDatosVO fuenteDatosVO );
	
	public boolean descargaArchivo(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO)throws BusinessException , IOException;
	
	public boolean subeArchivoDesdeOrigen(String origen, String destino, BigInteger origenFtp,FuenteDatosVO fuenteDatosVO) throws BusinessException;
	
	
	public boolean validarExistenciaPorConexionSFTPOrigen (List<ArchivoPADVO> lstArchivos,FuenteDatosVO fuenteDatosVO);
	public boolean validarExistenciaPorConexionSFTPDestino (List<ArchivoPADVO> lstArchivos,FuenteDatosVO fuenteDatosVO);
	public boolean descargaArchivoPorConexionSFTP (List<ArchivoPADVO> lstArchivos,FuenteDatosVO fuenteDatosVO)throws BusinessException;
	public boolean subeArchivoLocalDestinoPorConexionSFTP(List<ArchivoPADVO> lstArchivos,FuenteDatosVO fuenteDatosVO) throws BusinessException;


	public void subeConciliacionPAD(Date fechaCalculada,String ruta, String nombre,FuenteDatosVO fuenteDatosVO); 
	
	
}
