package com.pro.pad.ctrl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.pro.pad.service.EstatusService;
import com.pro.pad.vo.EstatusVO;

@Controller
public class EstatusCtrl {
	@RequestMapping("estatus")
	public String archivo() throws Exception {
		return "pad/estatus";
	}
	
	@Autowired 
	private EstatusService  estatusService;
	
	@RequestMapping(value="/guardarEstatus", method = RequestMethod.GET)
	public void guardar() {
		EstatusVO estatusVO = new EstatusVO();
		estatusVO.setIdEstatus(7);
		estatusVO.setDescripcion("Nuevo");
		estatusService.guardar(estatusVO);
		
	}
	
	
}
