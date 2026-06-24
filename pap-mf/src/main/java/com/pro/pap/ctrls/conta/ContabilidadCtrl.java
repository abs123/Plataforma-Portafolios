package com.pro.pap.ctrls.conta;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.services.conta.ContabilidadService;

@Controller
public class ContabilidadCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(ContabilidadCtrl.class);
	
	@RequestMapping("/contabilidad")
	public String contabilidad() {
		return "contabilidad";
	}
	
	@RequestMapping(value = "/list_files", method = RequestMethod.GET)	
	public  @ResponseBody String listFiles(@RequestParam("top") int top ) throws Exception  {
		ContabilidadService serv = new ContabilidadService();
		return serv.getTopContaFiles(top);
	}
	
	@RequestMapping(value = "/update_manual", method = RequestMethod.POST)	
	public @ResponseBody String updateManual( @RequestBody ContaFile file )  {
		LOGGER.info(null, file.getId());
		return file.getDateFile() + "is "; //+ file.isManualUpload();
	}
}
