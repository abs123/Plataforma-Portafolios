package com.pro.base.listener;

import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Date;
import java.util.Map;

import javax.persistence.PostLoad;
import javax.persistence.PostPersist;
import javax.persistence.PostRemove;
import javax.persistence.PostUpdate;
import javax.persistence.PrePersist;
import javax.persistence.PreRemove;
import javax.persistence.PreUpdate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Persistable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.BitacoraActividadDetalle;
import com.pro.base.service.BitacoraActividadDetalleService;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.ThreadLocalAudit;

@Component
public class RegistraEntidadListener {
	private static final Logger logger = LoggerFactory.getLogger(RegistraEntidadListener.class);

	private static final ThreadLocal<Boolean> isDeleteOperation = ThreadLocal.withInitial(() -> false);

	private static final ThreadLocal<Boolean> isInsertOperation = ThreadLocal.withInitial(() -> false);

	private String loadedState = "";

	private static ObjectMapper objectMapper;
	
	private static  BitacoraActividadDetalleService bitacoraActividadDetalleService;
 
	private static BitacoraActividadService bitacoraActividadesService;

	@Autowired
	public void setObjectMapper(ObjectMapper objectMapper) {
		RegistraEntidadListener.objectMapper = objectMapper;
	}

	@Autowired
	public void setBitacoraActividadDetalleService(BitacoraActividadDetalleService bitacoraActividadDetalleService) {
		RegistraEntidadListener.bitacoraActividadDetalleService = bitacoraActividadDetalleService;

	}

	@Autowired
	public void setBitacoraActividadesService(BitacoraActividadService bitacoraActividadesService) {
		RegistraEntidadListener.bitacoraActividadesService = bitacoraActividadesService;
	}
 
	@PrePersist
	public void prePersist(Object entity) {
		handlePreOperation(entity, false, true);
	}
 
	@PostPersist
	public void postPersist(Object entity) {
		postAnyOperation(entity);
	}

	@PreUpdate
	public void preUpdate(Object entity) {
		handlePreOperation(entity, false, false);
	}
	
	@PostUpdate
	public void postUpdate(Object entity) {
		postAnyOperation(entity);
	}


	@PreRemove
	public void preRemove(Object entity) {
		handlePreOperation(entity, true, false);
	}

	
	@PostRemove
	public void postRemove(Object entity) {
		postAnyOperation(entity);
	}

	@PostLoad
	public void postLoad(Object entity) {
		this.loadedState = getEntityState(entity);
		
		
	}

	
	
	private void handlePreOperation(Object entity, boolean isDelete, boolean isInsert) {
		String beforeState = getEntityState(entity);
		ThreadLocalAudit.setBeforeState(beforeState);

		if (entity instanceof Persistable) {
			isDeleteOperation.set(isDelete);
			isInsertOperation.set(isInsert);
		}
	}

	@Transactional
	public void postAnyOperation(Object entity) {
		try {
			String afterState = getEntityState(entity);
			String beforeState = ThreadLocalAudit.getBeforeState();

			logger.debug("Estado antes: {}", loadedState);
			logger.debug("Estado después: {}", afterState);

			BitacoraActividadDetalle registraLog = new BitacoraActividadDetalle();
			registraLog.setIdRegistroModificado(getEntityId(entity));
			registraLog.setNombreEntidad(entity.getClass().getSimpleName());
			registraLog.setEstadoAnterior(loadedState.toString());
			registraLog.setEstadoPosterior(afterState.toString());
			if (isDeleteOperation.get()) {
				registraLog.setTipoOperacion("DELETE");
			} else if (isInsertOperation.get()) {
				registraLog.setTipoOperacion("INSERT");
				loadedState = (String) modificaEstado(this.loadedState);
				registraLog.setEstadoAnterior(loadedState.toString());
			} else {
				registraLog.setTipoOperacion("UPDATE");
			}

			registraLog.setFechaRegistro(new Date());

			try {
				// Obtener Id BitacoraActividades
				BitacoraActividad actividad = bitacoraActividadesService.obtieneIdBitacoraFueraTransaccion(8,registraLog.getNombreEntidad(),registraLog.getTipoOperacion());
				registraLog.setIdBitacora(actividad.getIdBitacora());

				// Guardar el log
				bitacoraActividadDetalleService.saveLog(registraLog);
			} catch (Exception e) {
				logger.error("Error:" + e.getMessage());
				e.printStackTrace();
			}
			// Limpiar los estados del ThreadLocal
			ThreadLocalAudit.clear();
			isDeleteOperation.remove();
			isInsertOperation.remove();

		} catch (Exception e) {
			logger.error("error:" + e.getMessage());
			e.printStackTrace();
		}

	}
/*
	private String getEntityState(Object entity) {
		try {
			return objectMapper.writeValueAsString(entity);
		} catch (Exception e) {
			return null;
		}
	}
	*/
	private String getEntityState(Object entity) {
	    try {
	        return objectMapper.writeValueAsString(entity);
	    } catch (Exception e) {
	        logger.error("Error serializing entity: " + e.getMessage(), e);
	        return null;
	    }
	}
	
	
	

	private BigInteger getEntityId(Object entity) {

		try {
			Method getIdMethod = entity.getClass().getMethod("getId");
			Object id = getIdMethod.invoke(entity);

			if (id == null) {
				logger.info("El método getId() devolvió null.");
				return null;
			}

			if (id instanceof BigInteger) {
				return (BigInteger) id;
			} else if (id instanceof Long) {
				return BigInteger.valueOf((Long) id);
			} else if (id instanceof Integer) {
				return BigInteger.valueOf((Integer) id);
			} else {
				logger.warn("El método getId() no devuelve un BigInteger: " + id.getClass().getName());
				return null;
			}

		} catch (Exception e) {
			logger.error("Error : " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}

	public void saveLog(BitacoraActividadDetalle log) {
		try {

			bitacoraActividadDetalleService.saveLog(log);

		} catch (Exception e) {
			logger.error("Error saveLog: " + e.getMessage());
			e.printStackTrace();
		}

	}
	
	
	// Metodo que seta a null cuando se realiza a null
	private Object modificaEstado(Object state) {

		if (state instanceof String) {
			try {
				ObjectMapper objectMapper = new ObjectMapper();
				ObjectNode jsonNode = (ObjectNode) objectMapper.readTree((String) state);

				jsonNode.put("id", "null"); // Modifica la propiedad JSON

				return jsonNode.toString(); // Retorna el JSON modificado como String
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return state; // Retorna el estado modificado
	}

}
