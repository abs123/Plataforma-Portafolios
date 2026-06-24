package com.pro.calculadoras.dao.impl;

import javax.persistence.EntityManager;

public abstract class BaseDAOImpl<T> {
	
	private Class<T> entityClass;
	
	protected abstract EntityManager getEntityManager();

	public BaseDAOImpl(Class<T> entityClass) {
		this.entityClass = entityClass;
	}

	public void actualizar(T entity) {
		getEntityManager().merge(entity);
	}
	

	public T buscar(Object id) {
		return getEntityManager().find(entityClass, id);
	}

	public void eliminar(T entity) {
		getEntityManager().remove(entity);
	}

	public void guardar(T entity) {
		getEntityManager().persist(entity);
	}
	

}





