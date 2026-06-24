package com.pro.mejorEjecucion.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.mejorEjecucion.dao.MercadoDao;
import com.pro.mejorEjecucion.pojo.Portafolio;
import com.pro.mejorEjecucion.service.MercadoService;

@Service
public class MercadoServiceImpl implements MercadoService{
	@Autowired
	MercadoDao mercadoDao;
	
	@Override
	public List<Portafolio> obtenerListaDePortafolio(String fecha){
		return mercadoDao.getPortafolio(fecha);
		
	}

	
}
