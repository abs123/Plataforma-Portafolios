package com.pro.pap.ctrls.pip;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.pro.calculadoras.entity.VectorAnalitico24HPip;
import com.pro.calculadoras.entity.VectorAnalitico24HValmer;
import com.pro.calculadoras.entity.VectorAnaliticoMDPip;
import com.pro.calculadoras.entity.VectorAnaliticoMDValmer;
import com.pro.calculadoras.service.PipService;
import com.pro.pap.beans.pip.SeriesOptions;
import com.pro.pap.mercados.service.PapParametrosSistemaService;

@Controller
public class PipCtrl {
	
	@Autowired
	PipService pipService;
	
	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;

	@RequestMapping("/pip")
	public ModelAndView pip() throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return new ModelAndView("pip/pip", "fechaSistema", sdf.format(papParametrosSistemaService.getFechaHabilAnterior()));
	}
	
	@RequestMapping(value = "/obtener/lista/tipovalor", method = RequestMethod.POST)
	public @ResponseBody List<String> getListTipoValor(@RequestBody Map<String, String> map) throws Exception {
		String emisora = (String)map.get("emisora");
		String serie = (String)map.get("serie");
		List<String> resultado = new ArrayList<String>(); 
		resultado = pipService.getListTipoValor(null, null);
		return resultado;
	}
	
	@RequestMapping(value = "/obtener/lista/emisora", method = RequestMethod.POST)
	public @ResponseBody List<String> getListEmisora(@RequestBody Map<String, String> map) throws Exception {
		String tv = map.get("tv");
		String serie = map.get("serie");
		List<String> resultado = new ArrayList<String>(); 
		resultado = pipService.getListEmisora(tv, null);
		return resultado;
	}
	
	@RequestMapping(value = "/obtener/lista/serie", method = RequestMethod.POST)
	public @ResponseBody List<String> getListSerie(@RequestBody Map<String, String> map) throws Exception {
		String tv = map.get("tv");
		String emisora = map.get("emisora");
		List<String> resultado = new ArrayList<String>(); 
		resultado = pipService.getListSerie(tv, emisora);
		return resultado;
	}
	
	@RequestMapping("/obtener/datos/tabla/pipvsvalmer")
	public @ResponseBody Map<String, Object> getDataTablePipVsValmer(@RequestParam("fecha") String fecha, @RequestParam("tipovalor") String tipovalor, @RequestParam("emisora") String emisora, @RequestParam("serie") String serie) throws Exception{
		return pipService.getDataTablePipVsValmer(fecha, tipovalor, emisora, serie);
	}
	
	@RequestMapping("/obtener/datos/grafica/pipvsvalmer")
	public @ResponseBody Map<String, List<SeriesOptions>> getDataPip(@RequestParam("fecha") String fecha, @RequestParam("tipovalor") String tipovalor, @RequestParam("emisora") String emisora, @RequestParam("serie") String serie) throws Exception {
		
		Map<String, List<SeriesOptions>> map = new HashMap<String, List<SeriesOptions>>();
		
		SeriesOptions seriePrecioLimpio24HPip = new SeriesOptions("Precio Limpio 24H PIP");
		
		SeriesOptions seriePrecioLimpio24HValmer = new SeriesOptions("Precio Limpio 24H VALMER");
		SeriesOptions seriePrecioSucio24HPip = new SeriesOptions("Precio Sucio 24H PIP");
		SeriesOptions seriePrecioSucio24HValmer = new SeriesOptions("Precio Sucio 24H VALMER");
		
		SeriesOptions seriePrecioLimpioMDPip = new SeriesOptions("Precio Limpio MD PIP");
		SeriesOptions seriePrecioLimpioMDValmer = new SeriesOptions("Precio Limpio MD VALMER");
		SeriesOptions seriePrecioSucioMDPip = new SeriesOptions("Precio Sucio MD PIP");
		SeriesOptions seriePrecioSucioMDValmer = new SeriesOptions("Precio Sucio MD VALMER");
		
		SeriesOptions serieTasaPip = new SeriesOptions("Tasa PIP");
		SeriesOptions serieSobreTasaPip = new SeriesOptions("Sobretasa PIP");
		SeriesOptions serieTasaValmer = new SeriesOptions("Tasa VALMER");
		SeriesOptions serieSobreTasaValmer = new SeriesOptions("Sobretasa VALMER");
		
		List<VectorAnalitico24HPip> list24HPip = pipService.getListUnAnioVectorAnalitico24HPip(fecha, tipovalor, emisora, serie);
		List<VectorAnalitico24HValmer> list24HValmer = pipService.getListUnAnioVectorAnalitico24HValmer(fecha, tipovalor, emisora, serie);
		
		List<VectorAnaliticoMDPip> listMDPip = pipService.getListUnAnioVectorAnaliticoMDPip(fecha, tipovalor, emisora, serie);
		List<VectorAnaliticoMDValmer> listMDValmer = pipService.getListUnAnioVectorAnaliticoMDValmer(fecha, tipovalor, emisora, serie);
		
		List<SeriesOptions> listPrecios = new ArrayList<SeriesOptions>();
		List<SeriesOptions> listTasas = new ArrayList<SeriesOptions>();
		
		for(VectorAnalitico24HPip elem : list24HPip){
			
			double[] datapl = new double[2];
			double[] dataps = new double[2];			
			
			datapl[0] = elem.getFechaArchivo().getTime();
			datapl[1] = elem.getPrecioLimpio();
			
			dataps[0] = elem.getFechaArchivo().getTime();
			dataps[1] = elem.getPrecioSucio();
						
			seriePrecioLimpio24HPip.getData().add(datapl);
			seriePrecioSucio24HPip.getData().add(dataps);
			
			double[] datat = new double[2];
			datat[0] = elem.getFechaArchivo().getTime();
			datat[1] = elem.getTasaRendimiento();
			serieTasaPip.getData().add(datat);
			
			double[] datast = new double[2];
			datast[0] = elem.getFechaArchivo().getTime();
			datast[1] = elem.getSobretasa();
			serieSobreTasaPip.getData().add(datast);
		}
		
		for(VectorAnalitico24HValmer elem : list24HValmer){
			
			double[] datapl = new double[2];
			double[] dataps = new double[2];
			
			datapl[0] = elem.getFechaArchivo().getTime();
			datapl[1] = elem.getPrecioLimpio();
			
			dataps[0] = elem.getFechaArchivo().getTime();
			dataps[1] = elem.getPrecioSucio();
			
			seriePrecioLimpio24HValmer.getData().add(datapl);
			seriePrecioSucio24HValmer.getData().add(dataps);
				
			
			double[] datat = new double[2];
			datat[0] = elem.getFechaArchivo().getTime();
			datat[1] = elem.getTasaRendimiento();
			serieTasaValmer.getData().add(datat);
			
			double[] datast = new double[2];
			datast[0] = elem.getFechaArchivo().getTime();
			datast[1] = elem.getSobretasa();
			serieSobreTasaValmer.getData().add(datast);
		}
		
		for(VectorAnaliticoMDPip elem : listMDPip){
			
			double[] datapl = new double[2];
			double[] dataps = new double[2];
			
			datapl[0] = elem.getFechaArchivo().getTime();
			datapl[1] = elem.getPrecioLimpio();
			
			dataps[0] = elem.getFechaArchivo().getTime();
			dataps[1] = elem.getPrecioSucio();
			
			seriePrecioLimpioMDPip.getData().add(datapl);
			seriePrecioSucioMDPip.getData().add(dataps);
				
		}
		
		for(VectorAnaliticoMDValmer elem : listMDValmer){
			
			double[] datapl = new double[2];
			double[] dataps = new double[2];
			
			datapl[0] = elem.getFechaArchivo().getTime();
			datapl[1] = elem.getPrecioLimpio();
			
			dataps[0] = elem.getFechaArchivo().getTime();
			dataps[1] = elem.getPrecioSucio();
			
			seriePrecioLimpioMDValmer.getData().add(datapl);
			seriePrecioSucioMDValmer.getData().add(dataps);
				
		}
		
		listPrecios.add(seriePrecioLimpio24HPip);
		listPrecios.add(seriePrecioLimpio24HValmer);
		listPrecios.add(seriePrecioSucio24HPip);
		listPrecios.add(seriePrecioSucio24HValmer);
		listPrecios.add(seriePrecioLimpioMDPip);
		listPrecios.add(seriePrecioLimpioMDValmer);
		listPrecios.add(seriePrecioSucioMDPip);
		listPrecios.add(seriePrecioSucioMDValmer);
		
		listTasas.add(serieTasaPip);
		listTasas.add(serieSobreTasaPip);
		listTasas.add(serieTasaValmer);
		listTasas.add(serieSobreTasaValmer);
		
		map.put("dataPrecios", listPrecios);
		map.put("dataTasas", listTasas);
		
		return map;
	}
	
	public @ResponseBody List<SeriesOptions> getDataPip(@RequestParam("tipovalor") String tipovalor) throws Exception {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(1451610000000L);
		
		long today = new Date().getTime();
		double random = 0d;
		
		SeriesOptions seriePip = new SeriesOptions("PIP");
		SeriesOptions serieValmer = new SeriesOptions("VALMER");
		SeriesOptions serieDif = new SeriesOptions("DIF");
		
		List<SeriesOptions> list = new ArrayList<SeriesOptions>();
		while(calendar.getTimeInMillis() < today){
			random = getRandom(0, 99999);
			long calMilis = calendar.getTimeInMillis();
			
			double[] dataPip = new double[2];
			dataPip[0] = calMilis;
			dataPip[1] = random / 100000;
			seriePip.getData().add(dataPip);
			
			double[] dataValmer = new double[2];
			dataValmer[0] = calMilis;
			dataValmer[1] = getRandom( (random - (random * 0.10)), (random + (random * 0.10))) / 100000;
			serieValmer.getData().add(dataValmer);
			
			double[] dataDif = new double[2];
			dataDif[0] = calMilis;
			dataDif[1] = dataPip[1] - dataValmer[1];
			serieDif.getData().add(dataDif);			
			
			calendar.add(Calendar.DAY_OF_MONTH, 1);
		}
		
		list.add(seriePip);
		list.add(serieValmer);
		list.add(serieDif);
		
		return list;
		
	}
	
	private double getRandom(double minimum, double maximum){
		return minimum + (int)(Math.random() * maximum);
	}
	
}
