package com.pro.pap.ctrls.fanvit1.riesgos;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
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

import com.pro.pap.mercados.service.Fanvit1RiesgosOperativosService;
import com.pro.pap.mercados.vo.Fanvit1RiesgosOperativosVO;

//@CrossOrigin("*")
@RequestMapping(value="/fanvit1/riesgos/")
@Controller
public class Fanvit1RiesgosOperativoCtrl {
        
	@Autowired
	private Fanvit1RiesgosOperativosService fanvit1RiesgosOperativosService;
	
	DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    
	@RequestMapping("")
	public String index(){
		return "/fanvit1_riesgos_operacion/riesgos_operacion";
	}
	
	@RequestMapping(value="guardar",method=RequestMethod.POST)
	public @ResponseBody Fanvit1RiesgosOperativosVO guardar(@RequestBody Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO) throws ParseException{
		
			fanvit1RiesgosOperativosVO.setFecha(fanvit1RiesgosOperativosVO.getFechaFilter()!=null?df.parse(fanvit1RiesgosOperativosVO.getFechaFilter()):null);
		

		
		fanvit1RiesgosOperativosVO = fanvit1RiesgosOperativosService.guardar(fanvit1RiesgosOperativosVO);
		
		return fanvit1RiesgosOperativosVO;
		
	}
	
	@RequestMapping(value="generarExcel",method=RequestMethod.POST)
	public @ResponseBody void generarExcel(@RequestBody Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO,HttpServletResponse response) throws IOException{
	    
		     List<Fanvit1RiesgosOperativosVO> listFibras = fanvit1RiesgosOperativosService.getByRangoFecha(fanvit1RiesgosOperativosVO.getFechaRango1(),fanvit1RiesgosOperativosVO.getFechaRango2());
			   
			   byte[] excelFile = fanvit1RiesgosOperativosService.generarExcel(listFibras);
			   
			  OutputStream res = response.getOutputStream();
			  
			  res.write(excelFile);
			  res.close();
			   
		   
		  
		  
		   
		   
		
	}
	
	
	
	
	@RequestMapping(value="getDatos",method=RequestMethod.POST)
	public @ResponseBody Object obtenerDatos(@RequestBody Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO) throws ParseException{
		
        Map<String,Object> parametros = new HashMap<String,Object>();
		
		Map<String,Object> response = new HashMap<String,Object>();
		
		Number tmp = fanvit1RiesgosOperativosVO.getPagina();
		
		parametros.put("pageNumber", tmp.longValue());
		parametros.put("itemsPerPage", 8L);
		
		
		if(fanvit1RiesgosOperativosVO.getFechaFilter() != null  && !fanvit1RiesgosOperativosVO.getFechaFilter().contentEquals("") ){
			parametros.put("fecha",  fanvit1RiesgosOperativosVO.getFechaFilter());
		}
		
		
		Integer NumPaginas = fanvit1RiesgosOperativosService.contar(parametros);
		
		List<Fanvit1RiesgosOperativosVO> listFibras = fanvit1RiesgosOperativosService.buscar(parametros);
		
		Integer paginado = NumPaginas%8;
		
		if(paginado > 0){
			NumPaginas = (NumPaginas/8)+1;
		}else{
			NumPaginas = (NumPaginas/8);
		}
		response.put("paginas", NumPaginas);
		response.put("datos", listFibras);
		
		return response;
		
	}
} 
