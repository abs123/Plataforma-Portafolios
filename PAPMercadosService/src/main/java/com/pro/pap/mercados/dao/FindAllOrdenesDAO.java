package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.PortafolioMovimiento;

public interface FindAllOrdenesDAO   {

	List<BitacoraOperaciones> findAllOrdenes(BitacoraOperaciones objBitacoraOperaciones);

	List<BitacoraOperaciones> obtenerFechaLiquidacion(Date fechaLiquidacion, Byte idEstatus);

	

	List<BitacoraOperaciones> obtenerLogBitacora(Long idOrdenCrims);

}
