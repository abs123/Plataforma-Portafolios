package com.pro.pap.ctrls.prerformance_attribution;





import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.PerformanceAttributionService;
import com.pro.pap.mercados.service.impl.PerformanceAttributionServiceImp;
import com.pro.pap.mercados.vo.PerformanceAttributionVO;

@Controller
@RequestMapping("/PerformanceAttribution/")
public class PerformanceAttributionController {
	@Autowired
	private PerformanceAttributionService performanceAttributionService;
	@Autowired
	private CalendarService calendarService;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	
	@RequestMapping(value="ejecutar",method = RequestMethod.POST)
	public @ResponseBody Map<String,Object>  ejecutar(@RequestBody String fecha) throws ParseException{
		
		java.util.Date dia = formatter.parse(fecha);
		

		
		return performanceAttributionService.init(dia, "FANVIT1",false);

	}
	
	@RequestMapping(value="isHabil",method=RequestMethod.POST)
	public @ResponseBody boolean isHabil(@RequestBody String  fecha) throws ParseException{
		
		java.util.Date dia = formatter.parse(fecha);
		
		
		return calendarService.isHabil(dia);
		
	}
	
	@RequestMapping(value="reprocesar",method = RequestMethod.POST)
	public @ResponseBody Map<String,Object> reprocesar(@RequestBody String fecha) throws ParseException{
		
		java.util.Date dia = formatter.parse(fecha);
		
		return performanceAttributionService.init(dia, "FANVIT1",true);
		
	   	
	}
	
	@RequestMapping(value="estadoDeServicio",method = RequestMethod.POST )
	public @ResponseBody Object estadoDeServicio(@RequestBody String fecha) {
		
		String fechaEval  = fecha.replace("=", "");
		
		String  servicio  =  "{\"estado\":true,\"fecha\":\""+fechaEval+"\",\"mensaje\":\"recurso liberado\"}";
		
		if(PerformanceAttributionServiceImp.OCUPADO.containsKey(fechaEval)){
			servicio =  "{\"estado\":false,\"fecha\":\""+fechaEval+"\",\"mensaje\":\" Existe un reproceso ejecutandose para esta fecha  ...\"}" ;
			 return servicio;
		}
		
		
		return servicio;
		
	   	
	}
	
	

	
	@RequestMapping(value="descargaExcel",method = RequestMethod.POST)
	public @ResponseBody void descargaExcel(@RequestBody String fecha,HttpServletResponse response) throws ParseException, IOException {
		
		
 
		  
		 java.util.Date dia = formatter.parse(fecha);
		
		 	        
		 OutputStream out = response.getOutputStream();
		
		 performanceAttributionService.exportarAexcel(dia).write(out);
		 
		 out.close();
		
		
	        
	   
	}

}
