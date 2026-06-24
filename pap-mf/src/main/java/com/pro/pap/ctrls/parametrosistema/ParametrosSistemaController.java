package com.pro.pap.ctrls.parametrosistema;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.SecurityUserVO;

@SessionAttributes("AttrUserName")
@Controller
public class ParametrosSistemaController {
	
	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	SecurityUserService securityUserService;
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/getFechaSistema", method = RequestMethod.POST)
	public @ResponseBody Date getFechaSistema() throws Exception{
		Date fecha = new Date(papParametrosSistemaService.getFechaSistema().getTime());	
		 
		return fecha;
	}
	
	@RequestMapping(value = "/getFechaSistemaT", produces="application/json")
	public ResponseEntity<Date> getFechaSistemaT(@ModelAttribute("AttrUserName") String usuarioSistema) {

		Date fecha = papParametrosSistemaService.getFechaSistema();
		return new ResponseEntity<Date>(fecha, HttpStatus.OK);
	}	
	
	@RequestMapping(value = "/getUsuarioSistema" , produces="application/json")
	public ResponseEntity<SecurityUserVO> getUsuarioSistema(@ModelAttribute("AttrUserName") String usuarioSistema) {

		SecurityUserVO securityUserVO = securityUserService.buscarByUsuarioSistema(usuarioSistema);
		String nombre  = securityUserVO.getUsername();
		SecurityUserVO securityUserVOTemp = new SecurityUserVO();
		securityUserVOTemp.setUsername(nombre);

		return new ResponseEntity<SecurityUserVO>(securityUserVOTemp, HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getNombreRol" , produces="application/json")
	public ResponseEntity<SecurityUserVO> getNombreRol(@ModelAttribute("AttrUserName") String usuarioSistema) {

		SecurityUserVO securityUserVO = securityUserService.obtenerNombreRol(usuarioSistema);
		String nombreRol  = securityUserVO.getNombreRol();
		SecurityUserVO securityUserVOTemp = new SecurityUserVO();
		securityUserVOTemp.setNombreRol(nombreRol);

		return new ResponseEntity<SecurityUserVO>(securityUserVOTemp, HttpStatus.OK);
	}
	


}
