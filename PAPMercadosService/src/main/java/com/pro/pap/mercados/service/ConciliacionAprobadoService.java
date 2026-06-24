package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.BitacoraConciliacionVO;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.mercados.vo.CuentaCovaf;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface ConciliacionAprobadoService {
	
	public List<BitacoraConciliacionVO> getAllBitacoraConciliacion() throws Exception;
	
	public BitacoraConciliacionVO getBitacoraConciliacion(Long id) throws Exception;
	
	public List<Conciliacion> getConciliacionDetalle(long id) throws Exception;
	
	public List<CuentaCovaf> getCuentasCovafConciliacionDetalle(long id, String cuentaInfonavit) throws Exception;
	
	public byte[] exportConciliacion2Excel(BitacoraConciliacionVO bitacora) throws Exception;
	
	public Integer getlevetClasif(Conciliacion con);
	
	public Conciliacion getMontosByIdAndCuentas(Long id, String  cuentas) throws Exception;

	public Date getFechaById(Long id);

	String getCuentasByGrupoOrden(int i) throws Exception;

	String getCuentasByCategoria(String categoria) throws Exception;

	Conciliacion getTotalByIdAndCategoria(Long id, String categoria) throws Exception;
	
	public byte[] transformListConciliacion2ExcelFile(List<String> titles, String[] headers, 
			List<Conciliacion> list, List<Conciliacion> listTotales, Long id) throws Exception;

	public List<BitacoraConciliacionVO> obtenerConciliacionFC(Date fechaConciliacion);

	public List<BitacoraConciliacionVO> obtenerConciliacionFA(Date fechaAprobacion);
}

