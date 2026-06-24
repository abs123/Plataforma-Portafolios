package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.BitacoraOperaciones;

public interface MonitoreoOrdenesDAO {

	List<BitacoraOperaciones> obtenerMonitoreoOrdenes(Integer idEstatus);

}
