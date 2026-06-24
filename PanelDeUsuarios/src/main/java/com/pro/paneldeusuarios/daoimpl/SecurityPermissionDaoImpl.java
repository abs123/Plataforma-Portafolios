package com.pro.paneldeusuarios.daoimpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.dao.SecurityPermissionDAO;
import com.pro.paneldeusuarios.dao.SecurityPermissionJPA;
import com.pro.paneldeusuarios.entity.SecurityPermission;
import com.pro.paneldeusuarios.serviceimpl.SecurityPermissionServiceImpl;

@Repository
public class SecurityPermissionDaoImpl implements SecurityPermissionDAO {
	
	private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SecurityPermissionServiceImpl.class);
	
	@Autowired
	private SecurityPermissionJPA  securityPermissionJPA;
	
	@Autowired
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadService;
	
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	
	@Override
	public List<SecurityPermission> getByFunction(Integer idFunction){
		
		List<Object[]> lista = securityPermissionJPA.getByFunction(idFunction);
		List<SecurityPermission> listaPermision  = null;
		
		if(lista.size() > 0) {
			listaPermision = new ArrayList<SecurityPermission>();
			for (Object[] arg0 : lista) {
				 
				SecurityPermission securityPermission = new SecurityPermission();
				securityPermission.setIdPermission(arg0!=null?(Integer)arg0[0]:null);
				securityPermission.setNombre(arg0!=null?(String)arg0[2]:null);
				securityPermission.setUrl(arg0!=null?(String)arg0[3]:null);
				securityPermission.setFechaInic(arg0!=null?(Date)arg0[4]:null);
				securityPermission.setFechaFin(arg0!=null?(Date)arg0[5]:null);
				securityPermission.setSelect(arg0!=null?(boolean)arg0[6]:null);
				securityPermission.setInsert(arg0!=null?(boolean)arg0[7]:null);
				securityPermission.setUpdate(arg0!=null?(boolean)arg0[8]:null);
				securityPermission.setDelete(arg0!=null?(boolean)arg0[9]:null);
				securityPermission.setActivo(arg0!=null?(Integer)arg0[10]==1?true:false:null);
				
				listaPermision.add(securityPermission);
				
				 
			}
		}
		
		return listaPermision;
		
	}
	
	@Transactional
	@Override
	public void seleccionarDeseleccionar(SecurityPermission securityPermission) {
		
		if(securityPermission.isActivo()) {
			LOGGER.info("entra en el if");
			securityPermissionJPA.eliminar(securityPermission.getIdFunction(), securityPermission.getIdPermission());
			securityPermissionJPA.guardarRelacion(securityPermission.getIdFunction(), securityPermission.getIdPermission());
			bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(64, securityPermission.getNombreRol(), securityPermission.getNombre(), securityPermission.getUrl());
		}else {
			LOGGER.info("entra en el else");
			securityPermissionJPA.eliminar(securityPermission.getIdFunction(), securityPermission.getIdPermission());
			bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(65, securityPermission.getNombreRol(), securityPermission.getNombre(), securityPermission.getUrl());
			

		}
	}

}
