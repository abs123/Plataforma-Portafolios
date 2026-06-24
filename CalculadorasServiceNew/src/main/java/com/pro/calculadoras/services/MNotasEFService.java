package com.pro.calculadoras.services;

import java.io.FileNotFoundException;
import java.io.IOException;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;

public interface MNotasEFService {
	
	public void gestionaInsert(String nombre, String tabla,	int columnas, String fecha, int ct_arch_cve,String extension);
	
	public boolean insertaTablaPS(String nombrearchLoc, String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha) throws FileNotFoundException;
	
	public String[][] getFechas(String nombrearchLoc) throws FileNotFoundException;

	void gestionaInsert1011(ArchivoVO archivoVO) throws BusinessException;

	void crearNuevoArchivoMV1013(ArchivoVO archivoVO) throws BusinessException, IOException;
	
	void escribeBulkFile_1013(ArchivoVO archivoVO);

	void escribeBulkFile_1014(ArchivoVO archivoVO) throws BusinessException;

	void procesaMVR(ArchivoVO archivoVO);

	void procesaMatriz(ArchivoVO archivoVO) throws BusinessException;

	void procesa1011(ArchivoVO archivoVO) throws BusinessException;

	void gestionaInsertMATRIX_NOTAS_AAAAMMDD(String nombreCorto, String tabla, int columnas, String fecha,
			int ct_arch_cve, String extension, String[][] fechas, ArchivoVO archivoVO, ArchivoService archivoService);

	
}
