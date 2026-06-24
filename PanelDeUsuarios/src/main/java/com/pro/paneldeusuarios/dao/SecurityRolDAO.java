package com.pro.paneldeusuarios.dao;

import java.util.List;

import com.pro.paneldeusuarios.entity.SecurityRol;

public interface SecurityRolDAO {
	
	List<SecurityRol> getAllActive();

	SecurityRol getById(Integer id);

}
