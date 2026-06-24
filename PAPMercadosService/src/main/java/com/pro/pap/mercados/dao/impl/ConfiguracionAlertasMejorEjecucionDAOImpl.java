package com.pro.pap.mercados.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pap.mercados.dao.ConfiguracionAlertasMejorEjecucionDAO;
import com.pro.pap.mercados.entity.ConfiguracionAlertasMejorEjecucion;

@Repository
public class ConfiguracionAlertasMejorEjecucionDAOImpl implements ConfiguracionAlertasMejorEjecucionDAO   {
	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;
	
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesDAOImpl.class);
	
	
	@Override
	@Transactional
	public Boolean actualizarTiempo(ConfiguracionAlertasMejorEjecucion configuracionAlertas) {
		Boolean esActualizado = false;
		try {
					Integer respuesta = (Integer)entityManager.createNativeQuery(" update configuracion_mejor_ejecucion set tiempo = ? where id = ? ; ")
					.setParameter(1, configuracionAlertas.getTiempo())
					.setParameter(2, configuracionAlertas.getId())
					.executeUpdate();
					esActualizado = respuesta==1? true:false;
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return esActualizado;
	}



	

	
	
}
