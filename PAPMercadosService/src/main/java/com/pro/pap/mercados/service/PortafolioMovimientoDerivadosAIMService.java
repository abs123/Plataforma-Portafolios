package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;

public interface PortafolioMovimientoDerivadosAIMService {
	public PortafolioMovimientoDerivadosAIM savePortafolioMovimientoDerivadosAIM(PortafolioMovimientoDerivadosAIM movimiento);

	PortafolioMovimientoDerivadosAIM findByIdCrims(Long idCrims);

	List<PortafolioMovimientoDerivadosAIM> findByFechaOperacionAndLineaNotNull(Date fechaOperacion);

	void deleteAllPortafolioMovimientoDerivadosAIMByFechaSistema(Date fechaOperacion);
	
	PortafolioMovimientoDerivadosAIM findByCvePizarraFondo(String cvePizarraFondo, String tipoValor, String contraparte, String moneda, Date fechaOperacion);
	
	public void actualizarTipoCambioByFecha(Double tipoCambio, Date fechaOperacion);
	                                       
	List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsIn(Date fechaOperacion, Short identificadorModulo, List<Long> idsCrims);

	List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndMonedaAndTipoCambio(Date fechaOperacion);
	
	List<PortafolioMovimientoDerivadosAIM> findAllEnvioCovafModulo8(Date fechaOperacion);
	
	List<PortafolioMovimientoDerivadosAIM> findAllEnvioCovafModulo20(Date fechaOperacion);

	List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(
			Date fechaOperacion, Short identificadorModulo, Long idsCrims, String[] estatus, String moneda);
	
}
