package com.pro.pap.ctrls.conta;

import java.text.SimpleDateFormat;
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
import com.pro.pap.beans.conta.SummaryDetail;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.services.conta.BitacoraPolizasService;
import com.pro.pap.services.conta.CifraControlService;

@Controller
public class CifrasControlCtrl {
	
	private final Logger logger = LoggerFactory.getLogger(CifrasControlCtrl.class);
	
	@Autowired
	private CifraControlService cifraControlService;
	
	@Autowired
	BitacoraPolizasService bitacoraPolizasService;
	
	@Autowired
	PortafolioService portafolioService;
	
	@RequestMapping(value = "/cifrascontrol", method = RequestMethod.GET)
	public ModelAndView cifrasControl(@RequestParam("date") String dateFile, @RequestParam("portafolio") String portafolio) throws Exception {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("dateFile", dateFile);
		map.put("portafolio", portafolio);
		return new ModelAndView("conta/cifrascontrol", map);
	}
	
	@RequestMapping(value = "/obtener/cifrascontrol", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String getCifrasControl(@RequestParam("date") String date, @RequestParam("portafolio") String clavePortafolio, HttpServletResponse response){
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Date fechaContable = sdf.parse(date);
			Map<String, Object> map = new HashMap<String, Object>();
					
			ContaFile contaFile = new ContaFile(fechaContable);
			Portafolio portafolio = portafolioService.findByCvePortafolio(clavePortafolio);
			try {
				contaFile = bitacoraPolizasService.getContaFile(contaFile.getDateFile(), clavePortafolio);
				
			} catch (Exception e) {
				logger.error("Error al obtener informacion para la fecha " + sdf.format(date) + ".", e);
			}
			List<CifraControlDTO> cifrasControlPap = cifraControlService.getCifrasControl(date, "PAP", portafolio.getClaveSap());
			List<SummaryDetail> cargosAbonosPap = cifraControlService.getCargosAbonos(cifrasControlPap);
			List<CifraControlDTO> cifrasControlSap = cifraControlService.getCifrasControl(date, "SAP", portafolio.getClaveSap());
			List<SummaryDetail> cargosAbonosSap = cifraControlService.getCargosAbonos(cifrasControlSap);
			
			map.put("contaFile", contaFile);
			map.put("cargosAbonosPap", cargosAbonosPap);
			map.put("cifrasControlPap", cifrasControlPap);
			map.put("cargosAbonosSap", cargosAbonosSap);
			map.put("cifrasControlSap", cifrasControlSap);
			
			ObjectMapper mapper = new ObjectMapper();
			return mapper.writeValueAsString(map);
		}catch(Exception e){
			logger.error("Error al obtener cifras control.", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return "[]";
		}
	}

}
