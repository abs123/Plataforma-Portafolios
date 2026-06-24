package com.pro.paneldeusuarios.service;

import java.util.List;

import com.pro.paneldeusuarios.vo.SecurityRolVO;

public interface SecurityRolService {

	List<SecurityRolVO> getAllActive();

	SecurityRolVO getById(Integer id);

}
