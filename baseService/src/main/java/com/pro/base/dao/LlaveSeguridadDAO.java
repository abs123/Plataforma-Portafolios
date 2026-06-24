package com.pro.base.dao;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.base.entity.LlaveSeguridad;


public interface LlaveSeguridadDAO {
	
	public List<LlaveSeguridad> getLLaves();

	public void insertaLlave(LlaveSeguridad llaveSeguridad);

	public LlaveSeguridad getLLavesLlave(String llave);

	public void eliminarLLaves(Integer id);
	
}
