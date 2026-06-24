package com.pro.pap.ctrls.backoffice;

import java.util.ArrayList;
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

import com.pro.calculadoras.service.AfiliadosFondoService;
import com.pro.calculadoras.vo.AfiliadosFondoVO;




@Controller
public class AfiliadosFondoController {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(AfiliadosFondoController.class);
	
	@Autowired
	AfiliadosFondoService afiliadosFondoService;
	
	@RequestMapping("/numeroAfiliados")
	public String bitacoraPolizas() throws Exception {
		return "backoffice/numeroAfiliados";
	}	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/busca/afiliados", method = RequestMethod.POST)
	public @ResponseBody List<AfiliadosFondoVO> buscaPorFechaAfiliadosFondo(@RequestBody Date fecha){
		List<AfiliadosFondoVO> resultado = afiliadosFondoService.buscaPorFecha(fecha);		
		return resultado;		
	}
	
	@RequestMapping(value = "/guardarAfiliados")
	public ResponseEntity  < List<AfiliadosFondoVO> > guardarInfoAfiliados(@RequestBody List<AfiliadosFondoVO> afiliados,  HttpSession session) {
		Integer username = (Integer) session.getAttribute("AttrUserId");
		List<AfiliadosFondoVO> result = null;
		AfiliadosFondoVO temp =  null;
		
		for(AfiliadosFondoVO afiliado : afiliados){
			result = new ArrayList<AfiliadosFondoVO>(); 
			temp = afiliadosFondoService.buscaPorFechaArchivoYFondo(afiliado.getFechaArchivo(), afiliado.getFondo());
			
			if (temp != null){
				afiliado.setIdAfiliadosFondo(temp.getIdAfiliadosFondo());			
			}
			afiliado.setFecha(new Date());	
			afiliado.setIdUsuario(username);  
			
			LOGGER.info("Se guarda numero de afiliados " + afiliado);
			afiliadosFondoService.guardar(afiliado); 	
			
			result.add(afiliado);
		}	
				
		return new ResponseEntity < List<AfiliadosFondoVO> > (result, HttpStatus.OK);
//		return new ResponseEntity < TipoCambioVO > (divisas.get(0), HttpStatus.OK);
	}
}
