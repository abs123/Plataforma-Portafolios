package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.PortafolioMovimientoDerivadosAIMRepository;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosAIMService;

@Service("portafolioMovimientoDerivadosAIMService")
@Transactional
public class PortafolioMovimientoDerivadosAIMServiceImpl implements PortafolioMovimientoDerivadosAIMService {

	@Autowired
	PortafolioMovimientoDerivadosAIMRepository portafolioMovimientoDerivadosAIMRepository;
	
	public PortafolioMovimientoDerivadosAIM savePortafolioMovimientoDerivadosAIM(PortafolioMovimientoDerivadosAIM movimiento) {
		movimiento = portafolioMovimientoDerivadosAIMRepository.save(movimiento);
		return movimiento;
	}

	@Override
	public void deleteAllPortafolioMovimientoDerivadosAIMByFechaSistema(Date fechaOperacion) {
		portafolioMovimientoDerivadosAIMRepository.deleteAllByFechaSistemaAndLinea(fechaOperacion);	
	}

	@Override
	public PortafolioMovimientoDerivadosAIM findByIdCrims(Long idCrims) {
		return portafolioMovimientoDerivadosAIMRepository.findByIdCrims(idCrims);	
	}

	@Override
	public List<PortafolioMovimientoDerivadosAIM> findByFechaOperacionAndLineaNotNull(Date fechaOperacion) {
		// TODO Auto-generated method stub
		return portafolioMovimientoDerivadosAIMRepository.findByFechaOperacionAndLineaNotNull(fechaOperacion);
	}

	@Override
	public PortafolioMovimientoDerivadosAIM findByCvePizarraFondo(String  cvePizarraFondo, String tipoValor, String contraparte, String moneda, Date fechaOperacion) {
		return portafolioMovimientoDerivadosAIMRepository.findByCvePizarraFondoAndTipoValorAndContraparteAndMonedaAndFechaOperacionAndIdCrims(cvePizarraFondo, 
				tipoValor, contraparte, moneda, fechaOperacion, 0l);	
	}

	@Override
	public void actualizarTipoCambioByFecha(Double tipoCambio, Date fechaOperacion) {
		portafolioMovimientoDerivadosAIMRepository.actualizarTipoCambio(tipoCambio, fechaOperacion);
	}

	@Override
	public List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsIn(Date  fechaOperacion, Short identificadorModulo, List<Long> idsCrims) {
		return portafolioMovimientoDerivadosAIMRepository.findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsIn(fechaOperacion, identificadorModulo, idsCrims);
	}

	@Override
	public List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(Date  fechaOperacion, Short identificadorModulo, Long idsCrims, String[] estatus, String moneda) {
		return portafolioMovimientoDerivadosAIMRepository.findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(fechaOperacion, identificadorModulo, idsCrims, estatus, moneda);
	}
	
	
	@Override
	public List<PortafolioMovimientoDerivadosAIM> findMovimientosByFechaOperacionAndMonedaAndTipoCambio(Date  fechaOperacion) {
		return portafolioMovimientoDerivadosAIMRepository.findMovimientosByFechaOperacionAndMonedaAndTipoCambio(fechaOperacion);
	}

	
	@Override
	public List<PortafolioMovimientoDerivadosAIM> findAllEnvioCovafModulo8(Date fechaOperacion) {
		List<String> status = new ArrayList<String>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		return portafolioMovimientoDerivadosAIMRepository.findByFechaOperacionAndIdentificadorModuloAndStatusNotInOrderById(fechaOperacion, (short) 8,status);
	}

	@Override
	public List<PortafolioMovimientoDerivadosAIM> findAllEnvioCovafModulo20(Date fechaOperacion) {
		List<String> status = new ArrayList<String>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		return portafolioMovimientoDerivadosAIMRepository.findByFechaOperacionAndIdentificadorModuloAndStatusNotInOrderById(fechaOperacion, (short) 20,status);
	}
	
	

}
