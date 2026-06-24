package com.pro.pap.mercados.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.CarteraLiquidadaDAO;
import com.pro.pap.mercados.dao.ContratoJPA;
import com.pro.pap.mercados.entity.CarteraLiquidada;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;
import com.pro.pap.mercados.service.CarteraLiquidadaService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosAIMService;
import com.pro.pap.mercados.util.Converter;
import com.pro.pap.mercados.vo.CarteraLiquidadaVO;

@Repository
public class CarteraLiquidadaServiceImpl 
implements CarteraLiquidadaService {

	@Autowired
	CarteraLiquidadaDAO carteraLiquidadaDAO;
	
	@Autowired
	ContratoJPA contratoJPA;
	
	@Autowired
	PortafolioMovimientoDerivadosAIMService portafolioMovimientoDerivadosAIMService;

	@Override
	public void actualizar(CarteraLiquidadaVO carteraLiquidadaVO) {

		CarteraLiquidada carteraLiquidada = new CarteraLiquidada(); 
		carteraLiquidada.setBolsa(carteraLiquidadaVO.getBolsa());
		carteraLiquidada.setDiferencia(carteraLiquidadaVO.getDiferencia());
		carteraLiquidada.setFecha(carteraLiquidadaVO.getFecha());
		carteraLiquidada.setFechaCarteraLiquidada(carteraLiquidadaVO.getFechaCarteraLiquidada());
		carteraLiquidada.setIdUsuario(carteraLiquidadaVO.getIdUsuario());
		carteraLiquidada.setMonto(carteraLiquidadaVO.getMonto());
		carteraLiquidada.setMontoCartera(carteraLiquidadaVO.getMontoCartera());
		carteraLiquidada.setMontoPDF(carteraLiquidadaVO.getMontoPDF());
		carteraLiquidada.setMontoPDFOriginal(carteraLiquidadaVO.getMontoPDFOriginal());
		carteraLiquidadaDAO.guardar(carteraLiquidada);

	}

	@Override
	public List<CarteraLiquidadaVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void eliminar(CarteraLiquidadaVO entity) {
		// TODO Auto-generated method stub

	}

	@Override
	public void guardar(CarteraLiquidadaVO carteraLiquidadaVO) {

		CarteraLiquidada carteraLiquidada = new CarteraLiquidada(); 
		carteraLiquidada.setBolsa(carteraLiquidadaVO.getBolsa());
		carteraLiquidada.setDiferencia(carteraLiquidadaVO.getDiferencia());
		carteraLiquidada.setFecha(carteraLiquidadaVO.getFecha());
		carteraLiquidada.setFechaCarteraLiquidada(carteraLiquidadaVO.getFechaCarteraLiquidada());
		carteraLiquidada.setIdUsuario(carteraLiquidadaVO.getIdUsuario());
		carteraLiquidada.setMonto(carteraLiquidadaVO.getMonto());
		carteraLiquidada.setMontoCartera(carteraLiquidadaVO.getMontoCartera());
		carteraLiquidada.setMontoPDF(carteraLiquidadaVO.getMontoPDF());
		carteraLiquidada.setMontoPDFOriginal(carteraLiquidadaVO.getMontoPDFOriginal());
		carteraLiquidada.setIdCarteraLiquidada(carteraLiquidadaVO.getIdCarteraLiquidada());
		carteraLiquidadaDAO.guardar(carteraLiquidada);
		carteraLiquidadaVO.setIdCarteraLiquidada(carteraLiquidada.getIdCarteraLiquidada());

		PortafolioMovimientoDerivadosAIM portafolioMovimientoDerivadosAIM = null;

		String moneda = carteraLiquidadaVO.getBolsa().equalsIgnoreCase("CHICAGO") ? "USD" : "MXP" ;
		String contraparte = carteraLiquidadaVO.getBolsa().equalsIgnoreCase("CHICAGO") ?  "SCOTIA-CHICAGO" : "SCOTIA-MEXDR" ;
		portafolioMovimientoDerivadosAIM = portafolioMovimientoDerivadosAIMService.findByCvePizarraFondo("FANVIT1", "EAIM", contraparte,  moneda, carteraLiquidadaVO.getFechaOperacion() );
		
		String operacion = "";
		if(carteraLiquidadaVO.getMonto() < 0){
			operacion = "V";
			carteraLiquidadaVO.setMonto( Math.abs(carteraLiquidadaVO.getMonto()) );
		}else{
			operacion = "C";
		}

		if(portafolioMovimientoDerivadosAIM == null){
			portafolioMovimientoDerivadosAIM = this.cargaPortafolioMovimientoDerivadosAIM(carteraLiquidadaVO);
			portafolioMovimientoDerivadosAIM.setOperacion(operacion);
			portafolioMovimientoDerivadosAIMService.savePortafolioMovimientoDerivadosAIM(portafolioMovimientoDerivadosAIM);
		}else{
			portafolioMovimientoDerivadosAIM.setMontoMovimiento(carteraLiquidadaVO.getMonto());
			portafolioMovimientoDerivadosAIM.setFechaLiquidacion(carteraLiquidadaVO.getFechaOperacion());
			portafolioMovimientoDerivadosAIM.setFechaOperacion(carteraLiquidadaVO.getFechaOperacion());
			if(carteraLiquidadaVO.getTipoCambioVO() != null)
			portafolioMovimientoDerivadosAIM.setTipoCambio(carteraLiquidadaVO.getTipoCambioVO().getValor());
			portafolioMovimientoDerivadosAIM.setOperacion(operacion);
			portafolioMovimientoDerivadosAIMService.savePortafolioMovimientoDerivadosAIM(portafolioMovimientoDerivadosAIM);
		}

	}


	private PortafolioMovimientoDerivadosAIM cargaPortafolioMovimientoDerivadosAIM(CarteraLiquidadaVO cartera) {

		PortafolioMovimientoDerivadosAIM movimiento = new PortafolioMovimientoDerivadosAIM();

		try{

			Short identificadorModulo = 8;
			String tipoValor = "EAIM";
			Double tipoCambio = 1d;
			String moneda = cartera.getBolsa().equalsIgnoreCase("CHICAGO") ? "USD" : "MXP" ;
			String contraparte = cartera.getBolsa().equalsIgnoreCase("CHICAGO") ?  "SCOTIA-CHICAGO" : "SCOTIA-MEXDR" ;
			if( cartera.getTipoCambioVO() != null )
				tipoCambio = cartera.getBolsa().equalsIgnoreCase("CHICAGO") ? cartera.getTipoCambioVO().getValor() : 1d;
			String numeroContrato = contratoJPA.findContratoByBolsa(cartera.getBolsa()).getContrato() ;

			movimiento.setContraparte(contraparte);

			movimiento.setIdCrims(0l);
			movimiento.setIdentificadorModulo(identificadorModulo);
			movimiento.setTipoDeSociedad("SI");
			movimiento.setCvePizarraFondo("FANVIT1");
			movimiento.setTipoValor(tipoValor);
			movimiento.setEmisora("INVER-D");
			movimiento.setSerie(numeroContrato);
			movimiento.setCveSocioCamaraCompensacion("INVER-D");
			movimiento.setTitulos(0d);
			movimiento.setMontoMovimiento(cartera.getMonto());
			movimiento.setMoneda(moneda);
			movimiento.setModalidadTipoCambioComision("P");
			movimiento.setTipoCambio(tipoCambio);
			movimiento.setTipoLiquidacion("E");
			movimiento.setPais("MX");
			movimiento.setFechaOperacion(cartera.getFechaOperacion());
			movimiento.setFechaLiquidacion(cartera.getFechaOperacion());
			movimiento.setNumeroDeContrato(numeroContrato);
			movimiento.setTipoMovimientosCtasMargen(tipoValor);
			movimiento.setStatus("CONTRAPARTE");
			movimiento.setUrlCartaConfirmacion(null);
			movimiento.setTasa(Converter.convertToDouble("0"));
			movimiento.setDiasBase(Converter.convertToInteger("0"));
			movimiento.setCapitalBase(Converter.convertToDouble("0"));
			movimiento.setCvePizarraSociedad(null);

			movimiento.setInteres(null);
			movimiento.setChk(false);

		}catch(Exception e){
			e.printStackTrace();
		}

		return movimiento;
	}

	@Override
	public CarteraLiquidadaVO buscarPorFechaCartera(Date fechaCartera){
		CarteraLiquidadaVO carteraLiquidadaVO = null;
		CarteraLiquidada carteraLiquidada = null; 

		carteraLiquidada = carteraLiquidadaDAO.bucarByFechaCarteraLiquidada(fechaCartera);

		if (carteraLiquidada != null){
			carteraLiquidadaVO = new CarteraLiquidadaVO();
			carteraLiquidadaVO.setBolsa(carteraLiquidada.getBolsa());
			carteraLiquidadaVO.setDiferencia(carteraLiquidada.getDiferencia());
			carteraLiquidadaVO.setFecha(carteraLiquidada.getFecha());
			carteraLiquidadaVO.setFechaCarteraLiquidada(carteraLiquidada.getFechaCarteraLiquidada());
			carteraLiquidadaVO.setIdUsuario(carteraLiquidada.getIdUsuario());
			carteraLiquidadaVO.setMonto(carteraLiquidada.getMonto());
			carteraLiquidadaVO.setMontoCartera(carteraLiquidada.getMontoCartera());
			carteraLiquidadaVO.setMontoPDF(carteraLiquidada.getMontoPDF());
			carteraLiquidadaVO.setMontoPDFOriginal(carteraLiquidada.getMontoPDFOriginal());
		}
		return carteraLiquidadaVO;
	}

	@Override
	public CarteraLiquidadaVO buscarPorFechaCarteraAndBolsa(Date fechaCartera, String bolsa){
		CarteraLiquidadaVO carteraLiquidadaVO = null;
		CarteraLiquidada carteraLiquidada = null; 

		carteraLiquidada = carteraLiquidadaDAO.bucarByFechaCarteraLiquidadaAndBolsa(fechaCartera, bolsa);

		if (carteraLiquidada != null){
			carteraLiquidadaVO = new CarteraLiquidadaVO();
			carteraLiquidadaVO.setBolsa(carteraLiquidada.getBolsa());
			carteraLiquidadaVO.setDiferencia(carteraLiquidada.getDiferencia());
			carteraLiquidadaVO.setFecha(carteraLiquidada.getFecha());
			carteraLiquidadaVO.setFechaCarteraLiquidada(carteraLiquidada.getFechaCarteraLiquidada());
			carteraLiquidadaVO.setIdUsuario(carteraLiquidada.getIdUsuario());
			carteraLiquidadaVO.setMonto(carteraLiquidada.getMonto());
			carteraLiquidadaVO.setMontoCartera(carteraLiquidada.getMontoCartera());
			carteraLiquidadaVO.setMontoPDF(carteraLiquidada.getMontoPDF());
			carteraLiquidadaVO.setMontoPDFOriginal(carteraLiquidada.getMontoPDFOriginal());
			carteraLiquidadaVO.setIdCarteraLiquidada(carteraLiquidada.getIdCarteraLiquidada());
		}
		return carteraLiquidadaVO;
	}

}
