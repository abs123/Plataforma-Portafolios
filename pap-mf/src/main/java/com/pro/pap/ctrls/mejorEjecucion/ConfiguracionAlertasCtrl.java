package com.pro.pap.ctrls.mejorEjecucion;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pap.mercados.entity.ConfiguracionAlertasMejorEjecucion;
import com.pro.pap.mercados.service.ConfiguracionAlertasMejorEjecucionService;

@Controller
public class ConfiguracionAlertasCtrl {

@Autowired	
ConfiguracionAlertasMejorEjecucionService configuracionAlertasMejorEjecucionService;

private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesCtrl.class);

@RequestMapping("/configuracion_alertas")
public String bitacoraOperaciones() throws Exception {
	return "configuracionAlertas";
}

/**
 * Metodo obtener datos de configuracion alertas 
 * @return
 */
@RequestMapping(value = "/configuracionAlertas", method = RequestMethod.POST)
public @ResponseBody List<ConfiguracionAlertasMejorEjecucion> obtenerDatosAlerta() {
	LOGGER.info("entra al controller alerta ");
	return configuracionAlertasMejorEjecucionService.obtenerDatosAlerta();
}


@RequestMapping(value = "/actualizarTiempo", method = RequestMethod.POST)
public @ResponseBody Boolean actualizarTiempo(@RequestBody ConfiguracionAlertasMejorEjecucion configuracionAlertas){
	LOGGER.info("##Actualizar datos :  ## "+  configuracionAlertas.getTiempo());
	return configuracionAlertasMejorEjecucionService.actualizarTiempo(configuracionAlertas);		
}



	
	
}
