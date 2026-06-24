package com.pro.paneldeusuarios.service;

import java.io.IOException;
import java.util.List;

import com.pro.paneldeusuarios.vo.SecurityFunctionVO;
import com.pro.paneldeusuarios.vo.SecurityRolVO;


public interface SecurityFunctionService {

	List<SecurityFunctionVO> getByIdRol(Integer idRol);

	SecurityFunctionVO seleccionarDeseleccionar(SecurityFunctionVO securityFunctionVO);

	byte[] generarReporteDeRolesPermisos(List<SecurityRolVO> roles) throws IOException;

}
