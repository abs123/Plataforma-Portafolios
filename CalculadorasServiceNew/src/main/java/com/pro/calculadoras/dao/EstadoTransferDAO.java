package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import com.pro.base.service.impl.BusinessException;
import com.pro.calculadoras.model.EstadoTransfer;

public interface EstadoTransferDAO {
	
	List<EstadoTransfer> obtenerEstadosPorFechaArchivo(Date fechaArchivo);

	public boolean existeArchivoProcesando(int ct_arch_cve, String fecha) throws  BusinessException;

	public boolean existeArchivoParcialmente(int ct_arch_cve, String fecha);
	
}
