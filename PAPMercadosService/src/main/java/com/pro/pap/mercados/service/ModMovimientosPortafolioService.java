package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.vo.ModificacionPortafolioVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;


public interface ModMovimientosPortafolioService {
	
	List<ModificacionPortafolioVO> getProtafolioMovimientosByFechaOperacionAndStatus(Date fechaOperacion, String status, String usuario);	
	
	ModificacionPortafolioVO saveModificacionPortafolio(Date fechaSolicitud, Long portafolioMovId, String userName);
	
	ModificacionPortafolioVO saveModificacionPortafolio(Date fechaSolicitud, Double montoSolicitud, Double precioLimpioSolicitud, Long portafolioMovId, String userName);
	
	ModificacionPortafolioVO realizaModificacionMovimiento(ModificacionPortafolioVO movimiento, Date fechaModidficacion, String status, String userName);

	void confirmarOperacion(PortafolioMovimientoVO movimiento);

	void actualizarOperacion(PortafolioMovimientoVO movimientoVO);

	void respaldarOperacionCanceladaCrims(PortafolioMovimiento portafolioMovimiento);
	
}
