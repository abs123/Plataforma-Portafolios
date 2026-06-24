package com.pro.pap.ctrls.calendar;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.util.FechaUtils;
import com.pro.pap.mercados.vo.Inhabil;

@Controller
public class CalendarCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(CalendarCtrl.class);
	
	@Autowired
	CalendarService calendarService;
	
	@Autowired
	FechaUtils fechaUtils;

	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;
	
	@RequestMapping("/calendar")
	public String contabilidad() {
		return "inhabiles/calendar";
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/getlistinhabiles", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
    public @ResponseBody String getListInhabiles() throws Exception {
		String list = calendarService.getAllDiasInhabilesEntreSemanaAsJson(); 
		return list;
	}
	
	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/updateinhabil", method = RequestMethod.POST)
    public @ResponseBody String updateInhabil(@RequestBody Inhabil dia) {
		try{	
			dia.parseFechaRaw();
			calendarService.deleteDiaInhabil(dia);
			if(dia.getInhabil().booleanValue()){
				calendarService.insertDiaInhabil(dia);
			}
			return "{\"status\":\"OK\"}";
		}catch(Exception e){
			LOGGER.error("", e);
			return "{\"status\":\"ERROR AL GUARDAR LA FECHA\"}";
		}
	}

	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/getDiasInhabiles", method = RequestMethod.POST, produces = "text/html; charset=utf-8")
    public @ResponseBody String getListInhabiles(@RequestBody Date fecha) throws Exception {
		String list = calendarService.getAllDiasJson(fecha); 
		return list;
	}
	

	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/lista/dias/custodio", method = RequestMethod.POST)
    public @ResponseBody List<Inhabil> getListDiasCustodio(@RequestBody Date date) throws Exception {
	
		List<Inhabil> list = new ArrayList<Inhabil>(); 

		Date fechaSistema  = new Date(papParametrosSistemaService.getFechaSistema().getTime());	
		Date fecha0 = fechaUtils.getFechaSumarDias(fechaSistema, 0);
		Date fecha1 = fechaUtils.getFechaSumarDias(fechaSistema, 1);
		Date fecha2 = fechaUtils.getFechaSumarDias(fechaSistema, 2);
		Date fecha3 = fechaUtils.getFechaSumarDias(fechaSistema, 3);
		
		list.add(new Inhabil(fecha0, 0, "HOY" ));
		list.add(new Inhabil(fecha1, 1, "24 HORAS" ));
		list.add(new Inhabil(fecha2, 2, "48 HORAS" ));
		list.add(new Inhabil(fecha3, 3, "72 HORAS" ));
		
		return list;
	}

	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/sumar/dias", method = RequestMethod.POST)
    public @ResponseBody Inhabil sumarDias(@RequestBody Inhabil inhabil) throws Exception {
		Date fechaSistema  = new Date(papParametrosSistemaService.getFechaSistema().getTime());		
		Date fecha = fechaUtils.getFechaSumarDias(fechaSistema, inhabil.getDias());
		inhabil.setFecha(fecha);
		return inhabil;
	}
	
	@RequestMapping(value = "/eliminarDiaInhabil",  method = RequestMethod.GET)
	public @ResponseBody String eliminardiaInhabil(@RequestParam("fecha")String  fecha) {
		LOGGER.info("fecha "+fecha);
		try{
			
			calendarService.eliminarDiaInhabil(fecha);
			return "{\"status\":\"OK\"}";
		}catch(Exception e){
			e.printStackTrace();
			return "{\"status\":\"ERROR AL ELIMINAR LA FECHA\"}";
		}
	}

	
	
}
