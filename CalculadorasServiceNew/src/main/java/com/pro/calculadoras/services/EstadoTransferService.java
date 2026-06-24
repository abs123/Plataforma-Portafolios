package com.pro.calculadoras.services;

import com.pro.base.service.impl.BusinessException;
import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.model.EstadoTransfer;
import com.pro.calculadoras.vo.EstadoTransferVO;

public interface EstadoTransferService {

	void insertarEstadoTransfer(ArchivoVO archivoVO, Integer claveEstado);

	Integer insertarEstadoTransfer(EstadoTransferVO estadoTransferVO);

	void actualizarEstadoTransfer(EstadoTransfer estadoTransfer, Integer claveEstado);

	boolean actualizaTopEstadoTransfer(int ct_arch_cve, String fechaArchivo, String nombreArchivo, int estado);

	boolean existeArchivoCargadoExitosamente(int ct_arch_cve, String fecha, String txtBursatilidad)
			throws BusinessException;

	boolean existeArchivoProcesando(int ct_arch_cve, String fecha) throws BusinessException;

	boolean existeArchivoCargadoParcialmente(int ct_arch_cve, String fecha) throws BusinessException;

}
