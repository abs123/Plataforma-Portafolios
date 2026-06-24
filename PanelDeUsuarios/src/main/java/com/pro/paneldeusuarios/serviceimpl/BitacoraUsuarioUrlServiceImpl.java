package com.pro.paneldeusuarios.serviceimpl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.paneldeusuarios.dao.BitacoraUsuarioUrlDAO;
import com.pro.paneldeusuarios.entity.BitacoraUsuarioUrl;
import com.pro.paneldeusuarios.service.BitacoraUsuarioUrlService;
import com.pro.paneldeusuarios.vo.BitacoraUsuarioUrlVO;

@Service
public class BitacoraUsuarioUrlServiceImpl implements BitacoraUsuarioUrlService {
	
	@Autowired
	private BitacoraUsuarioUrlDAO bitacoraUsuarioUrlDao;
	
	@Override
	public BitacoraUsuarioUrlVO guardar(BitacoraUsuarioUrlVO BitacoraUsuarioUrlVO){
		BitacoraUsuarioUrl bitacoraUsuarioUrl = new  BitacoraUsuarioUrl();
		
		BeanUtils.copyProperties(BitacoraUsuarioUrlVO, bitacoraUsuarioUrl);
		
		BitacoraUsuarioUrlVO.setId(bitacoraUsuarioUrlDao.guardar(bitacoraUsuarioUrl).getId());
		
		return BitacoraUsuarioUrlVO;
		
	}
	
	

}
