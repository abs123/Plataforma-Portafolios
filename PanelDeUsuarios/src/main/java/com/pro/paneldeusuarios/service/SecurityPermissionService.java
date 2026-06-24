package com.pro.paneldeusuarios.service;

import java.util.List;

import com.pro.paneldeusuarios.vo.SecurityPermissionVO;

public interface SecurityPermissionService {

	List<SecurityPermissionVO> getByIdFunction(Integer idFunction);

	SecurityPermissionVO seleccionarDeseleccionar(SecurityPermissionVO securityPermissionVO);

}
