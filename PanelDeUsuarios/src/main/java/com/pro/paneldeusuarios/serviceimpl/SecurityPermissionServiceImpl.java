package com.pro.paneldeusuarios.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.paneldeusuarios.controller.SecurityFunctionController;
import com.pro.paneldeusuarios.dao.SecurityPermissionDAO;
import com.pro.paneldeusuarios.entity.SecurityPermission;
import com.pro.paneldeusuarios.service.SecurityPermissionService;
import com.pro.paneldeusuarios.vo.SecurityPermissionVO;

@Service
public class SecurityPermissionServiceImpl implements SecurityPermissionService {
	private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SecurityPermissionServiceImpl.class);
	@Autowired
	private SecurityPermissionDAO securityPermissionDAO;
	
	@Override
	public List<SecurityPermissionVO> getByIdFunction(Integer idFunction){
		LOGGER.info("entra service getByIdFunction " + idFunction);
		List<SecurityPermission> lista = securityPermissionDAO.getByFunction(idFunction);
		List<SecurityPermissionVO> listaPermission = null;
		if(lista.size() > 0) {
			listaPermission = new ArrayList<SecurityPermissionVO>();
			for(SecurityPermission arg0 :lista) {
				SecurityPermissionVO securityPermissionVO = new SecurityPermissionVO();
				BeanUtils.copyProperties(arg0, securityPermissionVO);
				listaPermission.add(securityPermissionVO);
			}
		}
		
		
		return listaPermission;
		
	}
	
	@Override
	public SecurityPermissionVO seleccionarDeseleccionar(SecurityPermissionVO securityPermissionVO) {
		LOGGER.info("Entra en el service seleccionarDeseleccionar " + securityPermissionVO);
		SecurityPermission securityPermission = new  SecurityPermission();
		BeanUtils.copyProperties(securityPermissionVO, securityPermission);
		securityPermissionVO.setIdError(1);
		try {
			 securityPermissionDAO.seleccionarDeseleccionar(securityPermission);
			 securityPermissionVO.setIdError(0);
		}catch(Exception e) {
			
		}
		
		
		return securityPermissionVO;
		
	}

}
