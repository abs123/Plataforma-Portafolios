package com.pro.pap.mercados.service.impl;

import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.ConfiguracionAlertasMejorEjecucionDAO;
import com.pro.pap.mercados.dao.ConfiguracionAlertasMejorEjecucionJPA;
import com.pro.pap.mercados.entity.ConfiguracionAlertasMejorEjecucion;
import com.pro.pap.mercados.service.ConfiguracionAlertasMejorEjecucionService;

@Service
public class ConfiguracionAlertasMejorEjecucionServiceImpl implements ConfiguracionAlertasMejorEjecucionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ConfiguracionAlertasMejorEjecucionServiceImpl.class);	

	@Autowired
	ConfiguracionAlertasMejorEjecucionJPA configuracionAlertasMejorEjecucionJPA;
	
	@Autowired
	ConfiguracionAlertasMejorEjecucionDAO configuracionAlertasMejorEjecucionDAO;

	/**
	 * Obtener los datos de configuracion
	 */
	public List<ConfiguracionAlertasMejorEjecucion> obtenerDatosAlerta (){
		LOGGER.info("entra service: " );
		List<ConfiguracionAlertasMejorEjecucion> lista = new ArrayList <ConfiguracionAlertasMejorEjecucion>();
		
		int horas;
		int minutos;
		
			
		try {
			
			lista = configuracionAlertasMejorEjecucionJPA.findAll();
			
			if (lista != null) {
				for (ConfiguracionAlertasMejorEjecucion alertas : lista ) {
					horas = alertas.getTiempo() / 60; 
					minutos = alertas.getTiempo() % 60;
					alertas.setHora(horas);
					alertas.setMinutos(minutos);
					
					
					
					System.out.printf("***horas: " + "%d:%02d", horas, minutos);
					
					
				}
			}
			LOGGER.info("tamanio lista: " + lista.size());
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		return lista;



	}
	
	@Override
	public Boolean actualizarTiempo(ConfiguracionAlertasMejorEjecucion configuracionAlertas) {
		LOGGER.info("Entro ServiceImpl actualizar: " + configuracionAlertas.getTiempo() );
		return configuracionAlertasMejorEjecucionDAO.actualizarTiempo(configuracionAlertas);
	}


}
