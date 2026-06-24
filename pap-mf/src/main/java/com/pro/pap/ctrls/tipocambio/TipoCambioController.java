package com.pro.pap.ctrls.tipocambio;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.TipoCambioService;
import com.pro.pap.mercados.vo.TipoCambioVO;

@Controller
public class TipoCambioController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(TipoCambioController.class);
	
	@Autowired
	TipoCambioService tipoCambioService;
	
	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;

	@RequestMapping("/tipoCambio")
	public String bitacoraPolizas() throws Exception {
		return "tipocambio/tipoCambio";
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtener/divisas", method = RequestMethod.POST)
	public @ResponseBody List<TipoCambioVO> buscaPorFechaTipoCambio(@RequestBody Date fechaTipoCambio) throws Exception{
		List<TipoCambioVO> listaTipoCambioVO = tipoCambioService.buscaPorFecha(fechaTipoCambio);
		
		return listaTipoCambioVO;
	}
	
	@RequestMapping(value = "/guardarTipoCambio")
	public ResponseEntity < TipoCambioVO > guardarTipoCambio(@RequestBody List<TipoCambioVO> divisas,  HttpSession session) {
		Integer username = (Integer) session.getAttribute("AttrUserId");
		for(TipoCambioVO divisa: divisas){
			divisa.setIdUsuario(username);
			divisa.setFecha(new Date());
			LOGGER.info(" guarda tipo cambio " + divisa);
			tipoCambioService.guardar(divisa);
		}
		return new ResponseEntity < TipoCambioVO > (divisas.get(0), HttpStatus.OK);
	}

}
