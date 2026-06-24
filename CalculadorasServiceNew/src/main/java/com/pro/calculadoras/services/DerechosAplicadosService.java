package com.pro.calculadoras.services;

import java.util.Date;
import java.util.List;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.vo.DerechosAplicadosVO;

public interface DerechosAplicadosService {
	
	boolean insertaTablaDerechos(String array[][], String tabla,int columnas, int ct_arch_cve,String archnomreal,String fecha, String fondo);
	
	List<DerechosAplicadosVO> consultaRegistros(Date fechaArchivo, String fondo);

	Integer gestionaInsert(ArchivoVO archivoVO, List<ArchivoVO> subprocesos, Boolean reproceso,
			ArchivoService archivoService) throws BusinessException;

}
