package com.pro.paneldeusuarios.dao;

import java.util.List;

import com.pro.paneldeusuarios.entity.SecurityFunction;

public interface SecurityFunctionDAO {

	List<SecurityFunction> getByIdRol(Integer idRol);

	boolean seleccionarDeseleccionar(SecurityFunction securityFunction);

}
