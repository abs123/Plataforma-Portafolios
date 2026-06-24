package com.pro.paneldeusuarios.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.paneldeusuarios.dao.SecurityRolDAO;
import com.pro.paneldeusuarios.entity.SecurityRol;
import com.pro.paneldeusuarios.service.SecurityRolService;
import com.pro.paneldeusuarios.vo.SecurityRolVO;

@Service
public class SecurityRolServiceImpl implements SecurityRolService {
	
	@Autowired
	private SecurityRolDAO securityRolDAO;
	
	@Override
	public List<SecurityRolVO> getAllActive(){
		
		List<SecurityRol> listaRol = securityRolDAO.getAllActive();
		List<SecurityRolVO> listaRolVO = null;
		
		if(listaRol.size()>0) {
			listaRolVO = new ArrayList<SecurityRolVO>();
			for(SecurityRol securityRol:listaRol) {
				SecurityRolVO securityRolVO = new SecurityRolVO();
				BeanUtils.copyProperties(securityRol, securityRolVO);
				listaRolVO.add(securityRolVO);
			}
		}
		return listaRolVO;
		
		
	}
	@Override
	public SecurityRolVO getById(Integer id){
		SecurityRol securityRol = securityRolDAO.getById(id);
		SecurityRolVO securityRolVO = null;
		if(securityRol!=null) {
			securityRolVO = new SecurityRolVO();
			BeanUtils.copyProperties(securityRol,securityRolVO);
		}
		return securityRolVO;
	}

}
