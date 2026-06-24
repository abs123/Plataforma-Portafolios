package com.pro.paneldeusuarios.daoimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.SecurityRolDAO;
import com.pro.paneldeusuarios.dao.SecurityRolJPA;
import com.pro.paneldeusuarios.entity.SecurityRol;

@Repository
public class SecurityRolDaoImpl implements SecurityRolDAO {
	
	@Autowired
	private SecurityRolJPA securityRolJPA;
	
	@Override
	public List<SecurityRol> getAllActive(){
		return securityRolJPA.getAllActive();
		
	}
	@Override
	public SecurityRol getById(Integer id) {
		return securityRolJPA.getById(id);
		
	}

}
