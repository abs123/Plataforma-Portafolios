package com.pro.paneldeusuarios.daoimpl;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.dao.SecurityFunctionDAO;
import com.pro.paneldeusuarios.dao.SecurityFunctionJPA;
import com.pro.paneldeusuarios.entity.SecurityFunction;
import com.pro.paneldeusuarios.serviceimpl.SecurityFunctionServiceImpl;

@Repository
public class SecurityFunctionDaoImpl implements SecurityFunctionDAO {
	private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(SecurityFunctionDaoImpl.class);
	
	
	@Autowired
	@PersistenceContext(unitName="entityManagerFactory")
	private EntityManager entityManager;
	
	@Autowired
	private SecurityFunctionJPA securityFunctionJPA;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadService;
	
	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	
	@Override
	public List<SecurityFunction> getByIdRol(Integer idRol){
		 
		List<SecurityFunction> listSecurityFunction = null;
		 List<Object[]> lista  = securityFunctionJPA.getByIdRol(idRol);
		 if(lista.size() > 0){
			 listSecurityFunction = new ArrayList<SecurityFunction>();
			 for (Object[] objects : lista) {
				 
				 SecurityFunction SecurityFunction = new SecurityFunction();
				 SecurityFunction.setNombreFunction((objects[0]!=null)?(String)objects[0]:"");
				 SecurityFunction.setDescripcion((objects[1]!=null)?(String)objects[1]:"");
				 SecurityFunction.setIdSecurityFucntion((objects[2]!=null)?(Integer)objects[2]:null);
				 SecurityFunction.setActivo((objects[3]!=null)?(Integer)objects[3]==1?true:false:null);
				 listSecurityFunction.add(SecurityFunction);
	         }
		 }

		 
		 return listSecurityFunction;
	}
	
	@Transactional
	@Override
	public boolean seleccionarDeseleccionar(SecurityFunction securityFunction){
		boolean aplicado = true;
		try{

			if( securityFunction.activo == true ){
				LOGGER.info("entra en el if");
				securityFunctionJPA.eliminar(securityFunction.getIdRol(), securityFunction.getIdSecurityFucntion());

				//eliminar
				securityFunctionJPA.eliminar(securityFunction.getIdRol(), securityFunction.getIdSecurityFucntion());


				//insertar
				securityFunctionJPA.guardarSeleccion(securityFunction.getIdRol(), securityFunction.getIdSecurityFucntion());
				
				bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(62, securityFunction.getNombreRol(),securityFunction.getDescripcion(),securityFunction.getUrlPagina());

			}else{
				LOGGER.info("entra en el else");

				//eliminar 
				securityFunctionJPA.eliminar(securityFunction.getIdRol(), securityFunction.getIdSecurityFucntion());
				bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(63, securityFunction.getNombreRol(), securityFunction.getDescripcion(),securityFunction.getUrlPagina());
			}

			return aplicado;


		}catch(Exception e){
			e.printStackTrace();
			LOGGER.info("error: " + e);
		}
		return aplicado;
	}
}
 