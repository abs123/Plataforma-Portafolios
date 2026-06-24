package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface BitacoraOperacionesService {
   
	public BitacoraOperacionesVO obtenerOperacion(Long idOrdenCrims);
	public boolean guardarComentario (ComentariosMejorEjecucionVO comentariosMejorEjecucionVO,Long idOrdenCrims);
	
	public ArchivoMejorEjecucionVO cargaArhivoBitacoraMejorEjecucion (MultipartFile file,String username, BitacoraOperacionesVO bitacoraOperacionesVO, String nombreArchivo);
	
	public List<ArchivoMejorEjecucionVO> obtenerListaArchivosMejorEjecucion(Long idCrims);
	public List<ComentariosMejorEjecucionVO> obtenerListaComentarioMejorEjecucion(Long idPortafolioMovimiento);
	public String descargarArchivosZIP(BitacoraOperacionesVO bitacoraOperacionesVO, String username);
	public String descargarArchivo(Long idOrdenCrims,String nombreArchivo, String username);
	public boolean eliminaArchivoLocal(String nombreArchivo);
	void insertaBitacoraMejorEjecucion(BitacoraOperacionesVO bitacoraOperacionesVO);
	public boolean enviaNotificacionesEnTiempo(Date fecha)throws Exception;
	public boolean enviaNotificacionesEnProrroga(Date fecha)throws Exception;
	public boolean cierreOperacionEnTiempo(Date fecha)throws Exception;
	public boolean cierreOperacionEnProrroga(Date fecha)throws Exception;
	
	public boolean validarSolicitudProrroga (Long idOrdenCrims);
		
}
