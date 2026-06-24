package com.pro.pap.mercados.service.impl;

import java.util.Date;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.BitacoraConciliacionBancariaDAO;
import com.pro.pap.mercados.entity.BitacoraConciliacionBancaria;
import com.pro.pap.mercados.service.BitacoraConciliacionBancariaService;
import com.pro.pap.mercados.vo.BitacoraConciliacionBancariaVO;

@Service
public class BitacoraConciliacionBancariaServiceImpl implements BitacoraConciliacionBancariaService{
	
	@Autowired
	private BitacoraConciliacionBancariaDAO bitacoraConciliacionBancariaDAO;
	
	@Override
	public BitacoraConciliacionBancariaVO guardar(BitacoraConciliacionBancariaVO bitacoraConciliacionBancariaVO) {
		
		
		BitacoraConciliacionBancaria bitacora = new BitacoraConciliacionBancaria();
		
		BeanUtils.copyProperties(bitacoraConciliacionBancariaVO, bitacora);
		
		try {
			bitacora.setEstatus(bitacoraConciliacionBancariaVO.isEstatus());
			bitacoraConciliacionBancariaDAO.guardar(bitacora);
		}catch(Exception e) {
			bitacoraConciliacionBancariaVO = null;
		}
		
		
		return bitacoraConciliacionBancariaVO;
		
	}
	
	@Override
	public Map<String, Object> getByRango(Map<String, Object> filtro) {
		return bitacoraConciliacionBancariaDAO.getByRango(filtro);
	}
	
	
	
   @Override
   public BitacoraConciliacionBancariaVO getById(Date fechaArchivo) {
		    
		BitacoraConciliacionBancariaVO bitacora  =null;
		
		BitacoraConciliacionBancaria btc  = null;
		try{
			btc  = bitacoraConciliacionBancariaDAO.getById(fechaArchivo);
			bitacora  = new BitacoraConciliacionBancariaVO();
			BeanUtils.copyProperties(btc, bitacora);
		}catch(Exception e) {
			bitacora = null;
		}
		
		return bitacora;
		
	}

}
