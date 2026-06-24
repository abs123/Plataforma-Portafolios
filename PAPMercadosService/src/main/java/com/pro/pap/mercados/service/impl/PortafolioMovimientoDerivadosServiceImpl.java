package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.pap.mercados.dao.PortafolioMovimientoDerivadosJPA;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivados;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosAIMService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosService;

@Service("portafolioMovimientoDerivadosService")
@Transactional
public class PortafolioMovimientoDerivadosServiceImpl implements PortafolioMovimientoDerivadosService {

	private final Short MODULO_SIETE = 7;
	private final Short MODULO_OCHO = 8;

	@Autowired
	PortafolioMovimientoDerivadosJPA portaMovDeriRepo;
	@Autowired
	PortafolioMovimientoDerivadosAIMService portafolioMovimientoDerivadosAIMService;

	public PortafolioMovimientoDerivados getPortafolioMovimientoDerivadosById(Long id) {
		return portaMovDeriRepo.findOne(id);
	}

	public List<PortafolioMovimientoDerivados> getAllPortafolioMovimientoDerivados() {
		return portaMovDeriRepo.findAll();
	}

	public PortafolioMovimientoDerivados getPortafolioMovimientoDerivadosByIdCrims(Long idcrims) {
		return portaMovDeriRepo.findByIdCRIMS(idcrims);
	}

	public PortafolioMovimientoDerivados savePortafolioMovimientoDerivados(PortafolioMovimientoDerivados port) {
		return portaMovDeriRepo.save(port);
	}

	public void deletePortafolioMovimientoDerivados(Long id) {
		portaMovDeriRepo.delete(id);
	}

	@Override
	public void actualizarTipoCambioByFecha(Double tipoCambio, Date fechaOperacion) {
		portaMovDeriRepo.actualizarTipoCambio(tipoCambio, fechaOperacion);

	}

	@Override
	public List<PortafolioMovimientoDerivados> findMovimientosByFechaOperacionAndMonedaNominalAndTipoCambioNominal(Date fechaOperacion) {
		return portaMovDeriRepo.findMovimientosByFechaOperacionAndMonedaNominalAndTipoCambioNominal(fechaOperacion);
	}

	@Override
	public void generarOperacionesComision(Date  fechaCartera, Date fechaOperacion) {
		List<String> listaS = new ArrayList<String>();
		listaS.add("CUSTODIO");
		listaS.add("LIQUIDADA");
		List<PortafolioMovimientoDerivados> listaMovimientoDerivado = portaMovDeriRepo.findMovimientosByFechaOperacionAndIdentificadorModuloAndStatusIn(fechaCartera, MODULO_SIETE, listaS);
		if(listaMovimientoDerivado != null && listaMovimientoDerivado.size() > 0){
			List<Long> lista = new ArrayList<Long>();
			for(PortafolioMovimientoDerivados portafolioMovimientoDerivados : listaMovimientoDerivado){
				lista.add(portafolioMovimientoDerivados.getIdCRIMS());
			}
			List<PortafolioMovimientoDerivadosAIM> listaMovimientoDerivadoAIM = 
					portafolioMovimientoDerivadosAIMService.findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsIn(fechaOperacion, MODULO_OCHO, lista);
			if( listaMovimientoDerivadoAIM == null || listaMovimientoDerivadoAIM.size() <= 0){
				for(PortafolioMovimientoDerivados movimientoDerivado : listaMovimientoDerivado){
					if(movimientoDerivado.getFechaOperacion().before(movimientoDerivado.getFechaLiquidacionComision())){
						PortafolioMovimientoDerivadosAIM nuevoMovimiento = new PortafolioMovimientoDerivadosAIM();
						nuevoMovimiento.setIdentificadorModulo(MODULO_OCHO);
						nuevoMovimiento.setTipoDeSociedad("SI");
						nuevoMovimiento.setCvePizarraFondo(movimientoDerivado.getCvePizarraFondo());
						nuevoMovimiento.setTipoValor("EAIM");
						nuevoMovimiento.setEmisora(movimientoDerivado.getIntermediario());
						nuevoMovimiento.setSerie(movimientoDerivado.getNumeroDeContrato());
						nuevoMovimiento.setOperacion("V");
						nuevoMovimiento.setCveSocioCamaraCompensacion(movimientoDerivado.getIntermediario());
						nuevoMovimiento.setTitulos(0d);
						nuevoMovimiento.setMontoMovimiento(movimientoDerivado.getComision() + movimientoDerivado.getImpuestoComision());
						nuevoMovimiento.setMoneda(movimientoDerivado.getMonedaComision());
						nuevoMovimiento.setModalidadTipoCambioComision(movimientoDerivado.getModalidadTipoCambioComision());
						nuevoMovimiento.setTipoCambio(movimientoDerivado.getTipoCambioComision());
						nuevoMovimiento.setTipoLiquidacion("E");
						nuevoMovimiento.setPais(movimientoDerivado.getPaisDondeSeAdquirioInstrumento());
						nuevoMovimiento.setFechaLiquidacion(movimientoDerivado.getFechaLiquidacionComision());
						nuevoMovimiento.setFechaOperacion(fechaOperacion);
						nuevoMovimiento.setNumeroDeContrato(movimientoDerivado.getNumeroDeContrato());
						nuevoMovimiento.setTipoMovimientosCtasMargen("EAIM");

						nuevoMovimiento.setContraparte(movimientoDerivado.getMonedaComision().equalsIgnoreCase("MXP") ? "SCOTIA-MEXDR" : "SCOTIA-CHICAGO");
						nuevoMovimiento.setTasa(null);
						nuevoMovimiento.setCapitalBase(0d);
						nuevoMovimiento.setChk(false);
						nuevoMovimiento.setDiasBase(0);
						nuevoMovimiento.setIdCrims(movimientoDerivado.getIdCRIMS());
						nuevoMovimiento.setStatus("CONTRAPARTE");

						portafolioMovimientoDerivadosAIMService.savePortafolioMovimientoDerivadosAIM(nuevoMovimiento);
					}
				}

			}
		}
	}

	@Override
	public List<PortafolioMovimientoDerivados> findAllEnvioCovafModulo7(Date fechaOperacion) {
		List<String> status = new ArrayList<String>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		return portaMovDeriRepo.findByFechaOperacionAndTipoValorInAndStatusNotInOrderById(fechaOperacion, new String[]{"FC", "FD"},status);
	}



}
