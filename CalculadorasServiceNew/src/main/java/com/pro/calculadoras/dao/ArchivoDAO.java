package com.pro.calculadoras.dao;

import java.nio.file.Path;
import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.pro.base.vo.ArchivoVO;


public interface ArchivoDAO {

	
	List<ArchivoVO> obteneHijosArchivoVOCurvas(Integer cveArchPadre, String claveArchivos, Date fechaEjecucion);
	
	ArchivoVO obteneHijosArchivoVOIndeval(Integer claveArchivos, Boolean reproceso, String fechaSistema);
	
	List<ArchivoVO> obtenerTodosArchivoVO(String fecha);

	List<ArchivoVO> getProcesoAutomatico();
	
	public void fileSave(MultipartFile file,Path root);

	List<ArchivoVO> obteneHijosArchivoVO(Integer cveArchPadre);
	
	List<ArchivoVO> obteneHijosArchivoVOGmail(Integer cveArchPadre);

	public Integer obtenerEstatusCargaArchivoVO(ArchivoVO archivoVO);
	
	List<String> obtenergruposSFTP();
	
	List<ArchivoVO> obtenerArchivoVOPorProveedor(String sftpProveedor );
	
	public List<ArchivoVO> obteneHijosArchivoVOConciliacion(String procesos);

	ArchivoVO obtenerArchivoVO(Integer claveArchivo);

}
