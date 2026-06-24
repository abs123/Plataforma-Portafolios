package com.pro.pap.ctrls.cartera;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.calculadoras.service.Cartera24HService;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivados;
import com.pro.pap.mercados.entity.PortafolioMovimientoDerivadosAIM;
import com.pro.pap.mercados.service.CarteraLiquidadaService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosAIMService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosService;
import com.pro.pap.mercados.service.TipoCambioService;
import com.pro.pap.mercados.vo.CarteraLiquidadaVO;
import com.pro.pap.mercados.vo.TipoCambioVO;

@Controller
public class ValidaTipoCambioController {

	@Autowired
	private TipoCambioService tipoCambioService;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	private PortafolioMovimientoDerivadosService portafolioMovimientoDerivadosService;

	@Autowired
	private PortafolioMovimientoDerivadosAIMService portafolioMovimientoDerivadosAIMService;

	@Autowired
	private CarteraLiquidadaService  carteraLiquidadaService;

	@Autowired
	private Cartera24HService cartera24HService;

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/existeTipoCambio", method = RequestMethod.POST)
	public @ResponseBody String existeTipoCambio() throws Exception{

		String existe = "false";
		try{
			Date fechaSistema = papParametrosSistemaService.getFechaSistema();
			List<PortafolioMovimientoDerivados>  lista1 = portafolioMovimientoDerivadosService.findMovimientosByFechaOperacionAndMonedaNominalAndTipoCambioNominal(fechaSistema);
			List<PortafolioMovimientoDerivadosAIM>  lista2 = portafolioMovimientoDerivadosAIMService.findMovimientosByFechaOperacionAndMonedaAndTipoCambio(fechaSistema);

			if( (lista1 != null && !lista1.isEmpty()) || (lista2 != null && !lista2.isEmpty())){
				TipoCambioVO tipoCambioVO = tipoCambioService.buscaPorFechaTipoCambioYDivisa(fechaSistema, "USD");
				if(tipoCambioVO != null){
					portafolioMovimientoDerivadosService.actualizarTipoCambioByFecha(tipoCambioVO.getValor(), fechaSistema);
					portafolioMovimientoDerivadosAIMService.actualizarTipoCambioByFecha(tipoCambioVO.getValor(), fechaSistema);
					existe = "true";
				}
			}else{
				existe = "true";
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return existe;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/existeOperacionesCarteraLiquidada", method = RequestMethod.POST)
	public @ResponseBody String existeOperacionesCarteraLiquidada() throws Exception{

		String existe = "false";
		Double valor = 0d;
		Boolean existeMexder = false;
		Boolean existeChicago = false;
		CarteraLiquidadaVO carteraTemp = null;
		try{
			Date fechaSistema = papParametrosSistemaService.getFechaSistema();
			Date fechaSistemaHabilAnterior = papParametrosSistemaService.getFechaHabilAnterior();

			valor = cartera24HService.getCostoTotalAquisicion(fechaSistemaHabilAnterior, "'FD', 'FI'");
			if(valor > 0){
				carteraTemp = carteraLiquidadaService.buscarPorFechaCarteraAndBolsa(fechaSistemaHabilAnterior, "MEXDER");
				if(carteraTemp != null){
					List<PortafolioMovimientoDerivadosAIM> lista = portafolioMovimientoDerivadosAIMService.findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(fechaSistema, (short)8, 0L, new String[]{"LIQUIDADA", "CUSTODIO"}, "MXP");
					if(lista.size() > 0)
						existeMexder = true;
				}
			}else{
				existeMexder = true;
			}

			valor = cartera24HService.getCostoTotalAquisicion(fechaSistemaHabilAnterior, "'FC'");
			if(valor != 0){
				carteraTemp = carteraLiquidadaService.buscarPorFechaCarteraAndBolsa(fechaSistemaHabilAnterior, "CHICAGO");
				if(carteraTemp != null){
					List<PortafolioMovimientoDerivadosAIM> lista = portafolioMovimientoDerivadosAIMService.findMovimientosByFechaOperacionAndIdentificadorModuloAndIdCrimsAndStatusInAndMoneda(fechaSistema, (short)8, 0L, new String[]{"LIQUIDADA", "CUSTODIO"}, "USD");
					if(lista.size() > 0)
						existeChicago = true;
				}
			}else{
				existeChicago = true;
			}

			if(existeMexder && existeChicago )
				existe = "true";

		}catch(Exception e){
			e.printStackTrace();
		}
		return existe;
	}



}
