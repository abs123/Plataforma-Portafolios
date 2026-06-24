package com.pro.paneldeusuarios.dao;

import java.util.List;

import com.pro.paneldeusuarios.entity.SecurityPermission;

public interface SecurityPermissionDAO {

	List<SecurityPermission> getByFunction(Integer idFunction);

	void seleccionarDeseleccionar(SecurityPermission securityPermission);

}
