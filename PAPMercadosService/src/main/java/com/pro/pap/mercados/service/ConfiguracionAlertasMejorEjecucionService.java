package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.entity.ConfiguracionAlertasMejorEjecucion;

public interface ConfiguracionAlertasMejorEjecucionService {

	List<ConfiguracionAlertasMejorEjecucion> obtenerDatosAlerta();


	Boolean actualizarTiempo(ConfiguracionAlertasMejorEjecucion configuracionAlertas);

}
