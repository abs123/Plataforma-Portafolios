package com.pro.pap.ctrls.movimientos;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pap.mercados.entity.PrestamoValores;
import com.pro.pap.mercados.service.GarantiaPrestamoValoresService;

@Controller
public class GarantiaPrestamoValoresCtrl {
	
	private final Logger LOGGER = LoggerFactory.getLogger(GarantiaPrestamoValoresCtrl.class);
	
	@Autowired
	GarantiaPrestamoValoresService garantiaPrestamoValoresService;

	@RequestMapping("/garantiasprestamovalores")
	public String garantiasPrestamoValores() throws Exception {
		return "movimientos/garantias_prestamo_valores";
	}
	
	@RequestMapping("/garantiasconfirmadas")
	public String garantiasConfirmadas() throws Exception {
		return "movimientos/garantias_confirmadas";
	}
	
	@RequestMapping("/obtener/lista/garantias/temporales")
	public @ResponseBody List<PrestamoValores> getListGarantiasTemporales() throws Exception{
		return garantiaPrestamoValoresService.findGrarantiasWithPrestamoParent("TEMPORAL");
	}
	
	@RequestMapping("/obtener/lista/garantias/confirmadas")
	public @ResponseBody List<PrestamoValores> getListGarantiasConfirmadas() throws Exception{
		return garantiaPrestamoValoresService.findGrarantiasWithPrestamoParent("CONFIRMADA");
	}
	
	@RequestMapping("/confirmar/garantias")
	public @ResponseBody boolean confirmGarantias(){
		try{
			garantiaPrestamoValoresService.confirmGarantias();
			return true;
		}catch(Exception e){
			LOGGER.error("Error al confirmar las garantias.", e);
			return false;
		}
	}
	
	
}
