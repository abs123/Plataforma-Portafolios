package com.pro.paneldeusuarios.daoimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.dao.BitacoraUsuarioUrlDAO;
import com.pro.paneldeusuarios.dao.BitacoraUsuarioUrlJPA;
import com.pro.paneldeusuarios.entity.BitacoraUsuarioUrl;

@Repository
public class BitacoraUsuarioUrlDaoImpl implements  BitacoraUsuarioUrlDAO {
	@Autowired
	private BitacoraUsuarioUrlJPA bitacoraUsuarioUrlJPA;
	
	@Override
	public BitacoraUsuarioUrl guardar(BitacoraUsuarioUrl bitacoraUsuarioUrl){
		
		return bitacoraUsuarioUrlJPA.save(bitacoraUsuarioUrl);
		
	}

}
