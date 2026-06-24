package com.pro.base.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pro.base.dto.LlaveSeguridadVO;


public interface LlaveSeguridadService {

	public List<LlaveSeguridadVO> obtenerLLaves();

	void insertarLlave(LlaveSeguridadVO llavesserguridad);

	public LlaveSeguridadVO obtenerLLavesKey(String key);
	
	void editarLlave(LlaveSeguridadVO llavesserguridad);

	public void eliminarLLave(LlaveSeguridadVO llavesserguridad);

	

	
}