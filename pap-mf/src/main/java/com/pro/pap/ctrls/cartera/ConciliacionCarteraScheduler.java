package com.pro.pap.ctrls.cartera;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.service.BitacoraConciliacionValoresService;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.ConciliacionCarteraService;
import com.pro.pap.mercados.util.FechaUtils;

@Component
public class ConciliacionCarteraScheduler {

	private static final Logger LOGGER = LoggerFactory.getLogger(ConciliacionCarteraScheduler.class);


	@Autowired
	private CalendarService calendarService;

	@Autowired
	private FechaUtils fechaUtils;

	@Autowired
	private BitacoraConciliacionValoresService bitacoraConciliacionValoresService;
	
	@Autowired
	@Qualifier("conciliacionCarteraServiceImpl")
	private ConciliacionCarteraService conciliacionCarteraService;

	@Autowired
	private LoadProperties loadProperties;
	
	public void generarConciliacion() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat dfH = new SimpleDateFormat("HH:mm");

		String fechaEjecion = sdf.format(new Date());
		String horaHoy = dfH.format(new Date());
		String horaEjecucion = loadProperties.getProperty("conciliacion", "conciliacion.cartera.hora.ejecucion.v2");
		String sumarDias = loadProperties.getProperty("conciliacion", "conciliacion.cartera.sumar.dias.v2");
		Boolean booleanDiaHabil = false;

		LOGGER.debug("se leen valores fechaEjecion:[" + fechaEjecion + "] horaEjecucion = [" + horaEjecucion + "], dias sumados[" + sumarDias + "]" );
		try {

			Date fechaCalculada = fechaUtils.getFechaSumarDias(sdf.parse(fechaEjecion), Integer.parseInt(sumarDias));
			booleanDiaHabil = calendarService.isHabil(fechaCalculada);

			if(horaEjecucion.equals(horaHoy) && booleanDiaHabil ){
				LOGGER.info("se ejecuta con valores fechaEjecion:[" + fechaEjecion + "] horaEjecucion = [" + horaEjecucion + "]");
				LOGGER.info("se ejecuta con valores fechaCalculada:[" + fechaCalculada + "] horaEjecucion = [" + sdf.format(fechaCalculada) + "]");
				if(bitacoraConciliacionValoresService.buscarUnoPorFecha(fechaCalculada) == null){
					conciliacionCarteraService.generarConciliacionCartera(fechaCalculada, null, null);
				}else{
					LOGGER.info("La conciliacion con fecha:[" + sdf.format(fechaCalculada) + "] ya se ejecuto" );
				}
			}else{
				LOGGER.debug("Hora invalida o dia inhabil, fecha:[" + sdf.format(fechaCalculada) + "] horaEjecucion:[" + horaHoy + "] " );
			}	

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
