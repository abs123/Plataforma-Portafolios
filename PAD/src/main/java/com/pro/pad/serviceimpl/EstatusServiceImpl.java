package com.pro.pad.serviceimpl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pad.dao.EstatusJPA;
import com.pro.pad.entity.Estatus;
import com.pro.pad.service.EstatusService;
import com.pro.pad.vo.EstatusVO;

@Service
public class EstatusServiceImpl implements EstatusService {

	@Autowired
	private EstatusJPA estatusJPA;
	
	public void guardar (EstatusVO estatusVO) {
		Estatus estatus = new Estatus();
		BeanUtils.copyProperties(estatusVO, estatus);
		estatusJPA.save(estatus);
	}
	
	
}
