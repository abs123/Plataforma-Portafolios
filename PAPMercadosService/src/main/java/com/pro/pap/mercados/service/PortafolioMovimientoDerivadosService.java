package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.PortafolioMovimientoDerivados;

public interface PortafolioMovimientoDerivadosService {
	
	public PortafolioMovimientoDerivados getPortafolioMovimientoDerivadosById(Long id);
	
	public List<PortafolioMovimientoDerivados> getAllPortafolioMovimientoDerivados();
	
	public PortafolioMovimientoDerivados getPortafolioMovimientoDerivadosByIdCrims(Long idcrims);
	
	public PortafolioMovimientoDerivados savePortafolioMovimientoDerivados(PortafolioMovimientoDerivados port);
	
	public void deletePortafolioMovimientoDerivados(Long id);

	void actualizarTipoCambioByFecha(Double tipoCambio, Date fechaOperacion);

	void generarOperacionesComision(Date fechaCartera, Date fechaOperacion);

	List<PortafolioMovimientoDerivados> findMovimientosByFechaOperacionAndMonedaNominalAndTipoCambioNominal(Date fechaOperacion);
	
	List<PortafolioMovimientoDerivados> findAllEnvioCovafModulo7(Date fechaOperacion);
	
}
