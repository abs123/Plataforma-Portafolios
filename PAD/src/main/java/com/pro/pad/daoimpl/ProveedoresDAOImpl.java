package com.pro.pad.daoimpl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pad.ctrl.BitacoraPADCtrl;
import com.pro.pad.dao.ProveedoresDAO;
import com.pro.pad.entity.Proveedores;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;



@Repository
public class ProveedoresDAOImpl extends BaseDAOImpl<Proveedores> implements ProveedoresDAO {

	public ProveedoresDAOImpl () {
		super (Proveedores.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;


	private static final Logger logger = (Logger) LoggerFactory.getLogger(BitacoraPADCtrl.class);


	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	
	
	
	/**
	 * BAJA DE FUENTE DE DATOS
	 */
	@Transactional
	public Boolean eliminarXId( Integer activo,int idProveedores) {

		String updateSql = "update proveedores set activo = " +activo  + "where id_proveedor = "  + idProveedores ; 
		Query query = entityManager.createNativeQuery(updateSql);
		query.executeUpdate();
		return true;
	}

}

