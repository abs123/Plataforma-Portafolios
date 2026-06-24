package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface BitacoraOperacionesDAO  {

	Boolean actualizaEstatus(PortafolioMovimientoVO portafoliMovimientoVO);
	
	public List<BitacoraOperaciones> obtenOperacionParaCierreEnTiempo(Date fecha)throws Exception;
	public List<BitacoraOperaciones> obtenOperacionParaCierreEnProrroga(Date fecha)throws Exception;
	

	public List<BitacoraOperaciones> obtenNotificacionesEnTiempo(Date fecha)throws Exception;
	public List<BitacoraOperaciones> obtenNotificacionesEnProrroga(Date fecha)throws Exception;

	BitacoraOperaciones obtenerOrden(Long idOrdenCrims);

	public boolean validarSolicitudProrroga (Long idOrdenCrims);


	
}
