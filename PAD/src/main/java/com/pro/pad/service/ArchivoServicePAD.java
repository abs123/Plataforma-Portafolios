package com.pro.pad.service;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import com.pro.base.vo.ArchivoPADVO;

public interface ArchivoServicePAD {

	public void guardar (ArchivoPADVO archivoVO);
	
	public List<ArchivoPADVO> obtenerArchivoVOActivos ();
	
	public void ejecutarProcesos() ;
	
	public Integer tamanioArchivo (ArchivoPADVO archivoVO) throws IOException;
	
	public void bajaLogicaArchivo(BigInteger idArchivo) ;
	
	public boolean existeArchivoLocal (String rutaLocal, String nombreOrigen);
	
	public List<String> reprocesaAcronimoDesdeFecha(List<ArchivoPADVO> listArchivoPADVO, Date fecha,Integer idUsuario ) ;
	
	public String verificarProcesoCopiadoPADDesdeFecha(Date fechaInicial ) ;
	
	public List<String> ejecutarReproceso(Date fechaProceso, Integer idUsuario);

	public ArchivoPADVO obtenerArchivoPADActivoPorAcronimo(String acronimo);

	List<ArchivoPADVO> obtenerArchivosPADXFuenteDatos(BigInteger idFuenteDatos);

	List<String> reprocesaAcronimoDesdeFechaXFuenteDatos(Date fecha, Integer idUsuario);
}
