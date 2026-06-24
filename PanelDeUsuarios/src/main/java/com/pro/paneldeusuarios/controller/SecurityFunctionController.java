package com.pro.paneldeusuarios.controller;

import java.io.IOException;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jcraft.jsch.Logger;
import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.daoimpl.PasswordServiceImpl;
import com.pro.paneldeusuarios.service.SecurityFunctionService;
import com.pro.paneldeusuarios.service.SecurityPermissionService;
import com.pro.paneldeusuarios.service.SecurityRolService;
import com.pro.paneldeusuarios.vo.SecurityFunctionVO;
import com.pro.paneldeusuarios.vo.SecurityPermissionVO;
import com.pro.paneldeusuarios.vo.SecurityRolVO;
import org.slf4j.LoggerFactory;

@Controller
@RequestMapping(value="/securityFunction/")
public class SecurityFunctionController {
	
	private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SecurityFunctionController.class);
     
	@Autowired
	private SecurityFunctionService securityFunctionService;
	@Autowired
	private SecurityPermissionService  securityPermissionService;
	@Autowired
	private SecurityRolService securityRolService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadService;
	
	@RequestMapping(value="getByIdRol",method=RequestMethod.POST)
	public @ResponseBody List<SecurityFunctionVO> getByIdRole(@RequestBody Integer idRol){
		
		return securityFunctionService.getByIdRol(idRol);
		
	}
	
	
	@RequestMapping(value = "generarReporteRol")
	public @ResponseBody byte[] reporteDeRolesConPermisos(){
		byte [] res = null;
		List<SecurityRolVO> listSecurityRol = securityRolService.getAllActive();
		try {
			 res = securityFunctionService.generarReporteDeRolesPermisos(listSecurityRol);
			 bitacoraActividadService.insertaBitacoraActividadDespues(27, "SecurityRole", "./panelDeUsuarios/");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	
	@RequestMapping(value="seleccionarDecseleccion",method=RequestMethod.POST)
	public @ResponseBody SecurityFunctionVO seleccionarDecseleccion(@RequestBody SecurityFunctionVO securityFunctionVO){
		LOGGER.info("Entra deseleccionar");
		
		return securityFunctionService.seleccionarDeseleccionar(securityFunctionVO);
		
		
	}
	
	 // area de permission
	@RequestMapping(value="getPermissionByIdFunction",method=RequestMethod.POST)
	public @ResponseBody List<SecurityPermissionVO> getByIdFunction(@RequestBody  SecurityPermissionVO securityPermissionVO) {
		LOGGER.info("Entra getPermissionByIdFunction" );
		return securityPermissionService.getByIdFunction(securityPermissionVO.getIdFunction());
		
	}
	
	@RequestMapping(value="seleccionarDeseleccionarPermission",method=RequestMethod.POST)
	public @ResponseBody SecurityPermissionVO seleccionarDeseleccionarPermission(@RequestBody SecurityPermissionVO securityPermissionVO) {
		
		LOGGER.info("Entra seleccionarDeseleccionarPermission" );
		
		return securityPermissionService.seleccionarDeseleccionar(securityPermissionVO);
		
		
	}
}
