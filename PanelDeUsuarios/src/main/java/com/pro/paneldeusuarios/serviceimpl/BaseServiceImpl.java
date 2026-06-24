package com.pro.paneldeusuarios.serviceimpl;

import com.pro.paneldeusuarios.dao.BaseDAO;

@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
public abstract class BaseServiceImpl<VO> {
	
	private Class<VO> voClass;
	
	protected abstract BaseDAO getBaseDAO();

	public BaseServiceImpl(Class<VO> voClass) {
		this.voClass = voClass;
	}

	public void actualizar(VO voClass) {
		getBaseDAO().actualizar(voClass);
	}
	
	public VO buscar(Object id) {
		return (VO) getBaseDAO().buscar(null);
	}

	public void eliminar(VO voClass) {
		getBaseDAO().eliminar(voClass);
	}

	public void guardar(VO voClass) {
		getBaseDAO().guardar(voClass);
	}

}
