package com.pro.pap.ctrls.agendaSemanal;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.joda.time.DateTimeConstants;
import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pap.mercados.service.AgendaSemanalService;

@Controller
@RequestMapping("/agendaSemanal")
public class AgendaSemanalCtrl {
	
	 
	@Autowired
	ApplicationContext context;
	
	@Autowired
	private AgendaSemanalService agendaSemanalService;
	 
	SimpleDateFormat sd = new SimpleDateFormat("dd-MM-yyyy");
	
//	@RequestMapping(value="/",method=RequestMethod.GET)
//	public String index(){
//		return"index";
//	}
	
	@RequestMapping(value="/generar/{fechaProceso}",method =RequestMethod.GET)
	public @ResponseBody void generar(@PathVariable("fechaProceso") String fechaProceso) throws ParseException{
		
		ThreadPoolTaskExecutor taskExecutor = (ThreadPoolTaskExecutor) context.getBean("taskExecutor");
		
		
		Date fechaProcesar  = sd.parse(fechaProceso);
		
		
		//ejecuto con fecha de lunes 
		AgendaSemanalService agendaSemanalService = (AgendaSemanalService) context.getBean(AgendaSemanalService.class);

		
		agendaSemanalService.setFechaProcesando(this.fechaActual(fechaProcesar).get("LUNES"));
		taskExecutor.execute(agendaSemanalService);
		
		//ejecuto con fecha anterior el lunes anterior
		AgendaSemanalService agendaSemanalServiceAnt = (AgendaSemanalService) context.getBean(AgendaSemanalService.class);
		
		agendaSemanalServiceAnt.setFechaProcesando(fechaAnterior(fechaProcesar).get("LUNES"));
		taskExecutor.execute(agendaSemanalServiceAnt);
		
		
		
		
	}
	
	@RequestMapping(value="/getAgendaSemanalFecha/{fechaProceso}",method =RequestMethod.GET)
	public @ResponseBody Map<String, Object> agendaSemanalPorfecha(@PathVariable("fechaProceso") String fechaProceso) throws ParseException{
		Date fechaProcesar  = sd.parse(fechaProceso);
		
		Map<String,Object> datos  = new HashMap<String,Object>(); 
		
		Map<String,Object> actual = new HashMap<String,Object>();
		Map<String,Object> anterior = new HashMap<String,Object>();
		
		actual.put("agenda", agendaSemanalService.getAgendaSemanalPorFecha(this.fechaActual(fechaProcesar).get("LUNES")));
		actual.put("rango", this.fechaActual(fechaProcesar));
		

		anterior.put("agenda", agendaSemanalService.getAgendaSemanalPorFecha(this.fechaAnterior(fechaProcesar).get("LUNES")));
		anterior.put("rango", this.fechaAnterior(fechaProcesar));
		
		
		
		datos.put("actual", actual);
		datos.put("anterior", anterior);
		
		return datos;
	}
	
	
	@Scheduled(cron = "0 00 07 * * MON")
	public void dailyScheduleJob() {
		
	    try {
			this.generar(sd.format(new Date()));
		} catch (ParseException e) {
			 
		}
	}
	
	//obtenemos el rango de la semana
	public Map<String,Date> fechaActual(Date fecha){
		
		Map<String,Date> rango = new HashMap<String,Date>();
    	LocalDate now = new LocalDate(fecha);	  	
	    LocalDate	lunes  = now.withDayOfWeek(DateTimeConstants.MONDAY);
	    LocalDate	viernes  = now.withDayOfWeek(DateTimeConstants.FRIDAY);
	    
	    rango.put("LUNES", lunes.toDate());
	    rango.put("VIERNES", viernes.toDate());
	  	
	  	return rango;
    }
	
	//obtenemos el rango de la semana anterior a la que estamos procesando
    public Map<String,Date> fechaAnterior(Date fecha){
    	
    	Map<String,Date> rango = new HashMap<String,Date>();
    	LocalDate now = new LocalDate(fecha);
	  	LocalDate ant  = now.plusWeeks(-1);
	  	
	   LocalDate	lunes  = ant.withDayOfWeek(DateTimeConstants.MONDAY);
	   LocalDate	viernes  = ant.withDayOfWeek(DateTimeConstants.FRIDAY);
	   
	   rango.put("LUNES", lunes.toDate());
	    rango.put("VIERNES", viernes.toDate());
	  	
	  	return rango;
    }

}
