package com.pro.pap.ctrls.conta;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.conta.CifraControlDTO;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.beans.conta.RespuestaSap;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.services.conta.BitacoraPolizasService;
import com.pro.pap.services.conta.CifraControlService;
import com.pro.pap.services.conta.RespuestaSapService;

@Controller
public class DocsContablesCtrl {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DocsContablesCtrl.class);
	
	@Autowired
	private BitacoraPolizasService bitacoraPolizasService;
	
	@Autowired
	private CifraControlService cifraControlService;
	
	@Autowired
	private RespuestaSapService respuestaSapService;
	
	@Autowired
	PortafolioService portafolioService;
	
	
	@RequestMapping(value = "/docscontables", method = RequestMethod.GET)
	public ModelAndView docsContables(@RequestParam("date") String dateFile) throws Exception {
		return new ModelAndView("conta/docscontables", "dateFile", dateFile);
	}
	
	@RequestMapping(value = "/obtener/docscontables", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String getDocsContables(@RequestParam("date") String date, @RequestParam("portafolio") String portafolio, HttpServletResponse response){
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Date fechaContable = sdf.parse(date);
			Map<String, Object> map = new HashMap<String, Object>();
					
			ContaFile contaFile = new ContaFile(fechaContable);
			List<RespuestaSap> docsContables = new ArrayList<RespuestaSap>();
			
			try {
				contaFile = bitacoraPolizasService.getContaFile(contaFile.getDateFile(), portafolio);
				docsContables = getListRespuestaSap(contaFile);
				map.put("contaFile", contaFile);
				map.put("docsContables", docsContables);
			} catch (Exception e) {
				LOGGER.error("Error al obtener informacion para la fecha " + sdf.format(date) + ".", e);
				throw e;
			}			
			
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(map);
		}catch(Exception e){
			LOGGER.error("Error al obtener documentos contables.", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}
	
	private List<RespuestaSap> getListRespuestaSap(ContaFile contaFile){
		List<RespuestaSap> list = new ArrayList<RespuestaSap>();
		
		Portafolio portafolio = portafolioService.findByCvePortafolio(contaFile.getClavePortafolio());
		List<CifraControlDTO> cifras = cifraControlService.getCifrasControl(contaFile.getDateFile(), "PAP", portafolio.getClaveSap());
		for(CifraControlDTO cifra : cifras){
			List<RespuestaSap> resps = respuestaSapService.getRespuestaSap4Xblnr(cifra.getXblnr());
			if(resps!=null){
				list.addAll(resps);
			}
		}
		
		return list;
	}
	

}
